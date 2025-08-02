class TimeConverter
{
  public static void convertTime(int seconds)
  {
   int hour=seconds/3600;
   System.out.println(hour);
   int remaining_sec=seconds%3600;
   int minutes=remaining_sec/60;
   System.out.println(minutes);
   remaining_sec%=60;
   System.out.println(remaining_sec);
  }
  public static void main(String[] args)
  {
    convertTime(3672);
}
}
  