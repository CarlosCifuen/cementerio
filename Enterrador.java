public class Enterrador {

    //atributos
    private String nombre;
    private String herramientas;
    private int tumbascabadas;
    private int cuerposprofan;

    //constructores
    Enterrador(String nombre, String herramientas, int tumbascabadas, int cuerposprofan){
        this.nombre = nombre;
        this.herramientas = herramientas;
        this.tumbascabadas = tumbascabadas;
        this.cuerposprofan = cuerposprofan;
    }

    Enterrador(String nombre, String herramientas){
        this.nombre = nombre;
        this.herramientas = herramientas;
    }

    Enterrador(String nombre, int tumbascabadas){
        this.nombre = nombre;
        this.tumbascabadas = tumbascabadas;
    }

    Enterrador(String nombre){
        this.nombre = nombre;
    }

    ///metodos
    public void Entierra() {
        System.out.println("Entierra un muerto.");
    }

    public void Cuidatumbas() {
        System.out.println("Cuida las tumbas del cementerio.");
    }

    public void desenterrar() {
        System.out.println("Desentierra a un muerto.");
    }

    public void cavarfosa() {
        System.out.println("Cava una fosa.");
    }

    public String getNombre (){
        return nombre;
    }

}
