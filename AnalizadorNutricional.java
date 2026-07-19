import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AnalizadorNutricional {}


    // Tipos de datos estructurados e inmutables de bajo consumo de memoria
    private record PerfilAlimento(String nombre, double gramosFijos) {}
    
    static class NutrientesTotales {
        double proteinas = 0;
        double grasas = 0;
        double carbohidratos = 0;
        double caloriasDirectas = 0;
    }

    private static final Map<Integer, PerfilAlimento> MENU = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NutrientesTotales totales = new NutrientesTotales();

        inicializarComponentes();
        
        System.out.println("=================================================");
        System.out.println("          BIENVENIDO A TU DIARIO DIETÉTICO       ");
        System.out.println("=================================================");
        System.out.println("Clasifica los macronutrientes de tu plato paso a paso.");

        procesarAlimentosDelMenu(scanner, totales);
        mostrarInformeFinal(totales);

        scanner.close();
    }

    // Subprograma para cargar los datos exactos requeridos en la actividad
    private static void inicializarComponentes() {
        MENU.put(1, new PerfilAlimento("Pollo", 150.0));
        MENU.put(2, new PerfilAlimento("Res", 250.0));
        MENU.put(3, new PerfilAlimento("Cerdo", 230.0));
        MENU.put(4, new PerfilAlimento("Tomate", 50.0));
        MENU.put(5, new PerfilAlimento("Zanahoria", 70.0));
        MENU.put(6, new PerfilAlimento("Lechuga", 35.0));
        MENU.put(7, new PerfilAlimento("Pepino", 80.0));
        MENU.put(8, new PerfilAlimento("Brócoli", 50.0));
        MENU.put(9, new PerfilAlimento("Manzana", 35.0));
        MENU.put(10, new PerfilAlimento("Pera", 25.0));
        MENU.put(11, new PerfilAlimento("Fresas", 15.0));
    }

    // Subprograma modular interactivo
    private static void procesarAlimentosDelMenu(Scanner scanner, NutrientesTotales totales) {
        for (Map.Entry<Integer, PerfilAlimento> entrada : MENU.entrySet()) {
            PerfilAlimento alimento = entrada.getValue();
            
            System.out.printf("\n¿Consumiste %s (%.0fg)? (s/n): ", alimento.nombre(), alimento.gramosFijos());
            String respuesta = scanner.nextLine().trim().toLowerCase();
            
            if (!respuesta.equals("s")) continue;

            String grupo = solicitarGrupoValido(scanner, alimento.nombre());
            acumularMacronutrientes(grupo, alimento.gramosFijos(), totales);
        }
    }

    // Subprograma de validación robusta de entrada de datos
    private static String solicitarGrupoValido(Scanner scanner, String nombreAlimento) {
        while (true) {
            System.out.println(" -> ¿A qué grupo pertenece principalmente " + nombreAlimento + "?");
            System.out.println("    [1] Caloría  [2] Proteína  [3] Grasa  [4] Carbohidrato");
            System.out.print("    Selecciona una opción (1-4): ");
            
            String opcion = scanner.nextLine().trim();
            switch (opcion) {
                case "1": return "caloria";
                case "2": return "proteina";
                case "3": return "grasa";
                case "4": return "carbohidrato";
                default: System.out.println(" * Opción no válida. Por favor ingresa un número del 1 al 4.");
            }
        }
    }

    // Subprograma de cálculo matemático directo con factores Atwater
    private static void acumularMacronutrientes(String grupo, double gramos, NutrientesTotales totales) {
        switch (grupo) {
            case "caloria":
                totales.caloriasDirectas += gramos; // Entrada energética directa
                break;
            case "proteina":
                totales.proteinas += gramos;
                break;
            case "grasa":
                totales.grasas += gramos;
                break;
            case "carbohidrato":
                totales.carbohidratos += gramos;
                break;
        }
    }

    // Subprograma analítico para evaluar la aceptabilidad según los rangos correctos
    private static boolean esDietaAceptable(double totalKcal, NutrientesTotales totales) {
        if (totalKcal == 0) return false;

        double pctP = ((totales.proteinas * 4.0) / totalKcal) * 100.0;
        double pctG = ((totales.grasas * 9.0) / totalKcal) * 100.0;
        double pctC = ((totales.carbohidratos * 4.0) / totalKcal) * 100.0;

        // Evaluación de rangos saludables equilibrados de macronutrientes
        return (pctP >= 10.0 && pctP <= 25.0) && 
               (pctG >= 15.0 && pctG <= 35.0) && 
               (pctC >= 40.0 && pctC <= 65.0);
    }

    // Subprograma modular para renderizar el reporte en pantalla
    private static void mostrarInformeFinal(NutrientesTotales totales) {
        double kcalProteinas = totales.proteinas * 4.0;
        double kcalGrasas = totales.grasas * 9.0;
        double kcalCarbohidratos = totales.carbohidratos * 4.0;
        
        double totalKcal = totales.caloriasDirectas + kcalProteinas + kcalGrasas + kcalCarbohidratos;

        System.out.println("\n=================================================");
        System.out.println("               REPORTE DE TU COMIDA              ");
        System.out.println("=================================================");
        System.out.printf(" Energía total calculada: %.2f kcal\n", totalKcal);
        System.out.printf(" -> Proteínas totales:    %.2f g  (%.1f kcal)\n", totales.proteinas, kcalProteinas);
        System.out.printf(" -> Grasas totales:       %.2f g  (%.1f kcal)\n", totales.grasas, kcalGrasas);
        System.out.printf(" -> Carbohidratos tot.:   %.2f g  (%.1f kcal)\n", totales.carbohidratos, kcalCarbohidratos);
        System.out.println("-------------------------------------------------");

        if (esDietaAceptable(totalKcal, totales)) {
            System.out.println(" RESULTADO: Tu comida tiene un balance ACEPTABLE.");
        } else {
            System.out.println(" RESULTADO: Tu comida NO ES ACEPTABLE (revisa las proporciones).");
        }
        System.out.println("=================================================");
    }
