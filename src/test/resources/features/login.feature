# language: es
@login
Característica: Inicio de sesión en CiberEnvíos

  Escenario: Ingreso exitoso
    Dado que Ana abre CiberEnvíos
    Cuando inicia sesión con usuario "ana" y contraseña "Cibertec123"
    Entonces debería ver el saludo "Hola, Ana Flores"

  Esquema del escenario: Validaciones de inicio de sesión
    Dado que Ana abre CiberEnvíos
    Cuando inicia sesión con usuario "<usuario>" y contraseña "<clave>"
    Entonces debería ver el mensaje de validación "<mensaje>"
    Y debería seguir en la pantalla de login

    Ejemplos:
      | usuario | clave       | mensaje                      |
      |         | Cibertec123 | El usuario es obligatorio    |
      | ana     |             | La contraseña es obligatoria |
      | ana     | claveMal123 | Credenciales inválidas       |