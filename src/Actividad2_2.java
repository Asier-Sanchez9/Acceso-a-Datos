import java.io.*;

public class Actividad2_2 {
    public static void main(String[] args) {
        String nombres[] = {"Alex","Maria","Ana","Hugo","Pablo"};
        String apellido[] = {"Fernandez","Garcia","Rodriguez","Perez","Sanchez"};
        char sexo[] = {'M','F','F','M','M'};
        String ciclo[] = {"DAM","ASIR","DAM","DAM","ASIR"};
        String curso[] = {"1º","2º","2º","1º","2º"};
        String grupo[] = {"primero","segundo","tercero","cuarto","quinto"};

        File file = new File("Alumnos2.dat");
        try {
            FileOutputStream entrada = new FileOutputStream(file);
            ObjectOutputStream entradaDatos = new ObjectOutputStream(entrada);
            for (int i = 0;i<nombres.length;i++){
                Alumno alumno = new Alumno((i+1),nombres[i],apellido[i],sexo[i],ciclo[i],curso[i],grupo[i]);
                entradaDatos.writeObject(alumno);
            }
            entradaDatos.close();
        } catch (FileNotFoundException e) {
            System.out.println("Ficharo no encontrado");
        } catch (IOException e){
            System.out.println("Error de Entrada/Salida");
        }
        try {
            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream dataIS = new ObjectInputStream(fis);
            while (true){
                Alumno alumno = (Alumno) dataIS.readObject();
                System.out.println("NIA: "+alumno.getNia()+" Nombre: "+alumno.getNombre() +" Apellido: "+alumno.getApellido()
                        +" Sexo: "+alumno.getSexo()+" Ciclo: "+alumno.getCiclo()+" Curso: "+alumno.getCurso()+" Grupo: "+alumno.getGrupo());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Ficharo no encontrado");
        } catch (EOFException e){
            System.out.println("Fin del fichero");
        } catch (IOException e){
            System.out.println("Error de Entrada/Salida");
        } catch (ClassNotFoundException ex){
            System.out.println("Objeto no encontrado");
        }
    }
}
