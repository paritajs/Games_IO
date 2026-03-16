//Name: Paritaj 
//Date:
//Purpose:

public class RPG
{
    public static void main(String args[])
    {
	new RPG ();
    }


    public RPG ()
    {
	introduction ();
    }


    public void introduction ()
    {
	System.out.println ("Hi!! Welcome to Glam & Glow!!");
	   System.out.println ("Here, you can glam up howeveryou like and build your own beautiful character! ");
	task1 ();
    }


    public void task1 ()
    {
	System.out.println ("\nThis is the task one.");
	char die = IO.inputChar ("Did you die? (y/n) ");
	if (die == 'y')
	{
	    System.out.println ("Try task one again. ");
	    task1 ();
	}
	else
	{
	    System.out.println ("Good job. You move on. ");
	    task2 ();
	}
    }


    public void task2 ()
    {
	System.out.println ("\nThis is the task two.");
	char die = IO.inputChar ("Did you die? (y/n) ");
	if (die == 'y')
	{
	    System.out.println ("Try task two again. ");
	    task2 ();
	}
	else
	{
	    System.out.println ("Good job. You move on. ");
	    task3 ();
	}
    }


    public void task3 ()
    {
	System.out.println ("\nThis is the task three.");
	char die = IO.inputChar ("Did you die? (y/n) ");
	if (die == 'y')
	{
	    System.out.println ("Try task one again. ");
	    task3 ();
	}
	else
	{
	    System.out.println ("Good job. You move on. ");
	    conclusion ();
	}
    }


    public void conclusion ()
    {
	System.out.println ("\nYou have won the entire game. Well done.");
    }
}
