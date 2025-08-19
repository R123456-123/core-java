//data hiding and abstraction

// class  Programmer {
//     private String name;

//     public String getName() {
//         return name;
//     }

//     public void setName(String name) {
//         this.name = name;
//     }
// }

// public class Encapsulation {
//     public static void main(String[] args) {
//         Programmer p = new Programmer();
//         p.setName("Gaga");
//         System.out.println("Name=> " + p.getName());
//     }
// }


class Account {
    private long accountNo;
    private String name;
    private String email;
    private double accBalance;

    public long getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(long accNo) {
        this.accountNo = accNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getAccBalance() {
        return accBalance;
    }

    public void setAccBalance(double balance) {
        this.accBalance = balance;
    }

    public static void main(String[] args) {
        Account acc = new Account();
        acc.setAccountNo(123456789);
        acc.setName("Raj");
        acc.setEmail("raj@123456");
        acc.setAccBalance(500);

        System.out.println("Account no. = " + acc.getAccountNo());
        System.out.println("Account name = " + acc.getName());
        System.out.println("Account email = " + acc.getEmail());
        System.out.println("Account balance = " + acc.getAccBalance());
    }
}

