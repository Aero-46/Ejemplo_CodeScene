public class Main {
    public static void main(String[] args) {
        OrderService service = new OrderService();

        double total = service.processOrder(
                "VIP",
                "CR",
                150.0,
                0.13,
                true,
                true,
                "SAVE10",
                750,
                true,
                false,
                5
        );

        System.out.println("Returned total: " + total);
    }
}
