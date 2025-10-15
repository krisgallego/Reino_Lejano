public class Bueno extends DcPerso{

    
    public Bueno (String nombre, String poder, String idSecreta){
        super(nombre, poder, idSecreta);
    }


    @Override 
    public void usarPoder(){
        System.out.println(getNombre() + " usa el poder "+ getPoder());
    }

    @Override
    public void revelarSecreto (){
        System.out.println(getNombre() +" es realmente "+ getIdSecreta());

    }

    public void salvarCiudad (){
        System.out.println(getNombre() + " esta salvando la ciudad");
    }

}
