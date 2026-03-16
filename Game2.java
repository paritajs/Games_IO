public class Game2
{
    public static void main (String args[])
    {
	new Game2 ();
    }


    public Game2 ()
    {
	System.out.println ("Magic 8 Ball\n");
	int num2 = (int) (Math.random () * 10) + 1;
	String ques = IO.inputString ("Enter a yes or no question: ");
	System.out.println ("\nThe Magic 8 Ball has considered your question.");
	System.out.println ("Here is its response:");
	if (num2 == 1)
	    System.out.println ("  outlook not so good");
	else if (num2 == 2)
	    System.out.println ("  don't count on it");
	else if (num2 == 3)
	    System.out.println ("  my sources say no");
	else if (num2 == 4)
	    System.out.println ("  without a doubt");
	else if (num2 == 5)
	    System.out.println ("  reply hazy, try again");
	else if (num2 == 6)
	    System.out.println ("  it is certain");
	else if (num2 == 7)
	    System.out.println ("  my reply is no");
	else if (num2 == 8)
	    System.out.println ("  as I see it yes");
	else if (num2 == 9)
	    System.out.println ("  most likely");
	else if (num2 == 10)
	    System.out.println ("  you may rely on it");
	else if (num2 == 11)
	    System.out.println ("  cannot predict now");
	else if (num2 == 12)
	    System.out.println ("  outlook good");
	else if (num2 == 13)
	    System.out.println ("  better not tell you now");
	else if (num2 == 14)
	    System.out.println ("  very doubtful");
	else if (num2 == 15)
	    System.out.println ("  yes definitely");
	else
	    System.out.println ("  concentrate and ask again");
	System.out.println ();
	System.out.println ("Thank you. Have a nice day.");
    }
}
