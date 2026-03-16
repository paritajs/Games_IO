public class Grade9Math_Formulas
{
    public static void main (String args[])
    {
	new Grade9Math_Formulas ();
    }


    public Grade9Math_Formulas ()
    {
	System.out.println ("* * * * * * Rectangle Area * * * * * ");
	double length = IO.inputDouble ("Enter the length: ");
	double width = IO.inputDouble ("Enter the width: ");
	double area = length * width;
	System.out.println ("The area of the rectangle is " + area);
	System.out.println ("* * * * * * Rectangle Perimeter * * * * * ");
	double perimeter = 2 * (length + width);
	System.out.println ("The perimeter of the rectangle is " + perimeter);
	
	System.out.println ("* * * * * * Circle Area * * * * * ");
	double radius = IO.inputDouble ("Enter the radius: ");
	double circlearea = Math.PI * Math. pow (radius, 2);
	System.out.println ("The area of the circle is " + circlearea);
	System.out.println ("* * * * * * Circle circumference * * * * * ");
	double circlecircumference = 2 * Math.PI * radius;
	System.out.println ("The circumference of the circle is " + circlecircumference);
	
	System.out.println ("* * * * * * Trapezoid Area * * * * * ");
	double sideA = IO.inputDouble ("Enter side A: ");
	double sideB = IO.inputDouble ("Enter side B: ");
	double sideC = IO.inputDouble ("Enter side C: ");
	double sideD = IO.inputDouble ("Enter side D: ");
	double H = IO.inputDouble ("Enter Height: ");
	double TrapezoidArea = ((sideA + sideB)*H)/2;
	System.out.println ("The area of the trapezoid is " + TrapezoidArea);
	System.out.println ("* * * * * * Trapezoid Perimeter * * * * * ");
	double TrapezoidPerimeter = (sideA + sideB + sideC + sideD);
	
	System.out.println ("* * * * * * Cone Area * * * * * ");
	double R = IO.inputDouble ("Enter Radius: ");
	double Height = IO.inputDouble ("Enter Height: ");
	double ConeArea = Math.PI*R*(R + Math.sqrt(Height*Height+R*R));
	System.out.println ("The area of the cone is " + ConeArea);
	 
	System.out.println ("* * * * * * Cone Volume * * * * * ");
	double R2 = IO.inputDouble ("Enter Radius: ");
	double Height2 = IO.inputDouble ("Enter Height: ");
	double ConeVolume = Math.PI*R2*R2 *(Height2/3);
	System.out.println ("The volume of the cone is " + ConeVolume);
	
	
	
	
	
       
    }
}
