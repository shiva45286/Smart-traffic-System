//The concept which i have use here are as follow
//
class OrderProcessing {
    public static void main(String[] args) {

        // Items (manually added)
        int price1 = 500;
        int price2 = 1200;
        int price3 = 700;

        // Empty cart check
        if (price1 == 0 && price2 == 0 && price3 == 0) {
            System.out.println("Cart is empty");
        } else {

            // Total
            int total = price1 + price2 + price3;
            System.out.println("Total: " + total);

            // Discount
            if (total > 2000) {
                total = total - 200;
                System.out.println("Discount applied: 200");
            }

            // Coupon
            String coupon = "SAVE10";

            if (coupon.equals("SAVE10")) {
                total = total - 100;
                System.out.println("Coupon applied: 100 OFF");
            } else {
                System.out.println("No valid coupon");
            }

            // Avoid negative total
            if (total < 0) total = 0;

            // GST (18%)
            double gst = total * 0.18;
            double finalAmount = total + gst;

            System.out.println("GST: " + gst);
            System.out.println("Final Amount: " + finalAmount);
        }
    }
}