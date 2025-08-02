class PerimeterTriangle
{
 public static int periTri(int side1,int side2,int side3)
 {
  int perimeter=side1+side2+side3;
  return perimeter;
 }
public static void main(String[] args)
{ 
  System.out.println(periTri(5,6,7));
}
}  