import model.Meat;
import model.Apple;
import model.Food;
import model.constants.Color;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100);
        Apple redApple = new Apple(10, 50, Color.RED);
        Apple greenApple = new Apple(8, 60, Color.GREEN);
        Food[] foods = {meat, redApple, greenApple};

        ShoppingCart cart = new ShoppingCart(foods);

        System.out.println("Продукты без скидки:" + " " + cart.getTotalPrice() + " " + "рублей");
        System.out.println("Продукты со скидкой:" + " " + cart.getTotalPriceWithDiscount() + " " + "рублей");
        System.out.println("Продукты вегетерианские:" + " " + cart.getVegetarianTotalPrice() + " " + "рублей");
    }
}
