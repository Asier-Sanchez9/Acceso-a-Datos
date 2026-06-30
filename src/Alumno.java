import java.io.Serializable;

public class Alumno implements Serializable {
    private int nia;
    private String nombre;
    private String apellido;
    char sexo;
    String ciclo;
    String curso;
    String grupo;

    //Constructor
    public Alumno(int nia, String nombre, String apellido, char sexo, String ciclo, String curso, String grupo) {
        this.nia = nia;
        this.nombre = nombre;
        this.apellido = apellido;
        this.sexo = sexo;
        this.ciclo = ciclo;
        this.curso = curso;
        this.grupo = grupo;
    }
    //Getters y Setters
    public int getNia() {
        return nia;
    }
    public void setNia(int nia) {
        this.nia = nia;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public char getSexo() {
        return sexo;
    }
    public void setSexo(char sexo) {
        this.sexo = sexo;
    }
    public String getCiclo() {
        return ciclo;
    }
    public void setCiclo(String ciclo) {
        this.ciclo = ciclo;
    }
    public String getCurso() {
        return curso;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }
    public String getGrupo() {
        return grupo;
    }
    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }
}
