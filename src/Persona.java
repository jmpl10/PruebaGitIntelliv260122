public class Persona {
    int edad;
    String nombre;
    Persona (int edad, String nombre){
        this.edad = edad;
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre+" "+edad;
    }
}
