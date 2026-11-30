package GUI;

import Domain.User;
import Service.UserService;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditUserController {
    private UserService userService;

    @FXML
    private TextField nameField;

    @FXML
    private TextField emailField;

    @FXML
    private TextField ageField;

    private User selectedUser;

    public void setUser(User user)
    {
        this.selectedUser = user;
        nameField.setText(user.getName());
        emailField.setText(user.getEmail());
        ageField.setText(String.valueOf(user.getAge()));
    }

    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    @FXML
    public void save(){
        try {

            if(selectedUser == null){
                String name = nameField.getText();
                String email = emailField.getText();
                int age = Integer.parseInt(ageField.getText());

                userService.addUser(name, email, age, 0);
                closeWindow();
                return;
            }
            else{
                int id = selectedUser.getId();
                String name = nameField.getText();
                String email = emailField.getText();
                int age = Integer.parseInt(ageField.getText());

                userService.updateUser(id, name, email, age);
                closeWindow();
            }
        } catch (NumberFormatException e) {
            MessageAlert.showError("Invalid input: " + e.getMessage());
        } catch (Exception e) {
            MessageAlert.showError("Error: " + e.getMessage());
        }
    }

    @FXML
    public void cancel(){
        nameField.clear();
        emailField.clear();
        ageField.clear();
        closeWindow();
    }

    private void closeWindow() {
        Stage stage = (Stage) nameField.getScene().getWindow();
        stage.close();
    }
}
