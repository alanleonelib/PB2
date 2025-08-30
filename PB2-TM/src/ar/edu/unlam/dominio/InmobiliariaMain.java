package ar.edu.unlam.dominio;


import java.util.Scanner;

public class InmobiliariaMain {
    public static void main(String[] args) {
        Inmobiliaria inmobiliaria = new Inmobiliaria();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENU INMOBILIARIA ---");
            System.out.println("1. Agregar Propiedad");
            System.out.println("2. Modificar Propiedad");
            System.out.println("3. Agregar Cliente");
            System.out.println("4. Buscar Propiedades por Precio");
            System.out.println("5. Buscar Propiedades por Ciudad");
            System.out.println("6. Realizar Venta");
            System.out.println("7. Mostrar Ventas");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Código: ");
                    int codigo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Tipo (Casa/Depto/PH/Terreno/Campo): ");
                    String tipo = sc.nextLine();
                    System.out.print("Ciudad: ");
                    String ciudad = sc.nextLine();
                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Propietario: ");
                    String propietario = sc.nextLine();
                    inmobiliaria.agregarPropiedad(new Propiedad(codigo, tipo, ciudad, precio, propietario));
                    break;

                case 2:
                    System.out.print("Código propiedad: ");
                    int cod = sc.nextInt();
                    System.out.print("Nuevo precio: ");
                    double nuevoPrecio = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Nuevo propietario: ");
                    String nuevoPropietario = sc.nextLine();
                    inmobiliaria.modificarPropiedad(cod, nuevoPrecio, nuevoPropietario);
                    break;

                case 3:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("DNI: ");
                    String dni = sc.nextLine();
                    if (inmobiliaria.agregarCliente(new Cliente(nombre, dni))) {
                        System.out.println("Cliente agregado.");
                    } else {
                        System.out.println("Ya existe un cliente con ese DNI.");
                    }
                    break;

                case 4:
                    System.out.print("Precio mínimo: ");
                    double min = sc.nextDouble();
                    System.out.print("Precio máximo: ");
                    double max = sc.nextDouble();
                    inmobiliaria.buscarPorPrecio(min, max).forEach(System.out::println);
                    break;

                case 5:
                    System.out.print("Ciudad: ");
                    String c = sc.nextLine();
                    inmobiliaria.buscarPorCiudad(c).forEach(System.out::println);
                    break;

                case 6:
                    System.out.print("Código propiedad: ");
                    int codigoVenta = sc.nextInt();
                    sc.nextLine();
                    System.out.print("DNI comprador: ");
                    String dniComprador = sc.nextLine();
                    Cliente comprador = new Cliente("", dniComprador);
                    inmobiliaria.realizarVenta(codigoVenta, comprador);
                    break;

                case 7:
                    inmobiliaria.getVentas().forEach(System.out::println);
                    break;
            }
        } while (opcion != 0);

        sc.close();
    }
}

