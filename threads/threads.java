class A extends Thread
{
    void adi()

    {
        for (int i = 0; i < 6; i++) {
            System.out.println("asd" + i);
        }
    }

}
class B extends Thread
{
    void aa()

    {
        for (int i = 0; i < 7; i++) {
            System.out.println("a" + i);

        }
    }
}
class Main
{
    public static void main(String[]args)
    {
        A obj=new A();
        B obj1=new B();
        obj.adi();
        obj1.aa();
    }
}