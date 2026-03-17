public class Bidder extends User{
    private double balance;
    public Bidder(String id , String createdAt , String username,String password,double balance){
        super (id,createdAt,username,password);
        this.balance=balance;
    }
    @Override
    public void printInfo(){
        System.out.println("Bidder: "+this.getUsername()+ "," +"balance: "+balance);
    }
    public void placeBid(double amount){
        if (amount > balance ){System.err.println("Khong du tien");}
        else {this.balance-=amount ; System.err.println("Dat gia thanh cong");}
    }
}
