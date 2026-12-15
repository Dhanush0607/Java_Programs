
import java.util.Scanner;

interface FitnessTracker{
    int daily_steps = 10000;
    void tracksteps(int steps);
}

interface Musicplayer{
    void PlayMusic(String songname);

    default void showstatus(){
        System.out.println("\n Device ready to play media");
    }
}

class SmartWatch implements FitnessTracker,Musicplayer{
    public void tracksteps(int steps){
        if(steps >= daily_steps){
            System.out.printf("Goal achieved completed %d steps",steps);
        }else{
            System.out.println("\n Remaining Steps:"+(daily_steps-steps));
        }
    }
    public void PlayMusic(String songname){
        System.out.println("Playing:"+songname);
    }
}


public class ExInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SmartWatch sw = new SmartWatch();
        System.out.println("ENter music to play:");
        String song = sc.nextLine();
        System.out.println("ENter the steps:");
        int st = sc.nextInt();

        sw.tracksteps(st);
        sw.showstatus();
        sw.PlayMusic(song);

        sc.close();
    }
}
