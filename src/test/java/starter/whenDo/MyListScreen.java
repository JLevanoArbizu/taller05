package starter.whenDo;


import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class MyListScreen {


    public static Target addTaskButton = Target.the("add Button")
            .located(By.id("com.vrproductiveapps.whendo:id/fab"));

    public static Target getTaskByTitle(String title) {
        return Target.the("task with title " + title)
                .located(By.xpath("//android.widget.TextView[@text='" + title + "' and not(contains(@resource-id,'text2'))]"));
    }



}

/*
    // Botón para agregar nueva tarea (+)
    public Button addTaskButton = new Button(By.id("com.vrproductiveapps.whendo:id/fab"));

    // Método dinámico para obtener la tarea por su título
    public Label getTaskByTitle(String titulo) {
        return new Label(By.xpath("//android.widget.TextView[@text='" + titulo + "' and not(contains(@resource-id,'text2'))]"));
    }
    */