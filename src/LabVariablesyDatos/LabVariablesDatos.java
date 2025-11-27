package LabVariablesyDatos;

import java.util.Scanner;

public class LabVariablesDatos {
    public static void main(String[] args) {

    String NombreProducto;
    double PrecioProducto;
    int CantidadCompra;
    final double Impuesto = 0.21;
    double DineroCliente;

    Scanner scanner = new Scanner(System.in);

    System.out.println("Ingrese el nombre del producto");
    NombreProducto = scanner.nextLine();

    System.out.println("Ingrese el precio del producto");
    PrecioProducto = scanner.nextDouble();

    System.out.println("Ingrese la cantida a comprar del producto");
    CantidadCompra = scanner.nextInt();

    System.out.println("Ingrese la cantidad de efectivo");
    DineroCliente = scanner.nextDouble();

    double Subtotal = PrecioProducto * CantidadCompra;
    double total =  Subtotal * Impuesto;
    int Promo = (int) total;


    boolean aprobacion;
    aprobacion =  DineroCliente >= total;

    System.out.println("\n======== TICKET DE COMPRA ========");
    System.out.println("Producto: " + NombreProducto);
    System.out.println("Precio unitario: " + PrecioProducto);
    System.out.println("Cantidad: " + CantidadCompra);
    System.out.println("Subtotal: " + Subtotal);
    System.out.println("Impuesto (21%): " + (Subtotal * Impuesto));
    System.out.println("Total a pagar: " + total);
    System.out.println("Total redondeado (promoción): " + Promo);
    System.out.println("Dinero del cliente: " + DineroCliente);
    System.out.println("----------------------------------");
    System.out.println("¿Compra aprobada?: " + aprobacion);
    System.out.println("==================================");



    }
}
