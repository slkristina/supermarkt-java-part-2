import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product bread = new Product("bread", 2.50, 50 );
        Product fruit = new Product("fruit", 2.05, 100);
        Product cheese = new Product("cheese", 4.15, 69);
        Product toiletPaper = new Product("toiletPaper", 5.50, 80);
        Customer kristina = new Customer("Kristina");
        kristina.goToSuperMarket(superMarket);
        kristina.buyItem("bread", 5);

        List<Product> productList1 = new ArrayList<>();
        productList1.add(bread);
        productList1.add(fruit);
        productList1.add(toiletPaper);
        productList1.add(cheese);
        SuperMarket superMarket1 = new SuperMarket(productList1, "Halbert Eijn");

        List<Product> productList2 = new ArrayList<>();
        productList2.add(bread);
        productList2.add(fruit);
        productList2.add(toiletPaper);
        productList2.add(cheese);
        SuperMarket superMarket2 = new SuperMarket(productList2, "Dumbo");


        List<Product> productList3 = new ArrayList<>();
        productList3.add(bread);
        productList3.add(fruit);
        productList3.add(toiletPaper);
        productList3.add(cheese);
        SuperMarket superMarket3 = new SuperMarket(productList3, "Caldi");

        HashMap<String, SuperMarket> superMarketHashMap = new HashMap<>();
        superMarketHashMap.put("halbert eijn", superMarket1);
        superMarketHashMap.put("dumbo", superMarket2);
        superMarketHashMap.put("caldi", superMarket3);

    }


}