public class OrderService {

    public double processOrder(
            String customerType,
            String country,
            double subtotal,
            double taxRate,
            boolean premium,
            boolean couponApplied,
            String couponCode,
            int loyaltyPoints,
            boolean expressShipping,
            boolean international,
            int itemCount) {

        double discount = 0;
        double shipping = 0;
        double total = 0;

        if (customerType.equals("VIP")) {
            discount += subtotal * 0.15;
            if (couponApplied) {
                if (couponCode.equals("SAVE10")) {
                    discount += subtotal * 0.10;
                } else if (couponCode.equals("SAVE20")) {
                    discount += subtotal * 0.20;
                } else if (couponCode.equals("FREESHIP")) {
                    shipping = 0;
                }
            }
        } else if (customerType.equals("REGULAR")) {
            if (couponApplied) {
                if (couponCode.equals("SAVE10")) {
                    discount += subtotal * 0.10;
                } else if (couponCode.equals("SAVE20")) {
                    discount += subtotal * 0.20;
                } else if (couponCode.equals("FREESHIP")) {
                    shipping = 0;
                }
            }
        } else {
            if (couponApplied) {
                if (couponCode.equals("SAVE10")) {
                    discount += subtotal * 0.05;
                }
            }
        }

        if (loyaltyPoints > 1000) {
            discount += 25;
        } else if (loyaltyPoints > 500) {
            discount += 10;
        }

        if (international) {
            shipping = 25;
            if (expressShipping) {
                shipping += 20;
            }
            if (country.equals("BR") || country.equals("AR") || country.equals("MX")) {
                shipping += 10;
            }
        } else {
            shipping = 8;
            if (expressShipping) {
                shipping += 12;
            }
        }

        if (premium) {
            shipping = shipping / 2;
        }

        if (itemCount > 10) {
            shipping += 5;
        }

        total = subtotal - discount;
        total = total + (total * taxRate);
        total = total + shipping;

        System.out.println("Customer type: " + customerType);
        System.out.println("Country: " + country);
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Discount: " + discount);
        System.out.println("Tax rate: " + taxRate);
        System.out.println("Shipping: " + shipping);
        System.out.println("Total: " + total);

        return total;
    }
}
