/*What is is SOLID?
-> Solid is a set of five design principles in OOPs that Help developers write the clean, maintainable and scalable code .
SOLID Stands For : 
1. Single Responsibility Principle
2. Open/Closed Principle
3. Liskov's Substitution Principle
4. Interface Segregation Principle
5. Dependency Inversion Principle
*/

// # Single Responsibility Principle (SRP): A class should have only one reason to change, meaning it should only do one job or responsibility
// Here the Example : 


import java.util.ArrayList;
import java.util.List;

// Bad Example with Violation:
class InvoiceIncorrectEx{
    public void calculateTotal(){
        System.out.println("Calculating the total ... ");
    }
    public void printInvoice(){
        System.out.println("printing the invoice ....");
    }
}
// Correct Example
class InvoiceCorrectEx{
    public void calculateTotal(){
        System.out.println("Calculating Total .....");
    }
}
class InvoicePrinter{
    public void printInvoice(){
        System.out.println("Print the Invoice ..... ");
    }
}

// Fully Logical Example : 
 
class Product{
    public String name;
    public double price ;
    public Product(String name, double price){
        this.name = name;
        this.price = price;
    }
}

class ShoppingCart{
    List<Product>products = new ArrayList<>();
    public void addProduct(Product p){
        products.add(p);
    }
    public List<Product> getProducts(){
        return products;
    }

    public double calculateTotal(){
        double total = 0;
        for(Product p: products){
            total+=p.price;
        }
        return total;
    }
}

class ShoppingCartPrinter{
    private ShoppingCart cart;
    public ShoppingCartPrinter(ShoppingCart cart){
        this.cart = cart;
    }

    public void printInvoice(){
        System.out.println("Shopping cart invoice ");
        for(Product p : cart.getProducts()){
            System.out.println("your Product name is : "+ p.name + "  and Price is : "+p.price);
        }
        System.out.println("your Total Rs : "+cart.calculateTotal());

    }
}

class ShoppingCartStorage {
    private ShoppingCart cart;
    public ShoppingCartStorage(ShoppingCart cart){
        this.cart = cart;

    }
    public void saveToDatabase(){
        System.out.println("Your Cart is save into the Database ");
    }
}

/* 2. Open/Closed Principle :Classes should be open for extension but closed for modification.
    This means we should be able to add new functionality without changing the existing code .

*/
// This is Bad Example :
class AreaCalculator {
    public double calculate(String shape, double size){
        if(shape.equals("circle")){
            return 3.14*size*size;
        }
        else if(shape.equals("square")){
            return size*size;
        }
        return 0;
    }
}

// Here is Logical Correct with Ex .
class ProductWithOCP{
    public String name;
    public double price;

    public ProductWithOCP(String name , double price){
        this.price = price;
        this.name = name;
    }
}

class ShoppingCartWithOCP{
    private List<ProductWithOCP> products = new ArrayList<>();

    public void addProduct(ProductWithOCP p){
        products.add(p);
    }

    public List<ProductWithOCP> getProduct(){
        return products;
    }

    public double calculateTotal(){
        double total = 0;
        for(ProductWithOCP p : products){
            total+=p.price;
        }
        return total;
    }

}

class ShoppingCartPrinterWithOCP{
    private ShoppingCartWithOCP cart;
    public ShoppingCartPrinterWithOCP(ShoppingCartWithOCP cart){
        this.cart = cart;
    }
    public void printInvoice(){
        System.out.println("Your Shopping cart Invoice !!");
        for(ProductWithOCP p : cart.getProduct()){

            System.out.println("Your Product name is : "+p.name +" and Price is : "+p.price);
        }
        System.out.println("Your Total Amount is : "+cart.calculateTotal());
    }
}

interface Persistence{
    void save(ShoppingCartWithOCP cart);
}

class SQLPersistence implements Persistence{
    public void save(ShoppingCartWithOCP cart){
        System.out.println("Your Shopping cart persistence in SQL Database");
    }
}

class MongodbPersistence implements Persistence{
    public void save(ShoppingCartWithOCP cart){
        System.out.println("Your Shopping cart Persisted in MongoDB database !!");
    }
}

class FilePersistence implements Persistence{
    public void save(ShoppingCartWithOCP cart){
        System.out.println("Saving the shopping cart into File :!!");
    }
}


