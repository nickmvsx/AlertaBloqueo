# Prompts para los avatares

Son 6 imágenes: 3 poses para el hombre y 3 para la mujer. Guárdalas en `app/src/main/assets/` con estos nombres exactos:

| Archivo | Dónde aparece |
|---|---|
| `avatar_hombre_saludo.png` / `avatar_mujer_saludo.png` | Arriba en el panel y al elegir avatar |
| `avatar_hombre_envia.png` / `avatar_mujer_envia.png` | En la alerta, como la persona que avisa |
| `avatar_hombre_recibe.png` / `avatar_mujer_recibe.png` | En la alerta, como la persona que recibe |

Requisitos para todas:
- **Fondo transparente** (PNG). Si tu IA no lo permite, pide fondo blanco liso y quítalo después con un removedor de fondo.
- **Cuadradas**, 1024 × 1024.
- **Cuerpo entero**, centrado y con el mismo encuadre en las 6. Así, al ponerlas lado a lado, quedan del mismo tamaño.

**Consejo para que sea siempre el mismo personaje:** genera primero la pose "saludo". Luego usa esa imagen como referencia (imagen a imagen o "character reference") para las otras dos poses del mismo personaje.

---

## Estilo base (va al inicio de todos los prompts)

```
3D cartoon character render, Pixar / Disney animation style, soft clay-like materials, smooth rounded shapes, big expressive eyes, friendly face, soft studio lighting, gentle shadows, warm peach and cream color palette (#fce2ce, #fef6ef) with brown accents (#553922, #c3824e), full body, centered, standing on nothing, isolated on a transparent background, no floor, no text, no logo, high detail, 1:1 square
```

---

## HOMBRE

Personaje: joven latino de unos 25 años, cabello negro corto y algo despeinado, piel trigueña, polo blanco holgado, jean azul claro, zapatillas blancas, audífonos color mostaza en el cuello.

**1. `avatar_hombre_saludo.png`**
```
[ESTILO BASE], a friendly young latino man around 25 years old, short messy black hair, warm tan skin, loose white t-shirt, light blue jeans, white sneakers, mustard yellow headphones around his neck, smiling warmly and waving hello with one hand raised, relaxed confident pose, looking at the viewer
```

**2. `avatar_hombre_envia.png`** (él avisa)
```
[ESTILO BASE], the same young latino man, short messy black hair, tan skin, loose white t-shirt, light blue jeans, white sneakers, mustard headphones around his neck, urgently holding up a smartphone toward the viewer with one arm extended, the phone screen glowing with a red exclamation alert icon, small orange notification waves coming out of the phone, determined and urgent expression, slightly leaning forward, dynamic pose
```

**3. `avatar_hombre_recibe.png`** (le llega la alerta)
```
[ESTILO BASE], the same young latino man, short messy black hair, tan skin, loose white t-shirt, light blue jeans, white sneakers, mustard headphones around his neck, surprised and startled, eyes wide open and mouth open, holding a vibrating smartphone in both hands, small motion lines around the phone showing it is vibrating, a small exclamation mark floating above his head, body slightly jumping back
```

---

## MUJER

Personaje: joven latina de unos 25 años, cabello castaño oscuro largo y ondulado (o en cola alta), piel trigueña, polo durazno claro holgado, jean azul claro, zapatillas blancas, aretes pequeños dorados.

**1. `avatar_mujer_saludo.png`**
```
[ESTILO BASE], a friendly young latina woman around 25 years old, long wavy dark brown hair in a high ponytail, warm tan skin, loose light peach t-shirt, light blue jeans, white sneakers, small gold earrings, smiling warmly and waving hello with one hand raised, relaxed cheerful pose, looking at the viewer
```

**2. `avatar_mujer_envia.png`** (ella avisa)
```
[ESTILO BASE], the same young latina woman, long wavy dark brown hair in a high ponytail, tan skin, loose light peach t-shirt, light blue jeans, white sneakers, small gold earrings, urgently holding up a smartphone toward the viewer with one arm extended, the phone screen glowing with a red exclamation alert icon, small orange notification waves coming out of the phone, determined and urgent expression, slightly leaning forward, dynamic pose
```

**3. `avatar_mujer_recibe.png`** (le llega la alerta)
```
[ESTILO BASE], the same young latina woman, long wavy dark brown hair in a high ponytail, tan skin, loose light peach t-shirt, light blue jeans, white sneakers, small gold earrings, surprised and startled, eyes wide open and mouth open, holding a vibrating smartphone in both hands, small motion lines around the phone showing it is vibrating, a small exclamation mark floating above her head, body slightly jumping back
```

---

## Prompt negativo (si tu IA lo acepta)

```
realistic photo, 2D, flat illustration, anime, extra fingers, deformed hands, cropped body, cut off feet, background scenery, floor, text, watermark, logo, multiple characters
```

## Agregar más avatares después

Si haces más personajes (por ejemplo `nino` o `abuela`), ponles los mismos tres sufijos (`_saludo`, `_envia`, `_recibe`) y avísame. Hay que agregar el nombre en la lista `AVATARES` de `Config.kt` y un botón en el selector de `panel.html`.
