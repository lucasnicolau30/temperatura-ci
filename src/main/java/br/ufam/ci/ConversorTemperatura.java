package br.ufam.ci;

/**
 * Conversões simples de temperatura usadas na atividade de CI com Jenkins e Docker.
 */
public final class ConversorTemperatura {

    private ConversorTemperatura() {
    }

    /** Converte Fahrenheit (F) para Celsius (C). */
    public static double fahrenheitParaCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    /** Converte Celsius (C) para Fahrenheit (F). */
    public static double celsiusParaFahrenheit(double celsius) {
        return celsius * 9.0 / 5.0 + 32.0;
    }
}
