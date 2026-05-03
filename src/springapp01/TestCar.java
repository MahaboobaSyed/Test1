package springapp01;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestCar {
	//no need to set value here
	//no need of creation of object spring container will create object

	public static void main(String[] args) {
		
		ApplicationContext context= new ClassPathXmlApplicationContext("beans.xml");
	       Car c1= (Car) context.getBean("c1");
		
		System.out.println("model:" +c1.getModel());
		System.out.println("brand:"+ c1.getBrand());
		System.out.println("price:"+ c1.getPrice());
		System.out.println("color:"+c1.getColor());
		
		
		

	}

}
