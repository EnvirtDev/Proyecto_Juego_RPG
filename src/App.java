import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Player player = new Player(100, 30, 25, 30);
        Enemy enemy = new Enemy(80, 35);
        Combat combat = new Combat(player, enemy);
        Scanner escanear = new Scanner(System.in);
        System.out.println("Bienvenido al juego, seleccione una opción:");
        System.out.println("1. Jugar");
        System.out.println("2. Salir");
        System.out.println("Seleccion:");
        int opcion = escanear.nextInt();

        //Espera la respuesta del usuario.
        if (opcion == 1) {
            System.out.println("Has seleccionado jugar.");
            Decidir(player, enemy, combat);
        } else if (opcion == 2) {
            System.out.println("Has seleccionado salir.");
        } else {
            System.out.println("Opción no válida.");
        }
        
        escanear.close();
    }
    //METODOS

    //Metodo Decidir, aca se trata de generar un loop en el que el usuario tiene 3 opciones a elegir 
    //1. Al avanzar el jugador tiene un 50 - 50 de encontrar un cofre (Sin importancia hasta ahora) o un Enemigo
    //2. Al curarse el jugador recupera 30HP, sin embargo si el jugador ya tiene la vida al maximo no se le va a añadir mas
    //3. Al salir finaliza el loop y se termina el programa
    public static void Decidir(Player player, Enemy enemy, Combat combat){
        // Se usa el While para generar el loop hasta que el jugador elija salir
        while (true) {
            
            Scanner escanear = new Scanner(System.in);
            System.out.println("El jugador se adentra mas a la mazomorra, ¿qué desea hacer?");
            System.out.println("1. Avanzar");
            System.out.println("2. Curarse");
            System.out.println("3. Salir"); int decidir = escanear.nextInt();

            if (decidir == 1){
                int evento = Escenario();
                if (evento == 1){
                    enemy.setVidaEnemigo(80);
                    //Llama al metodo Fight de la clase Combat
                    combat.Fight();
            
                } else{
                    System.out.println("Puedes curarte o seguir avanzando...");
                    //Simula que se encontro el cofre y vuelve a repetir el inicio del metodo 1. Avanzar | 2. Curarse | 3. Salir
                    continue;
                }
                System.out.println("El jugador se adentra mas en la mazmorra...");
                //Al terminar este evento se vuevlve a ejecutar el Escenario para ver que habitacion es la que sigue
                Escenario();
            } else if(decidir == 2){
                //Se cura al jugador
                System.out.println("El jugador se esta curando...");
                System.out.println("");
                //Si la vida del jugador es menor a 100 aplicar curacion
                if(player.getVida() <100){
                    player.setVida(player.getVida()+player.getCura());
                    //Si la vida del jugador es mayor a 100 se setea la vida del jugador a 100 (en caso de que se cure teniendo 99HP por ej)
                    if (player.getVida() > 100){
                        player.setVida(100);
                    }
                }
                System.out.println("La vida actual del jugador es "+player.getVida()+"HP");
                continue;
            } else if(decidir == 3){
                System.out.println("Fin de la partida...");
                //Se termina la partida
                break;
            }

        }
            
        }
    public static int Escenario(){
        // Se utiliza math random para poder tener a eleccion entre el numero 1 y 2
        int evento = (int)(Math.random() * 2) + 1;
        //Si sale 1 se genera el evento de combate
        if (evento == 1){
            System.out.println("¡Un enemigo a aparecido!");
            //Si sale 2 se encuentra un cofre
        } else{
            System.out.println("Se encontro un cofre!");
        }
        //Se duvuelve el valor de evento
        return evento;
    }

}
