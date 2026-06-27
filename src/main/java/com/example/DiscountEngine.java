package com.example;

import com.example.model.Item;
import com.example.step.Transformer;
import com.example.step.Validator;

import java.util.List;

public class DiscountEngine  {
    private List<Item> cartItems;
    public  DiscountEngine(List<Item> cartItems){
        this.cartItems = cartItems;
    }

    private Validator<Item> isPriceValid(){
        return item -> item.price() > 0;
    }
    private Validator<Item> isCategoryValid(){
        return item -> !item.category().isEmpty();
    }
    private Transformer<Item, Item> applyPercentageDiscount(double percentage){
        return  item -> new Item(item.category(), (int)(item.price()*((1-percentage/100)) ));
    }
    public Transformer<Item, Item> applyFlatDiscount(int amount){
        return item -> new Item(item.category(), Math.max(0, item.price() -amount));
    }
    public List<Item> processDiscounts(double percentage, int flatDiscount){
        Validator<Item> validator = isPriceValid().and(isCategoryValid());
        Transformer<Item, Item> discountChain = applyPercentageDiscount(percentage).andThen(applyFlatDiscount(flatDiscount));
     return cartItems.stream().filter(validator::validate).map(discountChain::transform).toList();
    }
}
