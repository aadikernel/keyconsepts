class Bank
{
    private int bal;
    private double am;
    Bank(int a,double b)
    {
        this.bal=a;
        this.am=b;

    }
    int total;
    void deposit(int a)
    {
        bal+=a;
        System.out.print(bal);
    }
}
class Main
{
    public static void main(String[]args)
    {



        Bank obj=new Bank(1000,4);

        obj.deposit(20);

    }
}