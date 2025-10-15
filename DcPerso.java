public class DcPerso {
    private String nombre;
    private String poder;
    private String idSecreta;

    public DcPerso(String nombre, String poder, String idSecreta){
        this.nombre = nombre;
        this.poder = poder;
        this.idSecreta = idSecreta;
    }

    public String getNombre(){
        return nombre;

    }

    public String getPoder(){
        return poder;

    }

    public String getIdSecreta(){
        return idSecreta;

    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setPoder(String poder){
        this.poder = poder;
    }

    public void presentarse(){
        System.out.println(nombre);
    }

    public void usarPoder(){
        System.out.println(nombre + " esta usando su poder");
    }

    public void revelarSecreto(){
        System.out.println("Mi identidad secreta es: " + idSecreta);
    }
    
}
