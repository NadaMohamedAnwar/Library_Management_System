public class Dvd extends LibraryItem {
    private Integer runtime;

    public Dvd(String title, Integer numberOfRenewals, Integer loanPeriod, Integer fine, Integer runtime) {
        super(title, numberOfRenewals, loanPeriod, fine);
        this.runtime = runtime;
    }

    public Integer getRuntime() {
        return runtime;
    }

    public void setRuntime(Integer runtime) {
        this.runtime = runtime;
    }

    @Override
    public Integer calculateFine(Integer overdueDays) {
        return overdueDays * getFine();
    }
}
