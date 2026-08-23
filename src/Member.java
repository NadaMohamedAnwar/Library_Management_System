public class Member {
    private String name;
    private final Integer MEMBERSHIP_ID;
    private final MembershipType MEMBERSHIP_TYPE;
    private Double balance;
    private Integer currentlyItemsNumber;

    public Member(String name, MembershipType MEMBERSHIP_TYPE,Integer MEMBERSHIP_ID) {
        this.name = name;
        this.currentlyItemsNumber = 0;
        this.balance = 0.0;
        this.MEMBERSHIP_ID = MEMBERSHIP_ID ;
        this.MEMBERSHIP_TYPE = MEMBERSHIP_TYPE;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getMEMBERSHIP_ID() {
        return MEMBERSHIP_ID;
    }

    public MembershipType getMEMBERSHIP_TYPE() {
        return MEMBERSHIP_TYPE;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Integer getCurrentlyItemsNumber() {
        return currentlyItemsNumber;
    }

    public void setCurrentlyItemsNumber(Integer currentlyItemsNumber) {
        this.currentlyItemsNumber = currentlyItemsNumber;
    }



}
