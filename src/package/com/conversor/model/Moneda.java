

public class Moneda {
    private String base;
    private String destino;
    private double tasa;
    private double valorConvertido;

    public Moneda(String base, String destino, double tasa, double cantidad) {
        this.base = base;
        this.destino = destino;
        this.tasa = tasa;
        this.valorConvertido = cantidad * tasa;
    }

    @Override
    public String toString() {
        return "💱 Conversión\n" +
                base + " → " + destino + "\n" +
                "Tasa: " + tasa + "\n" +
                "Resultado: " + valorConvertido;
    }
}
