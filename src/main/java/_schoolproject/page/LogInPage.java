import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class LogInPage extends GridPane {

    public LogInPage(){
        setUpView();
    }
    Button loginBtn = new Button("LogIn");
    Button signUpBtn = new Button("SignUp");
    Label usernameLabel = new Label("Username");
    TextField usernameTf = new TextField();
    Label passwordLabel = new Label("Password");
    TextField passwordTf = new TextField();

    GridPane pane = new GridPane();

    public Button getLoginBtn() {
        return loginBtn;
    }

    public Button getSignUpBtn() {
        return signUpBtn;
    }

    public Label getUsernameLabel() {
        return usernameLabel;
    }

    public TextField getUsernameTf() {
        return usernameTf;
    }

    public Label getPasswordLabel() {
        return passwordLabel;
    }

    public TextField getPasswordTf() {
        return passwordTf;
    }

    public GridPane getPane() {
        return pane;
    }

    public void setUpView(){
        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(0, 10, 0, 10));
        this.setVgap(10);
        this.setHgap(10);

        this.add(usernameLabel,0,0);
        this.add(usernameTf,1,0);
        this.add(passwordLabel,0,1);
        this.add(passwordTf,1,1);
    }
}
