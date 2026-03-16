public class MadLibs
{
    public static void main (String args[])
    {
	new MadLibs ();
    }


    public MadLibs ()
    {
	String adj = IO.inputString ("Enter an adjective: ");
	String num = IO.inputString ("Enter a number: ");
	String typeofbuilding = IO.inputString ("Enter a type of building: ");
	String food = IO.inputString ("Enter a type of food: ");
	String pluralnoun = IO.inputString ("Enter a plural noun : ");
	String verb = IO.inputString ("Enter a verb: ");
	String adj2 = IO.inputString ("Enter an adjective: ");
	String verbendingining = IO.inputString ("Enter a verb ending in ing: ");
	String verb2 = IO.inputString ("Enter a verb: ");
	String animal = IO.inputString ("Enter an animal: ");
	String adj3 = IO.inputString ("Enter an adjective : ");
	String noun = IO.inputString ("Enter a noun: ");
	String pluralnoun2 = IO.inputString ("Enter a plural noun : ");
	String noun2 = IO.inputString ("Enter a noun : ");
	String occupation = IO.inputString ("Enter an occupation : ");
	String pluralnoun3 = IO.inputString ("Enter a pluralnoun : ");
	System.out.println ("there are a lot of " + adj + " ways to get to school.");
	System.out.println ("Here's a list for the top " + num + " ");
	System.out.println ("The " + typeofbuilding + " bus: Watch out for " + food);
	System.out.println (" stuck under the seats and hold onto your hardcover " + pluralnoun + " in case the driver has to " + verb + " the brakes.");
	System.out.println ("Bicycle: Check the weather, because it's " + adj2 + " to hold an umbrella while " + verbendingining);
	System.out.println ("Walk: Don't stop to " + verb2 + " every " + animal );
	System.out.println ("along the way or you'll be " + adj3 + " for school!");
	System.out.println (" Skate- " + noun + " :Cool, but if the " + occupation + " catches you doing jumps off the school front " + pluralnoun3 + ", you're getting detention" );

    }
}
