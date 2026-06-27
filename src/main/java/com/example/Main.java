package com.example;

import com.example.model.Item;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Item> cartItems = List.of(
                new Item("Electronics", 100),
                new Item("Clothing", 50),
                new Item("Books", 20),
                new Item("Toys", 30),
                new Item("Groceries", 10));

     DiscountEngine discountEngine = new DiscountEngine(cartItems);
      List<Item> discountItem =  discountEngine.processDiscounts(10,5);
      for(Item item:discountItem ){
          System.out.println("Category: "+item.category()+" Price: "+item.price());
      }
    }
}