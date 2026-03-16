public class Magic8Ball
{
 public static void main (String args[])
 {
 new Magic8Ball ();
 }
 public Magic8Ball ()
 {
 IO.printSlow ("Introducing....");
IO.printSlow (" T H E M A G I C 8 B A L L ", 15);
System.out.println ();
System.out.println ("Ask a yes or no question and the Magic 8 Ball will answer.");
System.out.println ();
String ques = IO.inputString ("Your question? ");
System.out.println ();
IO.printSlow ("The Magic 8 Ball says:", 5);
int num = (int) ((Math.random () * 16) + 1);
if (num == 1)
 System.out.println ("\tOutlook not so good");
else if (num == 2)
 System.out.println ("\tDon't count on it");
else if (num == 3)
 System.out.println ("\tMy sources say no");
 else if (num == 4)
 System.out.println ("\tWithout a Doubt");
  else if (num == 5)
 System.out.println ("\tReply Hazy, try again");
  else if (num == 6)
 System.out.println ("\tIt is certain");
  else if (num == 7)
 System.out.println ("\tAs I see it yes");
  else if (num == 8)
 System.out.println ("\tMost Likely");
  else if (num == 9)
 System.out.println ("\tYou may rely on it");
  else if (num == 10)
 System.out.println ("\tCannot predict now");
  else if (num == 11)
 System.out.println ("\tOutlook good");
  else if (num == 12)
 System.out.println ("\tBetter not tell you now");
  else if (num == 13)
 System.out.println ("\tVery doubtful");
  else if (num == 14)
 System.out.println ("\tYes definately");
  else if (num == 15)
 System.out.println ("\tConcentrate and ask again");
  else if (num == 16)
 System.out.println ("\tMy Reply is no");
 
 }
}
