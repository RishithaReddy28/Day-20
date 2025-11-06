package com.codegnan.Methods;

import java.util.Scanner;

public class AttTrack {

	    static int totalAttendees = 0; 
	    int eventAttendees = 0;

	    public static void updateTotal(int staticAdd) {
	        if (staticAdd >= 0 && totalAttendees + staticAdd <= 300)
	            totalAttendees += staticAdd;
	    }

	    public void updateEvent(int instanceAdd) {
	        if (instanceAdd >= 0 && eventAttendees + instanceAdd <= 300)
	            eventAttendees += instanceAdd;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int staticAdd = sc.nextInt();
	        int instanceAdd = sc.nextInt();

	        AttTrack e = new AttTrack();

	        updateTotal(staticAdd);
	        e.updateEvent(instanceAdd);

	        System.out.println(totalAttendees + " " + e.eventAttendees);
	        sc.close();
	    }

}
