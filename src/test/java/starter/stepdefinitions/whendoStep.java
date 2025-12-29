package starter.stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SendKeys;
import net.serenitybdd.screenplay.questions.Text;
import starter.whenDo.MyListScreen;
import starter.whenDo.TaskDetailScreen;

import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isNotPresent;
import static net.serenitybdd.screenplay.questions.WebElementQuestion.the;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;

public class whendoStep {
    @Given("{actor} is using whenDo")
    public void adminIsUsingWhenDo(Actor actor) {

    }

    @When("{actor} creates a new task")
    public void heCreatesANewTask(Actor actor, Map<String, String> data) {
        actor.attemptsTo(Click.on(MyListScreen.addTaskButton));
        actor.attemptsTo(SendKeys.of(data.get("title")).into(TaskDetailScreen.titleTextBox));
        actor.attemptsTo(SendKeys.of(data.get("note")).into(TaskDetailScreen.notesTextBox));
        actor.attemptsTo(Click.on(TaskDetailScreen.saveButton));
    }

    @Then("{actor} should see the task {string}")
    public void heShouldSeeTheTask(Actor actor, String expected) {
        actor.should(
                seeThat("verify the created task",
                        Text.of(MyListScreen.getTaskByTitle(expected)),
                        equalTo(expected))
        );
    }

    @Given("{actor} deletes the task {string}")
    public void heDeletesTheTask(Actor actor, String title) {
        actor.attemptsTo(
                Click.on(MyListScreen.getTaskByTitle(title)),
                Click.on(TaskDetailScreen.deleteButton)
        );
    }

    @Then("{actor} should not see the task {string}")
    public void heShouldNotSeeTheTask(Actor actor, String title) {
        actor.should(
                seeThat(the(MyListScreen.getTaskByTitle(title)), isNotPresent())
        );
    }
}
