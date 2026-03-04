package javafx;
import javafx.CalculatorModel;
import javafx.CalculatorView;

public class CalculatorController {
    private CalculatorView theView;
    private CalculatorModel theModel;

    public CalculatorController(CalculatorView theView, CalculatorModel theModel) {
        this.theView = theView;
        this.theModel = theModel;

        this.theView.getCalculateButton().setOnAction(e -> {
            try{
                int firstNumber = theView.getFirstNumber();
                int secondNumber = theView.getSecondNumber();

                theModel.addTwoNumbers(firstNumber, secondNumber);
                theView.setCalcSolution(theModel.getCalculationValue());
            }
            catch(NumberFormatException ex){
                System.out.println(ex);
                theView.displayErrorMessage("Nhập 2 số nguyên");
            }
        });
    }
}

