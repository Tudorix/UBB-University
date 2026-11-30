package GUI;

import Domain.User;
import Domain.FriendRequest;
import Domain.FriendRequestStatus;
import Service.FriendRequestService;
import Service.FriendshipService;
import Service.UserService;
import Exceptions.RepositoryException;
import Exceptions.ValidationException;
import Utils.Observer.Observer;
import Utils.Paging.Page;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.io.IOException;

public class MainController implements Observer {

    private UserService userService;
    private FriendshipService friendshipService;
    private FriendRequestService friendRequestService;

    @FXML
    private TableView<User> usersTable;

    @FXML
    private TableView<User> friendsTable;

    @FXML
    private TableView<FriendRequest> friendRequestsTable;

    @FXML
    private TableColumn<User, Integer> idColumn;

    @FXML
    private TableColumn<User, String> nameColumn;

    @FXML
    private TableColumn<User, String> emailColumn;

    @FXML
    private TableColumn<User, Integer> ageColumn;

    @FXML
    private TableColumn<User, String> friendNameColumn;

    @FXML
    private TableColumn<User, String> friendEmailColumn;

    @FXML
    private TableColumn<User, Integer> friendAgeColumn;

    @FXML
    private TableColumn<FriendRequest, String> requestSenderColumn;

    @FXML
    private TableColumn<FriendRequest, String> requestReceiverColumn;

    @FXML
    private TableColumn<FriendRequest, FriendRequestStatus> requestStatusColumn;

    @FXML
    private ChoiceBox<User> requestChoiceBox;

    @FXML
    private Label pageLabel;

    @FXML
    private Label friendPageLabel;

    private final ObservableList<User> usersModel =
            FXCollections.observableArrayList();

    private final ObservableList<User> friendsModel =
            FXCollections.observableArrayList();

    private final ObservableList<FriendRequest> requestsModel =
            FXCollections.observableArrayList();

    private int currentPage = 0;
    private int currentPageFriends = 0;
    private int pageSize;
    private int totalPages;
    private int totalPagesFriendships;

