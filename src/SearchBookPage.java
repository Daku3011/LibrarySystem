import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class SearchBookPage {

    private String email;

    public SearchBookPage(String email) {
        this.email = email;
    }

    public Scene getSearchScene(Stage stage, String username) {

        Label title = new Label("Search Book");
        title.setStyle(UIHelper.title);

        TextField bookId = new TextField();
        bookId.setPromptText("Book ID");

        Label result = new Label();

        Button searchBtn = new Button("Search");
        searchBtn.setStyle(UIHelper.primaryBtn);

        Button backBtn = new Button("Back");
        backBtn.setStyle(UIHelper.secondaryBtn);

        searchBtn.setOnAction(e -> {
            String book = BookManager.searchBook(bookId.getText());
            result.setText(book != null ? book : "Book Not Found!");
        });

        backBtn.setOnAction(e ->
                stage.setScene(new DashboardPage(email).getDashboardScene(stage, username))
        );

        VBox root = new VBox(15, title, bookId, searchBtn, backBtn, result);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        return new Scene(root, 400, 400);
    }
}
