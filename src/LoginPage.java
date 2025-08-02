import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;



public class LoginPage extends Application {
     private static final String ADD_USERS="INSERT INTO USERS VALUES(?,?,?)";
    TextField T1,t;
    PasswordField p;
    Button b2,registerBtn;
    
    
    public void start(Stage primaryStage) {
        showLoginPage(primaryStage);
    }
 
    private void showLoginPage(Stage primaryStage) {
        Label L1 = new Label("Mini Ecommerce App");
        L1.setFont(Font.font("Arial", 26));
        L1.setTextFill(Color.DARKBLUE);

       Label user = new Label("Email:");
       T1 = new TextField();
       T1.setPromptText("Enter your email");
       
        Label pass = new Label("Password:");
        PasswordField p = new PasswordField();
        p.setPromptText("Enter your password");
        
        

        Button b1 = new Button("Login");
        b1.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white;");
        b1.setPrefWidth(100);

        Button b2 = new Button("Sign Up");
        b2.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
        b2.setPrefWidth(100);

        Label message = new Label();

        VBox main = new VBox();
        main.setAlignment(Pos.CENTER);
        main.setSpacing(10);
        main.setPadding(new Insets(10, 10, 10, 10));
        main.getChildren().addAll(L1, user, T1, pass, p, b1, message, b2);

        Scene s1 = new Scene(main, 400, 350);
        primaryStage.setScene(s1);
        primaryStage.setTitle("Login - Mini Ecommerce App");
        primaryStage.setHeight(800);
        primaryStage.setWidth(800);
        primaryStage.setResizable(true);
        primaryStage.setMaximized(true);
        primaryStage.show();
        

  b1.setOnAction(e -> {
    String enteredEmail = T1.getText();
    String enteredPass = p.getText();

    if (!isValidEmail(enteredEmail)) {
        message.setText("Please enter a valid email.");
        message.setTextFill(Color.RED);
        return;
    }
    try {
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mini_ecommerce_app","root","");
        PreparedStatement st = con.prepareStatement("SELECT * FROM USERS WHERE email = ? AND password = ?");
        st.setString(1, enteredEmail);
        st.setString(2, enteredPass);
        var rs = st.executeQuery();

        if (rs.next()) {
            message.setText("Welcome!");
            message.setTextFill(Color.GREEN);
            showDashboard(primaryStage, rs.getString("username"));
        } else {
            message.setText("Email or password is incorrect.");
            message.setTextFill(Color.RED);
        }

        rs.close();
        st.close();
        con.close();

    } catch (Exception ex) {
        message.setText("Error: " + ex.getMessage());
        message.setTextFill(Color.RED);
    }
});


        
        b2.setOnAction(e -> showSignUpPage(primaryStage));
    }
    private boolean isValidEmail(String email) {
        return email != null && email.matches("^\\S+@\\S+\\.\\S+$");
}

    private void showSignUpPage(Stage stage) {
    Label L1 = new Label("Create New Account");
    L1.setFont(Font.font("Arial", 24));
    L1.setTextFill(Color.DARKBLUE);

    Label u = new Label("Username:");
    TextField t = new TextField();
    t.setPromptText("Enter your username");

    Label emailLabel = new Label("Email:");
    TextField T1 = new TextField();
    T1.setPromptText("Enter your email");

    Label passLabel = new Label("Password:");
    PasswordField p = new PasswordField();
    p.setPromptText("Enter your password");

    TextField PasswordField = new TextField();
    PasswordField.setPromptText("Choose a password");
    PasswordField.setVisible(false);
    PasswordField.setManaged(false);
    p.textProperty().bindBidirectional(PasswordField.textProperty());

    CheckBox showPasswordCheckBox = new CheckBox("Show Password");
    showPasswordCheckBox.setOnAction(e -> {
        boolean show = showPasswordCheckBox.isSelected();
        PasswordField.setVisible(show);
        PasswordField.setManaged(show);
        p.setVisible(!show);
        p.setManaged(!show);
    });

    Button registerBtn = new Button("Register");
    
    registerBtn.setOnAction(e -> {
    if (T1.getText().isEmpty() || p.getText().isEmpty() || t.getText().isEmpty()) {
        Alert a = new Alert(Alert.AlertType.ERROR, "Please fill in all fields.");
        a.show();
    } else {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mini_ecommerce_app", "root", "");
            PreparedStatement st = con.prepareStatement("INSERT INTO USERS VALUES (?, ?, ?)");
            st.setString(1, t.getText());
            st.setString(2, T1.getText());
            st.setString(3, p.getText());
            st.execute();
            Alert a = new Alert(Alert.AlertType.INFORMATION, "One user added successfully.");
            a.show();
            showLoginPage(stage);
        } catch (Exception ex) {
            Alert a = new Alert(Alert.AlertType.ERROR, ex.getMessage());
            a.show();
        }
    }
});

    registerBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
    registerBtn.setPrefWidth(100);

    Button backBtn = new Button("Back");
    backBtn.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
    backBtn.setPrefWidth(100);

    Label message = new Label();
    

    VBox main = new VBox();
    main.setSpacing(10);
    main.setAlignment(Pos.CENTER);
    main.setPadding(new Insets(10, 10, 10, 10));
    main.getChildren().addAll(L1, u, t, emailLabel, T1, passLabel, p, PasswordField, showPasswordCheckBox, registerBtn, message, backBtn);
    Scene signUpScene = new Scene(main, 400, 400);
    stage.setScene(signUpScene);

    backBtn.setOnAction(e -> showLoginPage(stage));
}


    private void showDashboard(Stage stage, String username) {
    Label L1 = new Label("Welcome " + username + " to the Mini Ecommerce Dashboard");
    L1.setFont(Font.font(20));
    L1.setTextFill(Color.WHITE);

    Button productsBtn = new Button("View Products");
    productsBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
    productsBtn.setOnAction(e -> showProductsPage(stage, username));

    Button logoutBtn = new Button("Log Out");
    logoutBtn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
    logoutBtn.setOnAction(e -> {
        Cart.clear();
        showLoginPage(stage);
    });

    Button aboutBtn = new Button("About Page");
    aboutBtn.setStyle("-fx-background-color: #f1c40f; -fx-text-fill: white;");
    aboutBtn.setOnAction(e -> showAboutPage(stage));

    Button settingsBtn = new Button("Settings");
    settingsBtn.setStyle("-fx-background-color: #8e44ad; -fx-text-fill: white;");
    settingsBtn.setOnAction(e -> showSettingsPage(stage, username));

    Image helpIcon = new Image("file:assets/help.png");
    ImageView helpView = new ImageView(helpIcon);
    helpView.setFitHeight(16);
    helpView.setFitWidth(16);

    Button helpBtn = new Button("Help", helpView);
    helpBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
    helpBtn.setTooltip(new Tooltip("Click to get help and usage instructions"));
    helpBtn.setOnAction(e -> showHelpPage(stage, username));

    Button faqBtn = new Button("FAQ");
    faqBtn.setStyle("-fx-background-color: #e67e22; -fx-text-fill: white;");
    faqBtn.setOnAction(e -> showFAQPage(stage, username));

    BorderPane main = new BorderPane();

    VBox root = new VBox(20, L1);
    root.setAlignment(Pos.CENTER);
    root.setStyle("-fx-background-color: #2ecc71;");
    root.setPadding(new Insets(10, 10, 10, 10));

    ToolBar bar = new ToolBar(productsBtn, aboutBtn, settingsBtn, helpBtn, faqBtn, logoutBtn);

    main.setTop(bar);
    main.setCenter(root);

    Scene dashboardScene = new Scene(main, 900, 600);
    stage.setScene(dashboardScene);
}

    private void showProductsPage(Stage stage, String username) {
    Label L1 = new Label("Available Products");
    L1.setFont(Font.font("Arial", 24));
    L1.setTextFill(Color.DARKBLUE);

    VBox product1 = createProductCard("Laptop", "High-performance laptop for work and gaming", 1200);
    VBox product2 = createProductCard("Smartphone", "Latest model with amazing features", 800);
    VBox product3 = createProductCard("Headphones", "Noise-cancelling headphones", 200);
    VBox product4 = createProductCard("AirPods", "Noise-cancelling headphones", 300);

    Button cart = new Button("View Cart");
    cart.setStyle("-fx-background-color: #f39c12; -fx-text-fill: white;");
    cart.setOnAction(e -> showCartPage(stage, username));

    Button Btn = new Button("Back to Dashboard");
    Btn.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
    Btn.setOnAction(e -> showDashboard(stage, username));

    VBox container = new VBox(20, L1, product1, product2, product3,product4, cart, Btn);
    container.setAlignment(Pos.CENTER);
    container.setPadding(new Insets(10, 10, 10, 10));

    Scene productScene = new Scene(container, 600, 600);
    stage.setScene(productScene);
}

    private VBox createProductCard(String name, String description, double price) {
    Label L1 = new Label(name);
    L1.setFont(Font.font("Arial", 18));
    L1.setTextFill(Color.BLACK);

    Label L2 = new Label(description);
    L2.setTextFill(Color.GRAY);

    Label L3 = new Label("Price: $" + price);
    L3.setTextFill(Color.DARKGREEN);

    Button B2 = new Button("Buy");
    B2.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white;");
    B2.setOnAction(e -> {
        Cart.addItem(name, price);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Product Added");
        alert.setHeaderText(null);
        alert.setContentText(name + " added to cart.");
        alert.showAndWait();
    });

    VBox card = new VBox(10, L1, L2, L3, B2);
    card.setPadding(new Insets(10, 10, 10, 10));
    card.setStyle("-fx-border-color: #bdc3c7; -fx-border-width: 1; -fx-background-color: #ecf0f1;");
    card.setPrefWidth(400);
    card.setAlignment(Pos.CENTER);
    
    return card;
}

    private void showCartPage(Stage stage, String username) {
    Label L1 = new Label("Your Shopping Cart");
    L1.setFont(Font.font("Arial", 24));
    L1.setTextFill(Color.DARKBLUE);

    VBox v = new VBox(10);
    v.setAlignment(Pos.CENTER);

    for (CartItem i : Cart.getItems()) {
        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER);

        Label itemLabel = new Label(i.getName() + " - $" + i.getPrice());
        Button removeBtn = new Button("Remove");
        removeBtn.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
        removeBtn.setOnAction(e -> {
            Cart.removeItem(i.getName());
            showCartPage(stage, username);
        });

        row.getChildren().addAll(itemLabel, removeBtn);
        v.getChildren().add(row);
    }

    Label L2 = new Label("Total: $" + Cart.getTotalPrice());
    L2.setFont(Font.font("Arial", 18));
    L2.setTextFill(Color.FORESTGREEN);

    Button B1 = new Button("Confirm Order ✅");
    B1.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white;");
    B1.setOnAction(e -> {
    if (Cart.getItems().isEmpty()) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Cart is Empty");
        alert.setHeaderText(null);
        alert.setContentText("Your cart is empty. Please add items before confirming the order.");
        alert.showAndWait();
    } else {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Order Confirmed");
        alert.setHeaderText(null);
        alert.setContentText("Your order has been placed successfully!");
        alert.showAndWait();
        Cart.clearCart();
        showCartPage(stage, username);
    }
});


    Button clear = new Button("Clear Cart");
    clear.setStyle("-fx-background-color: #c0392b; -fx-text-fill: white;");
    clear.setOnAction(e -> {
        Cart.clearCart();
        showCartPage(stage, username);
    });

    Button back = new Button("Back to Products");
    back.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
    back.setOnAction(e -> showProductsPage(stage, username));

    VBox container = new VBox(20, L1, v, L2, B1, clear, back);
    container.setAlignment(Pos.CENTER);
    container.setPadding(new Insets(10, 10, 10, 10));
    Scene cartScene = new Scene(container, 600, 600);
    stage.setScene(cartScene);
    
    
    
}
    private void showAboutPage(Stage stage) {
    Label title = new Label("About the App");
    title.setFont(Font.font("Arial", 24));
    title.setTextFill(Color.DARKBLUE);

    Label info = new Label("MiniCart is a simple desktop e-commerce application.\n\n" +
        "Main features include:\n" +
        "- User registration and login\n" +
        "- Browsing and viewing product details\n" +
        "- Adding products to a shopping cart\n" +
        "- Checkout and invoice generation\n" +
        "- Order tracking and user settings\n\n" +
        "MiniCart was developed using JavaFX and MySQL\n" +
        "as part of the Object-Oriented Programming 2 course\n" +
        "at Applied Science Private University.");
    info.setFont(Font.font(16));
    info.setTextFill(Color.BLACK);
    info.setWrapText(true);
    info.setAlignment(Pos.CENTER);

    Button backBtn = new Button("Back");
    backBtn.setStyle("-fx-background-color: #95a5a6; -fx-text-fill: white;");
    backBtn.setOnAction(e -> showDashboard(stage, "User"));

    VBox layout = new VBox(20, title, info, backBtn);
    layout.setAlignment(Pos.CENTER);
    layout.setPadding(new Insets(10, 10, 10, 10));

    Scene aboutScene = new Scene(layout, 500, 300);
    stage.setScene(aboutScene);
}

 private void showSettingsPage(Stage stage, String currentUser) {
    Label title = new Label("Settings");
    title.setFont(Font.font("Arial", 24));
    title.setTextFill(Color.DARKBLUE);
    Label passwordLabel = new Label("New Password:");
    PasswordField newPasswordField = new PasswordField();

    Button saveBtn = new Button("Save Changes");
    saveBtn.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white;");
    saveBtn.setOnAction(e -> {
        String newPassword = newPasswordField.getText().trim();
        if (!newPassword.isEmpty()) {
            updateUserPassword(currentUser, newPassword);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("(Updated)");
            alert.setHeaderText(null);
            alert.setContentText("Password updated successfully!");
            alert.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("(Error)");
            alert.setHeaderText(null);
            alert.setContentText("Please enter a new password");
            alert.showAndWait();
        }
    });

    Button backBtn = new Button("Back");
    backBtn.setStyle("-fx-background-color: #7f8c8d; -fx-text-fill: white;");
    backBtn.setOnAction(e -> showDashboard(stage, currentUser));

    VBox layout = new VBox(15, title, passwordLabel, newPasswordField, saveBtn, backBtn);
    layout.setPadding(new Insets(10, 10, 10, 10));
    layout.setAlignment(Pos.CENTER);
    Scene settingsScene = new Scene(layout, 500, 300);
    stage.setScene(settingsScene);
}

