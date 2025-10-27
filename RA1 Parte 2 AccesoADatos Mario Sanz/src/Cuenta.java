import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class Cuenta {
    public List<Cuenta> cuentas = new ArrayList<>();
    public String nombre;
    public String dni;
    public double saldo;
    public String[] historial;
    public int contador;
    Scanner sc = new Scanner(System.in);
    public String conceptoingreso;
    public String conceptoretiro;
    String fecha = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

    public Cuenta(String nombre, String dni, double saldo)
    {
        this.nombre = nombre;
        this.dni = dni;
        this.saldo = saldo;
        this.historial = new String[100];
        this.contador = 0;
    }

    public void ingresar(double cantidad)
    {
        if(cantidad > 0)
        {
            saldo += cantidad;
            historial[contador] = "Ingreso de " + cantidad + " € realizado correctamente";
            contador++;
            System.out.println("Ingreso realizado: " + cantidad + " €");
            System.out.print("Introduce el concepto: ");
            conceptoingreso = sc.nextLine();


            // Generación de archivos con las retiradas:
            // CSV
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("datos/cuentaINGRESOS.csv"))) {
                bw.write("Nombre;DNI;Cantidad;Saldo;Concepto;Fecha;Movimiento\n");
                bw.write(this.nombre + ";" + this.dni + ";" + cantidad + ";" + this.saldo + ";" + this.conceptoingreso + ";" + this.fecha + ";" + "ingreso\n");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());;
            }

            // XML

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("datos/cuentaINGRESOS.xml"))) {
                bw.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
                bw.write("<clase>\n");
                bw.write("  <metadata>\n");
                bw.write("  </metadata>\n");
                bw.write("  <cuenta>\n");
                bw.write("      <nombre>" + this.nombre + "</nombre>\n");
                bw.write("      <dni>" + this.dni + "</dni>\n");
                bw.write("      <cantidad>" + cantidad + "</cantidad>\n");
                bw.write("      <saldo>" + this.saldo + "</saldo>\n");
                bw.write("      <concepto>" + this.conceptoingreso + "</concepto>\n");
                bw.write("      <fecha>" + this.fecha + "</fecha>\n");
                bw.write("    </cuenta>\n");
                bw.write("</clase>\n");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());;
            }

            // JSON

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("datos/cuentaINGRESOS.json"))) {

                bw.write("{\n  \"clase\": {\n");
                bw.write("    \"cuentas\": [\n");
                bw.write("        {\n");
                bw.write("          \"nombre\": \"" + this.nombre + "\",\n");
                bw.write("          \"dni\": \"" + this.dni + "\",\n");
                bw.write("          \"cantidad\": \"" + cantidad + "\",\n");
                bw.write("          \"saldo\": \"" + this.saldo + "\",\n");
                bw.write("          \"fecha\": \"" + this.fecha + "\",\n");
                bw.write("          \"concepto\": \"" + this.conceptoingreso + "\"\n");
                bw.write("        }\n");
                bw.write("      ]\n");
                bw.write("    }\n");
                bw.write("  }\n");

            } catch (Exception e) {
                if (e.getMessage() != null) {
                    System.out.println("Error: " + e.getMessage());
                } else  {
                    System.out.println("Error: No se pudo crear correctamente");
                }
            }

            // == Fin de las exportaciones para ingreso ==
        }
        else
        {
            System.out.println("Cantidad no válida");
        }
    }

    public void retirar(double cantidad)
    {
        if(cantidad <= 0)
        {
            System.out.println("Cantidad no válida");
        }
        else if(cantidad > saldo)
        {
            System.out.println("No hay saldo suficiente");
        }
        else
        {
            saldo -= cantidad;
            historial[contador] = "Retirada de " + cantidad + " € efectuada";
            contador++;
            System.out.println("Retirada realizada: " + cantidad + " €");
            System.out.println("Introduce el concepto: ");
            conceptoretiro = sc.nextLine();


            // Generación de archivos con las retiradas:
            // CSV
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("datos/cuentaRETIROS.csv"))) {
                bw.write("Nombre;DNI;Cantidad;Saldo;Concepto;Fecha;Movimiento\n");
                bw.write(this.nombre + ";" + this.dni + ";" + cantidad + ";" + this.saldo + ";" + this.conceptoretiro + ";" + this.fecha + ";" + "retirada\n");

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());;
            }

            // XML

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("datos/cuentaRETIROS.xml"))) {
                bw.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
                bw.write("<clase>\n");
                bw.write("  <metadata>\n");
                bw.write("  </metadata>\n");
                bw.write("  <cuenta>\n");
                bw.write("      <nombre>" + this.nombre + "</nombre>\n");
                bw.write("      <dni>" + this.dni + "</dni>\n");
                bw.write("      <cantidad>" + cantidad + "</cantidad>\n");
                bw.write("      <saldo>" + this.saldo + "</saldo>\n");
                bw.write("      <concepto>" + this.conceptoretiro + "</concepto>\n");
                bw.write("      <fecha>" + this.fecha + "</fecha>\n");
                bw.write("    </cuenta>\n");
                bw.write("</clase>\n");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());;
            }

            // JSON

            try (BufferedWriter bw = new BufferedWriter(new FileWriter("datos/cuentaRETIROS.json"))) {

                bw.write("{\n  \"clase\": {\n");
                bw.write("    \"cuentas\": [\n");
                bw.write("        {\n");
                bw.write("          \"nombre\": \"" + this.nombre + "\",\n");
                bw.write("          \"dni\": \"" + this.dni + "\",\n");
                bw.write("          \"cantidad\": \"" + cantidad + "\",\n");
                bw.write("          \"saldo\": \"" + this.saldo + "\",\n");
                bw.write("          \"fecha\": \"" + this.fecha + "\",\n");
                bw.write("          \"concepto\": \"" + this.conceptoretiro + "\"\n");
                bw.write("        }\n");
                bw.write("      ]\n");
                bw.write("    }\n");
                bw.write("  }\n");

            } catch (Exception e) {
                if (e.getMessage() != null) {
                    System.out.println("Error: " + e.getMessage());
                } else  {
                    System.out.println("Error: No se pudo crear correctamente");
                }
            }

            // == Fin de las exportaciones para retirada ==
        }
    }

    public void mostrarSaldo()
    {
        System.out.println("Saldo actual: " + saldo + " €");
    }

    public void mostrarHistorial()
    {
        if(contador == 0)
        {
            System.out.println("No hay movimientos");
        }
        else
        {
            System.out.println("=== HISTORIAL DE MOVIMIENTOS ===");
            for(int i=0; i<contador; i++)
            {
                System.out.println((i+1) + ". " + historial[i]);
            }
        }
    }
}
