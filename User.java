public class User {

    private String userName;
    private Portfolio portfolio;

    public User(String userName) {

        this.userName = userName;
        this.portfolio = new Portfolio();
    }

    public String getUserName() {
        return userName;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }
}