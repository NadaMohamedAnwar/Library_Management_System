public abstract class LibraryItem {
    private Integer catalogueId;
    private String title;
    private ItemStatus status;
    private Integer memberId;
    private final Integer numberOfRenewalsLimit;
    private Integer numberOfRenewals;
    private static Integer count = 0;
    private static String libraryName = "Bayt Al Hekma Library Management System";
    private Integer loanPeriod;
    private static final   Double administrativeCharge = .10 ;
    private Integer fine;

    public LibraryItem(String title, Integer numberOfRenewalsLimit, Integer loanPeriod, Integer fine) {
        this.title = title;
        this.numberOfRenewals = 0;
        this.numberOfRenewalsLimit = numberOfRenewalsLimit;
        this.loanPeriod = loanPeriod;
        this.fine = fine;
        catalogueId = count + 1000;
        this.status = ItemStatus.AVAILABLE;
        this.memberId = null;

        count++;
    }

    public Integer getCatalogueId() {
        return catalogueId;
    }

    public void setCatalogueId(Integer catalogueId) {
        this.catalogueId = catalogueId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public ItemStatus getStatus() {
        return status;
    }

    public void setStatus(ItemStatus status) {
        this.status = status;
    }

    public Integer getMemberId() {
        return memberId;
    }

    public void setMemberId(Integer memberId) {
        this.memberId = memberId;
    }

    public Integer getNumberOfRenewals() {
        return numberOfRenewals;
    }

    public void setNumberOfRenewals(Integer numberOfRenewals) {
        this.numberOfRenewals = numberOfRenewals;
    }

    public static Integer getCount() {
        return count;
    }

    public static void setCount(Integer count) {
        LibraryItem.count = count;
    }

    public static String getLibraryName() {
        return libraryName;
    }

    public static void setLibraryName(String libraryName) {
        LibraryItem.libraryName = libraryName;
    }

    public Integer getLoanPeriod() {
        return loanPeriod;
    }

    public void setLoanPeriod(Integer loanPeriod) {
        this.loanPeriod = loanPeriod;
    }

    public Integer getFine() {
        return fine;
    }

    public void setFine(Integer fine) {
        this.fine = fine;
    }

    public static Double getAdministrativeCharge() {
        return administrativeCharge;
    }


    public Integer getNumberOfRenewalsLimit() {
        return numberOfRenewalsLimit;
    }

    public abstract Integer  calculateFine(Integer overdueDays);

}
