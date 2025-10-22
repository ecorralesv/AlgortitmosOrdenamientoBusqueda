import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Se pide al usuario el tamaño del arreglo.
        System.out.print("Ingrese el tamaño del arreglo de palabras: ");
        int n = sc.nextInt();
        sc.nextLine();

        // Se crea el arreglo original de palabras.
        String[] palabras = new String[n];

        // Se llena el arreglo con datos ingresados por el usuario.
        System.out.println("Ingrese las palabras una por una:");
        for (int i = 0; i < n; i++) {
            System.out.print("Palabra " + (i + 1) + ": ");
            palabras[i] = sc.nextLine();
        }

        int opcion;
        do {
            // Menú principal del programa.
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Ordenamiento por selección");
            System.out.println("2. Ordenamiento por inserción");
            System.out.println("3. Ordenamiento por burbuja");
            System.out.println("4. Ordenamiento por mezcla (merge sort)");
            System.out.println("5. Ordenamiento rápido (quick sort)");
            System.out.println("6. Búsqueda binaria");
            System.out.println("7. Mostrar arreglo");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    ordenamientoSeleccion(palabras);
                    System.out.println("Arreglo ordenado con selección.");
                    break;
                case 2:
                    ordenamientoInsercion(palabras);
                    System.out.println("Arreglo ordenado con inserción.");
                    break;
                case 3:
                    ordenamientoBurbuja(palabras);
                    System.out.println("Arreglo ordenado con burbuja.");
                    break;
                case 4:
                    palabras = ordenamientoMezcla(palabras);
                    System.out.println("Arreglo ordenado con mezcla (merge sort).");
                    break;
                case 5:
                    ordenamientoRapido(palabras, 0, palabras.length - 1);
                    System.out.println("Arreglo ordenado con rápido (quick sort).");
                    break;
                case 6:
                    System.out.print("Ingrese la palabra a buscar: ");
                    String palabraBuscar = sc.nextLine();
                    int pos = busquedaBinaria(palabras, palabraBuscar);
                    if (pos != -1)
                        System.out.println("La palabra \"" + palabraBuscar + "\" se encuentra en la posición " + pos);
                    else
                        System.out.println("La palabra \"" + palabraBuscar + "\" no se encuentra en el arreglo.");
                    break;
                case 7:
                    System.out.println("\nContenido actual del arreglo:");
                    for (String p : palabras)
                        System.out.print(p + " ");
                    System.out.println();
                    break;
                case 0:
                    System.out.println("Fin del programa.");
                    break;
                default:
                    System.out.println("Opción inválida, intente nuevamente.");
            }
        } while (opcion != 0);

        sc.close();
    }

    //Ordenamiento por insercion
    public static void ordenamientoSeleccion(String[] arreglo) {
        int n = arreglo.length;
        int indiceMenor;
        String temp;

        // Ciclo externo: recorre todo arrrelglo
        for (int i = 0; i < n - 1; i++) {
            indiceMenor = i;

            // Ciclo interno: busca el menor elemento en el resto del arreglo.
            for (int j = i + 1; j < n; j++) {
                if (arreglo[j].compareTo(arreglo[indiceMenor]) < 0) {
                    indiceMenor = j;
                }
            }

            // Intercambia el elemento actual con el menor encontrado.
            temp = arreglo[i];
            arreglo[i] = arreglo[indiceMenor];
            arreglo[indiceMenor] = temp;
        }

        // Complejidad temporal: O(n^2)
    }

  // Ordenamiento por insercion
    public static void ordenamientoInsercion(String[] arreglo) {
        int n = arreglo.length;
        String[] nuevoArreglo = new String[n];
        int posicionInsertar = 0;
        int cantidadInsertados = 0;

        // Ciclo externo para recorrer el arreglo original
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                nuevoArreglo[i] = arreglo[i];
            } else {
                // Determinar posición donde insertar
                for (int j = 0; j < cantidadInsertados; j++) {
                    if (arreglo[i].compareTo(nuevoArreglo[j]) <= 0) {
                        posicionInsertar = j;
                        break;
                    }
                    posicionInsertar = cantidadInsertados;
                }

                // Desplazar los elementos mayores una posición hacia la derecha
                for (int k = cantidadInsertados; k > posicionInsertar; k--) {
                    nuevoArreglo[k] = nuevoArreglo[k - 1];
                }

                // Insertar el nuevo valor en su posición correcta
                nuevoArreglo[posicionInsertar] = arreglo[i];
            }

            cantidadInsertados++;
            posicionInsertar = 0;
        }

        // Copiar el arreglo ordenado al original
        for (int i = 0; i < n; i++) {
            arreglo[i] = nuevoArreglo[i];
        }

        // Complejidad temporal: O(n^2)
    }

