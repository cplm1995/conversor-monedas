import com.conversor.util.ConsultaMoneda;

import com.conversor.alura.model.Moneda;
import com.conversor.alura.service.ConsultaMoneda;

import java.io.IOException;
import java.util.Scanner;

public class Conversor {

    public static void iniciar() throws IOException, InterruptedException {
        Scanner sc = new Scanner(System.in);
        ConsultaMoneda consulta = new ConsultaMoneda();

        System.out.println("==== CONVERSOR DE MONEDAS ====");
        System.out.println("1 - USD a COP");
        System.out.println("2 - COP a USD");
        System.out.println("3 - USD a EUR");
        System.out.print("Elige una opción: ");
        int op = sc.nextInt();

        String base="", destino="";

        switch (op) {
            case 1 -> { base = "USD"; destino = "COP"; }
            case 2 -> { base = "COP"; destino = "USD"; }
            case 3 -> { base = "USD"; destino = "EUR"; }
            default -> { System.out.println("Opción no válida."); return; }
        }

        System.out.print("Cantidad a convertir: ");
        double cantidad = sc.nextDouble();

        double tasa = consulta.obtenerTasa(base, destino);
        Moneda conversion = new Moneda(base, destino, tasa, cantidad);

        System.out.println(conversion);
    }
}
