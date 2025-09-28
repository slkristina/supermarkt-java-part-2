//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product bread = new Product("bread", 2.50, 50 );
        Product fruit = new Product("fruit", 2.05, 100);
        Product cheese = new Product("cheese", 4.15, 69);
        Product toiletPaper = new Product("toiletPaper", 5.50, 80);
        SuperMarket superMarket = new SuperMarket(bread, fruit, cheese, null);
        Customer kristina = new Customer("Kristina");
        kristina.goToSuperMarket(superMarket);
        kristina.buyItem("bread", 5);
    }
}