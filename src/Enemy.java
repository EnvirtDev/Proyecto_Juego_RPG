public class Enemy {
    private int vida_Enemigo = 100;
    private int ataque_Enemigo = 35;
    
    //CONSTRUCTORES
    public Enemy(int vida_Enemigo, int ataque_Enemigo){
        this.vida_Enemigo = vida_Enemigo;
        this.ataque_Enemigo = ataque_Enemigo;
    }
    //METODOS
    //GETTER & SETTER
    public int getVidaEnemigo(){
        return vida_Enemigo;
    }
    public void setVidaEnemigo(int vida_Enemigo){
        this.vida_Enemigo = vida_Enemigo;
    }
        public int getAtaqueEnemigo(){
        return ataque_Enemigo;
    }
    public void setAtaqueEnemigo(int ataque_Enemigo){
        this.ataque_Enemigo = ataque_Enemigo;
    }
}
