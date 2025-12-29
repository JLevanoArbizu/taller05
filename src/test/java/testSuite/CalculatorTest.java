package testSuite;

import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.questions.Text;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import starter.calculator.accion.MainScreen;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.equalTo;

@ExtendWith(SerenityJUnit5Extension.class)
public class CalculatorTest {

    @BeforeEach
    public void openApp(){
        OnStage.setTheStage(new OnlineCast()); // Inicia el hub de Appium
    }
    @Test
    public void testCalculatorSum(){
        theActorCalled("Jose Admin").attemptsTo(Click.on(MainScreen.fiveButton));
        theActorInTheSpotlight().attemptsTo(Click.on(MainScreen.addButton));
        theActorInTheSpotlight().attemptsTo(Click.on(MainScreen.nineButton));
        theActorInTheSpotlight().attemptsTo(Click.on(MainScreen.equalButton));

                theActorInTheSpotlight().should(
                seeThat("verify the addition result",
                        Text.of(MainScreen.resultLabel),
                        equalTo("14"))
        );
    }
}
