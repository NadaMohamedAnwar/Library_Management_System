public class Magazine extends LibraryItem implements Renewable{
    private Integer issueNumber;
    private Integer maxFine;

    public Magazine(String title, Integer numberOfRenewals,Integer loanPeriod, Integer fine,Integer maxFine, Integer issueNumber) {
        super(title, numberOfRenewals, loanPeriod, fine);
        this.issueNumber = issueNumber;
        this.maxFine = maxFine;
    }

    public Integer getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(Integer issueNumber) {
        this.issueNumber = issueNumber;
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
        if (overdueDays * getFine() > maxFine)
            return maxFine;
        else
            return overdueDays * getFine();
    }
}
