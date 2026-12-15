import java.util.*;

interface FitnesTracker{
    int goal = 10000;
    void track(int steps);
}

interface Music{
    void Play(String musicname);

    default void show(){
        System.out.println("Device ready to play Music");
    }
}

class SmartWatch implements FitnesTracker,Music{
    public void track(int steps){
        if(steps >= goal){
            System.out.println("Goal Achieved Completed"+steps+" Steps");
        }else{
            System.out.println("Remaining steps:"+(goal-steps));
        }
    }

    public void Play(String musicname){
        System.out.println("\nMusic playing:"+musicname);
    }
}

public class InterfaceEx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the music:");
        String mn = sc.nextLine();
        System.out.println("Enter steps:");
        int step = sc.nextInt();

        SmartWatch sw = new SmartWatch();

        sw.track(step);
        sw.show();
        sw.Play(mn);

        sc.close();

    }
}
