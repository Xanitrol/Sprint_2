package model;

import model.constants.Color;
import model.constants.Discount;

public class Apple extends Food implements Discountable {

    private final String color;

    public Apple(int amount, double price, String color) {
        this.amount = amount;
        this.price = price;
        this.color = color;
        this.isVegetarian = true;
    }

    @Override
    public double getDiscount() {
        if (color.equals(Color.RED)) {
            return Discount.RED;
        }
        return 0;
    }
}