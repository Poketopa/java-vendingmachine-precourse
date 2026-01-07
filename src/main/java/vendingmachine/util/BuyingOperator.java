package vendingmachine.util;

import java.util.Map;
import vendingmachine.domain.Change;
import vendingmachine.domain.Coin;
import vendingmachine.domain.Item;
import vendingmachine.domain.ItemRepository;
import vendingmachine.view.InputView;
import vendingmachine.view.OutputView;

public class BuyingOperator {
    public static void operate(int money, InputView inputView, OutputView outputView, Map<Coin, Integer> map){
        int minValue = ItemRepository.findMinValue();

        money = getMoney(money, inputView, outputView, minValue);

        Change.setMap();
        Change.getChange(money, map);

        outputView.printResult(money);
    }

    private static int getMoney(int money, InputView inputView, OutputView outputView, int minValue) {
        while(money >= minValue
        && ItemRepository.isItemRemain()){
            outputView.printRemainMoney(money);
            String buyItemName = inputView.inputBuyItem();

            Item item = ItemRepository.getItem(buyItemName);
            item.buy();
            money -= item.getPrice();
        }
        return money;
    }
}
