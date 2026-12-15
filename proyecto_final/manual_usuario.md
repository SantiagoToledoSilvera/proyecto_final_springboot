# Manual de usuario de LogiTrack

LogiTrack es el sistema de LogiTrack S.A. para controlar el inventario de sus bodegas: registra entradas, salidas y transferencias, y guarda un historial de cada cambio hecho por cada usuario.

## 1. Cómo ingresar

1. Abra la pantalla de inicio de sesión (`index.html`, con Live Server en `http://127.0.0.1:5500`).
2. Escriba su usuario y contraseña, y pulse **Entrar**.
3. Si no tiene cuenta, escriba el usuario y la contraseña que desea (mínimo 8 caracteres) y pulse **Crear cuenta**. Se crea con rol EMPLEADO y puede entrar de inmediato.
4. Su sesión dura 30 minutos. Cuando expira, el sistema le pide iniciar sesión otra vez.

Si el servidor no está en `http://localhost:8080`, despliegue **Dirección del servidor** en la pantalla de inicio y escriba la dirección correcta.

## 2. Roles y permisos

| Acción | EMPLEADO | ADMIN |
|---|---|---|
| Consultar bodegas, productos, movimientos, auditorías y reportes | Sí | Sí |
| Registrar movimientos (entrada, salida, transferencia) | Sí | Sí |
| Crear, editar o borrar bodegas y productos | No | Sí |
| Crear usuarios y cambiar el rol de otro usuario | No | Sí |

Los movimientos registrados no se pueden editar ni borrar. Un ADMIN no puede cambiar su propio rol. Cuando se cambia el rol de un usuario, esa persona debe iniciar sesión de nuevo para que el cambio se aplique.

## 3. Pantalla principal

La barra superior muestra su usuario y rol, el botón **Actualizar** y **Cerrar sesión**. El botón **Actualizar** vuelve a pedir los datos de la pestaña que está viendo, y debajo aparece la hora de la última actualización.

- **Resumen:** totales de bodegas, productos, unidades y movimientos; cuántos productos tienen stock bajo; la ocupación de cada bodega (unidades frente a su capacidad, en rojo desde el 90 %); y los productos con más unidades movidas.
- **Stock bajo:** productos con stock menor al número que indique (10 por defecto).
- **Movimientos:** movimientos entre dos fechas, incluidos ambos días. Muestra fecha, tipo, responsable, bodegas y productos.
- **Auditoría:** cambios registrados. Puede filtrar por usuario y por operación (INSERT, UPDATE o DELETE). **Ver** muestra los valores antes y después del cambio.

## 4. Reglas de los movimientos

- **ENTRADA:** solo lleva bodega de destino. Suma el producto a esa bodega.
- **SALIDA:** solo lleva bodega de origen. Resta el producto de esa bodega.
- **TRANSFERENCIA:** lleva origen y destino, que deben ser distintos. Mueve el producto de una bodega a otra.
- No puede sacar más unidades de las que hay en la bodega de origen.
- Una bodega no puede superar su capacidad total en unidades.
- Un mismo producto no puede repetirse dentro de un movimiento.
- El responsable del movimiento es siempre el usuario con sesión iniciada, y la fecha la pone el sistema.
- El stock de cada producto es siempre la suma de lo que hay en sus bodegas, y no se edita a mano.
- No se puede borrar una bodega o un producto que tenga inventario o movimientos.

## 5. Probar la API con Swagger

1. Abra `http://localhost:8080/swagger-ui/index.html`.
2. En **Autenticación**, use `POST /auth/login` con su usuario y contraseña, y copie el valor de `token`.
3. Pulse **Authorize** (arriba a la derecha), pegue el token (sin escribir "Bearer") y confirme.
4. Elija un endpoint, pulse **Try it out**, complete los datos y pulse **Execute**.

## 6. Mensajes de error

| Código | Significado | Qué hacer |
|---|---|---|
| 400 | Datos inválidos o faltantes | Revise los campos que indica el mensaje |
| 401 | Sin sesión, o sesión vencida | Inicie sesión de nuevo |
| 403 | Su rol no permite esta acción | Pida a un ADMIN que la realice |
| 404 | El registro o la ruta no existe | Verifique el identificador |
| 405 | Método no permitido (por ejemplo, editar un movimiento) | La operación no está disponible |
| 409 | Conflicto con las reglas del sistema (stock insuficiente, capacidad excedida, registro con dependencias, usuario repetido) | Lea el mensaje y ajuste la operación |
| 500 | Error interno | Avise al administrador del sistema |

## 7. Usuarios de demostración

| Usuario | Contraseña | Rol |
|---|---|---|
| admin | Admin123* | ADMIN |
| empleado1 | Empleado123* | EMPLEADO |

Son solo para pruebas. Cámbielos antes de usar el sistema con datos reales.
