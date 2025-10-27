import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class GestorCuentaApp {

    public List<Cuenta> cuentas = new ArrayList<>();

    public void iniciar() {
        try {
            Scanner sc = new Scanner(System.in); // Scanner local
            File carpeta = new File("datos");
            if(!carpeta.exists()) {
                carpeta.mkdir();
            }

            File archivo = new File("datos/cuenta.dat");

            if(!archivo.exists()) {
                archivo.createNewFile();
                System.out.println("El archivo no existe, creando un archivo para tu cuenta...");
                Thread.sleep(1000);
                System.out.println("Archivo creado, vamos a crear tu cuenta");

                System.out.print("Introduce tu nombre: ");
                String nombre = sc.nextLine();

                System.out.print("Introduce tu DNI: ");
                String dni = sc.nextLine();

                Cuenta cuenta = new Cuenta(nombre, dni, 100);

                GestorFicheros.guardarCuenta(cuenta);

                cuentas.add(cuenta = new Cuenta(nombre, dni, 100));

                System.out.println("Cuenta creada correctamente");

            } else {
                Cuenta cuenta = GestorFicheros.leerCuenta();
                System.out.println("Bienvenido " + cuenta.nombre + " con DNI: " + cuenta.dni);
                menu(cuenta, sc);
                return;
            }

            // CSV

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("datos/cuenta.csv"))) {
                bw.write("Nombre;DNI;Saldo\n");
                for (Cuenta c : cuentas) {
                    bw.write(c.nombre + ";" + c.dni + ";" + c.saldo + "\n");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());;
            }

            // XLM

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("datos/cuenta.xml"))) {
                bw.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
                bw.write("<clase>\n");
                bw.write("  <metadata>\n");
                bw.write("    <totalCuentas>" + cuentas.size() + "</totalCuentas>\n");
                bw.write("  </metadata>\n");
                bw.write("  <cuenta>\n");

                for (Cuenta c : cuentas) {
                    bw.write("      <nombre>" + c.nombre + "</nombre>\n");
                    bw.write("      <dni>" + c.dni + "</dni>\n");
                    bw.write("      <saldo>" + c.saldo + "</saldo>\n");
                    bw.write("    </cuenta>\n");
                }
                bw.write("</clase>\n");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());;
            }

            // JSON

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("datos/cuenta.json"))) {

                bw.write("{\n  \"clase\": {\n");
                bw.write("    \"cuentas\": [\n");
                for (Cuenta c : cuentas) {
                    bw.write("        {\n");
                    bw.write("          \"nombre\": \"" + c.nombre + "\",\n");
                    bw.write("          \"dni\": \"" + c.dni + "\",\n");
                    bw.write("          \"saldo\": \"" + c.saldo + "\"\n");
                    bw.write("        }\n");
                    bw.write("      ]\n");
                    bw.write("    }\n");
                    bw.write("  }\n");
                }

            } catch (Exception e) {
                if (e.getMessage() != null) {
                    System.out.println("Error: " + e.getMessage());
                } else  {
                    System.out.println("Error: No se pudo crear correctamente");
                }
            }

            // == Fin de la exportación de datos ==

            Cuenta cuenta = GestorFicheros.leerCuenta();
            menu(cuenta, sc);

        } catch(Exception e) {
            if (e.getMessage() != null) {
                System.out.println("Error: " + e.getMessage());
            } else  {
                System.out.println("Error: Posiblemente el formato de archivos introducidos esté mal");
            }
        }
    }

    // Menú recibe la cuenta y scanner como parámetros
    private void menu(Cuenta cuenta, Scanner sc) {
        int opcion = -1;

        while(opcion != 0) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Ingresar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Ver historial");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            if(opcion == 1) {
                cuenta.mostrarSaldo();
            } else if(opcion == 2) {
                System.out.print("Cantidad a ingresar: ");
                double cantidad = sc.nextDouble();
                sc.nextLine();
                cuenta.ingresar(cantidad);
                GestorFicheros.guardarCuenta(cuenta);
            } else if(opcion == 3) {
                System.out.print("Cantidad a retirar: ");
                double cantidad = sc.nextDouble();
                sc.nextLine();
                cuenta.retirar(cantidad);
                GestorFicheros.guardarCuenta(cuenta);
            } else if(opcion == 4) {
                cuenta.mostrarHistorial();
            } else if(opcion == 0) {
                System.out.println("Saliendo del programa...");
            } else {
                System.out.println("Opción no válida");
            }
        }

        sc.close(); // cerramos scanner al salir
    }
}
