package starter.calculator.accion;


import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;



public class MainScreen {

    public static Target fiveButton = Target.the("five button")
            .located(By.id("com.android.calculator2:id/digit_5"));

    public static Target nineButton = Target.the("nine button")
            .located(By.id("com.android.calculator2:id/digit_9"));

    public static Target addButton = Target.the("add button")
            .located(By.id("com.android.calculator2:id/op_add"));

    public static Target equalButton = Target.the("equal button")
            .located(By.id("com.android.calculator2:id/eq"));

    public static Target resultLabel = Target.the("result label")
            .located(By.id("com.android.calculator2:id/result"));

    public static Target subButton = Target.the("sub button")
            .located(By.id("com.android.calculator2:id/op_sub"));

    public static Target mulButton = Target.the("mul button")
            .located(By.id("com.android.calculator2:id/op_mul"));

    public static Target divButton = Target.the("div button")
            .located(By.id("com.android.calculator2:id/op_div"));

    public static Target twoButton = Target.the("two button")
            .located(By.id("com.android.calculator2:id/digit_2"));

    public static Target threeButton = Target.the("three button")
            .located(By.id("com.android.calculator2:id/digit_3"));


}
