public class Admin {

    private String username;
    private String password;
    private String address;

    public Admin(String username, String password, String address) {
        this.username = username;
        this.password = password;
        this.address = address;
    }

    public String getPassword(){
        return password;
    }


    public String getAddress() {
        return this.address;
    }


    public void setAddress(String input){
        this.address = input;
    }

    public boolean checkPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String input){
        this.username = input;
    }

    public void setPassword(String input) {
        this.password = input;
    }

}
