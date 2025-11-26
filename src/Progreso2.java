public class Progreso2 {

    public class BusquedaLineal {
        public static int buscar(int[] array, int valor) {
            for (int i = 0; i < array.length; i++) {
                if (array[i] == valor) {
                    return i; // Retorna la posición del valor encontrado
                }
            }
            return -1; // Retorna -1 si el valor no se encuentra en el array
        }
    }


    public class BusquedaBinaria {
        public static int buscar(int[] array, int valor) {
            int inicio = 0;
            int fin = array.length - 1;
            while (inicio <= fin) {
                int medio = inicio + (fin - inicio) / 2;
                if (array[medio] == valor) {
                    return medio; // Retorna la posición del valor encontrado
                } else if (array[medio] < valor) {
                    inicio = medio + 1;
                } else {
                    fin = medio - 1;
                }
            }
            return -1; // Retorna -1 si el valor no se encuentra en el array
        }
    }


    public class BusquedaSecuencial {
        public static int buscar(int[] array, int valor) {
            for (int i = 0; i < array.length; i++) {
                if (array[i] == valor) {
                    return i; // Retorna la posición del valor encontrado
                }
            }
            return -1; // Retorna -1 si el valor no se encuentra en el array
        }
    }


    public class BusquedaInterpolada {
        public static int buscar(int[] array, int valor) {
            int inicio = 0;
            int fin = array.length - 1;
            while (inicio <= fin && valor >= array[inicio] && valor <= array[fin]) {
                int posicion = inicio + ((valor - array[inicio]) * (fin - inicio)) /
                        (array[fin] - array[inicio]);
                if (array[posicion] == valor) {
                    return posicion; // Retorna la posición del valor encontrado
                } else if (array[posicion] < valor) {
                    inicio = posicion + 1;
                } else {
                    fin = posicion - 1;
                }
            }
            return -1; // Retorna -1 si el valor no se encuentra en el array
        }
    }

    public class BusquedaSubcadenas {
        public static int buscar(String cadena, String subcadena) {
            int longitudCadena = cadena.length();
            int longitudSubcadena = subcadena.length();
            for (int i = 0; i <= longitudCadena - longitudSubcadena; i++) {
                int j;
                for (j = 0; j < longitudSubcadena; j++) {
                    if (cadena.charAt(i + j) != subcadena.charAt(j)) {
                        break;
                    }
                }
                if (j == longitudSubcadena) {
                    return i; // Retorna la posición de la subcadena encontrada
                }
            }
            return -1; // Retorna -1 si la subcadena no se encuentra en la cadena principal
        }
    }

    public class FactorialExample {
        /* Método recursivo para calcular el factorial de un número*/
        public static int factorial(int n) {
// Caso base: factorial de 0 es 1
            if (n == 0) {
                return 1;
            }
// Caso recursivo: n! = n * (n-1)!
            else {
                return n * factorial(n - 1);
            }
        }

    }

    public class BubbleSort {
        public static void bubbleSort(int[] arr) {
            int n = arr.length;
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (arr[j] > arr[j + 1]) {
// Intercambiar arr[j] y arr[j + 1]
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }
        }
    }

    public class InsertionSort {
        public static void insertionSort(int[] arr) {
            int n = arr.length;
            for (int i = 1; i < n; ++i) {
                int key = arr[i];
                int j = i - 1;
// Desplaza los elementos de arr[0..i-1] que son mayores que key
                while (j >= 0 && arr[j] > key) {
                    arr[j + 1] = arr[j];
                    j = j - 1;
                }
// Inserta el key en su posición correcta
                arr[j + 1] = key;
            }
        }
    }


    //spnLap.setModel(new SpinnerNumberModel(0,0 , 10, 1));
    //double cantLap = ((Number) spnLap.getValue()).doubleValue();

}