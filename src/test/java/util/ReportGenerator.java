package util;

import net.masterthought.cucumber.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ReportGenerator {

    public static void main(String[] args) {
        System.out.println("Report generated successfully.");

        // Obtiene la ruta absoluta de la carpeta target
        String path = new File("").getAbsolutePath() + "/target/";

        // Define la carpeta donde se guardará el reporte (JBGROUP)
        File reportFolder = new File(path + "JBGROUP");

        // Configuración del reporte con el nombre del proyecto "test"
        Configuration configuration = new Configuration(reportFolder, "test");

        // Lista de archivos JSON a procesar
        List<String> jsonList = new ArrayList<>();
        jsonList.add(path + "report.json");

        // Construcción y generación del reporte
        ReportBuilder reportBuilder = new ReportBuilder(jsonList, configuration);
        reportBuilder.generateReports();
    }
}