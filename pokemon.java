public class pokemon
{
    public static void main (String args[])
    {
	new pokemon ();
    }


    public pokemon ()
    {
	char again = 'y';
	while (again == 'y')
	{
	    System.out.println ("A Pikachu and a Bulbasaur meet on a field!");
	    int pikaHP = 40;
	    int bulbaHP = 40;
	    //the loop for one game
	    while (pikaHP >= 0 && bulbaHP >= 0)
	    {
		//the HP update
		if (pikaHP != 40 || bulbaHP != 40)
		    IO.printSlow ("***** The battle continues.... *****");
		System.out.println (" Pikachu's HP:\t\t" + pikaHP);
		System.out.println (" Bulbasaur's HP:\t" + bulbaHP);
		System.out.println ("");
		//let Bublasaur choose an attack
		System.out.print ("What attack did does the Bulbasaur choose?");
		System.out.println ("(1) Seed Bomb");
		System.out.println ("(2) Sludge Bomb");
		System.out.println ("(3) Power Whip");
		int choice = IO.inputInt ("Bublasaur's attack? ");
		//pikachu responds
		int rand = (int) (Math.random () * 3) + 1;
		if (rand == 1)
		    System.out.println ("Pikachu responds with a Electro Ball");
		else if (rand == 2)
		    System.out.println ("Pikachu responds with a Thunder Shock");
		if (rand == 3)
		    System.out.println ("Pikachu responds with a Electro Ball");
		//calculate the winner
		System.out.println ("");
		int winner = (int) (Math.random () * 2) + 1;
		int pts = (int) (Math.random () * 15) + 5;
		if (winner == 1)
		{
		    System.out.println ("Pikachu wins. ");
		    bulbaHP = bulbaHP - pts;
		}
		else
		{
		    System.out.println ("Bulbasaur wins. ");
		    pikaHP = pikaHP - pts;
		}
		System.out.println ("");
	    }
	    //the battle is over, print the winner
	    System.out.println ("");
	    IO.printSlow ("***** The battle is over!!! *****");
	    System.out.println ("");
	    if (pikaHP < 0)
	    {
		System.out.println ("Pikachu has lost the battle!");
		System.out.println ("bulbasaur wins the battle!");
	    }
	    else
	    {
		System.out.println ("bulbasaur has lost the battle!");
		System.out.println ("Pikachu wins the battle!");
	    }
	    System.out.println ("");
	    //ask the user to play again
	    int playAgain = IO.inputInt ("Play again? (y = yes, 0 = no)");
	}
    }
}
