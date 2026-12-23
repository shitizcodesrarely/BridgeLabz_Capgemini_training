package com.java.training;

public class BuyAndSellStocks {
	public static void main(String[]args) {
		int[] arr = {70,15,50,30,65,40};
		
		int min = arr[0];
		int max = 0;
		int buy = 0;
		int sell = 0;
		
		
		for(int i = 1;i<arr.length;i++) {
			int profitWeHave = arr[i] - min;
			if(profitWeHave > max) {
				max = profitWeHave;
				buy = min;
				sell = arr[i];
				
			}
			if(arr[i] < min) {
				min = arr[i];
			}
		}
		if(max > 0) {
			System.out.println("Best Profit so far: " + max + ", Buy at : " + buy + ", Sell at : " + sell );
		}else {
			System.out.println("Best Profit : 0");
		}
	}

}
