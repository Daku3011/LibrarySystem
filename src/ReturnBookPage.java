import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ReturnBookPage {

    private String email;

    public ReturnBookPage(String email) {
        this.email = email;
    }

    public Scene getReturnScene(Stage stage, String username) {

        Label title = new Label("Return Book");
        title.setStyle(UIHelper.title);

        TextField bookId = new TextField();
        bookId.setPromptText("Book ID");

        Label msg = new Label();

        Button returnBtn = new Button("Return Book");
        returnBtn.setStyle(UIHelper.primaryBtn);

        Button backBtn = new Button("Back");
        backBtn.setStyle(UIHelper.secondaryBtn);

        returnBtn.setOnAction(e -> {
            boolean ok = BookManager.returnBook(bookId.getText());
            msg.setText(ok ? "Book Returned!" : "Book Not Found!");
            bookId.clear();
        });

        backBtn.setOnAction(e ->
                stage.setScene(new DashboardPage(email).getDashboardScene(stage, username))
        );

        VBox root = new VBox(15, title, bookId, returnBtn, backBtn, msg);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        return new Scene(root, 400, 400);
    }
}
