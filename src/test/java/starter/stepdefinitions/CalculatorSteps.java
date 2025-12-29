package starter.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.questions.Text;
import starter.calculator.accion.MainScreen;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class CalculatorSteps {

    @Before
    public void hook() {
        OnStage.setTheStage(new OnlineCast());

    }
    @Given("{actor} is using the calculator")
    public void adminIsUsingTheCalculator(Actor actor) {
    }

    @When("{actor} adds 9 and 5")
    public void heAddsAnd(Actor actor) {

        actor.attemptsTo(Click.on(MainScreen.fiveButton));
        actor.attemptsTo(Click.on(MainScreen.addButton));
        actor.attemptsTo(Click.on(MainScreen.nineButton));
        actor.attemptsTo(Click.on(MainScreen.equalButton));

    }

    @When("{actor} subtracts 5 from 9")
    public void heSubtracts(Actor actor) {
        actor.attemptsTo(Click.on(MainScreen.nineButton));
        actor.attemptsTo(Click.on(MainScreen.subButton));
        actor.attemptsTo(Click.on(MainScreen.fiveButton));
        actor.attemptsTo(Click.on(MainScreen.equalButton));
    }

    @When("{actor} multiplies 9 by 5")
    public void heMultiplies(Actor actor) {
        actor.attemptsTo(Click.on(MainScreen.nineButton));
        actor.attemptsTo(Click.on(MainScreen.mulButton));
        actor.attemptsTo(Click.on(MainScreen.fiveButton));
        actor.attemptsTo(Click.on(MainScreen.equalButton));
    }

    @When("{actor} divides 5 by 5")
    public void heDivides(Actor actor) {
        actor.attemptsTo(Click.on(MainScreen.fiveButton));
        actor.attemptsTo(Click.on(MainScreen.divButton));
        actor.attemptsTo(Click.on(MainScreen.fiveButton));
        actor.attemptsTo(Click.on(MainScreen.equalButton));
    }

    @Then("{actor} should have the result {word}")
    public void heShouldHaveTheResult(Actor actor,String expectedResult) {

        actor.should(
                seeThat("verify the addition result",
                        Text.of(MainScreen.resultLabel),
                        equalTo(expectedResult))
        );

    }

    @ParameterType(".*")
    public Actor actor(String name) {
        return OnStage.theActorCalled(name);
    }
}
/*
theActorCalled("Jose Admin").attemptsTo(Click.on(MainScreen.fiveButton));
theActorInTheSpotlight().attemptsTo(Click.on(MainScreen.addButton));
theActorInTheSpotlight().attemptsTo(Click.on(MainScreen.nineButton));
theActorInTheSpotlight().attemptsTo(Click.on(MainScreen.equalButton));

theActorInTheSpotlight().should(
        seeThat("verify the addition result",
        Text.of(MainScreen.resultLabel),
equalTo("14"))
        );

 */