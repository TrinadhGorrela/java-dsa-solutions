/**
 * 1357. Apply Discount Every n Orders
 * Difficulty: Medium | Tags: Array, Hash Table, Design
 * https://leetcode.com/problems/apply-discount-every-n-orders/
 *
 * Pattern: Hash Map (Price Index) + Modulo Counter (Every-Nth Trigger)
 *
 * Key insight: Pre-index prices by product id so each line item is priced in
 * constant time, and let one monotonically increasing order counter decide the
 * discount via count % n == 0. The discount decision is therefore independent
 * of order contents and needs no history of prior bills.
 *
 * Time Complexity: O(P) constructor (P = number of products); O(M) per getBill
 * (M = items in the order), with the discount check in O(1)
 *
 * Space Complexity: O(P) - the product-to-price hash map; O(1) extra space per
 * getBill
 *
 * Edge Cases Handled: full-price orders before the nth call and exact discount
 * on every nth call (n = 1 discounts every order), zero discount (cost
 * unchanged) and 100 discount (zero cost), repeated product ids in one order
 * (each occurrence charged), empty product/amount arrays (zero cost but the
 * counter still advances), constructor assumes non-null equal-length
 * products/prices arrays without validation, unknown product ids are not
 * handled (null unboxing throws), large price*amount products may overflow int
 * before promotion to double in cost
 */
class ApplyDiscountEveryNOrders {
    Map<Integer, Integer> productPrices;
    int count;
    int n;
    int discount;

    public ApplyDiscountEveryNOrders(int n, int discount, int[] products, int[] prices) {
        this.productPrices = new HashMap<>();
        this.count = 0;
        this.n = n;
        this.discount = discount;

        for (int i = 0; i < prices.length; i++) {
            productPrices.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        double cost = 0;

        for (int i = 0; i < product.length; i++) {
            cost += productPrices.get(product[i]) * amount[i];
        }

        count += 1;

        if (count % n == 0) {
            return cost * ((double) (100 - discount) / 100);
        }

        return cost;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
