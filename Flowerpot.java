public class Flowerpot
{
 public static void main (String args[])
 {
 new Flowerpot () ;
 }
 public Flowerpot ()
 {
 int numPots = IO.inputInt ("Enter number of pots: ");
 int numVeryBig = numPots / 9 ;
 numPots = numPots % 9 ;
 int numBig = numPots / 4 ;
 int numSmall = numPots % 4;
 System.out.println ("Very Big Pots:" + numVeryBig) ;
 System.out.println ("Big Pots:" + numBig) ;
 System.out.println ("Small Pots:" + numSmall) ;
 double total = numSmall + numBig + numVeryBig ;
 System.out.println ("Total:" + total) ;
 }
}
