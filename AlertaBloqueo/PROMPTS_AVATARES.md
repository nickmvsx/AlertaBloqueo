# Avatares

Cada avatar es una sola imagen: `app/src/main/assets/avatar_<nombre>_saludo.png`.
Ahora hay dos: `avatar_hombre_saludo.png` y `avatar_mujer_saludo.png`.
Salen arriba en el panel, en el selector "Elige tu avatar" y en la pestaña Recibir. **No** salen en la pantalla de alerta.

Formato: PNG cuadrado (1024 × 1024), de medio cuerpo y con fondo transparente o blanco liso (el blanco se puede quitar).

## Prompt base

```
3D cartoon character portrait, Pixar / Disney animation style, soft clay-like materials, big expressive eyes, friendly smile, soft studio lighting, warm peach and cream palette with brown accents, head and shoulders, centered, plain white background, no text, no logo, 1:1 square
```

Agrega al final la descripción del personaje (edad, cabello, ropa).

## Agregar más avatares

Guarda la imagen como `avatar_<nombre>_saludo.png`. Luego agrega `<nombre>` a la lista `AVATARES` de `Config.kt` y un botón en el selector de `panel.html`.
