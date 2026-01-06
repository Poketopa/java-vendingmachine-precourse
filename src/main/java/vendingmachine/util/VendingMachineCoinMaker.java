package vendingmachine.util;

import camp.nextstep.edu.missionutils.Randoms;
import java.io.Console;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import vendingmachine.domain.Coin;

public class VendingMachineCoinMaker {
    public static void makeCoin(Map<Coin, Integer> map, int money){
        for(Coin coin : Coin.values()){
            int canMakeCoin = money / coin.getAmount();
            List<Integer> numberList = new ArrayList<>();
            for(int i=0;i<=canMakeCoin;i++){
                numberList.add(i);
            }
            int makeCoin = Randoms.pickNumberInList(numberList);
            map.put(coin, map.get(coin) + makeCoin);
            money -= makeCoin * coin.getAmount();
        }
    }
}
