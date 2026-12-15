---
description: "Verificar que se cumplen las reglas básicas de un API REST"
---
Analiza el código del proyecto abierto y comprueba que cumple las siguientes reglas:
-Se deben cumplir los principios SOLID
-La entidad debe estar desacoplada de la capa controlador y service, usando dto para intercambio de datos con el exterior
-Los tipos de devolución del controller tienen que ser ResponseEntity con los códigos de estado correspondiente
-Inyección de dependencias siempre por constructor
En caso de que se incumpla alguna de las reglas anteriores, indicar donde está el problema y proponer solución

