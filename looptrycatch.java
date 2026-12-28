public class looptrycatch {
    public static void main(String[] args) {
        int totalamt = 5000;
        int quantity = 0;
        try{
            System.out.println("Order process started");
            try{
                int priceperitem = totalamt/quantity;
                System.out.println("Price for item : " + priceperitem);
            }
            catch(ArithmeticException e){
                System.out.println("Error : Quantity can't be 0");
            }
            System.out.println("Order details checked");
            int[] order = {101,102,103};
            System.out.println("Order id : " + order[5]);
        }
        catch(Exception e){
            System.out.println("Error : Unable to process the order");
        }
        System.out.println("Application completed");
    }
}
