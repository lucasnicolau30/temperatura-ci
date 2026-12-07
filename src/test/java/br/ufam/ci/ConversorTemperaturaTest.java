package br.ufam.ci;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConversorTemperaturaTest {

    private static final double DELTA = 0.0001;

    @Test
    void fahrenheitParaCelsius_pontoDeCongelamento() {
        assertEquals(0.0, ConversorTemperatura.fahrenheitParaCelsius(32.0), DELTA);
    }

    @Test
    void fahrenheitParaCelsius_pontoDeEbulicao() {
        assertEquals(100.0, ConversorTemperatura.fahrenheitParaCelsius(212.0), DELTA);
    }

    @Test
    void celsiusParaFahrenheit_pontoDeCongelamento() {
        assertEquals(32.0, ConversorTemperatura.celsiusParaFahrenheit(0.0), DELTA);
    }

    @Test
    void celsiusParaFahrenheit_pontoDeEbulicao() {
        assertEquals(212.0, ConversorTemperatura.celsiusParaFahrenheit(100.0), DELTA);
    }

    @Test
    void escalasSeEncontramEmMenos40() {
        assertEquals(-40.0, ConversorTemperatura.fahrenheitParaCelsius(-40.0), DELTA);
        assertEquals(-40.0, ConversorTemperatura.celsiusParaFahrenheit(-40.0), DELTA);
    }
}
