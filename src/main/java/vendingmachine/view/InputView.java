package vendingmachine.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public int inputVendingMachineMoney(){
        System.out.println("자판기가 보유하고 있는 금액을 입력해 주세요.");
        return Integer.parseInt(Console.readLine());
    }

    public String inputItems(){
        System.out.println("상품명과 가격, 수량을 입력해 주세요.");
        String input = Console.readLine();
        System.out.println();
        return input;
    }

    public int inputMoney(){
        try{
            return getMoney();
        } catch(Exception e){
            throw new IllegalArgumentException();
        }
    }

    private static int getMoney() {
        System.out.println("투입 금액을 입력해 주세요.");
        int input =  Integer.parseInt(Console.readLine());
        System.out.println();
        return input;
    }

    public String inputBuyItem(){
        String input =  Console.readLine();
        System.out.println();
        return input;
    }
}
