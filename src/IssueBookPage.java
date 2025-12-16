import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class IssueBookPage {

    private String email;

    public IssueBookPage(String email) {
        this.email = email;
    }

    public Scene getIssueScene(Stage stage, String username) {
        Label title = new Label("Issue Book");
        title.setStyle(UIHelper.title);

        Label loggedIn = new Label("Logged in as: " + email);
        loggedIn.setStyle("-fx-font-size: 12px; -fx-text-fill: #888888;");

        TextField bookId = new TextField();
        bookId.setPromptText("Book ID");

        TextField userField = new TextField();
        userField.setPromptText("Issued To (Enrollment No.)");

        Label msg = new Label();

        Button issueBtn = new Button("Issue");
        issueBtn.setStyle(UIHelper.primaryBtn);

        Button backBtn = new Button("Back");
        backBtn.setStyle(UIHelper.secondaryBtn);

       issueBtn.setOnAction(e -> {
            String id = bookId.getText().trim();
            String enrollment = userField.getText().trim();
            
            if (id.isEmpty() || enrollment.isEmpty()) {
                msg.setText("Please enter Book ID and Enrollment Number");
                return;
            }
            
            boolean success = BookManager.issueBook(id, enrollment);
            msg.setText(success ? "Book Issued Successfully!" : "Book not found or issue failed!");
            bookId.clear();
            userField.clear();
        });

        backBtn.setOnAction(e -> stage.setScene(new DashboardPage(email).getDashboardScene(stage, email)));

        VBox root = new VBox(15, title, loggedIn, bookId, userField, issueBtn, backBtn, msg);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        return new Scene(root, 400, 400);
    }
}
