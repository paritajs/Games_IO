public class EggCartons

{
    public static void main (String args[])
    {
	new EggCartons ();
    }


    public EggCartons ()
    {
	int numEggs = IO.inputInt ("Enter number of eggs: ");
	int crates = numEggs / 180;
	numEggs = numEggs % 180;
	int cartons = numEggs / 12;
	numEggs = numEggs % 12;
	System.out.println ("That is " + crates + "crate(s), " + cartons + " carton(s), and " + numEggs + "egg(s) leftover.");
    }
}


