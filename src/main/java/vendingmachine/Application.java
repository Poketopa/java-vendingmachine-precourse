package vendingmachine;

import vendingmachine.controller.VendingMachineController;
import vendingmachine.view.InputView;
import vendingmachine.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        VendingMachineController controller = new VendingMachineController(inputView, outputView);
        controller.run();
    }
}
