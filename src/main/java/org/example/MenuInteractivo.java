package org.example;

import java.util.Locale;
import java.util.Scanner;

public class MenuInteractivo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "UTF-8");

        while (true) {
            mostrarMenu();
            String entrada = sc.nextLine().trim();
            if (entrada.isEmpty()) continue;
            int opcion;
            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingresa un número válido.");
                continue;
            }
            if (!ejecutarOpcion(opcion, sc)) {
                break;
            }
        }
        sc.close();
    }

    public static void mostrarMenu() {
        System.out.println("\n■■ Menú Interactivo");
        System.out.println("1. Verificar si una frase es Revés-Derecho");
        System.out.println("2. Contar vocales en una frase");
        System.out.println("3. Encriptar una frase");
        System.out.println("4. Desencriptar una frase");
        System.out.println("5. Salir");
        System.out.print("Elige una opción (1-5): ");
    }

    public static boolean ejecutarOpcion(int opcion, Scanner sc) {
        switch (opcion) {
            case 1:
                System.out.print("Ingresa la frase a verificar: ");
                String frase1 = sc.nextLine();
                boolean esPal = esRevesDerecho(frase1);
                System.out.println("Resultado: " + (esPal ? "Es revés-derecho (palíndromo)" : "No es palíndromo"));
                break;
            case 2:
                System.out.print("Ingresa la frase para contar vocales: ");
                String frase2 = sc.nextLine();
                int cantidad = contarVocales(frase2);
                System.out.println("Cantidad de vocales: " + cantidad);
                break;
            case 3:
                System.out.print("Ingresa la frase a encriptar: ");
                String frase3 = sc.nextLine();
                String encriptada = encriptar(frase3);
                System.out.println("Texto encriptado: " + encriptada);
                break;
            case 4:
                System.out.print("Ingresa la frase a desencriptar: ");
                String frase4 = sc.nextLine();
                String desencriptada = desencriptar(frase4);
                System.out.println("Texto desencriptado: " + desencriptada);
                break;
            case 5:
                System.out.println("Saliendo... ¡hasta luego!");
                return false; // salir del bucle
            default:
                System.out.println("Opción no válida. Intenta de nuevo.");
        }
        return true;
    }

    public static boolean esRevesDerecho(String texto) {
        if (texto == null) return false;
        String normalizado = texto.replaceAll("[^\\p{L}\\p{Nd}]+", "")
                .toLowerCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder(normalizado);
        return normalizado.equals(sb.reverse().toString());
    }

    public static String encriptar(String texto) {
        if (texto == null || contarVocales(texto) == 0) {
            return "Error: la frase no contiene vocales para encriptar.";
        }
        return texto.replaceAll("a", "@")
                .replaceAll("e", "&")
                .replaceAll("i", "!")
                .replaceAll("o", "%")
                .replaceAll("u", "#");
    }
    public static String desencriptar(String texto) {
        if (texto == null) return "Error: entrada nula.";
        if (!texto.matches(".*[@&!%#].*")) {
            return "Error: la frase no parece encriptada (no contiene @, &, !, % o #).";
        }
        return texto.replaceAll("@", "a")
                .replaceAll("&", "e")
                .replaceAll("!", "i")
                .replaceAll("%", "o")
                .replaceAll("#", "u");
    }
    public static int contarVocales(String texto) {
        if (texto == null) return 0;
        int cuenta = 0;
        for (int i = 0; i < texto.length(); i++){
            char c = Character.toLowerCase(texto.charAt(i));
            switch (c) {
                case 'a': case 'á':
                case 'e': case 'é':
                case 'i': case 'í':
                case 'o': case 'ó':
                case 'u': case 'ú':
                    cuenta++;
            }
        }
        return cuenta;
    }

}