package LabOperadores;

import java.util.Scanner;

public class LabOperadores {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String nombreUsuario;
        int edad;
        double saldoCuenta;
        boolean esPremium;

        System.out.println("Ingrese el nombre del Usuario");
        nombreUsuario = scanner.nextLine();

        System.out.println("Ingrese su edad");
        edad = scanner.nextInt();

        System.out.println("Ingrese el nombre del producto");
        saldoCuenta = scanner.nextDouble();

        System.out.println("Ingrese el nombre del producto");
        esPremium = scanner.nextBoolean();

        boolean accesoExclusivo;
        accesoExclusivo = edad >= 18 & esPremium;

        boolean calificaPromocion;
        calificaPromocion = saldoCuenta > 1000 || edad < 25;

        boolean perfilIncompleto;
        perfilIncompleto = saldoCuenta == 0 || nombreUsuario.equals("usuario");

        boolean perfilActivoTotal;
        perfilActivoTotal = !perfilIncompleto & (accesoExclusivo|| calificaPromocion);

        System.out.println("\nEl acceso exclusivo fue: " + accesoExclusivo);
        System.out.println("\nLa promocion: " + calificaPromocion);
        System.out.println("\nPerfil incompleto " + perfilIncompleto);
        System.out.println("\nPerfil activado totalmente " + perfilActivoTotal);

    }
}
