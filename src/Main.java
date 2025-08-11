
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[][] values = {{8, 2, 5}, {5, 5, 3}, {7, 7, 2}, {8, 9, 10}, {7, 4, 3}, {7, 8, 9}};
        String[] months={"Jan","Feb","Mar","Apr","May","Jun"};
        String[] rooms={"Bathroom","Kitchen","Garden"};

        System.out.println("---------------------");
        System.out.println("Home Makeover Report");
        System.out.println("---------------------");
//loop to display
        for(int t=0;t< rooms.length;t++)
        {
            System.out.print("\t\t"+rooms[t]);
        }
        System.out.println();
        //nested loop for home makeover
        for (int i = 0; i < values.length ; i++)
        {
            System.out.print(months[i]);
            for (int j = 0; j < values[i].length ; j++)
            {
                System.out.print("\t\t\t"+ values[i][j]);
            }
            System.out.println();}
        System.out.println("------------");
        System.out.println("MONTHLY TOTALS");
        System.out.println("--------------");
//for loop and if statement
        for(int i=0;i<months.length;i++)

        {
          int  totals = values[i][0]+values[i][1]+values[i][2];
            System.out.print(months[i]+"\t\t\t"+totals);
            if(totals>=15)
            {
                System.out.print("   ***");
            }
            System.out.println();
        }
    }
}