//Ordenamiento por burbuja
    public static void ordenamientoBurbuja(String[] arreglo) {
        int n = arreglo.length;
        String temp;

        // Ciclo externo: controla las pasadas
        for (int i = 0; i < n - 1; i++) {
            // Ciclo interno: compara elementos adyacentes
            for (int j = 0; j < n - i - 1; j++) {
                if (arreglo[j].compareTo(arreglo[j + 1]) > 0) {
                    // Intercambiar si están desordenados
                    temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
        }

        // Complejidad temporal: O(n^2)
    }

//Ordemaniento por mezcla
    public static String[] ordenamientoMezcla(String[] arreglo) {
        int n = arreglo.length;

        if (n <= 1)
            return arreglo;

        int mitad = n / 2;

        // Se dividen los arreglos en dos mitades
        String[] izquierda = new String[mitad];
        String[] derecha = new String[n - mitad];

        for (int i = 0; i < mitad; i++) {
            izquierda[i] = arreglo[i];
        }
        for (int i = mitad; i < n; i++) {
            derecha[i - mitad] = arreglo[i];
        }

        // Se ordena cada mitad recursivamente
        izquierda = ordenamientoMezcla(izquierda);
        derecha = ordenamientoMezcla(derecha);

        // Se combinan las mitades ordenadas
        return mezclar(izquierda, derecha);
    }

    public static String[] mezclar(String[] izquierda, String[] derecha) {
        int i = 0, j = 0, k = 0;
        String[] resultado = new String[izquierda.length + derecha.length];

        while (i < izquierda.length && j < derecha.length) {
            if (izquierda[i].compareTo(derecha[j]) <= 0) {
                resultado[k++] = izquierda[i++];
            } else {
                resultado[k++] = derecha[j++];
            }
        }

        while (i < izquierda.length) {
            resultado[k++] = izquierda[i++];
        }
        while (j < derecha.length) {
            resultado[k++] = derecha[j++];
        }

        // Complejidad temporal: O(n log n)
        return resultado;
    }


    // ORDENAMIENTO RÁPIDO
    public static void ordenamientoRapido(String[] arreglo, int inicio, int fin) {
        if (inicio < fin) {
            int indicePivote = particion(arreglo, inicio, fin);

            // Ordenar recursivamente las dos mitades
            ordenamientoRapido(arreglo, inicio, indicePivote - 1);
            ordenamientoRapido(arreglo, indicePivote + 1, fin);
        }

        // Complejidad temporal promedio: O(n log n)
        // Peor caso: O(n^2)
    }

    public static int particion(String[] arreglo, int inicio, int fin) {
        String pivote = arreglo[fin];
        int i = inicio - 1;
        String temp;

        for (int j = inicio; j < fin; j++) {
            if (arreglo[j].compareTo(pivote) <= 0) {
                i++;
                temp = arreglo[i];
                arreglo[i] = arreglo[j];
                arreglo[j] = temp;
            }
        }

        temp = arreglo[i + 1];
        arreglo[i + 1] = arreglo[fin];
        arreglo[fin] = temp;

        return i + 1;
    }

    // BÚSQUEDA BINARIA
    public static int busquedaBinaria(String[] arreglo, String clave) {
        int inicio = 0;
        int fin = arreglo.length - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;

            // Comparación de la palabra buscada con la del medio
            if (arreglo[medio].equals(clave)) {
                return medio; // encontrada
            } else if (arreglo[medio].compareTo(clave) < 0) {
                inicio = medio + 1; // buscar en la mitad superior
            } else {
                fin = medio - 1; // buscar en la mitad inferior
            }
        }

        // No encontrada
        return -1;

        // Complejidad temporal: O(log n)
    }
    }
