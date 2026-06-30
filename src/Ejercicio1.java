import java.io.*;
import java.util.*;

public class Ejercicio1 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 1");
        Scanner sc = new Scanner(System.in);
        String fichero = sc.nextLine();
        File file = new File(fichero);
        try {
            FileReader fr = new FileReader(file);
            BufferedReader br= new BufferedReader(fr);
            String linea= "";
            while ((linea=br.readLine())!=null){
                System.out.println(linea);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fichero no encontrado");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
