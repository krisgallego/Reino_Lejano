public class Malo extends DcPerso{
    private String planMalvado;

    public Malo(String nombre, String poder, String idSecreta, String planMalvado){
        super(nombre, poder, idSecreta);
        this.planMalvado = planMalvado;
    }

    public String getPlanMalvado(){
        return planMalvado;
    }

    @Override
    public void usarPoder(){
        System.out.println(getNombre() + " usa el poder "+ getPoder());
    }

    @Override
    public void revelarSecreto(){
        System.out.println(getNombre() + " es realmente " + getIdSecreta());
        System.out.println("Mi plan malvado es " + planMalvado);
    }


}
