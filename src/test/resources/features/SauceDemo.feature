#language: es
@test
Característica: Login
  Como un cliente de Sauce Demo
  Quiero poder iniciar sesión, agregar productos al carrito y completar una compra
  Para poder adquirir los productos que necesito

  Escenario: Inicio de sesion bloqueado
    Dado que me encuentro en la página de login de Saucedemo
    Cuando inicio sesión con las credenciales usuario: "locked_out_user" y contraseña: "secret_sauce"
    Entonces valido que aparece el mensaje de error

  Esquema del escenario: realizar compra
    Dado que me encuentro en la página de login de Saucedemo
    Cuando inicio sesión con las credenciales usuario: "standard_user" y contraseña: "secret_sauce"
    Y valido que debería aparecer el título de "Products"
    Y hago click en el boton añadir a carro de "<producto>"
    Entonces hago click en el carrito de compras
    Y hago click en el boton checkout
    Y lleno los campos de informacion nombre: "<nombre>", apellido: "<apellido>" y zipcode: "<zipcode>"
    Y hago click en el boton continuar
    Y hago click en Finish
    Ejemplos:
      | producto                 | nombre | apellido | zipcode |
      | Sauce Labs Onesie        | Jorge  | Gonzales | 54321   |
      | Sauce Labs Fleece Jacket | Luis   | Tito     | 67890   |
      | Sauce Labs Backpack      | Manuel | Perez    | 12345   |