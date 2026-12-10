package com.example.guidaqytetit

import android.content.Context
import java.security.MessageDigest

// Llogaria ruhet vetëm në telefon (SharedPreferences), pa internet dhe pa databazë.
// Fjalëkalimi nuk ruhet si tekst: ruhet "hash"-i i tij (SHA-256).

const val MYSAFIR = "mysafir"

const val TEMA_AUTO = "auto"
const val TEMA_CELET = "e_celet"
const val TEMA_ERRET = "e_erret"

class Llogaria(context: Context) {

    private val prefs = context.getSharedPreferences("guida_drenas", Context.MODE_PRIVATE)

    // Kthen null nëse u regjistrua, ose tekstin e gabimit
    fun regjistro(emri: String, email: String, fjalekalimi: String): String? {
        val e = email.trim().lowercase()
        if (prefs.contains("fjalekalimi_$e")) {
            return "Ky email është regjistruar tashmë. Provoni të hyni."
        }
        prefs.edit()
            .putString("emri_$e", emri.trim())
            .putString("fjalekalimi_$e", hash(fjalekalimi))
            .putString("aktual", e)
            .apply()
        return null
    }

    // Kthen true nëse email-i dhe fjalëkalimi janë të saktë
    fun hyr(email: String, fjalekalimi: String): Boolean {
        val e = email.trim().lowercase()
        val ruajtur = prefs.getString("fjalekalimi_$e", null) ?: return false
        if (ruajtur != hash(fjalekalimi)) return false
        prefs.edit().putString("aktual", e).apply()
        return true
    }

    fun hyrSiMysafir() {
        prefs.edit().putString("aktual", MYSAFIR).apply()
    }

    // Kush është i kyçur tani (null = askush)
    fun aktual(): String? = prefs.getString("aktual", null)

    fun emri(email: String): String =
        if (email == MYSAFIR) "Mysafir" else prefs.getString("emri_$email", null) ?: email

    fun dil() {
        prefs.edit().remove("aktual").apply()
    }

    // Vendet e preferuara ruhen veç e veç për çdo llogari
    fun preferuarat(email: String): List<String> =
        prefs.getStringSet("pref_$email", emptySet())?.toList() ?: emptyList()

    fun ruajPreferuarat(email: String, lista: List<String>) {
        prefs.edit().putStringSet("pref_$email", lista.toSet()).apply()
    }

    fun tema(): String = prefs.getString("tema", TEMA_AUTO) ?: TEMA_AUTO

    fun ruajTemen(tema: String) {
        prefs.edit().putString("tema", tema).apply()
    }

    private fun hash(teksti: String): String =
        MessageDigest.getInstance("SHA-256")
            .digest(teksti.toByteArray())
            .joinToString("") { "%02x".format(it) }
}
