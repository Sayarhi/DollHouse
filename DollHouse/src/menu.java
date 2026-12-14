import java.util.Scanner;

/**
 * Creación del menú de la app DollHouse
 *
 * @author Adriana,Miruna y Andrea
 */
public class menu {
    public static void main(String[] args) {
                // Creo el Scanner
        Scanner teclado = new Scanner(System.in);

        /**
         * Variables de color, mensaje, menú y textos String
         */
        boolean validacionEntrada = false;
        boolean salirSegundoMenu = false;

        // Colores tipo constantes para los mensajes
        final String ROSA = "\u001B[38;5;212m";
        final String RESETEO = "\u001B[0m";
        final String ROSA_PASTEL = "\u001B[38;5;218m"; // Un poco más suave
        final String ROSA_BRILLANTE = "\u001B[38;5;206m"; // Un tono más vivo y llamativo
        final String AMARILLO_BRILLANTE = "\u001B[38;5;226m"; // Un amarillo muy llamativo

        final String MENSAJE = " DOLLHOUSE ";
        String opciones; // menú principal
        String opcionesProductos;
        int calificacion = 0;
        int filaAleatoria ;
        int columAleatoria;
        String estiloRopa;
        String tipoRopa;
        String descripcionHoy;
        int combinacionAleatoria;
        String outfitSugerido;

        // Nuevas variables tipo String para guardar estado y mensajes
        String ultimoEstiloRecomendado = "";
        String mensajeDespedida = "¡Gracias por usar DollHouse! Nos vemos en la próxima.";

        // Arrays existentes
        String[] tiendas = {"Sephora", "MagicStudio", "Maybelline"};
        String[][] ropa = {{"Indie", "Old Money", "Baddie"}, {"Clean girl", "Coquette", "Street-wear"}};

        // Nuevo array unidimensional tipo String (descripción de cada estilo)
        String[] descripcionesEstilos = {
            "Capas cómodas, aire vintage y desenfadado.",
            "Elegancia clásica, tonos neutros y cortes limpios.",
            "Atrevido, urbano y con mucha actitud.",
            "Natural, pulido, sencillo y luminoso.",
            "Femenino, romántico, lazos y detalles suaves.",
            "Cómodo, moderno, prendas amplias y callejeras."
        };

        // Nuevo array bidimensional tipo String (combinaciones sugeridas por estilo)
        String[][] combinaciones = {
            {"Cárdigan + vaqueros rectos", "Camiseta gráfica + sobrecamisa"},
            {"Blazer + pantalón de pinzas", "Jersey de punto + falda midi"},
            {"Top ajustado + cargo", "Chaqueta corta + pantalón de piel"},
            {"Camisa blanca + leggings", "Sudadera lisa + vaqueros claros"},
            {"Top con lazo + falda vaporosa", "Cárdigan rosa + vaqueros rectos"},
            {"Sudadera oversize + joggers", "Chaqueta bomber + vaqueros anchos"}
        };

        do {
            // Impresión del menú por pantalla
            System.out.println(ROSA_BRILLANTE + "   ----------------------");
            System.out.printf("        %s\n", MENSAJE);
            System.out.println("   ----------------------" + RESETEO);

            System.out.printf("        %s\n", "1 - Inicio");
            System.out.printf("        %s\n", "2 - Instrucciones ");
            System.out.printf("        %s\n", "3 - Salir ");

            // Petición de datos
            System.out.print("\nIntroduce la opción que quieras: ");
            opciones = teclado.nextLine();

            switch (opciones) {
                case "1":
                    salirSegundoMenu = false;
                    while (!salirSegundoMenu) {
                        System.out.println("\n   ----------------------\n");
                        System.out.println(ROSA + "Iniciando DollHouse...." + RESETEO);
                        System.out.println("Bienvenido ");

                        // Comprobamos que ya se haya guardado algún estilo antes de mostrarlo
                        if (!ultimoEstiloRecomendado.equals("")) {
                            System.out.println("Último estilo recomendado: " +AMARILLO_BRILLANTE+ ultimoEstiloRecomendado + RESETEO);
                        }

                        System.out.print("\n¿Qué productos quieres ver?: \n");
                        System.out.printf("        %s\n", "1 - Cosméticos");
                        System.out.printf("        %s\n", "2 - Ropa ");
                        System.out.printf("        %s\n", "3 - Volver atrás ");
                        opcionesProductos = teclado.nextLine(); // petición de datos por teclado

                        switch (opcionesProductos) {
                            case "1":
                                System.out.println(ROSA + "\n--- VALORACION DE COSMETICOS ---" + RESETEO);
                                String tiendaActual = "";
                                double sumaNotas = 0; // Para calcular la media al final si quieres
                                int notasValidas = 0;
                                int[] calificaciones = new int[tiendas.length];

                                // El bucle dará tantas vueltas como tiendas haya (0, 1, 2)
                                for (int i = 0; i < tiendas.length; i++) {
                                    tiendaActual = tiendas[i];

                                    System.out.print("\nCalifica del 1 al 5 la tienda " + ROSA_PASTEL + tiendaActual + RESETEO + ": ");
                                    String entrada = teclado.nextLine(); // Leemos como texto

                                    // Comprobamos si es exactamente un número del 1 al 5 en texto
                                    if (entrada.equals("1") || entrada.equals("2") || entrada.equals("3") || entrada.equals("4") || entrada.equals("5")) {

                                        // Como ya sabemos seguro que es un número válido, lo convertimos a entero sin miedo
                                        calificacion = Integer.parseInt(entrada);
                                        calificaciones[i] = calificacion;
                                        sumaNotas += calificacion;
                                        notasValidas++;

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
                                        calificaciones[i] = -1;
                                        System.out.println("-> Error: Debe ser un número entero del 1 al 5 (sin decimales ni palabras).");
                                    }
                                }

                                // Mostramos el resumen guardado en el array con estrellas en *
                                System.out.println("\n--- RESUMEN DE NOTAS ---");
                                for (int i = 0; i < tiendas.length; i++) {
                                    if (calificaciones[i] != -1) {
                                        System.out.print(tiendas[i] + ": ");
                                        for (int j = 0; j < calificaciones[i]; j++) {
                                            System.out.print("*");
                                        }
                                        System.out.println(" (" + calificaciones[i] + "/5)");
                                    } else {
                                        System.out.println(tiendas[i] + ": sin calificar");
                                    }
                                }

                                // Mostramos la nota media de las tiendas válidas
                                if (notasValidas > 0) {
                                    double media = sumaNotas / notasValidas;
                                    System.out.printf("\n" + AMARILLO_BRILLANTE + "La valoración media de las tiendas es: %.2f estrellas\n\n" + RESETEO, media);
                                } else {
                                    System.out.println("\nNo se introdujo ninguna calificación válida.");
                                }
                                break;

                            case "2":
                                // Hacer aleatorios con estilos de ropa
                                System.out.println("Veamos qué estilo de ropa te toca el día de hoy");
                                System.out.println("   ----------------------");

                                //for-each ---> es necesario hacer un for each anidado == for anidado de filas y columnas
                                for (String[] fila : ropa) {
                                    for (String prenda : fila) {
                                        System.out.print("[" + prenda + "] ");
                                    }
                                    System.out.println();
                                }

                                System.out.println("   -------------------------------------");

                                // Elegimos fila y columna de forma aleatoria del tablero
                                filaAleatoria = (int) (Math.random() * ropa.length);
                                columAleatoria = (int) (Math.random() * ropa[filaAleatoria].length);

                                estiloRopa = ropa[filaAleatoria][columAleatoria];
                                tipoRopa = estiloRopa.toUpperCase(); //clase String para que aparezca la palabra en mayúsculas
                                
                                descripcionHoy = descripcionesEstilos[columAleatoria];

                                combinacionAleatoria = (int) (Math.random() * combinaciones[columAleatoria].length);
                                outfitSugerido = combinaciones[columAleatoria][combinacionAleatoria];

                                // Guardamos el último estilo recomendado en la variable String
                                ultimoEstiloRecomendado = estiloRopa + " (" + outfitSugerido + ")";

                                // Imprimimos el resultado final
                                System.out.println("¡Tu estilo para hoy es: " + AMARILLO_BRILLANTE + tipoRopa + RESETEO + "!");
                                System.out.println("Descripción: " + ROSA_PASTEL + descripcionHoy + RESETEO);
                                System.out.println("Idea de combinación: " + outfitSugerido);
                                System.out.println();
                                break;

                            case "3":
                                System.out.print(ROSA + "\nIniciando DollHouse");

                                // Este bucle es solo para imprimir los puntos
                                for (int i = 0; i < 4; i++) {
                                    System.out.print(".");
                                }
                                System.out.println(RESETEO);

                                // Convertimos la booleana en true para salir del segundo menú y que aparezca el primero
                                salirSegundoMenu = true;
                                break;

                            default:
                                System.out.println("Opción no válida.");
                                break;
                        }
                    }
                    break;

                case "2":
                    System.out.println(ROSA + "\n---- INSTRUCCIONES DE DOLLHOUSE ----\n" + RESETEO);
                    System.out.println(ROSA_PASTEL + "DOLLHOUSE es una aplicación de moda y cosméticos para todo el público\n");
                    System.out.println("1 Nos centramos principalmente en ponerte a la última con los nuevos productos que están en tendencias.\n");
                    System.out.println("2 Queremos ayudarte a localizarlos en las tiendas de tu conveniencia y darles una calificación de 1 a 5 estrellas según las reseñas.\n");
                    System.out.println("3 Próximamente tendremos una actualización donde podremos ayudarte a crear outfits según tu estilo\n" + RESETEO);
                    break;

                case "3":
                    System.out.print("¿Quieres salir? (s/n): ");
                    String respuestaSalir = teclado.nextLine();

                    if (respuestaSalir.equalsIgnoreCase("s")) {
                        System.out.println(ROSA + mensajeDespedida + RESETEO);
                        validacionEntrada = true; // Esto sirve para salir del programa
                    }
                    break;

                default:
                    // Sirve para repetir la petición de datos si es que no meten los números indicados
                    System.out.println("\nOpción no válida. Tiene que ser del 1 al 3");
                    break;
            }
        } while (!validacionEntrada);

        teclado.close();
    }
}