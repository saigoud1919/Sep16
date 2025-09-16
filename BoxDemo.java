package com.codegnan.OOP;

public class BoxDemo {
	double height;
	double width;
	double depth;

	public BoxDemo(double height, double width, double depth) {
		super();
		this.height = height;
		this.width = width;
		this.depth = depth;
	}
	//Without return without parameter

	public void volume() {
		System.out.println("Box Volume is : ");
		System.out.println(height*depth*width);
	}
	//Without return with parameter.
	
	public void setDim(double h,double w,double d) {
		double volume=h*w*d;
		System.out.println("Volume is : " + volume);
	}
	//With return without parameter.
	 
	public double vol() {
		return height*width*depth;
	}
	//With return with parameter.
	
	public double calculateVolume(double h1,double d1,double w1) {
		return h1*w1*d1;
	}
	public static void main(String[] args) {
		BoxDemo b1=new BoxDemo(3.0,2.0,3.0);
		b1.volume();
		b1.setDim(10.0,20.0,30.0);
		BoxDemo b2=new BoxDemo(4.0,5.0,2.0);
		System.out.println("Box 2 Volume is :" + b2.vol());
		System.out.println("Box calculate Volume is : " + b1.calculateVolume(1.0, 2.0, 4.0));

	}

}
