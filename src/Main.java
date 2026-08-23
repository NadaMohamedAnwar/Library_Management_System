import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static <T> boolean isValidType(Scanner sc, Class<T> type) {

        if (type == Integer.class) {
            return sc.hasNextInt();

        } else if (type == Double.class) {
            return sc.hasNextDouble();

        } else if (type == String.class) {
            return sc.hasNext();

        }

        return false;
    }
    public static void showMenu(){
        System.out.println("======================================== \n" +
                "Bayt Al Hekma Library Management System \n" +
                "======================================== \n" +
                "1. View catalogue \n" +
                "2. Register member \n" +
                "3. Add item \n" +
                "4. Borrow item \n" +
                "5. Return item \n" +
                "6. Renew loan \n" +
                "7. Search item by ID \n" +
                "8. View items by status \n" +
                "9. Pay outstanding fines \n" +
                "10. View all members \n" +
                "11. Library report \n" +
                "12. Mark item as lost \n" +
                "0. Exit \n" +
                "======================================== \n" +
                "Enter your choice:");
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean isExit=false;
        int selected;
        int catalogueNum;
        int memberNum;
        System.out.println("Welcome in Bayt Al Hekma Library Management System");
        while (true) {
            System.out.println("Please Enter Catalogue Number");
            if (isValidType(sc, Integer.class)) {
                catalogueNum = sc.nextInt();
                break;
            } else {
                System.out.println("Invalid input");
                sc.next();
            }
        }
        while (true) {
            System.out.println("Please Enter Member Number");
            if (isValidType(sc, Integer.class)) {
                memberNum = sc.nextInt();
                break;
            } else {
                System.out.println("Invalid input");
                sc.next();
            }
        }

        Library library = new Library(catalogueNum,memberNum);

        do{
            showMenu();
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
                continue;
            }

            selected = sc.nextInt();

            if (selected < 0 || selected > 12 ){
                System.out.println("invalid choice");
                continue;
            }
            switch (selected){
                case 1:
                    library.viewCatalogue();
                    break;
                case 2:
                    library.registerMember();
                    break;
                case 3:
                    library.addLibraryItem();
                    break;
                case 4:
                    library.borrowItem();
                    break;
                case 5:
                    library.returnItem();
                    break;
                case 6:
                    library.renewLoan();
                    break;
                case 7:
                    library.searchItemById();
                    break;
                case 8:
                    library.viewItemsByStatus();
                    break;
                case 9:
                    library.payOutstandingFines();
                    break;
                case 10:
                    library.viewAllMembers();
                    break;
                case 11:
                    library.libraryReport();
                    break;
                case 12:
                    library.markItemAsLost();
                    break;
                case 0:
                    System.out.println("Thank you for use our system");
                    isExit = true;

            }
        }while (!isExit);

    }
}