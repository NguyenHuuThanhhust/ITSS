package swing;

import swing.CalculatorController;
import swing.CalculatorModel;
import swing.CalculatorView;

public class MVCSwing {
    public static void main(String[] args) {
        CalculatorView theView = new CalculatorView();
        CalculatorModel theModel = new CalculatorModel();
        CalculatorController theController = new CalculatorController(theView, theModel);
        theView.setVisible(true);
    }
}
