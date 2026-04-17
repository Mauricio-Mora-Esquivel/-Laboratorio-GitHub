import java.util.Scanner;

public class Ahorcado {
    public static void main(String[] args) throws Exception {
        System.out.println("Juego de Palabras Ahorcado");

        //Clase Scanner
        Scanner scanner = new Scanner(System.in);


        //Declaraciones
        String palabrasecreata = "Ahorcado";
        int intentosMaximos = 10;
        int intentos = 0; //Contador
        boolean palabraAdivinada = false;

        //Creación de arreglo
        char [] letrasAdivinadas = new char[palabrasecreata.length()]; //Conteo de letras de la palabra
        //Estructura de control Interactiva de blucle FOR
        for (int i = 0; i < letrasAdivinadas.length; i++){ 
           letrasAdivinadas [i] = '_';
           System.out.print(letrasAdivinadas[ i]);
        }

        //Estructura de control iteractiva
        while (!palabraAdivinada && intentos < intentosMaximos) { 
            System.out.println("Palabra a adivinar:  " + String.valueOf(letrasAdivinadas));
            System.out.println("introduce una letra por favor");
            // para pedir letra
            char letra = Character.toLowerCase(scanner.next().charAt(0)) ;
            boolean letraCorrecta = false;

            //Implementamos la estructura de control iterativa for

            for (int i = 0; i < palabrasecreata.length(); i++){ 
                //Se debe hacer estructura de control condicional
                if (palabrasecreata.charAt(i) == letra){ 
                    letrasAdivinadas[i] = letra;
                    letraCorrecta = true;
                }
            }


            if (!letraCorrecta){ 
                intentos++;
                System.err.println("Incorrecto, intente de nuevo. Faltan:  " + (intentosMaximos - intentos) + "  Intentos." );               
            }

            
            if (String.valueOf(letrasAdivinadas).equals(palabrasecreata)) { 
                palabraAdivinada = true;
                System.out.println("Felicidades, adivinó la palabra secreata" + palabrasecreata);
            }



        }

        if (!palabraAdivinada ){ 
            System.out.println("Se completó el total de intentos");

        } 
        scanner.close();





    }
}
