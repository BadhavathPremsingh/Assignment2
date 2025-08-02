class Average
{
 public static double  average (double maths,double physics,int chemistry)
{
  double avg_marks=(maths+physics+chemistry)/3;
  return avg_marks;
}
public static void main(String[] args)
{
  System.out.println(average(85,90,88));
}
}