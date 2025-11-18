import java.util.LinkedList;

public class listaencadeada {
    public static void main(String[] args) {
        
        LinkedList<String> lista = new LinkedList<String>();
        lista.add("uno");
        lista.add("ferrari");
        lista.add("gol");
        lista.add("Voiage");
        lista.add(1, "mclareen"); 
        lista.addFirst("golf");
        lista.addLast("fiat");
        System.out.println(lista);
        String elemento = lista.get(1); 
        System.out.println(elemento);
    }
}