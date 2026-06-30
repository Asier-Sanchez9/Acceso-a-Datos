import java.io.*;


public class Actividad2_1 {
    public static void main(String[] args) {
        File file = new File("Alumnos.dat");
        try {
            FileOutputStream salida = new FileOutputStream(file);
            DataOutputStream salidadatos = new DataOutputStream(salida);
            int nia;
            String nombres[] = {"Alex","Maria","Ana","Hugo","Pablo"};
            String apellido[] = {"Fernandez","Garcia","Rodriguez","Perez","Sanchez"};
            char sexo[] = {'M','F','F','M','M'};
            String ciclo[] = {"DAM","ASIR","DAM","DAM","ASIR"};
            String curso[] = {"1º","2º","2º","1º","2º"};
            String grupo[] = {"primero","segundo","tercero","cuarto","quinto"};
            for (int i=0;i<nombres.length;i++){
                nia=i;
                salidadatos.writeInt(nia);
                salidadatos.writeUTF(nombres[i]);
                salidadatos.writeUTF(apellido[i]);
                salidadatos.writeChar(sexo[i]);
                salidadatos.writeUTF(ciclo[i]);
                salidadatos.writeUTF(curso[i]);
                salidadatos.writeUTF(grupo[i]);
            }
            salidadatos.close();
            FileInputStream entrada = new FileInputStream(file);
            DataInputStream entradadatos = new DataInputStream(entrada);
            int niaL;
            String nombreL,apellidoL,cicloL,cursoL,grupoL;
            char sexoL;
            while (entradadatos.available()>0){
                niaL=entradadatos.readInt();
                nombreL= entradadatos.readUTF();
                apellidoL=entradadatos.readUTF();
                sexoL= entradadatos.readChar();
                cicloL= entradadatos.readUTF();
                cursoL= entradadatos.readUTF();
                grupoL= entradadatos.readUTF();
                System.out.println("NIA: "+niaL+" Nombre: "+nombreL +" Apellido: "+apellidoL
                +" Sexo: "+sexoL+" Ciclo: "+cicloL+" Curso: "+cursoL+" Grupo: "+grupoL);
            }
            entradadatos.close();
        } catch (FileNotFoundException e) {
            System.out.println("Fichero no encontrado");
        } catch (IOException ioe){
            System.out.println("Error de etrada/salida");
        }
    }
}
