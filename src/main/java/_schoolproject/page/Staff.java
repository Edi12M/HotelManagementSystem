package _schoolproject.page;

public class Staff {
    private String username;
    private String password;

    public Staff (String username, String password){
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }


    public String getPassword() {
        return password;
    }
    public String toString(){
        return getUsername()+" "+getPassword();
    }

    public boolean valid(String enterUsername, String enterPassword){
        return this.username.equals(enterUsername) && this.password.equals(enterPassword);
    }
}
