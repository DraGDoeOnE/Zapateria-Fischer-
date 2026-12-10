# Zapateria-Fischer-
### Ventas local Zapateria Fischer de calzado.
# Descripcion:
Es un local de venta y gestión de pedidos de calzado (zapatillas, zapatos formales y botas). Actualmente llevan el control de los encargos de sus clientes en cuadernos, lo que genera errores en los precios finales, pérdida de datos de tallas y confusión sobre que pedidos están listos. Necesitan una aplicación de escritorio para registrar cada calzado encargado, asociarlo a un cliente, calcular su precio final según sus características y controlar el estado del pedido hasta la entrega.


## Elemento principal, datos comunes y tipos (C1):

Elemento principal **(Clase abstracta)**: Calzado.

**Datos comunes:** 
* Código identificador: texto obligatorio con formato ZAP-0000 (único e inmutable).
* Estado: Solicitado, En preparación, Listo para retiro, Entregado.
* Marca: Genérica, Nacional, Reconocida.
* Talla: Número entero entre 30 y 46.
* Color: Negro, Blanco, Café, Azul, Gris, Rojo.
* Material: Cuero, Sintético, Tela.
  
**Tipo 1 - Zapatilla:** Tipo de uso (Urbana - Running - Deportiva) y Amortiguación (Básica - Aire - Gel).

**Tipo 2 - ZapatoFormal:** Tipo de cierre (Cordones - Hebilla - Sin cordones) y Altura de taco cm (número entero entre 1 y 8).

**Tipo 3 - Bota:** Altura de caña (Baja - Media - Alta) e Impermeable (Si - No).


## Valor calculado y regla de cálculo (C2):

Valor calculado: Precio final del calzado en pesos chilenos.

* **Zapatilla:** Base de $25.000. Se suman $10.000 si el uso es Running o Deportiva y $8.000 adicionales si tiene amortiguación de Aire o Gel.

* **ZapatoFormal:** Base de $35.000. Se suman $15.000 si el material es Cuero. Además, si la altura del taco supera los 3 cm, se suman $2.000 únicamente por cada centímetro que exceda los 3 cm, ej: un taco de 5 cm agrega $4.000 por los 2 cm adicionales).

* **Bota:** Base de $45.000. Se suman $10.000 si es Impermeable y $8.000 adicionales si la caña es Alta.


## Comportamiento común (C3):

**Interfaz:** Garantizable con el método “calcularMesesGarantia()”.

**Tipos que la comparten:** Zapatilla, ZapatoFormal y Bota. Entrega 6 meses para zapatillas, 6 meses para zapatos formales y 12 meses para botas.

## Entidad relacionada y sus datos (C4):

**Entidad:** Cliente.

**Relación:** Un cliente puede tener varios pedidos de calzado asociados.

**Datos:**

* RUT: Sin puntos y con guion, de 7 u 8 dígitos seguidos del dígito verificador    (0 al 9 o letra k, por ejemplo 12345678-9 o 12345678-K), (obligatorio).
* Nombre completo: Nombres, Apellido Paterno y Apellido Materno (obligatorios).
* Teléfono: 9 números (912345678), (obligatorios).
* Correo Electronico (ejemplo@gmail.com), (obligatorios).


## Identificador único (C5):

**Formato:** Prefijo ZAP- seguido de 4 dígitos numéricos. EJ: ZAP-0001 y ZAP-1045.

**Restricción:** El código identificador es único, no podrá repetirse entre registros y no podrá modificarse una vez registrado.


## Valores del estado, en orden (C6):

* Solicitado (estado inicial al registrar)
* En preparación
* Listo para retiro
* Entregado


## Validaciones y manejo de excepciones (C7):

Ningún campo obligatorio podrá quedar vacío o con solo espacios en blanco.
Los datos numéricos respetarán sus rangos definidos (talla entre 30 y 46, altura de taco entre 1 y 8 cm, teléfono de 9 dígitos).

Los datos de selección utilizarán estrictamente las listas cerradas definidas en C1 y C6.


## Originalidad y datos ficticios (C8):

El sistema utilizará exclusivamente datos ficticios, sin datos personales reales, no dependerá de servicios externos y corresponde a un caso original que no reproduce el caso de referencia ni casos trabajados anteriormente en clases o evaluaciones.


## Parámetros para variantes (R2 y R3):

* **Límite por entidad relacionada (R2):** Un mismo cliente podrá tener como máximo 4 pedidos de calzado asociados, independientemente de su tipo y estado.
* **Capacidad máxima por tipo (R3):** Sin contabilizar los registros en estado Entregado, la capacidad máxima será de 10 Zapatilla, 8 ZapatoFormal y 6 Bota.
HOLA