import java.io.*;

public class LeerFIcheroAleatorio {
    public static void main(String[] args) {
        File fichero = new File("FicheroAleatorio.dat");
        try {
            RandomAccessFile file = new RandomAccessFile(fichero,"r");
            int id, dep, posicion;
            double salario;
            char apellido[]=new char[10];
            posicion=0;
            for (;;){
                try {
                    file.seek(posicion);
                    id= file.readInt();
                    //recuperar el String completo caracter a caracter
                    for (int i=0;i<apellido.length;i++){
                        apellido[i]=file.readChar();
                    }
                    String apellidoN = new String(apellido);
                    dep=file.readInt();
                    salario=file.readDouble();
                    System.out.println("Id: " + id + " Apellido: "+apellidoN+" Departamento: "+dep+" Salario "+salario);
                    posicion+=36;
                    if (file.getFilePointer()==file.length()){
                        break;
                    }
                } catch (EOFException e) {
                    break;
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
            try {
                file.close();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fichero no encontrado");
        }
    }
}