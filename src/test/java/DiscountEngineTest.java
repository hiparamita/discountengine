import com.example.DiscountEngine;
import com.example.model.Item;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DiscountEngineTest {
    DiscountEngine discountEngine;
    @BeforeEach
    public  void setup(){
        List<Item> cartItems = List.of(
                new Item("Electronics", 100),
                new Item("Clothing", 50),
                new Item("Books", 20),
                new Item("Toys", 30),
                new Item("Groceries", 10));
        discountEngine = new DiscountEngine(cartItems);
    }

    @Test
    public void testDiscount(){
     List<Item> discountItems = discountEngine.processDiscounts(20,5);
    Item electronicsItem = discountItems.stream().filter(item -> item.category().equalsIgnoreCase("Electronics")).findFirst().orElse(null);
     assertEquals(75, electronicsItem.price());
    }

}
