package teatromoro6;

import java.util.ArrayList;
import java.util.Scanner;

public class TeatroMoro6 {

    static final int MAX_ASIENTOS = 30;
    static final int MAX_VENTAS = MAX_ASIENTOS;
    static double precioVIP = 20000;
    static double precioPlatea = 15000;
    static double precioBalcon = 10000;

    static int[] asientosId = new int[MAX_ASIENTOS];
    static String[] asientosUbicacion = new String[MAX_ASIENTOS];
    static boolean[] asientosOcupado = new boolean[MAX_ASIENTOS];
    static int asientosCount = 0;

    static String[] ventasCliente = new String[MAX_VENTAS];
    static int[] ventasAsiento = new int[MAX_VENTAS];
    static String[] ventasFecha = new String[MAX_VENTAS];
    static double[] ventasPrecioBase = new double[MAX_VENTAS];
    static double[] ventasDescuento = new double[MAX_VENTAS];
    static double[] ventasPrecioFinal = new double[MAX_VENTAS];
    static int ventasCount = 0;

    static ArrayList<String> eventos = new ArrayList<>();
    static ArrayList<String> promociones = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarAsientos();
        inicializarPromociones();
        inicializarEventos();

        int opcion;
        do {
            System.out.println("\nSistema De Venta De Entradas Del Teatro Moro");
            System.out.println("1. Comprar entrada");
            System.out.println("2. Actualizar entrada");
            System.out.println("3. Eliminar entrada");
            System.out.println("4. Generar boleta");
            System.out.println("5. Ver resumen de ventas");
            System.out.println("6. Calcular ingresos totales");
            System.out.println("7. Salir");
            System.out.print("\nSeleccione una opcion: ");
            opcion = leerEntero();

            switch(opcion) {
                case 1 -> venderEntrada();
                case 2 -> actualizarEntrada();
                case 3 -> eliminarEntrada();
                case 4 -> generarBoleta();
                case 5 -> verResumen();
                case 6 -> mostrarIngresos();
                case 7 -> System.out.println("\nGracias por su compra\n");
                default -> System.out.println("\nOpcion invalida\n");
            }
        } while(opcion != 7);
    }

    static void inicializarAsientos() {
        for(int i = 0; i < MAX_ASIENTOS; i++) {
            asientosId[i] = i + 1;
            if(i < 10) asientosUbicacion[i] = "VIP";
            else if(i < 20) asientosUbicacion[i] = "Platea";
            else asientosUbicacion[i] = "Balcon";
            asientosOcupado[i] = false;
            asientosCount++;
        }
    }

    static void inicializarPromociones() {
        promociones.add("Estudiante:10");
        promociones.add("TerceraEdad:15");
    }

    static void inicializarEventos() {
        eventos.add("Obra Principal");
        eventos.add("Concierto Local");
    }

    static void venderEntrada() {
        sc.nextLine();
        System.out.print("\nIngrese su nombre: ");
        String nombreCliente = sc.nextLine();

        System.out.println("\nElija ubicacion:");
        System.out.println("1. VIP ($20000)");
        System.out.println("2. Platea ($15000)");
        System.out.println("3. Balcon ($10000)");
        System.out.print("Seleccione una opcion: ");
        int opcionUbicacion = leerEntero();

        String ubicacion;
        double precioBase;
        switch(opcionUbicacion) {
            case 1 -> { ubicacion = "VIP"; precioBase = precioVIP; }
            case 2 -> { ubicacion = "Platea"; precioBase = precioPlatea; }
            case 3 -> { ubicacion = "Balcon"; precioBase = precioBalcon; }
            default -> {
                System.out.println("Opcion invalida. Compra cancelada.\n");
                return;
            }
        }

        System.out.println("\nAsientos disponibles en " + ubicacion + ":");
        boolean hayAsientos = false;
        for(int i = 0; i < asientosCount; i++) {
            if(asientosUbicacion[i].equals(ubicacion) && !asientosOcupado[i]) {
                System.out.println("Asiento " + asientosId[i]);
                hayAsientos = true;
            }
        }
        if(!hayAsientos) {
            System.out.println("No hay asientos libres en esta ubicacion.\n");
            return;
        }

        System.out.print("Ingrese numero de asiento a comprar: ");
        int numAsiento = leerEntero();
        if(numAsiento < 1 || numAsiento > asientosCount || !asientosUbicacion[numAsiento-1].equals(ubicacion) || asientosOcupado[numAsiento-1]) {
            System.out.println("\nAsiento invalido o ocupado. Compra cancelada.\n");
            return;
        }

        double descuento = 0.0;
        System.out.print("Es estudiante? (si/no): ");
        String est = sc.next();
        if(est.equalsIgnoreCase("si")) descuento = 0.10;
        else {
            System.out.print("Es persona de tercera edad? (si/no): ");
            String ter = sc.next();
            if(ter.equalsIgnoreCase("si")) descuento = 0.15;
        }

        double precioFinal = precioBase - (precioBase * descuento);

        System.out.println("\nDetalle de la compra:");
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Ubicacion: " + ubicacion);
        System.out.println("Costo base: $" + (int)precioBase);
        System.out.println("Descuento aplicado: " + (int)(descuento*100) + "%");
        System.out.println("Precio final: $" + (int)precioFinal);
        System.out.print("Confirma la compra? (si/no): ");
        String confirmar = sc.next();
        if(!confirmar.equalsIgnoreCase("si")) {
            System.out.println("Compra cancelada.\n");
            return;
        }

        ventasCliente[ventasCount] = nombreCliente;
        ventasAsiento[ventasCount] = numAsiento;
        ventasFecha[ventasCount] = "02-10-2025";
        ventasPrecioBase[ventasCount] = precioBase;
        ventasDescuento[ventasCount] = descuento;
        ventasPrecioFinal[ventasCount] = precioFinal;
        ventasCount++;
        asientosOcupado[numAsiento-1] = true;

        System.out.println("\nCompra realizada con exito!\n");
    }

    static void actualizarEntrada() {
        if(ventasCount == 0) {
            System.out.println("\nNo hay entradas para actualizar.\n");
            return;
        }

        System.out.println("\nAsientos vendidos:");
        for(int i = 0; i < ventasCount; i++) {
            System.out.println("Asiento " + ventasAsiento[i] + " - Cliente: " + ventasCliente[i]);
        }

        System.out.print("\nIngrese numero de asiento de la entrada a actualizar: ");
        int numAsiento = leerEntero();
        int index = -1;
        for(int i = 0; i < ventasCount; i++) {
            if(ventasAsiento[i] == numAsiento) {
                index = i;
                break;
            }
        }
        if(index == -1) {
            System.out.println("Entrada no encontrada.\n");
            return;
        }

        sc.nextLine();
        System.out.print("Ingrese nuevo nombre del cliente (ENTER para mantener " + ventasCliente[index] + "): ");
        String nombre = sc.nextLine();
        if(!nombre.isEmpty()) ventasCliente[index] = nombre;

        String categoriaActual = asientosUbicacion[ventasAsiento[index]-1];
        System.out.println("\nCambiar asiento:");
        System.out.println("Asiento actual: " + ventasAsiento[index] + "\n");
        System.out.print("Ingrese nuevo numero de asiento (0 para mantener actual): ");
        int nuevoAsiento = leerEntero();
        if(nuevoAsiento != 0) {
            if(nuevoAsiento < 1 || nuevoAsiento > asientosCount || 
               asientosOcupado[nuevoAsiento-1] || 
               !asientosUbicacion[nuevoAsiento-1].equals(categoriaActual)) {
                System.out.println("Asiento invalido, ocupado o no corresponde a la misma categoria (" + categoriaActual + "). No se cambia.\n");
            } else {
                asientosOcupado[ventasAsiento[index]-1] = false;
                ventasAsiento[index] = nuevoAsiento;
                asientosOcupado[nuevoAsiento-1] = true;
            }
        }

        System.out.print("Actualizar descuento? (si/no): ");
        String desc = sc.next();
        if(desc.equalsIgnoreCase("si")) {
            double descuento = 0.0;
            System.out.print("Es estudiante? (si/no): ");
            String est = sc.next();
            if(est.equalsIgnoreCase("si")) descuento = 0.10;
            else {
                System.out.print("Es persona de tercera edad? (si/no): ");
                String ter = sc.next();
                if(ter.equalsIgnoreCase("si")) descuento = 0.15;
            }
            ventasDescuento[index] = descuento;
            ventasPrecioFinal[index] = ventasPrecioBase[index] - (ventasPrecioBase[index]*descuento);
        }

        System.out.println("\nEntrada actualizada correctamente.\n");
    }

    static void eliminarEntrada() {
        if(ventasCount == 0) {
            System.out.println("\nNo hay entradas para eliminar.\n");
            return;
        }

        System.out.println("\nAsientos vendidos:");
        for(int i = 0; i < ventasCount; i++) {
            System.out.println("Asiento " + ventasAsiento[i] + " - Cliente: " + ventasCliente[i]);
        }

        System.out.print("\nIngrese numero de asiento de la entrada a eliminar: ");
        int numAsiento = leerEntero();
        int index = -1;
        for(int i = 0; i < ventasCount; i++) {
            if(ventasAsiento[i] == numAsiento) {
                index = i;
                break;
            }
        }
        if(index == -1) {
            System.out.println("Entrada no encontrada.\n");
            return;
        }

        asientosOcupado[ventasAsiento[index]-1] = false;
        for(int i = index; i < ventasCount-1; i++) {
            ventasCliente[i] = ventasCliente[i+1];
            ventasAsiento[i] = ventasAsiento[i+1];
            ventasFecha[i] = ventasFecha[i+1];
            ventasPrecioBase[i] = ventasPrecioBase[i+1];
            ventasDescuento[i] = ventasDescuento[i+1];
            ventasPrecioFinal[i] = ventasPrecioFinal[i+1];
        }
        ventasCount--;
        System.out.println("\nEntrada eliminada correctamente.\n");
    }

    static void generarBoleta() {
        if(ventasCount == 0) {
            System.out.println("\nNo hay ventas registradas.\n");
            return;
        }
        for(int i = 0; i < ventasCount; i++) {
            System.out.println("-------------------------------");
            System.out.println("         Teatro Moro");
            System.out.println("-------------------------------");
            System.out.println("Numero de asiento: " + ventasAsiento[i]);
            System.out.println("Ubicacion: " + asientosUbicacion[ventasAsiento[i]-1]);
            System.out.println("Costo Base: $" + (int)ventasPrecioBase[i]);
            System.out.println("Descuento Aplicado: " + (int)(ventasDescuento[i]*100) + "%");
            System.out.println("Costo Final: $" + (int)ventasPrecioFinal[i]);
            System.out.println("-------------------------------");
            System.out.println("Gracias por su visita al Teatro Moro");
            System.out.println("-------------------------------\n");
        }
    }

    static void verResumen() {
        if(ventasCount == 0) {
            System.out.println("\nNo hay ventas registradas.\n");
            return;
        }
        System.out.println("\nResumen de Ventas");
        for(int i = 0; i < ventasCount; i++) {
            System.out.println("Numero de asiento: " + ventasAsiento[i] +
                               " | Ubicacion: " + asientosUbicacion[ventasAsiento[i]-1] +
                               " | Costo final: $" + (int)ventasPrecioFinal[i] +
                               " | Descuento aplicado: " + (int)(ventasDescuento[i]*100) + "%");
        }
    }

    static void mostrarIngresos() {
        double ingresosTotales = 0;
        for(int i = 0; i < ventasCount; i++) {
            ingresosTotales += ventasPrecioFinal[i];
        }
        System.out.println("\nIngresos totales acumulados: $" + (int)ingresosTotales);
        System.out.println("Total de entradas vendidas: " + ventasCount + "\n");
    }

    static int leerEntero() {
        while(true) {
            try {
                return Integer.parseInt(sc.next());
            } catch(Exception e) {
                System.out.print("Entrada invalida. Intente nuevamente: ");
            }
        }
    }
}
