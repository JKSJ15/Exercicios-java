import java.util.ArrayList;

public class Cadastro {
    public static void main(String[] args) {
    ArrayList <Usuario> usuarios = new ArrayList();
    	
    Usuario usu1 = new Usuario("jks", "joaoni@gmail", 70);
    usuarios.add(usu1);
    Usuario usu2 = new Usuario("pele", "zmiwi@", 10);
    usuarios.add(usu2);
    Usuario usu3 = new Usuario(" carlos", "zmiwi@", 10);
    usuarios.add(usu3);
    Usuario usu4 = new Usuario(" ger", "zmiwi@", 10);
    usuarios.add(usu4);

    
    for (Usuario usu : usuarios){
        usu.imprimir();
    }
    
    }
}
