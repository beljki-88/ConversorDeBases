import java.util.Scanner;

public class conversorBases
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            if (opcion == 1) {
                decimalABinario(scanner);
            } else if (opcion == 2) {
                binarioADecimal(scanner);
            } else if (opcion == 3) {
                decimalAOctal(scanner);
            } else if (opcion == 4) {
                octalADecimal(scanner);
            } else if (opcion == 5) {
                salir = true;
                System.out.println("Hasta luego jeje.");
            } else {
                System.out.println("Opción inválida.");
            }

            if (!salir) {
                System.out.print("\n¿Deseas salir? (1 = Sí, 2 = No, repetir.): ");
                int respuesta = scanner.nextInt();
                scanner.nextLine();
                if (respuesta == 1) {
                    salir = true;
                    System.out.println("Byee");
                }
            }
        }
    }

    public static void mostrarMenu() {
        System.out.println("\n=== Conversor de Bases ===");
        System.out.println("1. Decimal a Binario");
        System.out.println("2. Binario a Decimal");
        System.out.println("3. Decimal a Octal");
        System.out.println("4. Octal a Decimal");
        System.out.println("5. Salir");
        System.out.print("Selecciona una opción: ");
    }

    public static void decimalABinario(Scanner scanner) {
        System.out.print("Introduce un número decimal (entero positivo): ");
        int decimalNumber = scanner.nextInt();
        int[] binaryArray = new int[8];
        int temp = decimalNumber;

        for (int i = 7; i >= 0; i--) {
            binaryArray[i] = temp % 2;
            temp /= 2;
        }

        System.out.print("Binario: ");
        for (int bit : binaryArray) {
            System.out.print(bit);
        }
        System.out.println();
    }

    public static void binarioADecimal(Scanner scanner) {
        System.out.print("Introduce un número binario de 8 bits: ");
        String binario = scanner.nextLine();
        if (binario.length() != 8 || !binario.matches("[01]+")) {
            System.out.println("Inválido.");
        } else {
            int decimal = 0;
            for (int i = 0; i < 8; i++) {
                int bit = Character.getNumericValue(binario.charAt(i));
                decimal += (int) (bit * Math.pow(2, 7 - i));
            }
            System.out.println("Decimal: " + decimal);
        }
    }

    public static void decimalAOctal(Scanner scanner) {
        System.out.print("Introduce un número decimal (entero positivo): ");
        int decimalNumber = scanner.nextInt();
        int[] octalArray = new int[8];
        int temp = decimalNumber;

        for (int i = 7; i >= 0; i--) {
            octalArray[i] = temp % 8;
            temp /= 8;
        }

        System.out.print("Octal: ");
        for (int digit : octalArray) {
            System.out.print(digit);
        }
        System.out.println();
    }

    public static void octalADecimal(Scanner scanner) {
        System.out.print("Introduce un número octal de 8 dígitos: ");
        String octal = scanner.nextLine();
        if (octal.length() != 8 || !octal.matches("[0-7]+")) {
            System.out.println("Inválido.");
        } else {
            int decimal = 0;
            for (int i = 0; i < 8; i++) {
                int digit = Character.getNumericValue(octal.charAt(i));
                decimal += (int) (digit * Math.pow(8, 7 - i));
            }
            System.out.println("Decimal: " + decimal);
        }
    }
}
