import java.util.*;
import java.io.*;
class Account1 implements Serializable{
    String accNo , name;
    double balance;

    Account1(){}

    Account1(String accNo, String name, double Bal ){
        this.accNo = accNo;
        this.name = name;
        balance = Bal;
    }

    public String toString(){
        return "Account No " + accNo+ "\nName "+name+"\nBalance "+balance+"\n";
    }
}
public class Account{
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(System.in);
        Account1 acc;
        HashMap <String, Account1> hm = new HashMap<>();

        try {
            FileInputStream fi = new FileInputStream("C:\\Users\\NCS\\OneDrive\\Documents\\filesJava\\Account.txt");
            ObjectInputStream oi = new ObjectInputStream(fi);

            int count = oi.readInt();
            for(int i =0; i<count;i++){
                acc= (Account1)oi.readObject();
                System.out.println(acc);
                hm.put(acc.accNo, acc);
            }
            oi.close();
            fi.close();
        } catch (Exception e) {}

        FileOutputStream fo = new FileOutputStream("C:\\Users\\NCS\\OneDrive\\Documents\\filesJava\\Account.txt");
        ObjectOutputStream oo = new ObjectOutputStream(fo);

        int choice;
        String accNo , name;
        double bal;

        do {
            System.out.println("Menu:");
            System.out.println("1. Create Account\n2. Delete Account\n3. View Account\n4. View all Accounts\n5. Save Accounts\n6. Exit");
            System.out.println("Enter your choice:");
            choice = sc.nextInt();
            sc.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

            switch (choice) {
                case 1 :
                    System.out.println("Enter details accNo , name ,  balance");
                    accNo = sc.nextLine();
                    name = sc.nextLine();
                    bal = sc.nextDouble();
                    acc = new Account1(accNo,name,bal);
                    hm.put(accNo, acc);
                    System.out.println("Account created for "+name);
                    break;
                case 2 : 
                    System.out.println("Enter acc No");
                    accNo = sc.nextLine();
                    hm.remove(accNo);
                    break;
                case  3: 
                    System.out.println("Enter acc No");
                    accNo = sc.nextLine();
                    acc = hm.get(accNo);
                    System.out.println(acc);
                    break;
                case 4:
                    for (Account1 a : hm.values()) {
                        System.out.println(a);
                    }
                    break;
                case 5:
                case 6: 
                    oo.writeInt(hm.size());
                    for (Account1 a : hm.values()) {
                        oo.writeObject(a);
                    }
                
            }
            
        } while (choice != 5);
        oo.flush();
        oo.close();
        fo.close();
    }
}