import java.util.*;
abstract class Player
{
    String name;
    int matches_played;
    int runs_scored;

    Player(String name, int matches_played, int runs_scored)
    {
        this.name = name;
        this.matches_played = matches_played;
        this.runs_scored = runs_scored;
    }

    public Player() {
        
    }

    void print()
    {
        System.out.print(name  + " has played " + matches_played + " matches and has scored " + runs_scored + " runs for rcb ");
    }
}

class Batsman extends Player
{
    int centuries;
    int half_centuries;
    Batsman(){
        super();
    }
    Batsman(String name, int matches_played, int runs_scored, int centuries, int half_centuries)
    {
        super(name, matches_played, runs_scored);
        this.centuries = centuries;
        this.half_centuries = half_centuries;
    }

    void update()
    {
        System.out.println("Enter the number who made a century today like 1 for faf 2 for kohli and 3 for maxwell:-");
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        if(n == 1 )
        {
            int a=1 ;
            System.out.println("The total number of centuries Faf du Plessis has scored is "+a);
        }
        else if (n== 2)
        {
            int a= 2;
            System.out.println("The total number of centuries Virat Kohli has scored is "+a);

        }
        else if (n==3)
        {
            int a= 0;
            System.out.println("The total number of centuries Glenn Maxwell has scored  is "+a);

        }
        else{
            System.out.println("Please enter valid input  ");
        }
    }

    void update2()
    {
        System.out.println("Enter the number to update who made a half century today like 1 for faf 2 for kohli and 3 for maxwell:-");
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        if(n == 1 )
        {
            int a= 5;
            System.out.println("The total number of half centuries Faf du Plessis has scored is "+a);
        }
        else if (n== 2)
        {
            int a= 5;
            System.out.println("The total number of half centuries Virat Kohli has scored is "+a);

        }
        else if (n==3)
        {
            int a= 2;
            System.out.println("The total number of half centuries Glenn Maxwell has scored is "+a);

        }
        else{
            System.out.println("Please enter valid input ");
        }
    }
    void print()
    {
        super.print();
        System.out.print(" He has made " + centuries +  " centuries and " + half_centuries + " half centuries.");
    }
}
class Bowler extends Player
{
    int wickets;
    int fivewickets;
    Bowler(){}
    Bowler(String name, int matches_played, int runs_scored, int wickets, int fivewickets)
    {
        super(name, matches_played, runs_scored);
        this.wickets= wickets;
        this.fivewickets = fivewickets;
    }
    void wickets_taken()
    {
        System.out.println("Enter the bowler who took wickets today like 1 for siraj 2 for harshal 3 for hasaranga");
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        if(n == 1 )
        {
            System.out.println("Enter the number of wickets taken by siraj");
            Scanner ab=new Scanner(System.in);
            int w = ab.nextInt();
            int a= 24+w;
            System.out.println("The total number of wickets taken by siraj are "+a);
        }
        else if (n== 2)
        {
            System.out.println("Enter the number of wickets taken by harshal");
            Scanner bc=new Scanner(System.in);
            int w= bc.nextInt();
            int a= 23+w;
            System.out.println("The total number of wickets by harshal are "+a);
        }
        else if (n==3)
        {
            System.out.println("Enter the number of wickets taken by hasaranga");
            Scanner ac=new Scanner(System.in);
            int w= ac.nextInt();
            int a=15 +w;
            System.out.println("The total number of wickets taken by hasaranga are "+a);
        }
        else{
            System.out.println("Please enter valid input");
        }
    }
    void print()
    {
        super.print();
        System.out.print(" He has taken " + wickets + " wickets and has " + fivewickets + " 5 wicket haul or hauls");
    }
}
class wicket_keeper extends Player
{
    int catches;
    int stumps;
    wicket_keeper(String name, int matches_played, int runs_scored, int catches, int stumps)
    {
        super(name, matches_played, runs_scored);
        this.catches = catches;
        this.stumps = stumps;
    }
    void caught()
    {
        System.out.println("Enter the number of catches taken by Dinesh Karthik in the match");
        Scanner sc = new Scanner(System.in);
        int ct = sc.nextInt();
        int total= 20+ct;
        System.out.println("Dinesh Karthik has  " + total + " catches now.");
    }
    void Stump()
    {
        System.out.println("Enter the number of Stumps by Dinesh Karthik in the match");
        Scanner sc = new Scanner(System.in);
        int st = sc.nextInt();
        int ttl= 5+st;
        System.out.println("Dinesh Karthik has  " + ttl + " stumps now.");
    }
    void print()
    {
        super.print();
        System.out.print(" He has " + catches + " catches and " + stumps + " stumpings till now.");
    }
}
public class RCB
{
    public static void main(String [] args)
    {
        Player cricketer[] = new Player[11];
        cricketer[0] = new Batsman("Faf du Plessis", 14, 730, 1,5 );
        cricketer[1] = new wicket_keeper("Dinesh Karthik", 13, 140, 20, 5);
        cricketer[2] = new Batsman("Virat Kohli", 14, 639, 2, 5);
        cricketer[3] = new Batsman("Glenn Maxwell", 13, 400, 0, 2);
        cricketer[4] = new Batsman("Mahipal Lomror", 12, 135, 0, 1);
        cricketer[5] = new Batsman("Michael Bracewell", 12, 238, 0, 2);
        cricketer[6] = new Batsman("Anuj Rawat", 12, 330, 1, 2);
        cricketer[7] = new Bowler("David Willey", 13, 35, 17, 1);
        cricketer[8] = new Bowler("Wanindu Hasaranga", 14, 33, 15, 0);
        cricketer[9] = new Bowler("Harshal Patel", 14, 66, 23, 1);
        cricketer[10] = new Bowler("Siraj", 14, 97, 24, 1);
        Batsman obj= new Batsman();
        obj.update();
        obj.update2();
        Bowler obj2= new Bowler();
        obj2.wickets_taken();
        wicket_keeper obj1= new wicket_keeper("Anuj Rawat", 12, 330, 1, 2);
        obj1.caught();
        obj1.Stump();
        for (int i = 0; i < cricketer.length; i++)
        {
            cricketer[i].print();
            System.out.println();
        }
    }
}
