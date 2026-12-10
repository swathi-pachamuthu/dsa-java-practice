import java.util.*;
class Pascalstriangle{
    public static int pascalTriangleI(int r, int c) {
       int n=r-1;
       int m=c-1;
       int res=1;
       for(int i=0;i<m;i++)
       {
        res=res*(n-i);
        res=res/(i+1);

       }
        return res;


    }
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        System.out.println(pascalTriangleI(r,c));
        
    }
}