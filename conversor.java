
import java.util.InputMismatchException;
import java.util.Scanner;

public class conversor {

    // Variables globals
    static Scanner sc = new Scanner(System.in);
    static int nombreBinari1; // Nombre binari que introdueix l'usuari (en el cas 1)
    static int nombreDecimal1; // Nombre decimal que introdueix l'usuari (en el cas 1)
    static int potencia; // Nombre utilitzat per guardar el residu (del cas 2)
    static int nombreDecimal2; // Nombre decimal que introdueix l'usuari (en el cas 2)
    static String nombreBinari2; // Nombre binari utilitzat per donar el resultat en el (cas 2)
    static int residu; // Nombre utilitzat per guardar el residu (del cas 2)
    static int ultimDigit; // Nombre per guardar l'últim dígit

    static void binariADecimal() // Mètode per convertirr de Binari a Decimal
    {
        nombreDecimal1 = 0;
        potencia = 1;

        while (nombreBinari1 > 0) {
            ultimDigit = nombreBinari1 % 10; // Per guardar l'últim dígit
            //Posarem un if per verificar que el nombre que s'ha introduït, és binari i no te altres números que no siguin 0 i 1.
            //Utilitzarem la variable "ultimDigit", ja que va agafant un per un els números
            //En cas que el programa detecti que aquesta variable no és un 0 o un 1, salta l'error
            if (ultimDigit != 0 && ultimDigit != 1) {
                System.out.println("Introdueix un nombre binari (només pot tenir 0 i 1)");
                return;
            } else { //Si no detecta cap error, segueix amb la conversió
                nombreDecimal1 = nombreDecimal1 + ultimDigit * potencia;
                potencia = potencia * 2; // Seguent potència de 2
                nombreBinari1 = nombreBinari1 / 10; // Per eliminar l'últim dígit
            }

        }
        System.out.println("El resultat és: " + nombreDecimal1);
        sc.nextLine();

    }

    static void decimalABinari() // Mètode per convertir de Decimal a Binari
    {

        if (nombreDecimal2 == 0) {
            System.out.println("El nombre binari és 0");
            // En el cas que el nombre decimal sigui 0, el binari també ho és.
        } else {
            nombreBinari2 = ""; // Creem la cadena abans del bucle, per poder anar afegint valors a mesura que
                                // fem les operacions

            while (nombreDecimal2 > 0) {
                residu = nombreDecimal2 % 2; // Obtenim el primer residu per poder seguir convertint
                nombreBinari2 = residu + nombreBinari2; // Afegim el residu al principi de la cadena (per fer el binari)
                nombreDecimal2 = nombreDecimal2 / 2; // Dividim el numero entre dos per poder buscar el seguent nombre
            }

            System.out.println("El resultat és: " + nombreBinari2);
            sc.nextLine();
        }
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("Quina conversió vols fer?");
            System.out.println("1. Binari a Decimal");
            System.out.println("2. Decimal a Binari");
            System.out.println("3. Sortir del programa");
            int opcio = sc.nextInt();

            switch (opcio) {
                case 1:
                    try {
                        System.out.println("Introdueix el nombre binari que vols convertir:");
                        nombreBinari1 = sc.nextInt();
                        binariADecimal();
                    } catch (InputMismatchException e) {
                        System.out.println("El nombre introduït no és correcte o és massa llarg");
                        sc.nextLine();
                    } catch (Exception e) {
                        System.out.println("El nombre introduït no és correcte o és massa llarg");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    try {
                        System.out.println("Introdueix el nombre decimal que vols convertir: ");
                        nombreDecimal2 = sc.nextInt();
                        decimalABinari();
                    } catch (InputMismatchException e) {
                        System.out.println("El nombre introduït no és correcte o és massa llarg");
                        sc.nextLine();
                    } catch (Exception e) {
                        System.out.println("El nombre introduït no és correcte o és massa llarg");
                        sc.nextLine();
                    }
                    break;

                case 3:
                    System.out.println("Programa finalitzat");
                    sc.close();
                    return;
            }
        }
    }
}
