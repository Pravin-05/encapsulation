class Demo implements Cloneable
{
int a;
int b;

 public Demo(int a,int b)
{
this.a=a;
this.b=b;
}
public Object clone() throws CloneNotSupportedException
{
return super.clone();
}

}

class test
{
public static void main(String args[]) throws CloneNotSupportedException
{
Demo d1=new Demo(10,20);
Demo d2=(Demo) d1.clone();
System.out.println(d1.a);
System.out.println(d2.b);


}
}