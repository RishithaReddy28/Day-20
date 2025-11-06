package com.codegnan.Methods;

public class StudMarkCal {
	    String name;
	    int[] marks;

	    public void setDetails(String n, int[] m) {
	        name = n;
	        marks = m;
	    }

	    public int calculateTotal() {
	        int total = 0;
	        for (int x : marks) {
	            total += x;
	        }
	        return total;
	    }

	    public double calculateAverage() {
	        return calculateTotal() / (double) marks.length;
	    }

	    public void displayDetails() {
	        System.out.println("Student Name: " + name);
	        System.out.println("Total Marks: " + calculateTotal());
	        System.out.println("Average Marks: " + calculateAverage());
	    }

	    public static void main(String[] args) {
	    	StudMarkCal s = new StudMarkCal();
	        int[] arr = {85, 90, 78, 88, 92};

	        s.setDetails("Rishitha", arr);
	        s.displayDetails();
	    }
	}