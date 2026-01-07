package vendingmachine.controller;

import java.util.HashMap;
import java.util.Map;
import vendingmachine.domain.Coin;
import vendingmachine.domain.VendingMachineMoney;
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
        VendingMachineMoney vendingMachineMoney;
        vendingMachineMoney = getVendingMachineMoney();

        Map<Coin, Integer> map = new HashMap<>();
        for(Coin coin : Coin.values()){
            map.put(coin, 0);
        }
        VendingMachineCoinMaker.makeCoin(map, vendingMachineMoney.getMoney());
        getItems();
        outputView.printHaveCoins(map);
        int inputMoney;
        inputMoney = getInputMoney();
        BuyingOperator.operate(inputMoney, inputView, outputView, map);
    }

    private int getInputMoney() {
        int inputMoney;
        while(true){
            try{
                inputMoney = inputView.inputMoney();
                break;
            }catch(IllegalArgumentException e) {
                outputView.printItemParseError();
            }
        }
        return inputMoney;
    }

    private void getItems() {
        while(true){
            try{
                ItemParser.parseItem(inputView.inputItems());
                break;
            } catch (IllegalArgumentException e){
                outputView.printItemParseError();
            }
        }
    }

    private VendingMachineMoney getVendingMachineMoney() {
        VendingMachineMoney vendingMachineMoney;
        while(true){
            try{
                vendingMachineMoney = new VendingMachineMoney(inputView.inputVendingMachineMoney());
                break;
            } catch(IllegalArgumentException e){
                outputView.printVendingMachineMoneyError();
            }
        }
        return vendingMachineMoney;
    }
}
