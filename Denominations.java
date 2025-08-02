class Denominations
{
 public static void denomination(int amount)
 {
  System.out.println("Amounts in 1000's is:"+amount/1000);
  amount%=1000;
  System.out.println("Amounts in 500's is:"+amount/500);
   System.out.println("Remaining Amount is:"+amount%500);
} 
public static void main(String[] args)
{
  denomination(3700);
}
}