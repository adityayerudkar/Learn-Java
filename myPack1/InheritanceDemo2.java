package myPack1;

class Base
{
	int i;
	int j;
	void input(int i, int j)
	{
		this.i =i;
		this.j=j;
	}
	void display()
	{
		System.out.println("i= "+i+" "+"j="+j);
	}
}
class Derived extends Base
{
	int k;
	void input(int k)
	{
		this.k =k;
	}
	void display()
	{
		super.display();//invoke Base class display
		System.out.println("k="+k);
	}
}

public class InheritanceDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Base b = new Base();
		b.input(10,20);
		b.display();//i=10 j=20
		Derived d = new Derived();
		d.input(30, 40);
		d.display();//i=0 j=0 
		d.input(50);//d.k=50
		d.display();//i=30 j=40 k=50
	}

}

