package Chapter_8_OOP.Java5_UserInput;

enum User {
    JOHNNY("JohnnyHasADuck554", "MyP@ssw0rd");

    private final String userName;
    private final String password;

    User(String userName, String password) {
        this.userName = userName;
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }
    public String getPassword() {
        return password;
    }
}
