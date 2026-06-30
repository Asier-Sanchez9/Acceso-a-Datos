import java.io.*;

public class EscribirFicheroAleatorio {
    public static void main(String[] args) {
        File fichero = new File("FicheroAleatorio.dat");
        try {
            RandomAccessFile file = new RandomAccessFile(fichero,"rw");
            String apellido [] = {"Felipez","Gil","Lopez","Ramos","Sanchez"};
            int dep[]={10,20,10,30,40};
            double salario[]={1000.50,2400.50,2000.0,7000.5,3000.0};
            StringBuffer buffer=null;
            for (int i=0;i< apellido.length;i++){
                try {
                    file.writeInt(i+1);
                    buffer = new StringBuffer(apellido[i]);
                    buffer.setLength(10);//Reservar 10 caracteres para el apellido
                    file.writeChars(buffer.toString());//Escribir el apellido
                    file.writeInt(dep[i]);
                    file.writeDouble(salario[i]);

                } catch (IOException e) {
                    System.out.println("Fichero no encontrado");
                }
            }
            file.close();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}