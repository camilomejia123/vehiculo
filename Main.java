import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Vehiculo vehiculo = null;
        Carro carro = null;
        Moto moto = null;
        int opcion;
        do {
            System.out.println("\n--- Menú ---");
            System.out.println("1. Ingresar datos de vehículo");
            System.out.println("2. Ingresar datos de moto");
            System.out.println("3. Ingresar datos de carro");
            System.out.println("4. Mostrar datos completos");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la marca del vehículo: ");
                    String marcaVehiculo = scanner.nextLine();
                    System.out.print("Ingrese el modelo del vehículo: ");
                    String modeloVehiculo = scanner.nextLine();
                    vehiculo = new Vehiculo(marcaVehiculo, modeloVehiculo);
                    break;

                case 2:
                    System.out.print("Ingrese la marca de la moto: ");
                    String marcaMoto = scanner.nextLine();
                    System.out.print("Ingrese el modelo de la moto: ");
                    String modeloMoto = scanner.nextLine();
                    System.out.print("Ingrese la placa de la moto: ");
                    String placa = scanner.nextLine();
                    System.out.print("Ingrese el cilindraje de la moto: ");
                    int cilindraje = scanner.nextInt();
                    scanner.nextLine();
                    moto = new Moto(marcaMoto, modeloMoto, placa, cilindraje);
                    break;

                case 3: 
                    System.out.print("Ingrese la marca del carro: ");
                    String marcaCarro = scanner.nextLine();
                    System.out.print("Ingrese el modelo del carro: ");
                    String modeloCarro = scanner.nextLine();
                    System.out.print("Ingrese el número de puertas del carro: ");
                    int numPuertas = scanner.nextInt();
                    scanner.nextLine();
                    carro = new Carro(marcaCarro, modeloCarro, numPuertas);
                    break;

                case 4:
                    System.out.println("\n--- Datos del Vehículo ---");
                    if (vehiculo != null) {
                        vehiculo.mostrarInfo();
                    } else {
                        System.out.println("No se han ingresado datos del vehículo.");
                    }

                    System.out.println("\n--- Datos de la Moto ---");
                    if (moto != null) {
                        moto.mostrarInfo();
                    } else {
                        System.out.println("No se han ingresado datos de la moto.");
                    }

                    System.out.println("\n--- Datos del Carro ---");
                    if (carro != null) {
                        carro.mostrarInfo();
                    } else {
                        System.out.println("No se han ingresado datos del carro.");
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("⚠️ Opción no válida. Intente de nuevo.");
            }

        } while (opcion != 5);
        scanner.close();
    }
}
