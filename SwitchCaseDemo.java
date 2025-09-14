public class SwitchCaseDemo {
    public static void main(String[] args) {
        //int,byte,char
        //Java 7 string
        /*final int PIZZA =1;
        final int BURGER=2;
        int choice = PIZZA;
        switch (choice){
            case PIZZA:
            System.out.println("Rs. 200");
            case BURGER:
            System.out.println("Rs. 50");
            default:
            System.out.println("Wrong Choice");*/
            /*String choice = "Pizza";
            switch (choice){
                case "Pizza":
                System.out.println("Rs. 200");*/
                String choice = "Pizza";
                int price = switch (choice) {
                    case "Pizza"->200;
                    case "Burger"->100;
                };
        }

}