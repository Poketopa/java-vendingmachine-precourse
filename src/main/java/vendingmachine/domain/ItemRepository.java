package vendingmachine.domain;

import java.util.ArrayList;
import java.util.List;

public class ItemRepository {
    private static List<Item> items = new ArrayList<>();

    public static void add(Item item){
        items.add(item);
    }

    public static int findMinValue(){
        int min = Integer.MAX_VALUE;
        for(Item item : items){
            min = Math.min(min, item.getPrice());
        }
        return min;
    }

    public static boolean isItemRemain(){
        boolean flag = false;
        for(Item item : items){
            if(item.getQuantity() > 0){
                flag = true;
            }
        }
        return flag;
    }

    public static Item getItem(String name){
        for(Item item : items){
            if(item.getName().equals(name)){
                return item;
            }
        }
        return null;
    }
}
