import java.util.Scanner;
public class Player {
    Scanner escanear = new Scanner(System.in);
    private int vida = 100;
    private int ataque = 30;
    private int defensa;
    private int cura = 30;

    // CONSTRUCTORES
    public Player(int vida, int ataque, int defensa, int cura){
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.cura = cura;
    }
    // METODOS
    
    //Getter and Setter
    public int getVida(){
        return vida;
    }
    public void setVida(int vida){
        this.vida = vida;
    }
    public int getCura(){
        return cura;
    }
    public void setCura(int cura){
        this.cura = cura;
    }
    public int getAtaque(){
        return ataque;
    }
    public void setAtaque(int ataque){
        this.ataque = ataque;
    }
    public int getDefensa(){
        return defensa;
    }
    public void setDefensa(int defensa){
        this.defensa = defensa;
    }
    // Metodo para aplicar curacion al personaje, solo puede curarse hasta el tope de vida.
    // Si tiene toda la vida no se le permite curarse
    public void Curarse(){
        if (vida == 100){
            System.out.println("Accion rechazada, el personaje ya tiene toda su vida!");
        } else if(vida >100){
            vida =vida+cura;
        }
    }
}
