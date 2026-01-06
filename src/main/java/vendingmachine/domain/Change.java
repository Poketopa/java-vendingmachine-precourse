package vendingmachine.domain;

import java.util.HashMap;
import java.util.Map;

public class Change {
    private static Map<Coin, Integer> map = new HashMap<>();

    public static void setMap(){
        for(Coin coin : Coin.values()){
            map.put(coin, 0);
        }
    }

    public static void getChange(int money){
        for(Coin coin : Coin.values()){
            while(money - coin.getAmount() >= 0){
                map.put(coin, map.get(coin) + 1);
                money -= coin.getAmount();
            }
        }
    }

    public static int get(Coin coin){
        return map.get(coin);
    }
}
