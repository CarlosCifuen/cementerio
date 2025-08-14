public class Fantasma{

    //atributos
    private String peligrosidad;
    private int avistamientos;
    
    //constructores
    Fantasma(String peligrosidad, int avistamientos) {
        this.peligrosidad = peligrosidad;
        this.avistamientos = avistamientos; 
    }
    
    Fantasma(String peligrosidad) {
        this.peligrosidad = peligrosidad;
    }

    //metodos
    public void cantobserv(){
        System.out.println("Se ha observado " + avistamientos + " veces.");
    }

    public void poseer(){
        System.out.println("El fantasma ha poseido a alguien.");
    }    

    public void verpeligro(){
        System.out.println("La peligrosidad del fantasma es " + peligrosidad + ".");
    }
}
