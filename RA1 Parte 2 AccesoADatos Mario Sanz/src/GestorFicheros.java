import java.io.*;
import java.util.Scanner;

public class GestorFicheros
{
    public static void guardarCuenta(Cuenta c)
    {
        try
        {
            BufferedWriter bw = new BufferedWriter(new FileWriter("datos/cuenta.dat"));

            bw.write(c.nombre);
            bw.newLine();
            bw.write(c.dni);
            bw.newLine();
            bw.write(String.valueOf(c.saldo));
            bw.newLine();

            bw.close();
        }
        catch(Exception e)
        {
            System.out.println("Error guardando la cuenta: " + e.getMessage());
        }
    }

    // Leer la cuenta desde archivo
    public static Cuenta leerCuenta()
    {
        try
        {
            File f = new File("datos/cuenta.dat");
            if(!f.exists())
            {
                return null; // No existe cuenta
            }

            BufferedReader br = new BufferedReader(new FileReader(f));

            String nombre = br.readLine();
            String dni = br.readLine();
            double saldo = Double.parseDouble(br.readLine());

            br.close();

            Cuenta c = new Cuenta(nombre, dni, saldo);

            return c;
        }
        catch(Exception e)
        {
            System.out.println("Error leyendo la cuenta: " + e.getMessage());
            return null;
        }
    }
}
