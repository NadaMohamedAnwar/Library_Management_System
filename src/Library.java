import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    private  final Integer MAX_CATALOGUE;
    private  final Integer MAX_MEMBER;
    private ArrayList<LibraryItem> catalogue = new ArrayList<LibraryItem>();
    private ArrayList<Member> members = new ArrayList<Member>();

    public Library(Integer MAX_CATALOGUE, Integer MAX_MEMBER) {
        this.MAX_CATALOGUE = MAX_CATALOGUE;
        this.MAX_MEMBER = MAX_MEMBER;
    }

    public Integer getMAX_CATALOGUE() {
        return MAX_CATALOGUE;
    }

    public Integer getMAX_MEMBER() {
        return MAX_MEMBER;
    }

    public ArrayList<LibraryItem> getCatalogue() {
        return catalogue;
    }

    public void setCatalogue(ArrayList<LibraryItem> catalogue) {
        this.catalogue = catalogue;
    }

    public ArrayList<Member> getMembers() {
        return members;
    }

    public void setMembers(ArrayList<Member> members) {
        this.members = members;
    }

    public void viewCatalogue(){
        if (catalogue.isEmpty()){
            System.out.println("The Catalogue is Empty.");
        }else {
            System.out.println("******** Catalogue ********");
            System.out.println("Catalogue ID\tTitle\tStatus\t\tMember ID\tLoan Period\tFine");

            for (LibraryItem c : catalogue) {
                System.out.println(
                        c.getCatalogueId() + "\t \t \t" +
                                c.getTitle() + "\t \t" +
                                c.getStatus() + "\t \t" +
                                c.getMemberId() + "\t \t" +
                                c.getLoanPeriod() + "\t \t" +
                                c.getFine()
                );
            }
        }
    }
    public void addLibraryItem(){
        Scanner sc = new Scanner(System.in);
        if (catalogue.size() <= MAX_CATALOGUE){
            String title;
            Integer pageCount = null;
            String author = null;
            Integer issueNumber = null;
            Integer runtime = null;
            boolean validItem =true;
            int t;
            while (true) {
                System.out.println("Please select The Item Type ");
                System.out.println("1. Book");
                System.out.println("2. Magazine");
                System.out.println("3. DVD");
                if (isValidType(sc, Integer.class)) {
                    t = sc.nextInt();
                    if (t >= 1 && t <= 3) {
                        break;
                    } else {
                        System.out.println("Invalid input,Please enter a number from 1 to 3.");
                    }
                } else {
                    System.out.println("Invalid input,Please enter a number from 1 to 3.");
                    sc.next();
                }
            }
            while (true){
                System.out.println("Please Enter The Item Title ");
                if (isValidType(sc, String.class)) {
                    title = sc.next();
                    break;
                } else {
                    System.out.println("Invalid input");
                    sc.next();
                }

            }


            switch (t){
                case 1:
                    while (true){
                        System.out.println("Please Enter The Author Name ");
                        if (isValidType(sc, String.class)) {
                            author = sc.next();
                            break;
                        } else {
                            System.out.println("Invalid input");
                            sc.next();
                        }

                    }
                    while (true){
                        System.out.println("Please Enter The Page Count ");
                        if (isValidType(sc, Integer.class)) {
                            pageCount = sc.nextInt();
                            break;
                        } else {
                            System.out.println("Invalid input");
                            sc.next();
                        }

                    }
                    break;
                case 2:
                    while (true){
                        System.out.println("Please Enter The Issue Number ");
                        if (isValidType(sc, Integer.class)) {
                            issueNumber = sc.nextInt();
                            break;
                        } else {
                            System.out.println("Invalid input");
                            sc.next();
                        }

                    }
                    break;
                case 3:
                    while (true){
                        System.out.println("Please Enter The Runtime in Seconds ");
                        if (isValidType(sc, Integer.class)) {
                            runtime = sc.nextInt();
                            break;
                        } else {
                            System.out.println("Invalid input");
                            sc.next();
                        }

                    }
                    break;
            }
            LibraryItem item = null;
            switch (t){
                case 1:
                    item = new Book(title,2,14,5,pageCount,author);
                    break;
                case 2:
                    item = new Magazine(title,1,7,3,30,issueNumber);
                    break;
                case 3:
                    item = new Dvd(title,0,3,15,runtime);
                    break;
            }
            if (validItem){
                catalogue.add(item);
                System.out.println("Item Added successfully.");
            }
        }else {
            System.out.println("you exceed max number of Items.");
        }
    }
    public void registerMember(){
        Scanner sc = new Scanner(System.in);
        if (members.size() <= MAX_MEMBER){
            String name;
            Integer memberId;
            boolean validMember =true;
            MembershipType MembershipType=null;
            int t;

            while (true){
                System.out.println("Please Enter The Member  Name ");
                if (isValidType(sc, String.class)) {
                    name = sc.next();
                    break;
                } else {
                    System.out.println("Invalid input");
                    sc.next();
                }

            }
            while (true){
                System.out.println("Please Enter The Member  ID ");
                if (isValidType(sc, Integer.class)) {
                        memberId = sc.nextInt();
                    break;
                } else {
                    System.out.println("Invalid input");
                    sc.next();
                }

            }


            while (true) {
                System.out.println("Please select The Category ");
                System.out.println("1. STUDENT");
                System.out.println("2. STAFF");
                System.out.println("3. PUBLIC");
                if (isValidType(sc, Integer.class)) {
                    t = sc.nextInt();
                    if (t >= 1 && t <= 3) {
                        break;
                    } else {
                        System.out.println("Invalid input,Please enter a number from 1 to 3.");
                    }
                } else {
                    System.out.println("Invalid input,Please enter a number from 1 to 3.");
                    sc.next();
                }
            }

            switch (t){
                case 1:
                    MembershipType = MembershipType.STUDENT;
                    break;
                case 2:
                    MembershipType = MembershipType.STAFF;
                    break;
                case 3:
                    MembershipType = MembershipType.PUBLIC;
                    break;
            }

            if (name.isEmpty()){
                System.out.println("Invalid Name");
                validMember= false;
            }

            if (findMemberByMembershipId(memberId) != null){
                System.out.println("This Member Id Is Already Exist");
                validMember = false;
            }
            if (MembershipType == null){
                System.out.println("Invalid Member Category ");
                validMember = false;
            }


            if (validMember){
                members.add(new Member(name,MembershipType,memberId));
                System.out.println("Member registered successfully.");
            }



        }else {
            System.out.println("you exceed max number of Members.");
        }



    }
    public void borrowItem(){
        Scanner sc = new Scanner(System.in);
        Integer memberId;
        Integer itemId;
        while (true){
            System.out.println("Please Enter The Member  ID ");
            if (isValidType(sc, Integer.class)) {
                memberId = sc.nextInt();
                break;
            } else {
                System.out.println("Invalid input");
                sc.next();
            }

        }
        while (true){
            System.out.println("Please Enter The Item  ID ");
            if (isValidType(sc, Integer.class)) {
                itemId = sc.nextInt();
                break;
            } else {
                System.out.println("Invalid input");
                sc.next();
            }

        }
        if(canBorrow(memberId, itemId)){
            Member m = findMemberByMembershipId(memberId);
            LibraryItem l = findItemByCatalogueId(itemId);

            l.setStatus(ItemStatus.ON_LOAN);
            l.setMemberId(m.getMEMBERSHIP_ID());
            m.setCurrentlyItemsNumber(m.getCurrentlyItemsNumber() + 1);
            System.out.println("Item borrowed successfully.");
        }
    }
    private Boolean canBorrow(Integer memberId,Integer itemId){
        boolean valid = true;
        Member m = findMemberByMembershipId(memberId);
        LibraryItem l = findItemByCatalogueId(itemId);
        if (m == null){
            System.out.println("Member Not Found.");
            valid = false;
        }
        if ( m != null && m.getCurrentlyItemsNumber() >= 3){
            System.out.println(" member can hold at most 3 items at one time");
            valid = false;
        }
        if ( m != null && m.getBalance() > 100){
            System.out.println(" member who owes more than 100.00 EGP cannot borrow");
            valid = false;
        }
        if (l == null){
            System.out.println("Item Not Found.");
            valid = false;
        }
        if ( l != null  && l.getStatus() != ItemStatus.AVAILABLE){
            System.out.println("Item Not Available.");
            valid = false;
        }
        return valid;

    }
    public void returnItem(){
        Scanner sc = new Scanner(System.in);
        Integer itemId;
        Integer overdueDays;
        Boolean validReturn = true;
        while (true){
            System.out.println("Please Enter The Item  ID ");
            if (isValidType(sc, Integer.class)) {
                itemId = sc.nextInt();
                break;
            } else {
                System.out.println("Invalid input");
                sc.next();
            }

        }
        while (true){
            System.out.println("Please Enter The OverdueDays ");
            if (isValidType(sc, Integer.class)) {
                overdueDays = sc.nextInt();
                break;
            } else {
                System.out.println("Invalid input");
                sc.next();
            }

        }
        LibraryItem l = findItemByCatalogueId(itemId);

        if (l == null) {
            System.out.println("Item Not Found.");
            validReturn = false;
        }
        if (l != null && l.getStatus() != ItemStatus.ON_LOAN){
            System.out.println("The Item Noy On Loan.");
            validReturn = false;
        }if (overdueDays<0){
            System.out.println("The overdueDays must be positive");
            validReturn = false;
        }

        if (validReturn){
            Member m = findMemberByMembershipId(l.getMemberId());

            Integer baseFine = l.calculateFine(overdueDays);

            double waiver = baseFine * m.getMEMBERSHIP_TYPE().getWaiverRate();

            double finalFine = baseFine - waiver;

            double administrativeCharge = LibraryItem.getAdministrativeCharge();

            double totalCharge = finalFine + administrativeCharge;

            m.setBalance(m.getBalance() + totalCharge);
            m.setCurrentlyItemsNumber(m.getCurrentlyItemsNumber() - 1);
            l.setMemberId(null);
            l.setStatus(ItemStatus.AVAILABLE);
            l.setNumberOfRenewals(0);

            System.out.println("Item returned successfully.");
            System.out.println("Base Fine: " + baseFine);
            System.out.println("Waiver: " + waiver);
            System.out.println("Final Fine: " + finalFine);
            System.out.println("Administrative Charge: " + administrativeCharge);
            System.out.println("Total Charge: " + totalCharge);

        }
    }
    public void renewLoan(){
        Scanner sc = new Scanner(System.in);
        Integer itemId;

        while (true){
            System.out.println("Please Enter The Item  ID ");
            if (isValidType(sc, Integer.class)) {
                itemId = sc.nextInt();
                break;
            } else {
                System.out.println("Invalid input");
                sc.next();
            }

        }
        LibraryItem l = findItemByCatalogueId(itemId);
        if (l == null){
            System.out.println("Item Not Found.");
        }else {
            if (l instanceof Book){
                Book b = (Book) l;
                b.RenewLoan();
                b.ReportRenewalLimit();

            }
            else if(l instanceof Magazine){
                Magazine m = (Magazine) l;
                m.RenewLoan();
                m.ReportRenewalLimit();
            }
            else {
                System.out.println("This Item can not Renew Loan");
            }
        }
    }

    public void searchItemById(){
        Scanner sc = new Scanner(System.in);
        Integer itemId;

        while (true){
            System.out.println("Please Enter The Item  ID ");
            if (isValidType(sc, Integer.class)) {
                itemId = sc.nextInt();
                break;
            } else {
                System.out.println("Invalid input");
                sc.next();
            }

        }
        LibraryItem l = findItemByCatalogueId(itemId);
        if (l == null){
            System.out.println("Item Not Found.");
        }else {
            System.out.println("Catalogue ID\tTitle\tStatus\tMember ID\tLoan Period\tFine");
            System.out.println(
                    l.getCatalogueId() + "\t \t \t" +
                            l.getTitle() + "\t \t" +
                            l.getStatus() + "\t \t" +
                            l.getMemberId() + "\t \t" +
                            l.getLoanPeriod() + "\t \t" +
                            l.getFine()
            );
        }
    }
    public void viewItemsByStatus(){
        if (catalogue.isEmpty()){
            System.out.println("The Catalogue is Empty.");
        }else {
            Scanner sc = new Scanner(System.in);
            int t;
            ItemStatus itemStatus = null;
            while (true) {
                System.out.println("Please select The Category ");
                System.out.println("1. AVAILABLE");
                System.out.println("2. ON_LOAN");
                System.out.println("3. LOST");
                if (isValidType(sc, Integer.class)) {
                    t = sc.nextInt();
                    if (t >= 1 && t <= 3) {
                        break;
                    } else {
                        System.out.println("Invalid input,Please enter a number from 1 to 3.");
                    }
                } else {
                    System.out.println("Invalid input,Please enter a number from 1 to 3.");
                    sc.next();
                }
            }

            switch (t){
                case 1:
                    itemStatus = ItemStatus.AVAILABLE;
                    break;
                case 2:
                    itemStatus = ItemStatus.ON_LOAN;
                    break;
                case 3:
                    itemStatus = ItemStatus.LOST;
                    break;
            }

            System.out.println("******** Catalogue ********");
            System.out.println("Catalogue ID\tTitle\tStatus\tMember ID\tLoan Period\tFine");

            for (LibraryItem c : catalogue) {
                if (c.getStatus() == itemStatus ){
                    System.out.println(
                            c.getCatalogueId() + "\t \t \t" +
                                    c.getTitle() + "\t \t" +
                                    c.getStatus() + "\t \t" +
                                    c.getMemberId() + "\t \t" +
                                    c.getLoanPeriod() + "\t \t" +
                                    c.getFine()
                    );
                }

            }
        }
    }
    public void payOutstandingFines(){
        Scanner sc = new Scanner(System.in);
        Integer memberId;
        double amount;
        while (true){
            System.out.println("Please Enter The Member  ID ");
            if (isValidType(sc, Integer.class)) {
                memberId = sc.nextInt();
                break;
            } else {
                System.out.println("Invalid input");
                sc.next();
            }

        }

        Member m = findMemberByMembershipId(memberId);
        if (m == null){
            System.out.println("Member not Found.");
        }else {
            while (true){
                System.out.println("Please Enter The Payment Amount ");
                if (isValidType(sc, Integer.class)) {
                    amount = sc.nextInt();
                    break;
                } else {
                    System.out.println("Invalid input");
                    sc.next();
                }

            }
            if (amount < 0){
                System.out.println("Payment Amount must be Positive");
            } else if (amount > m.getBalance()) {
                System.out.println("Payment Amount must be less than " + m.getBalance());
            }else {
                m.setBalance(m.getBalance() - amount);
                System.out.println("Payment Done Successfully");
            }
        }
    }
    public void viewAllMembers(){
        if (members.isEmpty()){
            System.out.println("No Members Found.");
        }else {
            System.out.println("******** Members ********");
            System.out.println("Member ID\tName\tNumber of Items Hold\tBalance");

            for (Member m : members) {
                System.out.println(
                        m.getMEMBERSHIP_ID() + "\t \t \t" +
                                m.getName() + "\t \t" +
                                m.getCurrentlyItemsNumber() + "\t \t \t \t" +
                                m.getBalance() + "\t \t"
                );
            }
        }
    }
    public void libraryReport(){

        if (!catalogue.isEmpty()) {
            double loanRate = 0;
            int  numberItemsOnLoan = 0;

            double totalOutstandingFines=0;
            for (LibraryItem c : catalogue) {
                if (c.getStatus() == ItemStatus.ON_LOAN){
                    numberItemsOnLoan++;
                }
            }
            for (Member m : members) {
                totalOutstandingFines += m.getBalance();
            }

            loanRate = ((double) numberItemsOnLoan / catalogue.size()) * 100;
            double projectedFines = 0;

            for (LibraryItem c : catalogue) {
                if (c.getStatus() == ItemStatus.ON_LOAN) {
                    projectedFines += c.calculateFine(5);
                }
            }

            System.out.println("***** Report ******");
            System.out.println("Catalogue size : " + catalogue.size());
            System.out.println("Number of items ever added : " + LibraryItem.getCount());
            System.out.println("Number of items on loan : " + numberItemsOnLoan);
            System.out.println("Loan rate                   : " + loanRate + "%");
            System.out.println("Total outstanding fines     : " + totalOutstandingFines + " EGP");
            System.out.println("Projected fines (5 days)    : " + projectedFines + " EGP");

        }

    }
    public void markItemAsLost(){
        Scanner sc = new Scanner(System.in);
        Integer itemId;

        while (true){
            System.out.println("Please Enter The Item  ID ");
            if (isValidType(sc, Integer.class)) {
                itemId = sc.nextInt();
                break;
            } else {
                System.out.println("Invalid input");
                sc.next();
            }

        }
        LibraryItem l = findItemByCatalogueId(itemId);
        if (l == null){
            System.out.println("Item Not Found.");
        }else{
            if (l.getStatus() != ItemStatus.AVAILABLE){
                System.out.println("this item is " + l.getStatus());
            }else {
                l.setStatus(ItemStatus.LOST);
                System.out.println("Item marked as lost successfully");
            }
        }
    }
    public Member  findMemberByMembershipId(Integer memberId){
        for (Member m :members){
            if (m.getMEMBERSHIP_ID().equals(memberId)){
                return m;
            }
        }
        return null;
    }
    public LibraryItem  findItemByCatalogueId(Integer catalogueId){
        for (LibraryItem l :catalogue){
            if (l.getCatalogueId().equals(catalogueId)){
                return l;
            }
        }
        return null;
    }
    private static <T> boolean isValidType(Scanner sc, Class<T> type) {

        if (type == Integer.class) {
            return sc.hasNextInt();

        } else if (type == Double.class) {
            return sc.hasNextDouble();

        } else if (type == String.class) {
            return sc.hasNext();

        }

        return false;
    }

}