// 3. Liskov Substitution Principle (LSP) :- Object of a superclass should be replaceable with objects of a subclass without breaking the program.

// Bad Example with Violation
class Bird{
    public void fly(){
        System.out.println("Flying  ...");
    }
}

class Ostrich extends Bird{
    public void fly(){
        throw new UnsupportedOperationException("Ostrich Can't Fly !!");
    }
}

// Correct Example with logic

interface DepositeOnlyAccount  {
    public void deposit(double amount);
    
}
interface WithdrawalOnlyAccount extends DepositeOnlyAccount{
    void withdrawal(double amount);
}

class SavingAccount implements WithdrawalOnlyAccount{
    private  double balance ;

    public  SavingAccount(){
        balance = 0;
    }

    public void deposit(double amount){
        balance+=amount;
        System.out.println("Your Deposited money : "+ amount+ " And your new Balance is "+balance);
    }
    public void withdrawal(double amount){
        if(balance>=amount){
            balance-=amount;
            System.out.println("Your WithDrawal Amount is "+amount + " And Available amount is "+ balance);
        }
        else{
            System.out.println("insufficent Found !!");
        }
    }  
}


class CurrectAccount implements WithdrawalOnlyAccount{
    private double balance;

    public   CurrectAccount(){
        balance = 0;
    }

    public void  deposit( double amount){
        balance+=amount;
        System.out.println("Deposited Amount : "+ amount + " And Current Amount is : "+amount);
    }
    public void withdrawal(double amount){

        if(balance>=amount){
            balance-=amount;
            System.out.println("your Withdrawal Amount is : "+ amount+ " new Current Amount is "+ balance);
        }
        else{
            System.out.println("InSuffiecent Found in your Account !!");
        }
    }
}

class FixedTermAccount implements DepositeOnlyAccount{
    private double balance ;
    public  FixedTermAccount(){
        balance = 0;
    }

    public void deposit(double amount){
        balance+=amount;
        System.out.println("Deposted Amount is "+amount + " And New Balanced is "+ balance);
    }
}


class  BankClient {
    private List<DepositeOnlyAccount> depositonlyacc;
    private List <WithdrawalOnlyAccount> withdrawalonlyacc;

    public BankClient(List<DepositeOnlyAccount>depositonlyacc, List <WithdrawalOnlyAccount> withdrawalonlyacc){
        this.depositonlyacc= depositonlyacc;
        this.withdrawalonlyacc = withdrawalonlyacc;
    }
    public void processTransactions(){
        for(WithdrawalOnlyAccount acc : withdrawalonlyacc){
            acc.withdrawal(1000);
            acc.withdrawal(500);
        }
        for(DepositeOnlyAccount acc : depositonlyacc){
            acc.deposit(5000);
        }
    }
}

// 4. Interface Segregation Principle :Clients should not be forced to depend on interfaces they do not use.instead of one fat interface , create smaller , specific ones.
//  means : no class  should be forced  to implements usused methods 

// Bad Ex ...
interface Machine{
    void print();
    void scan();
    void fax();
}

class OldPrinter implements Machine{
    public void print(){
        System.out.println("Printing ...");
    }
    public void scan(){
        throw new UnsupportedOperationException("This method is not supported ");
    }
    public void fax(){
        throw new UnsupportedOperationException("This is Method is not support old printer ");
    }

}

// correct Example : 
interface Printer{
    void print();
}
interface Scanner{
    void scan();
}
class OldPrinterCls implements Printer{
    public void print(){
        System.out.println("Printing the print ...");
    }
}
class NewPrinter implements Printer, Scanner{
    public void print(){
        System.out.println("Printing the print through new printer class");
    }
    public void scan(){
        System.out.println("Scanner is working in new printer ... ");

    }
}

// this is Another Example : 
interface TwoDimensionalShape{
    double area();
}
 interface ThreeDimensionalShap  {
    double area();
    double volume();
}

class Square implements TwoDimensionalShape{
    private double side;
    public Square(double side){
        this.side= side;
    }

    public double area(){
        return side*side;
    }
}

class Rectangle implements TwoDimensionalShape{
    private double length, width;
    public Rectangle (double length, double width){
        this.length =length;
        this.width =width;
    }
    public double area(){
        return length*width;
    }
}


