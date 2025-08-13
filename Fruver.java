// ANALISIS
/*
* Descripcion: Este programa debera calcular el total de una compra,
* dpnde actualmente tiene dos productos
* Entradas: 2, Cantidad de manzanas  y Cantidad de bananos, ambos ingresados por el usuario.
* Salidas: 3, El subtotal del producto, Total de la compra sumando los
* subtotales y el precio final aplicandole un 10% de descuento
*/

import java.util.Scanner;

public class Fruver {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double PRECIO_MANZANA , PRECIO_BANANO;

        final double PRECIO_MANZANA = 1000

        System.out.println("Indica el numero de manzanas que compraste")
        Cantidad_de_manzanas = entrada.nextDouble();
        entrada.nextLine();

        final double PRECIO_BANANO = 800

        System.out.println("Indica el numero de bananos que compraste")
        Cantidad_de_bananos = entrada.nextDouble();
        entrada.nextLine();

        double SUBTOTAL_MANZANA, SUBTOTAL_BANANO;

        SUBTOTAL_MANZANA = (PRECIO_MANZANA * Cantidad_de_manzanas );
        SUBTOTAL_BANANO = (PRECIO_BANANO * Cantidad_de_bananos);

        System.out.println(El subotal de las manzanas es: + SUBTOTAL_MANZANAS )
        System.out.println(El subotal de lOS bananos es: + SUBTOTAL_BANANO )
    }
}