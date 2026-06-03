import ListaEnlazada.ListaEnlazada;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ListaEnlazada miListaPokemon = new ListaEnlazada();

        miListaPokemon.insertarAlInicio("Pikachu", "Trueno","Kanto",100,100,100);
        miListaPokemon.insertarAlInicio("Charizard", "Charizard","Kanto",100,100,100);
        miListaPokemon.insertarAlInicio("Chikorita", "Planta","Kanto",100,100,100);

        System.out.println(miListaPokemon.buscar("Pikachu"));
        System.out.println(miListaPokemon.buscar("Carlos"));
     }
}