package vendingmachine.view;

import java.util.Map;
import vendingmachine.domain.Change;
import vendingmachine.domain.Coin;

public class OutputView {
    public void printHaveCoins(Map<Coin, Integer> map){
        System.out.println("자판기가 보유한 동전");
        for(Coin coin : Coin.values()){
            System.out.println(coin.getAmount() + "원 - " + map.get(coin) + "개");
        }
        System.out.println();
    }

    public void printRemainMoney(int money){
        System.out.println("투입 금액: " + money + "원");
        System.out.println("구매할 상품명을 입력해 주세요.");
    }

    public void printResult(int money){
        System.out.println("투입 금액: " + money + "원\n잔돈");
        for(Coin coin : Coin.values()){
            if(Change.get(coin) == 0) continue;
            System.out.println(coin.getAmount() + "원 - " + Change.get(coin) + "개");
        }
    }

    public void printVendingMachineMoneyError(){
        System.out.println("[ERROR] 자판기가 가진 금액은 10으로 나누어 떨어지는 자연수여야 합니다.");
    }

    public void printItemParseError(){
        System.out.println("[ERROR] 잘못된 입력 포맷입니다.");
    }
}
