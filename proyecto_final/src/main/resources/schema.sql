CREATE TABLE IF NOT EXISTS bodegas (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre      VARCHAR(100) NOT NULL,
  ubicacion   VARCHAR(150) NOT NULL,
  capacidad   INT          NOT NULL,
  encargado   VARCHAR(100) NOT NULL,
  CONSTRAINT ck_bodega_capacidad CHECK (capacidad > 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS productos (
  id         BIGINT AUTO_INCREMENT PRIMARY KEY,
  nombre     VARCHAR(100)  NOT NULL,
  categoria  VARCHAR(50)   NOT NULL,
  stock      INT           NOT NULL DEFAULT 0,
  precio     DECIMAL(12,2) NOT NULL,
  CONSTRAINT ck_producto_stock  CHECK (stock >= 0),
  CONSTRAINT ck_producto_precio CHECK (precio >= 0)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS usuarios (
  id        BIGINT AUTO_INCREMENT PRIMARY KEY,
  username  VARCHAR(50)  NOT NULL UNIQUE,
  password  VARCHAR(100) NOT NULL,
  rol       VARCHAR(20)  NOT NULL,
  CONSTRAINT ck_usuario_rol CHECK (rol IN ('ADMIN','EMPLEADO'))
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS inventario_bodega (
  id           BIGINT AUTO_INCREMENT PRIMARY KEY,
  bodega_id    BIGINT NOT NULL,
  producto_id  BIGINT NOT NULL,
  cantidad     INT    NOT NULL DEFAULT 0,
  CONSTRAINT uq_inventario UNIQUE (bodega_id, producto_id),
  CONSTRAINT ck_inventario_cantidad CHECK (cantidad >= 0),
  CONSTRAINT fk_inv_bodega   FOREIGN KEY (bodega_id)   REFERENCES bodegas(id),
  CONSTRAINT fk_inv_producto FOREIGN KEY (producto_id) REFERENCES productos(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS movimientos (
  id                 BIGINT AUTO_INCREMENT PRIMARY KEY,
  fecha              DATETIME    NOT NULL,
  tipo               VARCHAR(20) NOT NULL,
  usuario_id         BIGINT      NOT NULL,
  bodega_origen_id   BIGINT      NULL,
  bodega_destino_id  BIGINT      NULL,
  CONSTRAINT fk_mov_usuario FOREIGN KEY (usuario_id)        REFERENCES usuarios(id),
  CONSTRAINT fk_mov_origen  FOREIGN KEY (bodega_origen_id)  REFERENCES bodegas(id),
  CONSTRAINT fk_mov_destino FOREIGN KEY (bodega_destino_id) REFERENCES bodegas(id),
  CONSTRAINT ck_mov_tipo CHECK (tipo IN ('ENTRADA','SALIDA','TRANSFERENCIA')),
  CONSTRAINT ck_mov_bodegas CHECK (
       (tipo = 'ENTRADA'       AND bodega_origen_id IS NULL     AND bodega_destino_id IS NOT NULL)
    OR (tipo = 'SALIDA'        AND bodega_origen_id IS NOT NULL AND bodega_destino_id IS NULL)
    OR (tipo = 'TRANSFERENCIA' AND bodega_origen_id IS NOT NULL AND bodega_destino_id IS NOT NULL
                               AND bodega_origen_id <> bodega_destino_id)
  ),
  INDEX idx_mov_fecha (fecha)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS detalle_movimientos (
  id             BIGINT AUTO_INCREMENT PRIMARY KEY,
  movimiento_id  BIGINT NOT NULL,
  producto_id    BIGINT NOT NULL,
  cantidad       INT    NOT NULL,
  CONSTRAINT ck_detalle_cantidad CHECK (cantidad > 0),
  CONSTRAINT fk_det_movimiento FOREIGN KEY (movimiento_id) REFERENCES movimientos(id),
  CONSTRAINT fk_det_producto   FOREIGN KEY (producto_id)   REFERENCES productos(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS auditorias (
  id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
  tipo_operacion      VARCHAR(10) NOT NULL,
  fecha_hora          DATETIME    NOT NULL,
  usuario             VARCHAR(50) NOT NULL,
  entidad             VARCHAR(50) NOT NULL,
  entidad_id          BIGINT      NULL,
  valores_anteriores  TEXT        NULL,
  valores_nuevos      TEXT        NULL,
  CONSTRAINT ck_aud_tipo CHECK (tipo_operacion IN ('INSERT','UPDATE','DELETE')),
  INDEX idx_aud_usuario (usuario),
  INDEX idx_aud_tipo (tipo_operacion)
) ENGINE=InnoDB;