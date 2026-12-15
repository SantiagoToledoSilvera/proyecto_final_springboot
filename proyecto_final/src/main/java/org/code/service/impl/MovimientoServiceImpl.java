package org.code.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.code.audit.Auditable;
import org.code.dto.request.ItemMovimientoRequestDto;
import org.code.dto.request.MovimientoRequestDto;
import org.code.dto.response.MovimientoResponseDto;
import org.code.mapper.MovimientoMapper;
import org.code.model.Bodega;
import org.code.model.DetalleMovimiento;
import org.code.model.InventarioBodega;
import org.code.model.Movimiento;
import org.code.model.Producto;
import org.code.model.Usuario;
import org.code.model.enums.TipoOperacion;
import org.code.repository.BodegaRepository;
import org.code.repository.DetalleMovimientoRepository;
import org.code.repository.InventarioBodegaRepository;
import org.code.repository.MovimientoRepository;
import org.code.repository.ProductoRepository;
import org.code.repository.UsuarioRepository;
import org.code.service.MovimientoService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MovimientoServiceImpl implements MovimientoService {

    private final MovimientoRepository movimientoRepository;
    private final DetalleMovimientoRepository detalleRepository;
    private final InventarioBodegaRepository inventarioRepository;
    private final BodegaRepository bodegaRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;
    private final MovimientoMapper mapper;

    @Auditable(entidad = Movimiento.class, operacion = TipoOperacion.INSERT)
    @Override
    public MovimientoResponseDto registrar(MovimientoRequestDto dto) {
        validarBodegasSegunTipo(dto);
        validarProductosNoRepetidos(dto);

        Bodega origen = dto.bodegaOrigenId() != null ? buscarBodega(dto.bodegaOrigenId()) : null;
        Bodega destino = dto.bodegaDestinoId() != null ? buscarBodega(dto.bodegaDestinoId()) : null;

        Map<Long, Producto> productos = new LinkedHashMap<>();
        for (ItemMovimientoRequestDto item : dto.items()) {
            Producto producto = productoRepository.findById(item.productoId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Producto no encontrado con id " + item.productoId()));
            productos.put(producto.getId(), producto);
        }

        if (destino != null) {
            validarCapacidad(destino, dto.items());
        }

        for (ItemMovimientoRequestDto item : dto.items()) {
            Producto producto = productos.get(item.productoId());
            if (origen != null) {
                restar(origen, producto, item.cantidad());
            }
            if (destino != null) {
                sumar(destino, producto, item.cantidad());
            }
        }

        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "El usuario del token ya no existe"));

        Movimiento movimiento = new Movimiento();
        movimiento.setFecha(LocalDateTime.now());
        movimiento.setTipo(dto.tipo());
        movimiento.setUsuario(usuario);
        movimiento.setBodegaOrigen(origen);
        movimiento.setBodegaDestino(destino);
        movimiento = movimientoRepository.save(movimiento);

        List<DetalleMovimiento> detalles = new ArrayList<>();
        for (ItemMovimientoRequestDto item : dto.items()) {
            DetalleMovimiento detalle = new DetalleMovimiento();
            detalle.setMovimiento(movimiento);
            detalle.setProducto(productos.get(item.productoId()));
            detalle.setCantidad(item.cantidad());
            detalles.add(detalle);
        }
        detalleRepository.saveAll(detalles);

        // Producto.stock siempre es la suma de sus bodegas
        for (Producto producto : productos.values()) {
            producto.setStock(inventarioRepository.totalUnidadesPorProducto(producto.getId()).intValue());
            productoRepository.save(producto);
        }

        return mapper.toResponse(movimiento, detalles);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovimientoResponseDto> listar() {
        return armarRespuestas(movimientoRepository.findAllByOrderByFechaDesc());
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovimientoResponseDto> listarPorRango(LocalDate desde, LocalDate hasta) {
        if (desde.isAfter(hasta)) {
            throw badRequest("La fecha 'desde' no puede ser posterior a 'hasta'");
        }
        return armarRespuestas(movimientoRepository.findByFechaBetweenOrderByFechaDesc(
                desde.atStartOfDay(), hasta.atTime(23, 59, 59)));
    }

    private List<MovimientoResponseDto> armarRespuestas(List<Movimiento> movimientos) {
        if (movimientos.isEmpty()) {
            return List.of();
        }
        List<Long> ids = movimientos.stream().map(Movimiento::getId).toList();
        Map<Long, List<DetalleMovimiento>> detallesPorMovimiento =
                detalleRepository.findByMovimientoIdIn(ids).stream()
                        .collect(Collectors.groupingBy(d -> d.getMovimiento().getId()));

        return movimientos.stream()
                .map(m -> mapper.toResponse(m, detallesPorMovimiento.getOrDefault(m.getId(), List.of())))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MovimientoResponseDto obtenerPorId(Long id) {
        Movimiento movimiento = movimientoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Movimiento no encontrado con id " + id));
        return mapper.toResponse(movimiento, detalleRepository.findByMovimientoId(id));
    }

    // ---------- Validaciones ----------

    private void validarBodegasSegunTipo(MovimientoRequestDto dto) {
        Long origen = dto.bodegaOrigenId();
        Long destino = dto.bodegaDestinoId();
        switch (dto.tipo()) {
            case ENTRADA -> {
                if (origen != null || destino == null) {
                    throw badRequest("La ENTRADA requiere solo la bodega de destino");
                }
            }
            case SALIDA -> {
                if (origen == null || destino != null) {
                    throw badRequest("La SALIDA requiere solo la bodega de origen");
                }
            }
            case TRANSFERENCIA -> {
                if (origen == null || destino == null) {
                    throw badRequest("La TRANSFERENCIA requiere bodega de origen y de destino");
                }
                if (origen.equals(destino)) {
                    throw badRequest("La bodega de origen y la de destino deben ser distintas");
                }
            }
        }
    }

    private void validarProductosNoRepetidos(MovimientoRequestDto dto) {
        Set<Long> vistos = new HashSet<>();
        for (ItemMovimientoRequestDto item : dto.items()) {
            if (!vistos.add(item.productoId())) {
                throw badRequest("El producto " + item.productoId() + " está repetido en el movimiento");
            }
        }
    }

    private void validarCapacidad(Bodega destino, List<ItemMovimientoRequestDto> items) {
        long entrante = items.stream().mapToLong(ItemMovimientoRequestDto::cantidad).sum();
        long ocupado = inventarioRepository.totalUnidadesPorBodega(destino.getId());
        if (ocupado + entrante > destino.getCapacidad()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "La bodega '" + destino.getNombre() + "' excede su capacidad (capacidad: "
                            + destino.getCapacidad() + ", ocupado: " + ocupado + ", ingreso: " + entrante + ")");
        }
    }

    // ---------- Inventario ----------

    private void restar(Bodega bodega, Producto producto, int cantidad) {
        InventarioBodega inventario = inventarioRepository
                .findByBodegaIdAndProductoId(bodega.getId(), producto.getId())
                .orElse(null);
        int disponible = inventario == null ? 0 : inventario.getCantidad();
        if (disponible < cantidad) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Stock insuficiente de '" + producto.getNombre() + "' en la bodega '"
                            + bodega.getNombre() + "' (disponible: " + disponible
                            + ", solicitado: " + cantidad + ")");
        }
        inventario.setCantidad(disponible - cantidad);
        inventarioRepository.save(inventario);
    }

    private void sumar(Bodega bodega, Producto producto, int cantidad) {
        InventarioBodega inventario = inventarioRepository
                .findByBodegaIdAndProductoId(bodega.getId(), producto.getId())
                .orElseGet(() -> {
                    InventarioBodega nuevo = new InventarioBodega();
                    nuevo.setBodega(bodega);
                    nuevo.setProducto(producto);
                    nuevo.setCantidad(0);
                    return nuevo;
                });
        inventario.setCantidad(inventario.getCantidad() + cantidad);
        inventarioRepository.save(inventario);
    }

    // ---------- Auxiliares ----------

    private Bodega buscarBodega(Long id) {
        return bodegaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Bodega no encontrada con id " + id));
    }

    private ResponseStatusException badRequest(String mensaje) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, mensaje);
    }
}
