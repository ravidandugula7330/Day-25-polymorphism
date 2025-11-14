package com.codegnan.inheritance;

public class Main_Parent {

	public static void main(String[] args) {
		//calling  parent methods
		//Parent p1=new Parent();
		// p1.property();
		 //p1.marry();
		//calling child methods
		 //Child c1=new Child();//overriding method printed
		// c1.property();
		// c1.marry();	
		//calling parent to child
			Parent p2= new Child();
			p2.property();
			p2.marry();
	}

}
