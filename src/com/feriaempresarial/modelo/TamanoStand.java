package com.feriaempresarial.modelo;

/**
 * Representa el tamaño de un stand dentro de la feria empresarial.
 * Se modela como enum en lugar de String para evitar valores inválidos
 * y facilitar validaciones futuras (ej. tarifas por tamaño).
 */
public enum TamanoStand {
    PEQUENO,
    MEDIANO,
    GRANDE
}
