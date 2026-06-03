package ListaEnlazada;

public class NodoLista {
    // Atributos
    private String nombre;
    private String tipo;
    private String region;
    private double vida;
    private double ataque;
    private double defensa;
    private NodoLista siguiente;

    // Metodos

    public NodoLista(String nombre, String tipo, String region, double vida, double ataque, double defensa) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.region = region;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        siguiente = null;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getRegion() {
        return region;
    }

    public double getVida() {
        return vida;
    }

    public double getAtaque() {
        return ataque;
    }

    public double getDefensa() {
        return defensa;
    }

    public NodoLista getSiguiente() {
        return siguiente;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public void setVida(double vida) {
        this.vida = vida;
    }

    public void setAtaque(double ataque) {
        this.ataque = ataque;
    }

    public void setDefensa(double defensa) {
        this.defensa = defensa;
    }

    public void setSiguiente(NodoLista siguiente) {
        this.siguiente = siguiente;
    }

    @Override
    public String toString() {
        return "Pokémon {" +
                "Nombre: '" + nombre + '\'' +
                ", Tipo: '" + tipo + '\'' +
                ", Región: '" + region + '\'' +
                ", PS: " + vida +
                ", ATK: " + ataque +
                ", DEF: " + defensa +
                '}';
    }
}
