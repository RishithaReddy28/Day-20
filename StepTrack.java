package com.codegnan.Methods;

import java.util.Scanner;

public class StepTrack {

	    
	    // Method to display step result
	    public void checkSteps(int steps) {
	        if (steps > 10000)
	            System.out.println("Excellent!");
	        else if (steps >= 5000)
	            System.out.println("Good job!");
	        else
	            System.out.println("Keep going!");
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Creating object
	        StepTrack st = new StepTrack();

	        // Taking input
	        int steps = sc.nextInt();

	        // Calling method
	        st.checkSteps(steps);
	        sc.close();	    }
	}
