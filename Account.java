public class Account {
    private int accountNo;
    private String name;
    private float amount;
   public void insert(int accountNo,String name,float amount){
        this.accountNo=accountNo;
        this.name=name;
        this.amount=amount;
    }
    public void deposit(float amount){
       this.amount=this.amount+amount;
        System.out.println("Deposited "+amount);
    }
    public void withdraw(float amount){
       if(this.amount<amount) {
           System.out.println("Insufficient Balance");
       }else {
           this.amount = this.amount - amount;
           System.out.println("Withdrawn " + amount);
       }
    }
    public void checkBalance(){
        System.out.println("Current Balance is "+this.amount);
    }
     public String toString(){
       return "Account No: "+this.accountNo+" Name: "+this.name+" Amount: "+this.amount;
     }
}