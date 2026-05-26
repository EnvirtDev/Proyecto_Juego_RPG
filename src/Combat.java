import java.util.Scanner;
public class Combat{
    Scanner escanear = new Scanner(System.in);
    String eleccion1= "";
    String eleccion2= "";
    Player player;
    Enemy enemy;

    //Se define como publico Player y Enemy dentro de combat
    public Combat(Player player, Enemy enemy){
        this.player = player;
        this.enemy = enemy;
    }
    //METODOS

    //Metodo pelea, aca se va a aplicar el combate y los turnos. Siempre va a atacar primero el jugador.
    //El jugador puede elejir entre pelear (1.Atacar 2.Curbrirse) o huir
    //Aca puede estar bueno poner un math random para poner un porcentaje de probabilidad de escapar
    public void Fight(){
        //Loop del combate, se pregunta primero si la vida de ambos (jugador y enemigo) es mayor a 0
        // Luego se le da a elejir al jugador lo que prefiere
        int opcion = Eleccion();
        while (player.getVida() > 0 && enemy.getVidaEnemigo() > 0){
        //El jugador huye, termina el combate
        if (opcion == 1){
            System.out.println("Has huido...");
            break;
        //Se desarrolla el combate, Siempre se pregunta antes de cualquier accion si "ambos" tienen mas vida que 0
        } else if (opcion==2){
            System.out.println("Empieza el combate!");
            System.out.println("Selecciona la accion a hacer.");
            System.out.print("  Jugador:"+player.getVida()+"HP.    Enemigo:"+enemy.getVidaEnemigo()+"HP");
            System.out.println("");
            System.out.println("1. Atacar");
            System.out.println("2. Cubrir");
            int seleccionar = escanear.nextInt();
            //Se elije atacar al enemigo, luego del "impacto" el enemigo ataca al instante y se muestra la vida de ambos
            if (seleccionar == 1){
                enemy.setVidaEnemigo(enemy.getVidaEnemigo()-player.getAtaque());
                if(enemy.getVidaEnemigo()> 0){
                    System.out.println("¡IMPACTO!");
                    System.out.println("La vida actual del enemigo es "+enemy.getVidaEnemigo()+"HP");
                }else{
                    System.out.println("¡IMPACTO!");
                    System.out.println("El enemigo a sido derrotado. ¡HAS GANADO!");
                    break;
                }
                System.out.println("");
                System.out.println("Turno del enemigo");
                player.setVida(player.getVida()-enemy.getAtaqueEnemigo());
                if (player.getVida() > 0){
                    System.out.println("¡IMPACTO!");
                    System.out.println("");
                    System.out.println("El impacto fue completo, la vida actual del jugador es "+player.getVida()+"HP");
                }else{
                    System.out.println("¡IMPACTO!");
                    System.out.println("");
                    System.out.println("El enemigo te ha derrotado... Fin de la partida.");
                    break;
                }
            //Se elije defenderse, aca se le resta al enemigo la defensa y el sobrante va como daño al jugador
            //Al final del if se setea la defensa a 0 para que no se vaya acumulando.
            //Ej: el jugador usa 3 turnos para cubrirse, en ese caso estaria cubriendose 45 PDD (Puntos de Daño) por lo cual no le afectaria ningun daño
            } else if (seleccionar==2){
                player.setDefensa(15);
                int impactoRecibido= enemy.getAtaqueEnemigo() - player.getDefensa();
                if(impactoRecibido < 0){
                    impactoRecibido = 0;
                    }
                System.out.println("El jugador se esta cubriendo");
                System.out.println("");
                player.setVida(player.getVida() - impactoRecibido);
                if (player.getVida()> 0){
                    System.out.println("¡IMPACTO!");
                    System.out.println("");
                    System.out.println("El impacto no fue completo, la vida actual del jugador es "+player.getVida()+"HP");
                }else{
                    System.out.println("¡IMPACTO!");
                    System.out.println("");
                    System.out.println("El enemigo te ha derrotado... Fin de la partida.");
                    System.out.println("");
                    break;
                }
                player.setDefensa(0);
            }

        } else{
            System.err.println("Comando incorrecto, intentelo nuevamente.");
        }
        }
    }
    //Decide si el jugador planea luchar o escapar
    public int Eleccion(){
        System.out.println("¿Que deseas hacer?");
        eleccion1= "1. Huir...";
        System.out.println(eleccion1);
        eleccion2= "2. Luchar...";
        System.out.println(eleccion2);
        int elejir = escanear.nextInt();
        return elejir;
    }
}
