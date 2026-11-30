package Repository.db;

import Domain.FriendRequest;
import Domain.FriendRequestStatus;
import Exceptions.RepositoryException;
import Repository.Repository;
import Validator.Validator;

import java.sql.*;
import java.util.ArrayList;

public class FriendRequestDbRepository implements Repository<Long, FriendRequest> {

    private final String url;
    private final String username;
    private final String password;
    private final Validator<FriendRequest> validator;

    public FriendRequestDbRepository(String url, String username, String password,
                                     Validator<FriendRequest> validator) {
        this.url = url;
        this.username = username;
        this.password = password;
        this.validator = validator;
    }

    /**
     * Finds a friend request by its ID.
     *
     * @param id the ID of the friend request
     * @return the friend request with the specified ID, or null if not found
     */
    @Override
    public FriendRequest findOne(Long id) {
        String sql = "SELECT * FROM friend_requests WHERE id = ?";

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, id);

            try (var resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int senderId = resultSet.getInt("from_id");
                    int receiverId = resultSet.getInt("to_id");
                    var status = FriendRequestStatus.valueOf(resultSet.getString("status"));
                    var timestamp = resultSet.getTimestamp("date").toLocalDateTime();

                    return new FriendRequest(id, senderId, receiverId, status, timestamp);
                }
            }

        } catch (SQLException e) {
            throw new RepositoryException("Error finding friend request with id " + id, e);
        }

        return null;
    }

    /**
     * Retrieves all friend requests from the database.
     *
     * @return an iterable collection of all friend requests
     */
    @Override
    public Iterable<FriendRequest> findAll() {
        String sql = "SELECT * FROM friend_requests";
        var friendRequests = new ArrayList<FriendRequest>();

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(sql);
             var resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Long id = resultSet.getLong("id");
                int senderId = resultSet.getInt("from_id");
                int receiverId = resultSet.getInt("to_id");
                var status = FriendRequestStatus.valueOf(resultSet.getString("status"));
                var timestamp = resultSet.getTimestamp("date").toLocalDateTime();

                friendRequests.add(
                        new FriendRequest(id, senderId, receiverId, status, timestamp)
                );
            }

        } catch (SQLException e) {
            throw new RepositoryException("Error finding all friend requests", e);
        }

        return friendRequests;
    }

    /**
     * Saves a new friend request to the database.
     *
     * @param entity the friend request to be saved
     * @return the saved friend request with its generated ID
     */
    @Override
    public FriendRequest save(FriendRequest entity) {
        validator.validate(entity);

        String sql = "INSERT INTO friend_requests (from_id, to_id, status, date) VALUES (?, ?, ?, ?) RETURNING id";

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, entity.getSenderId());
            statement.setInt(2, entity.getReceiverId());
            statement.setString(3, entity.getStatus().name());
            statement.setTimestamp(4, Timestamp.valueOf(entity.getTimestamp()));

            try (var resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    entity.setId(resultSet.getLong("id"));
                } else {
                    throw new RepositoryException("Failed to save friend request", null);
                }
            }

        } catch (SQLException e) {
            throw new RepositoryException("Error saving friend request", e);
        }

        return null;
    }

    /**
     * Deletes a friend request from the database by its ID.
     *
     * @param id the ID of the friend request to be deleted
     * @return null if the deletion was successful, or throws an exception if it failed
     */
    @Override
    public FriendRequest delete(Long id) {
        String sql = "DELETE FROM friend_requests WHERE id = ?";

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, id);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected == 0) {
                throw new RepositoryException(
                        "Failed to delete friend request with id " + id, null);
            }

        } catch (SQLException e) {
            throw new RepositoryException("Error deleting friend request with id " + id, e);
        }

        return null;
    }

    /**
     * Updates an existing friend request in the database.
     *
     * @param entity the friend request to be updated
     * @return null if the update was successful, or throws an exception if it failed
     */
    @Override
    public FriendRequest update(FriendRequest entity) {
        validator.validate(entity);

        String sql = "UPDATE friend_requests SET from_id = ?, to_id = ?, status = ?, date = ? WHERE id = ?";

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, entity.getSenderId());
            statement.setInt(2, entity.getReceiverId());
            statement.setString(3, entity.getStatus().name());
            statement.setTimestamp(4, Timestamp.valueOf(entity.getTimestamp()));
            statement.setLong(5, entity.getId());

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected == 0) {
                throw new RepositoryException(
                        "Failed to update friend request with id " + entity.getId(), null);
            }

        } catch (SQLException e) {
            throw new RepositoryException(
                    "Error updating friend request with id "
                            + entity.getId() + ": " + e.getMessage(), e);
        }

        return null;
    }
}