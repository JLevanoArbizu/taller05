package starter.whenDo;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class TaskDetailScreen {

    public static Target titleTextBox = Target.the("title TextBox")
            .located(By.id("com.vrproductiveapps.whendo:id/noteTextTitle"));

    public static Target notesTextBox = Target.the("notes TextBox")
            .located(By.id("com.vrproductiveapps.whendo:id/noteTextNotes"));

    public static Target saveButton = Target.the("save Button")
            .located(By.id("com.vrproductiveapps.whendo:id/saveItem"));

    public static Target deleteButton = Target.the("delete Button")
            .located(By.id("com.vrproductiveapps.whendo:id/deleteItem"));


}

/*
    // Campos para el título, notas y botón de guardado
    public TextBox titleTextBox = new TextBox(By.id("com.vrproductiveapps.whendo:id/noteTextTitle"));
    public TextBox notesTextBox = new TextBox(By.id("com.vrproductiveapps.whendo:id/noteTextNotes"));
    public Button saveButton = new Button(By.id("com.vrproductiveapps.whendo:id/saveItem"));

 */