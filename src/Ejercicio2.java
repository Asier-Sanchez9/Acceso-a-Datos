import java.util.*;
import java.io.*;

public class Ejercicio2 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 2");
        Scanner sc = new Scanner(System.in);
        String texto="";
        try {
            File file= new File("Fichero.txt");
            FileWriter fw = new FileWriter(file);
            BufferedWriter bw = new BufferedWriter(fw);
            while (!texto.equals("exit")){
                texto= sc.nextLine();
                if (!texto.equals("exit")){
                    bw.write(texto+"\n");
                }
            }
            bw.close();
            sc.close();
        } catch (IOException e) {
            System.out.println("Fichero no encontrado");
        }
    }
}