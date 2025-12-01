package myPack2;


class Base
{
	int i;
	int j;
	Base(int i, int j)
	{
		this.i =i;
		this.j=j;
	}
	Base(){}
	void display()
	{
		System.out.println("i= "+i+" "+"j="+j);
	}
}
class Derived extends Base
{
	int k;
    Derived(int k)
	{
    	super();//added implicitly - invoke base default constructor
		this.k =k;
	}
	void display()
	{
		super.display();//invoke Base class display
		System.out.println("k="+k);
	}
}

public class InheritanceDemo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Base b = new Base(10,20);
	
		b.display();//i=10 j=20
		Derived d = new Derived(50);
		
		d.display();//i=0 j=0 
		
		Derived d1 = new Derived(80);
		d1.display();
		
		
	}

}

