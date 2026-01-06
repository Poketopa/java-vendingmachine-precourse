package vendingmachine.util;

import vendingmachine.domain.Item;
import vendingmachine.domain.ItemRepository;

public class ItemParser {
    public static void parseItem(String input){
        String[] split = input.replace("[", "").replace("]", "").split(";");
        for(String str : split){
            String[] itemInfo = str.split(",");
            Item item = new Item(itemInfo[0], Integer.parseInt(itemInfo[1]), Integer.parseInt(itemInfo[2]));
            ItemRepository.add(item);
        }
    }
}
