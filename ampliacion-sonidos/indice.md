# Ampliación de sonidos del Convertidor Café Tecnológico (texto codificado)

La subida de los ZIP desde el navegador del teléfono se congeló incluso en dos partes de 11 MB,
así que la ampliación de 132 sonidos nuevos viaja como texto codificado en base64.
El paquete actual de ambientes no se toca.

Cómo reconstruir cada parte: descargar sus piezas en el orden de la tabla, unirlas tal cual
(son base64 sin saltos de línea; si se añade algún espacio o salto, quitarlo), decodificar
base64 y se obtiene el ZIP exacto. La codificación es reversible sin pérdida: el ZIP
reconstruido y los 132 audios son bit a bit idénticos a los originales, se escuchan igual.

## Parte 1: sonidos-nuevos-cafe-tecnologico-parte1.zip

- ZIP reconstruido: 11434417 bytes
- SHA-256 del ZIP reconstruido: 66c628c96d375c1b6c541668bc4f1b96ea78e7d48c1ab4818eab3d42777e93e1
- Sonidos en esta parte: 66 (entradas totales del ZIP: 68, incluye LEEME-LICENCIAS.md con los créditos y la lista CSV parcial)

| Orden | Pieza | Bytes | SHA-256 de la pieza |
|---|---|---|---|
| 1 | parte1-01.txt | 4194304 | ddca253ce3ae47842443c59d641dc75a7d5b6680eb6374cee2baa605baec4175 |
| 2 | parte1-02.txt | 4194304 | ef206e90e9330744f15427188aba3ecaf5235ed2cdef0c4e9721c6f79f0739a2 |
| 3 | parte1-03.txt | 4194304 | 0823bf5a42916ef84ac8e3dd6e6e51fbe8b3c3183d496066ed95bdac05567fc2 |
| 4 | parte1-04.txt | 2662980 | 486fbc9e52be9296a7b58f340758d38904e7a66c6c08cd16b3999c3d386f708e |

## Parte 2: sonidos-nuevos-cafe-tecnologico-parte2.zip

- ZIP reconstruido: 11434954 bytes
- SHA-256 del ZIP reconstruido: 578884f60c707cd1f8b60afba2e6a03fab4e33902b5ad3b312aac4af653aa058
- Sonidos en esta parte: 66 (entradas totales del ZIP: 68, incluye LEEME-LICENCIAS.md con los créditos y la lista CSV parcial)

| Orden | Pieza | Bytes | SHA-256 de la pieza |
|---|---|---|---|
| 1 | parte2-01.txt | 4194304 | d6bcb9293f1b78d1cabd25c0276210b28f92d028e58ff57e5f235fea41374348 |
| 2 | parte2-02.txt | 4194304 | 751d66e399bf52a208b9b71261e8819fe5f6c5dc02a12b87ba3382beaa8802fc |
| 3 | parte2-03.txt | 4194304 | 8d78805a0ee77c90304771248cebd57e63bd78aac60e38160480ed81a22254d7 |
| 4 | parte2-04.txt | 2663696 | 8b848c599de18c864a8ac02bb0cbbf0ae453e55528e160dc96ff5c85fea8683d |

## Totales

- Sonidos nuevos entre las dos partes: 132
- Texto base64 total a descargar: 30492500 bytes (unos 30.5 MB)
- Licencias: 77 CC0 1.0 y 55 CC BY (44 CC BY 4.0 y 11 CC BY 3.0); los créditos van en el LEEME-LICENCIAS.md dentro de cada ZIP y en Licencias.java.
