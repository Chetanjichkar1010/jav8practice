package programs;

public class BuyandSellStock {
	public static int maxProfit(int[] prices) {
		int minSofar = prices[0];
		int profitSoFar = 0;
		for (int i = 1; i < prices.length; i++) {
			if (prices[i] < minSofar) {
				minSofar = prices[i];
			} else {
				int profit = prices[i] - minSofar;
				if (profit > profitSoFar) {
					profitSoFar = profit;
				}
			}
		}
		return profitSoFar;
	}

	public static void main(String[] args) {
		int prices[] = {7,1,5,3,6,4};
		int profit=maxProfit(prices);
		System.out.println(profit);

	}

}
