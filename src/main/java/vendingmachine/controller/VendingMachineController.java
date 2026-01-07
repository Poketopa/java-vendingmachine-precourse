package vendingmachine.controller;

import java.util.HashMap;
import java.util.Map;
import vendingmachine.domain.Coin;
import vendingmachine.util.BuyingOperator;
import vendingmachine.util.ItemParser;
import vendingmachine.util.VendingMachineCoinMaker;
import vendingmachine.view.InputView;
import vendingmachine.view.OutputView;

public class VendingMachineController {
    InputView inputView;
    OutputView outputView;

    public VendingMachineController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run(){
        int input = inputView.inputVendingMachineMoney();

        // 코인 맵
        Map<Coin, Integer> map = new HashMap<>();
        for(Coin coin : Coin.values()){
            map.put(coin, 0);
        }

        // 자판기가 보유한 동전 만들기
        VendingMachineCoinMaker.makeCoin(map, input);

        // 동전 출력하기
        outputView.printHaveCoins(map);

        // 상품등 Repository에 넣기
        ItemParser.parseItem(inputView.inputItems());

        int inputMoney = inputView.inputMoney();

        BuyingOperator.operate(inputMoney, inputView, outputView, map);
    }
}
