public abstract class User extends Entity{
    private String username;
    private String password;
    public User(String id , String createdAt , String username,String password){
        super(id,createdAt);
        this.username=username;
        this.password=password;
    }
    public String getUsername(){
        return username;
    }
    public String getPassword(){
        return password;
    }
    @Override
    public void printInfo(){
        System.out.println("User: "+this.username);
    }
}
