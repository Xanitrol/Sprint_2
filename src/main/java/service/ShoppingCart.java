package service;

import model.Discountable;
import model.Food;

public class ShoppingCart {
    private final Food[] foods;

    public ShoppingCart(Food[] foods) {
        this.foods = foods;
    }

    public double getTotalPrice() {
        double sum = 0;
        for (Food food : foods) {
            sum = sum + food.getAmount() * food.getPrice();
        }
        return sum;
    }

    public double getTotalPriceWithDiscount() {
        double sum = 0;
        for (Food food : foods) {
            double cost = food.getAmount() * food.getPrice();
            double discount = 0;
            if (food instanceof Discountable) {
                discount = ((Discountable) food).getDiscount();
            }
            sum = sum + cost * (1 - discount / 100);
        }
        return sum;
    }

    public double getVegetarianTotalPrice() {
        double sum = 0;

        for (Food food : foods) {
            if (food.isVegetarian()) {
                sum = sum + food.getAmount() * food.getPrice();
            }
        }
        return sum;
    }
}