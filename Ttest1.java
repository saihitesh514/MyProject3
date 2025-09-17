// understanding multiple inheritance through interfaces

interface inter1
{
   public void Sum(int x, int y);
}

interface inter2
{
   public void Sub(int x, int y);
}


class myclass implements inter1,inter2 
{
    public void Sum(int x, int y)
    {
        System.out.println("Sum = " + (x+y));
    }
    
    public void Sub(int x, int y)
    {
        System.out.println("Subtraction = " + (x-y));
    }
}

class Ttest1
{
    public static void main(String args [])
    {
        myclass obj = new myclass();
        
        obj.Sum(10,30);
        obj.Sub(30,10);
    }
}

