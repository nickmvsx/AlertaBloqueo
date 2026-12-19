package pe.nick.alertabloqueo

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.security.SecureRandom

/** Configuración guardada en el teléfono. */
object Config {
    private fun p(c: Context) = c.getSharedPreferences("config_alerta", Context.MODE_PRIVATE)

    /** Sin foto: la alerta muestra los avatares. */
    const val IMAGEN_DEFECTO = ""

    /** Avatares disponibles (imágenes assets/avatar_<id>_saludo|envia|recibe.png). */
    val AVATARES = listOf("hombre", "mujer")
    fun avatarValido(a: String?) = if (a != null && a in AVATARES) a else ""

    // --- Alerta programada (local) ---
    fun titulo(c: Context) = p(c).getString("titulo", "¡Atención!")!!
    fun mensaje(c: Context) = p(c).getString("mensaje", "Este es tu mensaje de alerta.")!!
    fun hora(c: Context) = p(c).getString("hora", "08:00")!!
    fun diario(c: Context) = p(c).getBoolean("diario", true)
    fun activo(c: Context) = p(c).getBoolean("activo", false)

    fun guardar(c: Context, titulo: String, mensaje: String, hora: String, diario: Boolean, activo: Boolean) {
        p(c).edit()
            .putString("titulo", titulo)
            .putString("mensaje", mensaje)
            .putString("hora", hora)
            .putBoolean("diario", diario)
            .putBoolean("activo", activo)
            .apply()
    }

    // --- Código de este teléfono para recibir alertas ---
    fun codigo(c: Context): String {
        var s = p(c).getString("codigo", null)
        if (s == null) {
            val letras = "abcdefghjkmnpqrstuvwxyz23456789"
            val r = SecureRandom()
            s = (1..12).map { letras[r.nextInt(letras.length)] }.joinToString("")
            p(c).edit().putString("codigo", s).apply()
        }
        return s
    }

    /** Muestra el código en grupos de 4: abcd-efgh-jkmn */
    fun codigoBonito(c: Context) = codigo(c).chunked(4).joinToString("-")

    /** Limpia un código escrito por el usuario (quita guiones y espacios). */
    fun normalizar(codigo: String) = codigo.lowercase().filter { it.isLetterOrDigit() }

    fun tema(codigo: String) = "alertabloqueo-" + normalizar(codigo)

    fun recibir(c: Context) = p(c).getBoolean("recibir", true)
    fun setRecibir(c: Context, v: Boolean) = p(c).edit().putBoolean("recibir", v).apply()

    /** Último mensaje recibido (id y hora unix en segundos), para no repetirlo al reconectar. */
    fun ultimoId(c: Context): String? = p(c).getString("ultimo_id", null)
    fun ultimoTiempo(c: Context): Long = p(c).getLong("ultimo_tiempo", 0L)
    fun setUltimo(c: Context, id: String, tiempo: Long) =
        p(c).edit().putString("ultimo_id", id).putLong("ultimo_tiempo", tiempo).apply()

    fun ultimoDestino(c: Context) = p(c).getString("ultimo_destino", "")!!
    fun setUltimoDestino(c: Context, v: String) = p(c).edit().putString("ultimo_destino", v).apply()

    // --- Avatar de este teléfono ("" = aún no elegido) ---
    fun avatar(c: Context) = avatarValido(p(c).getString("avatar", ""))
    fun setAvatar(c: Context, a: String) = p(c).edit().putString("avatar", avatarValido(a)).apply()

    // --- Contactos: códigos guardados con un nombre o apodo ---
    /** Lista JSON: [{"nombre":"Mamá","codigo":"abcdefghjkmn"}, ...] */
    fun contactos(c: Context): JSONArray = try {
        JSONArray(p(c).getString("contactos", "[]"))
    } catch (e: Exception) { JSONArray() }

    /** Guarda o actualiza (si el código ya existe, le cambia el nombre). Devuelve un error o null. */
    fun guardarContacto(c: Context, nombre: String, codigo: String): String? {
        val limpio = normalizar(codigo)
        if (nombre.isBlank()) return "Escribe un nombre o apodo."
        if (limpio.length < 6) return "El código está incompleto."
        val lista = contactos(c)
        val nueva = JSONArray()
        for (i in 0 until lista.length()) {
            val o = lista.getJSONObject(i)
            if (o.optString("codigo") != limpio) nueva.put(o)
        }
        nueva.put(JSONObject().put("nombre", nombre.trim()).put("codigo", limpio))
        p(c).edit().putString("contactos", nueva.toString()).apply()
        return null
    }

    fun borrarContacto(c: Context, codigo: String) {
        val limpio = normalizar(codigo)
        val lista = contactos(c)
        val nueva = JSONArray()
        for (i in 0 until lista.length()) {
            val o = lista.getJSONObject(i)
            if (o.optString("codigo") != limpio) nueva.put(o)
        }
        p(c).edit().putString("contactos", nueva.toString()).apply()
    }

    // --- Lo que muestra la alerta en este momento ---
    fun actualTitulo(c: Context) = p(c).getString("act_titulo", titulo(c))!!
    fun actualMensaje(c: Context) = p(c).getString("act_mensaje", mensaje(c))!!
    fun actualImagen(c: Context) = p(c).getString("act_imagen", IMAGEN_DEFECTO)!!
    /** Avatar de quien envió la alerta ("" si es la alerta programada en este mismo celular). */
    fun actualRemitente(c: Context) = avatarValido(p(c).getString("act_remitente", ""))

    fun setActual(c: Context, titulo: String, mensaje: String, imagen: String, remitente: String = "") {
        p(c).edit()
            .putString("act_titulo", titulo)
            .putString("act_mensaje", mensaje)
            .putString("act_imagen", imagen)
            .putString("act_remitente", avatarValido(remitente))
            .commit()
    }
}
