#language: es
@shoppingcart
Característica: : Validar la funcionalidad del carrito de compras
Como usuario de la aplicacion de SauceLabs
Quiero agregar productos al carrito de compras
Para validar que la cantidad de productos se actualice correctamente

Esquema del escenario: : Validar la actualizacion del carrito de compras
Dado estoy en la aplicacion de SauceLabs
Y valido que carguen correctamente los productos en la galeria
Cuando agrego "<UNIDADES>" del siguiente producto "<PRODUCTO>"
Entonces valido el carrito de compra actualice correctamente

Ejemplos: :
| PRODUCTO                | UNIDADES |
| Sauce Labs Backpack     | 1        |
| Sauce Labs Bolt - T-Shirt | 1        |
| Sauce Labs Bike Light   | 2        |