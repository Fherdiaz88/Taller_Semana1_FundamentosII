package util;

public final class CalculadoraFinanciera {
    public static final double TASA_IVA_ECUADOR = 0.15;
    private static final double TARIFA_BASE_ENVIO = 5.00;
    private static final double UMBRAL_ENVIO_GRATIS = 100.00;

    private CalculadoraFinanciera() {
        // Constructor privado: evita instanciar una clase puramente utilitaria
    }

    public static double calcularIva(double baseImponible) {
        return baseImponible * TASA_IVA_ECUADOR;
    }

    public static double calcularCostoEnvio(double montoTrasDescuento) {
        return montoTrasDescuento >= UMBRAL_ENVIO_GRATIS ? 0.0 : TARIFA_BASE_ENVIO;
    }
}