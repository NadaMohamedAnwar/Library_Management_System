public class Book extends LibraryItem implements Renewable{
    private Integer  pageCount ;
    private String author;

    public Book(String title, Integer numberOfRenewals, Integer loanPeriod, Integer fine, Integer pageCount, String author) {
        super(title, numberOfRenewals, loanPeriod, fine);
        this.pageCount = pageCount;
        this.author = author;
    }

    public Integer getPageCount() {
        return pageCount;
    }

    public void setPageCount(Integer pageCount) {
        this.pageCount = pageCount;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public void RenewLoan() {
        if (getNumberOfRenewals().equals(getNumberOfRenewalsLimit()) ){
            System.out.println("you reach to max number of renewals");
        }else {
            setNumberOfRenewals(getNumberOfRenewals() + 1);
            System.out.println("Loan renewed successfully.");
        }

    }

    @Override
    public void ReportRenewalLimit() {
        System.out.println("Renewal Limit is : "+ getNumberOfRenewalsLimit());
    }

    @Override
    public Integer calculateFine(Integer overdueDays) {
        return overdueDays * getFine();
    }
}