    @FXML
    public void initialize() {

        // Users table
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));

        // Friends table
        friendNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        friendEmailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        friendAgeColumn.setCellValueFactory(new PropertyValueFactory<>("age"));

        // Friend requests table
        requestSenderColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        userService.findUserNameById(
                                data.getValue().getSenderId()
                        )
                )
        );

        requestReceiverColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        userService.findUserNameById(
                                data.getValue().getReceiverId()
                        )
                )
        );

        requestStatusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        usersTable.setItems(usersModel);
        friendsTable.setItems(friendsModel);
        friendRequestsTable.setItems(requestsModel);

        // Display usernames in ChoiceBox
        requestChoiceBox.setConverter(new StringConverter<User>() {
            @Override
            public String toString(User user) {
                return user == null ? "" : user.getName();
            }

            @Override
            public User fromString(String string) {
                return null;
            }
        });

        // Selected user listener
        usersTable.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {

                    currentPageFriends = 0;

                    if (newValue != null) {
                        refreshSelectedUser(newValue);
                    } else {
                        clearSelectedUser();
                    }
                });
    }

    // ==================== SERVICES ====================

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setUserService(UserService userService) {
        this.userService = userService;
        userService.addObserver(this);
        loadUsers();
    }

    public void setFriendshipService(FriendshipService friendshipService) {
        this.friendshipService = friendshipService;
    }

    public void setFriendRequestService(FriendRequestService service) {
        this.friendRequestService = service;
        service.addObserver(this);
    }

    // ==================== LOAD DATA ====================

    private void loadUsers() {
        Page<User> userPage = userService.pagedUsers(currentPage, pageSize);

        totalPages = (int) Math.ceil(
                (double) userPage.getTotalNumberOfElements() / pageSize
        );

        if (currentPage >= totalPages && currentPage > 0) {
            currentPage = Math.max(0, totalPages - 1);
            userPage = userService.pagedUsers(currentPage, pageSize);
        }

        usersModel.setAll(userPage.getElementsOnPage());

        pageLabel.setText("Page " +
                (totalPages == 0 ? 0 : currentPage + 1)
                + "/" + totalPages);
    }

    private void loadFriendsForSelectedUser(User selectedUser) {

        Page<User> friendPage = friendshipService.getFriendships(
                currentPageFriends,
                pageSize,
                selectedUser.getName()
        );

        totalPagesFriendships = (int) Math.ceil(
                (double) friendPage.getTotalNumberOfElements() / pageSize
        );

        if (currentPageFriends >= totalPagesFriendships
                && currentPageFriends > 0) {

            currentPageFriends = Math.max(0, totalPagesFriendships - 1);

            friendPage = friendshipService.getFriendships(
                    currentPageFriends,
                    pageSize,
                    selectedUser.getName()
            );
        }

        friendsModel.setAll(friendPage.getElementsOnPage());

        friendPageLabel.setText("Page " +
                (totalPagesFriendships == 0 ? 0 : currentPageFriends + 1)
                + "/" + totalPagesFriendships);
    }

    private void loadFriendRequests(User selectedUser) {
        requestsModel.setAll(
                friendRequestService.getReceivedFriendRequests(
                        selectedUser.getId()
                )
        );
    }

    private void loadAvailableUsers(User selectedUser) {
        requestChoiceBox.getItems().setAll(
                friendRequestService.getAvailableUsers(
                        selectedUser.getId()
                )
        );

        requestChoiceBox.getSelectionModel().clearSelection();
    }

    private void refreshSelectedUser(User selectedUser) {

        if (friendshipService != null) {
            loadFriendsForSelectedUser(selectedUser);
        }

        if (friendRequestService != null) {
            loadFriendRequests(selectedUser);
            loadAvailableUsers(selectedUser);
        }
    }

    private void clearSelectedUser() {
        friendsModel.clear();
        requestsModel.clear();

        requestChoiceBox.getSelectionModel().clearSelection();
        requestChoiceBox.getItems().clear();

        currentPageFriends = 0;
        totalPagesFriendships = 0;

        friendPageLabel.setText("Page 0/0");
    }

    // ==================== PAGINATION ====================

    @FXML
    public void next() {
        if (currentPage < totalPages - 1) {
            currentPage++;
            loadUsers();
        }
    }

    @FXML
    public void previous() {
        if (currentPage > 0) {
            currentPage--;
            loadUsers();
        }
    }

    @FXML
    public void nextFriends() {
        User selectedUser = usersTable.getSelectionModel().getSelectedItem();

        if (selectedUser != null &&
                currentPageFriends < totalPagesFriendships - 1) {

            currentPageFriends++;
            loadFriendsForSelectedUser(selectedUser);
        }
    }

    @FXML
    public void previousFriends() {
        User selectedUser = usersTable.getSelectionModel().getSelectedItem();

        if (selectedUser != null && currentPageFriends > 0) {
            currentPageFriends--;
            loadFriendsForSelectedUser(selectedUser);
        }
    }

    // ==================== USER CRUD ====================

    @FXML
    public void addUser() throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/GUI/edit-user-view.fxml")
        );

        Stage stage = new Stage();
        Scene scene = new Scene(loader.load());

        stage.setScene(scene);

        EditUserController controller = loader.getController();
        controller.setUserService(userService);

        stage.setTitle("Add User");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    @FXML
    public void editUser() throws IOException {

        User selectedUser = usersTable.getSelectionModel().getSelectedItem();

        if (selectedUser == null) {
            MessageAlert.showError("Please select a user to edit.");
            return;
        }

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/GUI/edit-user-view.fxml")
        );

        Stage stage = new Stage();
        Scene scene = new Scene(loader.load());

        stage.setScene(scene);

        EditUserController controller = loader.getController();
        controller.setUserService(userService);
        controller.setUser(selectedUser);

        stage.setTitle("Edit User");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    @FXML
    public void deleteUser() {

        User selectedUser = usersTable.getSelectionModel().getSelectedItem();

        if (selectedUser == null) {
            MessageAlert.showError("Please select a user to delete.");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Delete User");
        confirmation.setHeaderText("Delete " + selectedUser.getName() + "?");
        confirmation.setContentText("This action cannot be undone.");

        if (confirmation.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) {
            return;
        }

        try {
            userService.removeUser(selectedUser.getId());
        } catch (ValidationException | RepositoryException |
                 IllegalArgumentException e) {
            MessageAlert.showError(e.getMessage());
        }
    }

    // ==================== FRIEND REQUESTS ====================

    @FXML
    public void sendFriendRequest() {

        User sender = usersTable.getSelectionModel().getSelectedItem();
        User receiver = requestChoiceBox.getValue();

        if (sender == null || receiver == null) {
            MessageAlert.showError("Please select a sender and a receiver.");
            return;
        }

        try {
            friendRequestService.sendFriendRequest(
                    sender.getId(),
                    receiver.getId()
            );
        } catch (ValidationException | RepositoryException |
                 IllegalArgumentException e) {
            MessageAlert.showError(e.getMessage());
        }
    }

    @FXML
    public void acceptFriendRequest() {

        User selectedUser = usersTable.getSelectionModel().getSelectedItem();

        FriendRequest request =
                friendRequestsTable.getSelectionModel().getSelectedItem();

        if (selectedUser == null || request == null) {
            MessageAlert.showError("Please select a friend request.");
            return;
        }

        try {
            friendRequestService.acceptFriendRequest(
                    request.getId(),
                    selectedUser.getId()
            );
        } catch (ValidationException | RepositoryException |
                 IllegalArgumentException e) {
            MessageAlert.showError(e.getMessage());
        }
    }

    @FXML
    public void rejectFriendRequest() {

        User selectedUser = usersTable.getSelectionModel().getSelectedItem();

        FriendRequest request =
                friendRequestsTable.getSelectionModel().getSelectedItem();

        if (selectedUser == null || request == null) {
            MessageAlert.showError("Please select a friend request.");
            return;
        }

        try {
            friendRequestService.rejectFriendRequest(
                    request.getId(),
                    selectedUser.getId()
            );
        } catch (ValidationException | RepositoryException |
                 IllegalArgumentException e) {
            MessageAlert.showError(e.getMessage());
        }
    }

    // ==================== OBSERVER ====================

    @Override
    public void update() {

        User selectedUser = usersTable.getSelectionModel().getSelectedItem();

        loadUsers();

        usersTable.getSelectionModel().clearSelection();

        if (selectedUser != null) {
            for (User user : usersModel) {
                if (user.getId().equals(selectedUser.getId())) {

                    usersTable.getSelectionModel().select(user);
                    return;
                }
            }
        }

        clearSelectedUser();
    }
}