private void updateUserPassword(String username, String newPassword) {
    String url = "jdbc:mysql://localhost:3306/mini_ecommerce_app";String dbUser ="root";String dbPass = "";
    String sql = "UPDATE users SET password = ? WHERE username = ?";

    try (Connection con1 = DriverManager.getConnection(url, dbUser, dbPass);
         PreparedStatement st = con1.prepareStatement(sql)) {

        st.setString(1, newPassword);
        st.setString(2, username);
        st.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
private void showHelpPage(Stage stage, String currentUser) {
    Label title = new Label("Help & Instructions");
    title.setFont(Font.font("Arial", 24));
    title.setTextFill(Color.DARKBLUE);

    Label instructions = new Label(
        "How to use MiniCart:\n\n" +
        "1. Log in or sign up to your account.\n"+
        "2. Browse products from the home page.\n" +
        "3. Click a product to view its details.\n" +
        "4. Add items to your shopping cart.\n" +
        "5. Go to 'Cart' to review and checkout.\n" +
        "6. Track your orders in the 'Orders' section.\n" +
        "7. Change password in 'Settings'."
    );
    instructions.setFont(Font.font("Arial", 14));
    instructions.setWrapText(true);
    instructions.setTextAlignment(TextAlignment.LEFT);

    Button backBtn = new Button("Back");
    backBtn.setStyle("-fx-background-color: #7f8c8d; -fx-text-fill: white;");
    backBtn.setOnAction(e -> showDashboard(stage, currentUser));

    VBox layout = new VBox(20, title, instructions, backBtn);
    layout.setPadding(new Insets(30));
    layout.setAlignment(Pos.CENTER_LEFT);

    Scene helpScene = new Scene(layout, 600, 400);
    stage.setScene(helpScene);
}

private void showFAQPage(Stage stage, String currentUser){
    Label title = new Label("Frequently Asked Questions");
    title.setFont(Font.font("Arial", 24));
    title.setTextFill(Color.DARKBLUE);

    Label faqContent = new Label(
        "1. How can I create an account?\n" +
        "Click 'Sign Up' and fill in the required details\n" +
        "2.How do I add a product to the cart?\n" +
        " 'Add to Cart'. (Select the product and click 'Add to Cart'.\n" +
        "3.How do I complete my purchase?\n" +
        " 'Checkout'. (Open the cart and click 'Checkout'\n" +
        "4.How can I change my password?\n" +
        " Go to 'Settings' and change your password.\n" +
        "5.Can I track my orders?\n" +
        " Yes, from the 'Orders' page.\n"
    );
    faqContent.setFont(Font.font("Arial", 14));
    faqContent.setWrapText(true);
    
    Button backBtn = new Button("Back");
    backBtn.setStyle("-fx-background-color: #7f8c8d; -fx-text-fill: white;");
    backBtn.setOnAction(e -> showDashboard(stage, currentUser));

    VBox layout = new VBox(20, title, faqContent, backBtn);
    layout.setPadding(new Insets(30));
    layout.setAlignment(Pos.CENTER_LEFT);

    Scene faqScene = new Scene(layout, 600, 400);
    stage.setScene(faqScene);
}
    
    public static void main(String[] args) {
        launch(args);
    }
} 