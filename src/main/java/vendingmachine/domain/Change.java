package vendingmachine.domain;

import java.util.HashMap;
import java.util.Map;

public class Change {
    private static Map<Coin, Integer> changeMap = new HashMap<>();

    public static void setMap(){
        for(Coin coin : Coin.values()){
            changeMap.put(coin, 0);
        }
    }

    public static void getChange(int money, Map<Coin, Integer> map){
        for(Coin coin : Coin.values()){
            money = getMoney(money, map, coin);
        }
    }

    private static int getMoney(int money, Map<Coin, Integer> map, Coin coin) {
        while(money - coin.getAmount() >= 0
        && map.get(coin) > 0){
            map.put(coin, map.get(coin) - 1);
            changeMap.put(coin, changeMap.get(coin) + 1);
            money -= coin.getAmount();
        }
        return money;
    }

    public static int get(Coin coin){
        return changeMap.get(coin);
    }
}
