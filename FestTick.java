package com.codegnan.Methods;

import java.util.Scanner;

public class FestTick {

	    static int totalTickets = 0;
	    int[] concerts;

	    public FestTick(int[] arr) {
	        concerts = arr;
	        for (int x : arr)
	            totalTickets += x;
	    }

	    public static void updateTotal(int add) {
	        if (add >= 0 && totalTickets + add <= 5000 * 100)
	            totalTickets += add;
	    }

	    public void updateConcert(int index, int add) {
	        if (add >= 0 && concerts[index] + add <= 5000) {
	            concerts[index] += add;
	            totalTickets += add;
	        }
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();
	        int[] arr = new int[n];

	        for (int i = 0; i < n; i++)
	            arr[i] = sc.nextInt();

	        int index = sc.nextInt();
	        int staticTickets = sc.nextInt();
	        int instanceTickets = sc.nextInt();

	        FestTick t = new FestTick(arr);

	        updateTotal(staticTickets);
	        t.updateConcert(index, instanceTickets);

	        System.out.println(totalTickets);
	        for (int x : t.concerts)
	            System.out.print(x + " ");
	        sc.close();
	    }
}
