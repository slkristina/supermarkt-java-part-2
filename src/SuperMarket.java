import java.util.List;

public class SuperMarket {
   List<Product> products;
   String name;

   public SuperMarket(List<Product> products, String name) {
       this.name = name;
       this.products = products;
   }


    public void buyBread(int amount) {
        buyItem(amount, "bread");
    }

    public void buyFruit(int amount) {
        buyItem(amount, "fruit");
    }

    public void buyCheese(int amount) {
        buyItem(amount, "cheese");
    }

    public void buyToiletPaper(int amount) {
        buyItem(amount, "toiletPaper");
    }


    public void buyItem(int amount, String productName) {
        switch (productName) {
            case "bread" -> handleBreadBuy(amount, productName);
            case "fruit" -> handleFruitBuy(amount, productName);
            case "toiletPaper" -> handleToiletPaperBuy(amount, productName);
            case "cheese" -> handleCheeseBuy(amount, productName);
            default -> handleNotAvailable();
        }


    }

    private static void handleNotAvailable() {
        System.out.println("Dit hebben we niet");
    }

    private void handleCheeseBuy(int amount, String productName) {
        if (cheese.amount >= amount) {
            cheese.amount = cheese.amount - amount;
            System.out.println(amount + " stuks " + productName + " gekocht, er zijn nog " + cheese.amount + " stuks over.");
        } else {
            System.out.println("Helaas, er zijn nog maar " + cheese.amount + " broden");
        }
    }

    private void handleToiletPaperBuy(int amount, String productName) {
        if (toiletPaper.amount >= amount) {
            toiletPaper.amount = toiletPaper.amount - amount;
            System.out.println(amount + " stuks " + productName + " gekocht, er zijn nog " + toiletPaper.amount + " stuks over.");
        } else {
            System.out.println("Helaas, er zijn nog maar " + toiletPaper.amount + " broden");
        }
    }

    private void handleFruitBuy(int amount, String productName) {
        if (fruit.amount >= amount) {
            fruit.amount = fruit.amount - amount;
            System.out.println(amount + " stuks " + productName + " gekocht, er zijn nog " + fruit.amount + " stuks over.");
        } else {
            System.out.println("Helaas, er zijn nog maar " + fruit.amount + " broden");
        }
    }

    private void handleBreadBuy(int amount, String productName) {
        if (bread.amount >= amount) {
            bread.amount = bread.amount - amount;
            System.out.println(amount + " stuks " + productName + " gekocht, er zijn nog " + bread.amount + " stuks over.");
        } else {
            System.out.println("Helaas, er zijn nog maar " + bread.amount + " broden");
        }
    }
}