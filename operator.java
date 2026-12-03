class Operator{
    public static void main(String args[])
    {
        System.out.println("assignment operator");
        int a =  25;
        System.out.println("A="+a);
        
        System.out.println("arithmetic  operator"); 
        int b=5;
        int c=10;
        System.out.println(b+c);

        System.out.println("relational operator");
        int d=10;
        int e=20;
        System.out.println("d==e");
        System.out.println("d!=e");
        System.out.println("d>e");

        System.out.println("logical operator");
        System.out.println((20>=10)&&(20<=30));
        System.out.println((10>=20)||(20<=10));
        System.out.println(!(20>=10)&&(20<=30));
    }
}