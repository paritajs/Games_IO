public class Game1
{
    public static void main (String args[])
    {
	new Game1 ();
    }


    public Game1 ()
    {
	char again = 'y';
	while (again == 'y')
	{
	    int num1 = (int) (Math.random () * 10) + 1;
	    int ans1 = IO.inputInt ("Guess the number (1-10): ");
	    while (num1 != ans1)
	    {
		System.out.println ("Nope. Try again.");
		ans1 = IO.inputInt ("Guess the number (1-10): ");
	    }
	    System.out.println ("Right! Good job.");
	    System.out.println ();
	    again = IO.inputChar ("End? (n/y)");
	}
    }
}
