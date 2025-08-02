class PerimeterRectangle
{
 public static int periRect(int length,int breadth)
 {
  int perimeter=2*(length+breadth);
  return perimeter;
 }
public static void main(String[] args)
{
  System.out.println(periRect(5,3));
}
}