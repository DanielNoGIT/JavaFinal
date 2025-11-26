package main;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
//import java.net.URL;
//import controller.LojaController;


import java.io.IOException;

// 1. Esta classe herda de 'Application'
public class LojaApp extends Application {

    // 2. Este é o método principal da aplicação JavaFX
    @Override
    public void start(Stage primaryStage) throws IOException {
        
        // 3. Carrega o arquivo FXML 
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/loja-view.fxml"));
        Parent root = loader.load();

        // 4. Configura a "cena" (o conteúdo da janela)
        Scene scene = new Scene(root);

        // 5. Configura a "janela" (o Stage)
        primaryStage.setTitle("🛒 Sistema de Loja TechStore");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Carrega o arquivo CSS para estilizar a cena
        scene.getStylesheets().add(getClass().getResource("/view/style.css").toExternalForm());
    }

    // 6. O 'main' tradicional, que agora só serve para 'lançar' o JavaFX
    public static void main(String[] args) {
        launch(args);
    }
}