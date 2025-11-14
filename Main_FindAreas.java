package com.codegnan.inheritance;

public class Main_FindAreas {

	public static void main(String[] args) {
		Figure f=new Figure(10,10);
		System.out.println(f.area());
	

		Rectangle r=new Rectangle(10,5) ;
			System.out.println(r.area());
			
			Triangle t=new Triangle(10,3);
			System.out.println(t.area());
			//calling parent to child
			Figure figuref;
			figuref=r;
			System.out.println(figuref.area());
			figuref=t;
			System.out.println(figuref.area());
			}
	}

//dimamic method dispatch

