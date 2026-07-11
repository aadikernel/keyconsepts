class A
{
  int a;
  String st;

  A()//default

  {
     a=0;
     st="aadi";

  }
  A(int b,String d)
  {
    this.a=b;
    this.st=d;
  }
  void print()
  {
    System.out.println(a+st);

  }

}
class Main
{
  public static void main(String[]args)
  {
    A obj=new A(2,"ad");
    obj.print();

  }
}
