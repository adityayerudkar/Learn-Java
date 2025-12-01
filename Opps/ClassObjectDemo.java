package Opps;

public class ClassObjectDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car car1 = new  Car("Kia","white",120);
	//	car1.speed=100;
	//	car1.brand = "Toyota";
	//	car1.color ="Red";
		
		car1.drive();
		
		Car car2 = new Car("Honda City","Black",180);
		//car2.speed =140;
		//car2.brand="Suzuki";
	//	car2.color ="White";
		car2.drive();
	}

}
