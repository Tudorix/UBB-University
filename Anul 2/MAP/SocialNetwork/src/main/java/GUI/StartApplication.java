package GUI;

import Domain.FriendRequest;
import Domain.Friendship;
import Domain.User;
import Exceptions.RepositoryException;
import Exceptions.ValidationException;
import Repository.Repository;
import Repository.factory.RepositoryFactory;
import Service.FriendRequestService;
import Service.FriendshipService;
import Service.UserService;
import UI.UI;
import Validator.Validator;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

import Validator.FriendshipValidator;
import Validator.UserValidator;
import javafx.scene.control.Alert;
import Validator.FriendRequestValidator;

public class StartApplication extends javafx.application.Application {
    @Override
    public void start(javafx.stage.Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/GUI/main-view.fxml")
        );

        Scene scene = new Scene(loader.load());
        primaryStage.setScene(scene);

        MainController controller = loader.getController();
        try {
            Validator<User> validator1 = new UserValidator();
            Validator<Friendship> validatorF = new FriendshipValidator();
            Validator<FriendRequest> validatorFR = new FriendRequestValidator();

            Validator<User> checkUsername = User -> {
                if(User.getName().length() < 3){
                    throw new ValidationException("Username not long enough!");
                }
            };

            Validator<User> validatorU = validator1.andThen(checkUsername);

            RepositoryFactory factory = new RepositoryFactory();
            Repository<Integer, User> userRepository =
                    factory.createUserRepository(validatorU);
            Repository<Integer, Friendship> friendshipRepository =
                    factory.createFriendshipRepository(validatorF, userRepository);
            Repository<Long, FriendRequest> friendRequestRepository =
                    factory.createFriendRequestRepository(validatorFR);


            UserService userService = new UserService(userRepository, friendshipRepository);
            FriendshipService friendshipService =
                    new FriendshipService(friendshipRepository, userService);
            FriendRequestService friendRequestService =
                    new FriendRequestService(friendRequestRepository, userService, friendshipService, validatorFR);


            controller.setPageSize(factory.getPageSize());
            controller.setUserService(userService);
            controller.setFriendshipService(friendshipService);
            controller.setFriendRequestService(friendRequestService);

            primaryStage.setTitle("Social Network");
            primaryStage.show();
        } catch (ValidationException | RepositoryException e) {
            MessageAlert.showError("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
