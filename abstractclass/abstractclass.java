abstract class A
{
    void adi()

    {
        for (int i = 0; i < 5; i++) {
            System.out.println("ad0" + i);
        }
    }
    abstract void ad();
}
class B extends A{
    void ad()
    {
        for (int i = 0; i < 5; i++) {
            System.out.println("adi" + i);
        }
    }
}
class C extends A{
    void ad()
    {
        for(int i=0;i<6;i++)
        {
            System.out.println(i+"l");
        }
    }
}
class Main
{
    public static void main(String[] args)
    {
        B obj=new B();

        obj.ad();
        obj.adi();
        obj.ad();

    }
}
