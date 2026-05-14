package br.com.streaming.util;

public class Validador {

    public static void validarTexto(
            String texto
    ) {

        if (
                texto == null ||
                        texto.trim().isEmpty()
        ) {

            throw new IllegalArgumentException(
                    "Texto inválido"
            );
        }
    }
}