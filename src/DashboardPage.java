import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashboardPage {

    private String userEmail;

    public DashboardPage(String email) {
        this.userEmail = email;
    }

 public Scene getDashboardScene(Stage stage, String username) {
    Label title = new Label("Library Dashboard");
    title.setStyle("-fx-font-size: 32px; -fx-text-fill: white; -fx-font-weight: bold;");
    Label welcome = new Label("Welcome, " + username);
    welcome.setStyle("-fx-font-size: 20px; -fx-text-fill: white;");

    Button issueBtn = new Button("Issue Book");
    issueBtn.setOnAction(e -> {
        IssueBookPage issue = new IssueBookPage(userEmail);
        stage.setScene(issue.getIssueScene(stage, username));
    });

    Button returnBtn = new Button("Return Book");
    returnBtn.setOnAction(e -> {
        ReturnBookPage returnPage = new ReturnBookPage(userEmail);
        stage.setScene(returnPage.getReturnScene(stage, username));
    });

    Button searchBtn = new Button("Search Book");
    searchBtn.setOnAction(e -> {
        SearchBookPage search = new SearchBookPage(userEmail);
        stage.setScene(search.getSearchScene(stage, username));
    });

    VBox root = new VBox(15);
    root.setAlignment(Pos.CENTER);
    root.setPadding(new Insets(40));
    root.getChildren().addAll(title, welcome, issueBtn, returnBtn, searchBtn);
    root.setStyle("-fx-background-color: linear-gradient(to bottom right, #3c1053, #ad5389); -fx-font-family: 'Arial';");
    return new Scene(root, 500, 500);
}
}

