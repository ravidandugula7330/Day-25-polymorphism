package com.codegnan.inheritance;

public class Triangle extends Figure {

	public Triangle(double dim1, double dim2) {
		super(dim1, dim2);
	}
	public double area() {
		System.out.println("Inside Area for Trangle");
	return(dim1*dim2)/2;
	}

}
