
package com.example.navegacion.data.translation

import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.TranslatorOptions

object TextTranslator {

    private val options = TranslatorOptions.Builder()
        .setSourceLanguage(TranslateLanguage.ENGLISH)
        .setTargetLanguage(TranslateLanguage.SPANISH)
        .build()

    private val translator by lazy {
        Translation.getClient(options)
    }

    private val cache = mutableMapOf<String, String>()

    private val modelTask by lazy {
        translator.downloadModelIfNeeded()
    }

    fun translate(
        text: String,
        onResult: (String) -> Unit
    ) {

        if (text.isBlank()) {
            onResult(text)
            return
        }

        cache[text]?.let {
            onResult(it)
            return
        }

        modelTask
            .addOnSuccessListener {

                translator.translate(text)

                    .addOnSuccessListener { translatedText ->

                        cache[text] = translatedText

                        onResult(translatedText)
                    }

                    .addOnFailureListener {
                        onResult(text)
                    }
            }

            .addOnFailureListener {
                onResult(text)
            }
    }
}
