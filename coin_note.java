import java.util.*;
public class coin_note{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int paid= sc.nextInt();
        int ticket=sc.nextInt();
        int charge=- paid-ticket;
        System.out.println("charge owed"+charge);
        int[] notes={500,200,100,50,20,10,5,2,1};
        for(int i=0;i<notes.length;i++){
            int count=charge/notes[i];
            if(count>0){
                System.out.println(notes[i]+"X"+count);
    
            }
            charge=charge%notes[i];
        }
    }
}