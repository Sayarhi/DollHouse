import java.util.Scanner;

/**
 * Creación del menú de la app DollHouse
 * 
 * @author Adriana,Miruna y Andrea
 */
public class menu {
    public static void main(String[] args) {
        //Creo el Scanner
        Scanner teclado = new Scanner(System.in);

        /**
         * Variables de color, mensaje , menú, 
         */
        boolean validacionEntrada=false;
        boolean salirSegundoMenu = false;

        //colores tipo constantes para los mensajes
        final String ROSA="\u001B[38;5;212m";
        final String RESETEO ="\u001B[0m";
        final String ROSA_PASTEL = "\u001B[38;5;218m"; // Un poco más suave
        final String ROSA_BRILLANTE   = "\u001B[38;5;206m"; // Un tono más vivo y llamativo
        final String AMARILLO_BRILLANTE = "\u001B[38;5;226m"; // Un amarillo muy llamativo
        
        final String MENSAJE =" DOLLHOUSE ";
        String opciones; //menu principal
        String opcionesProductos;
        int calificacion=0;
        

        

        do {
            //Impresión del menú por pantalla
            System.out.println(ROSA_BRILLANTE+"   ----------------------");
            System.out.printf("        %s\n",MENSAJE);
            System.out.println("   ----------------------"+RESETEO);

            
            System.out.printf("        %s\n", "1 - Inicio");
            System.out.printf("        %s\n","2 - Instrucciones ");
            System.out.printf("        %s\n","3 - Salir ");
            
            //Petición de datos
            System.out.print("\nIntroduce la opción que quieras: ");
            opciones=teclado.nextLine();
            
            switch (opciones) {
                case "1":

                    while (!salirSegundoMenu) {
                        System.out.println("\n   ----------------------\n");
                        System.out.println(ROSA+"Iniciando DollHouse...."+RESETEO);
                        System.out.println("Bienvenido ");
                        
                        System.out.print("\n¿Qué productos quieres ver?: \n");
                        System.out.printf("        %s\n", "1 - Cosméticos");
                        System.out.printf("        %s\n","2 - Ropa ");
                        System.out.printf("        %s\n","3 - Volver atrás ");
                        opcionesProductos = teclado.nextLine(); //petición de datos por teclado

                        switch (opcionesProductos) {
                            case "1": 
                                System.out.println(ROSA + "\n--- VALORACION DE COSMETICOS ---" + RESETEO);
                                String tiendaActual = "";
                                double sumaNotas = 0; // Para calcular la media al final si quieres

                                // El bucle dará 3 vueltas
                                for (int i = 1; i <= 3; i++) {
                                    
                                    // Asignamos el nombre según la vuelta del bucle
                                    if (i == 1) {
                                        tiendaActual = "Sephora";
                                    } else if (i == 2) {
                                        tiendaActual = "MagicStudio";
                                    } else {
                                        tiendaActual = "Maybelline";
                                    }

                                    System.out.print("\nCalifica del 1 al 5 la tienda " + ROSA_PASTEL + tiendaActual + RESETEO + ": ");
                                    String entrada = teclado.nextLine(); // Leemos como texto

                                    // Comprobamos si es exactamente un número del 1 al 5 en texto
                                    if (entrada.equals("1") || entrada.equals("2") || entrada.equals("3") || entrada.equals("4") || entrada.equals("5")) {
                                        
                                        // Como ya sabemos seguro que es un número válido, lo convertimos a entero sin miedo
                                        calificacion = Integer.parseInt(entrada);
                                        sumaNotas += calificacion;

                                        // Evaluamos la nota
                                        if (calificacion <= 2) {   
                                            System.out.println("-> La calidad de " + tiendaActual + " es muy mala.");
                                        } else if (calificacion == 3) {
                                            System.out.println("-> La calidad de " + tiendaActual + " es buena.");
                                        } else {
                                            System.out.println("-> La calidad de " + tiendaActual + " es excelente.");
                                        }

                                    } else {
                                        // Si meten letras, decimales o números fuera de rango
                                        System.out.println("-> Error: Debe ser un número entero del 1 al 5 (sin decimales ni palabras).");
                                    }
                                }

                                //Mostramos la nota media de las 3 tiendas
                                double media = sumaNotas / 3.0;

                                System.out.printf("\n" + AMARILLO_BRILLANTE + "La valoración media de las tiendas es: %.2f estrellas\n\n" + RESETEO, media);
                                break;

                            case "2":
                                //Hacer aleatorios con estilos de ropa
                                System.out.println("Veamos qué estilo de ropa te toca el día de hoy");
                                System.out.println("(indie, old-money, baddie, clean girl, coquette, street-wear, dark academia)");
                                System.out.println("   ----------------------");


                                // Generamos un número aleatorio del 1 al 7
                                int ropa = (int) (Math.random() * 7) + 1;
                                String tipoRopa = "";

                                // Usamos switch para asignar el estilo de manera más limpia y ordenada
                                switch (ropa) {
                                    case 1:
                                        tipoRopa = "Indie";
                                        break;
                                    case 2:
                                        tipoRopa = "Old Money";
                                        break;
                                    case 3:
                                        tipoRopa = "Baddie";
                                        break;
                                    case 4:
                                        tipoRopa = "Clean girl";
                                        break;
                                    case 5:
                                        tipoRopa = "Coquette";
                                        break;
                                    case 6:
                                        tipoRopa = "Street-wear";
                                        break;
                                    case 7:
                                        tipoRopa = "Dark academia";
                                        break;
                                    default:
                                        tipoRopa = "Estilo sorpresa";
                                        break;
                                }

                                // Imprimimos el resultado final
                                System.out.println("¡Tu estilo para hoy es: "+ AMARILLO_BRILLANTE + tipoRopa+RESETEO + "!");
                                System.out.println();
                                break;

                            case "3":
                                System.out.print(ROSA + "\nIniciando DollHouse");

                                //Este bucle es solo para imprimir los puntos
                                for (int i = 0; i < 4; i++) {
                                    System.out.print(".");
                                }
                                System.out.println(RESETEO);

                                //convertimos la boolena en true para salir del segundo menú y que aparezca el primero
                                salirSegundoMenu=true;
                                break;

                            default:
                                System.out.println("Opción no válida.");
                                break;  
                        }
                    
                    }                    
                    
                    //validacionEntrada=true;//Esto sirve para que se cierre del todo la app, si queremos que vuelva a pedir una opción lo quitamos
                    break;

                case "2":
                    System.out.println(ROSA+"\n---- INSTRUCCIONES DE DOLLHOUSE ----\n"+RESETEO);
                    System.out.println(ROSA_PASTEL+"DOLLHOUSE es una aplicación de moda y cosméticos para todo el público\n");
                    System.out.println("1 Nos centramos principalmente en ponerte a la última con los nuevos productos que están en tendencias.\n");
                    System.out.println("2 Queremos ayudarte a localizarlos en las tiendas de tu conveniencia y darles una calificación de 1 a 5 estrellas según las reseñas.\n");
                    System.out.println("3 Próximamente tendremos una actualización donde podremos ayudarte a crear outfits según tu estilo\n"+RESETEO);
                    //validacionEntrada=true; //Aquí pasa lo mismo
                    break;
                
                case "3":
                    System.out.println("Hasta pronto");
                    validacionEntrada=true; //Esto sirve para salir del programa
                    break;
                default:
                    //Sirve para repetir la petición de datos si es que no meten los números indicados
                    System.out.println("\nOpción no válida. Tiene que ser del 1 al 3");
                    break;
            }
        } while (!validacionEntrada);

        teclado.close();
    }
}
