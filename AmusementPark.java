public class AmusementPark
{
    public static void main (String args[])
    {
	new AmusementPark ();
    }


    
    public AmusementPark ()
    {

	System.out.println ("Welcome to the AmusementPark!!!\n");
	System.out.println ("Here you are here to have fun and enjoy your evening with your family and/or friends.");
	System.out.println ("There are games to play, prizes to win, food to eat and many more things to light up your evening!\n");
	System.out.println ("Make sure to keep an eye on those sneaky children and don't forget to have fun!!!.\n");
	System.out.println ("OH NO!!! I told you to listen to me!! Now... you have lost your child!\n");
    }


    public void RollerCoaster ()
    {

	System.out.println ("You have found the roller coaster! It will be a mindblowing experience!  \n");
	System.out.println ("You will turn and twist and have the time of your life!.");
	System.out.println ("But... Unfortunately only people over 6'7 can go on this, Your child is not here!.\n");
	System.out.println ("Where would you like to go next?");
	System.out.println ("(a) Photobooth");
	System.out.println ("(b) TeacupsRide");
	System.out.println ("(c) BumperCars");
	char choice = IO.inputChar ("\nYour choice? (a/b/c) ");
	System.out.println ();
	if (choice == 'a')
	    Photobooth ();
	else if (choice == 'b')
	    TeacupsRide ();
	else
	    BumperCars ();
    }


    public void Photobooth ()
    {
	System.out.println ("You are at the photobooth!!  \n");
	System.out.println ("Here.. you can take the cutest pictures and use the props provided as well!.");
	System.out.println ("But... your child hated photos! He is not here.\n");
    }


    public void TeacupsRide ()
    {
	System.out.println ("These are the teacups! A very famous and fun ride!  \n");
	System.out.println ("Who doesn't love the teacups, they're for everyone to enjoy!!.");
	System.out.println ("But... Unfortunately, Your child is not here!.\n");
    }


    public void BumperCars ()
    {
	System.out.println ("You have found the bumper cars! Show off your driving skills and win the game!  \n");
	System.out.println ("Make sure to have fun and keep the bumping going! !!.");
	System.out.println ("Your child was scared of these! He is not here!.\n");
    }


    public void FerrisWheel ()
    {
	System.out.println ("You're at the one and only! THE FERRIS WHEEL! A very famous and fun ride!  \n");
	System.out.println ("This one is to calm you down! It goes high but the view is super beautiful and totally worth it!!!.");
	System.out.println ("Your child hates heights! He is not here.\n");
    }


    public void FoodStand ()
    {
	System.out.println ("You have arrived at everyone's favourite section!  \n");
	System.out.println ("There are so many tasty foods to ty out, they are all super delicious!!!.");
	System.out.println ("YOU HAVE FOUND YOUR CHILD!!!!!!!!!!!!!!!!!!!!.\n");
    }


    public void WaterRides ()
    {
	System.out.println ("Get splashed! \n");
	System.out.println ("The more wet you get, the more fun you have!.");
	System.out.println ("Your child is not here.\n");
    }


    public void Carousel ()
    {
	System.out.println ("The... CAROUSEL!!!   \n");
	System.out.println ("Get on this soothing and relaxing ride to have so much fun!!!.");
	System.out.println ("Once again... Your child is not here.\n");

    }
}


