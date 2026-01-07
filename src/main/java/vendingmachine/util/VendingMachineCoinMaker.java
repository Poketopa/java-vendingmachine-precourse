package vendingmachine.util;

import camp.nextstep.edu.missionutils.Randoms;
import java.io.Console;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import vendingmachine.domain.Coin;

public class VendingMachineCoinMaker {
    public static void makeCoin(Map<Coin, Integer> map, int money){
        List<Integer> coinList = new ArrayList<>();
        for(Coin coin : Coin.values()){
            coinList.add(coin.getAmount());
        }
        while(money > 0){
            money = getMoney(map, money, coinList);
        }
    }

    private static int getMoney(Map<Coin, Integer> map, int money, List<Integer> coinList) {
        int addCoin = Randoms.pickNumberInList(coinList);
        money -= addCoin;
        for(Coin coin : Coin.values()){
            checkCoin(map, coin, addCoin);
        }
        return money;
    }

    private static void checkCoin(Map<Coin, Integer> map, Coin coin, int addCoin) {
        if(coin.getAmount() == addCoin){
            map.put(coin, map.get(coin) + 1);
        }
    }
}