class Cube implements ThreeDimensionalShap{
    private double side;
    public Cube(double side){
        this.side =side;
    }
    public double area(){
        return 6*side*side; 
    }
    public double volume(){
        return side*side*side;
    }
}


// 5. Dependency Inversion Principle (DIP): High-level module should not be depend on low level module 
//   both should depend on abstraction or interface .

class MySQLDatabase{
    public void connect(){
        System.out.println("Mysql Database connected ");
    }
}

class App{
    private MySQLDatabase db = new MySQLDatabase();
    public void start(){
        db.connect();
    }
}
// Class App is tightly coupled  to MySQLDatabase class

// Correct way 
interface Database{
    void connect();
}
class Mysql implements Database{
    public void connect(){
        System.out.println("MySql Database connected !!");
    }
}

class PostgreSql implements Database{
    public void connect(){
        System.out.println("PostgreSql Connected !!");
    }
}

class APP{
    private Database db;
    APP(Database db){
        this.db = db;
    }
    public void  start(){
        db.connect();
    }
}

// Another Example : 
interface Database1{
    void save(String data);
}

class MySQLDatabase1 implements Database1 {
    @Override
    public void save(String data) {
        System.out.println(
            "Executing SQL Query: INSERT INTO users VALUES('" 
            + data + "');"
        );
    }
}

class MongoDBDatabase1 implements Database1 {
    @Override
    public void save(String data) {
        System.out.println(
            "Executing MongoDB Function: db.users.insert({name: '" 
            + data + "'})"
        );
    }
}

class UserService{
    private final Database1 db;
    public UserService(Database1 db){
        this.db = db;
    }
    
    public void storeUser( String user){
        db.save(user);
    }
}

public class SolidPrinciple {
    public static void main(String[] args) {
    
    // Call the Classes of Single Responsibility Principle 
       ShoppingCart cart =new  ShoppingCart();
       cart.addProduct(new Product("Laptop", 20000));
       cart.addProduct(new Product("Mobile", 3000));
       ShoppingCartPrinter shoppingcartprinter = new ShoppingCartPrinter(cart);
       shoppingcartprinter.printInvoice();
       ShoppingCartStorage shoppingCartStorage = new ShoppingCartStorage(cart);
       shoppingCartStorage.saveToDatabase();

    //   CAll the Classes of  Open/Close Principle :-
        ShoppingCartWithOCP shopping = new ShoppingCartWithOCP();
        shopping.addProduct(new ProductWithOCP("Desktop Screen", 25000));
        shopping.addProduct(new ProductWithOCP("Laptop", 30000));

        ShoppingCartPrinterWithOCP printer = new ShoppingCartPrinterWithOCP(shopping);
        printer.printInvoice();

        Persistence sql = new SQLPersistence();
        Persistence mongo = new MongodbPersistence();
        Persistence file = new FilePersistence();
        sql.save(shopping);
        mongo.save(shopping);
        file.save(shopping);


        // Call the Classes of Liskov Substitution principle
        List<WithdrawalOnlyAccount> accounts = new ArrayList<>();
        accounts.add(new SavingAccount());
        accounts.add(new CurrectAccount());
        List<DepositeOnlyAccount> acc = new ArrayList<>();
        acc.add(new FixedTermAccount());

        BankClient client = new BankClient(acc , accounts);
        client.processTransactions();

    // Call the classes of interface Segregation principle :
        TwoDimensionalShape square = new Square(4);
        TwoDimensionalShape rectangle = new Rectangle(10, 20);
        ThreeDimensionalShap cube = new Cube(5);

        System.out.println("Your square area is "+square.area());
        System.out.println("Your Rectangle Area is "+ rectangle.area());

        System.out.println("your Cube area is  "+cube.area());
        System.out.println("your Cube Volume is "+ cube.volume());

    // call the classes of Dependency inversion :
        MySQLDatabase1 sql1 = new MySQLDatabase1();
        MongoDBDatabase1 mongo1 = new MongoDBDatabase1();

        UserService service = new UserService(sql1);
        service.storeUser("Rajesh Kumar");

        UserService service2 = new UserService(mongo1);
        service2.storeUser("Sourabh Pattidar");

    }
}
