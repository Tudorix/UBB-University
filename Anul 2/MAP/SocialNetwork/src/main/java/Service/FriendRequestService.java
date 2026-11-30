package Service;

import Domain.FriendRequest;
import Domain.FriendRequestStatus;
import Domain.User;
import Repository.Repository;
import Utils.Observer.Observable;
import Utils.Observer.Observer;
import Validator.Validator;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FriendRequestService implements Observable {

    private final Repository<Long, FriendRequest> requestRepo;
    private final UserService userService;
    private final FriendshipService friendshipService;
    private final Validator<FriendRequest> validator;

    private final List<Observer> observers = new ArrayList<>();

    public FriendRequestService(
            Repository<Long, FriendRequest> requestRepo,
            UserService userService,
            FriendshipService friendshipService,
            Validator<FriendRequest> validator) {

        this.requestRepo = requestRepo;
        this.userService = userService;
        this.friendshipService = friendshipService;
        this.validator = validator;
    }

    /**
     * Sends a friend request from one user to another.
     *
     * @param senderId   the ID of the user sending the request
     * @param receiverId the ID of the user receiving the request
     * @throws IllegalArgumentException if the users are already friends or if a pending request exists
     */
    public void sendFriendRequest(Integer senderId, Integer receiverId) {

        FriendRequest request = new FriendRequest(
                null,
                senderId,
                receiverId,
                FriendRequestStatus.PENDING,
                LocalDateTime.now()
        );

        validator.validate(request);

        String senderName = userService.findUserNameById(senderId);
        String receiverName = userService.findUserNameById(receiverId);

        if (senderName == null || receiverName == null) {
            throw new IllegalArgumentException("User not found!");
        }

        if (userService.getFriends(senderId).contains(receiverName)) {
            throw new IllegalArgumentException("You are already friends!");
        }

        for (FriendRequest existing : requestRepo.findAll()) {

            boolean sameDirection =
                    senderId.equals(existing.getSenderId())
                            && receiverId.equals(existing.getReceiverId());

            boolean oppositeDirection =
                    receiverId.equals(existing.getSenderId())
                            && senderId.equals(existing.getReceiverId());

            if ((sameDirection || oppositeDirection)
                    && existing.getStatus() == FriendRequestStatus.PENDING) {

                throw new IllegalArgumentException(
                        "A pending friend request already exists!");
            }
        }

        requestRepo.save(request);
        notifyObservers();
    }

    /**
     * Validates a friend request response (accept or reject).
     *
     * @param requestId the ID of the friend request
     * @param userId    the ID of the user responding to the request
     * @return the validated friend request
     * @throws IllegalArgumentException if the request is not found, if the user is not the receiver, or if the request has already been answered
     */
    private FriendRequest validateResponse(Long requestId, Integer userId) {

        FriendRequest request = requestRepo.findOne(requestId);

        if (request == null) {
            throw new IllegalArgumentException("Friend request not found!");
        }

        if (userId == null || !userId.equals(request.getReceiverId())) {
            throw new IllegalArgumentException(
                    "Only the receiver can respond to this request!");
        }

        if (request.getStatus() != FriendRequestStatus.PENDING) {
            throw new IllegalArgumentException(
                    "This request has already been answered!");
        }

        return request;
    }

    /**
     * Accepts a friend request.
     *
     * @param requestId the ID of the friend request
     * @param userId    the ID of the user accepting the request
     */
    public void acceptFriendRequest(Long requestId, Integer userId) {
        FriendRequest request = validateResponse(requestId, userId);

        friendshipService.addFriendship(
                0,
                userService.findUserNameById(request.getSenderId()),
                userService.findUserNameById(request.getReceiverId()),
                LocalDateTime.now()
        );

        request.setStatus(FriendRequestStatus.ACCEPTED);
        requestRepo.update(request);

        notifyObservers();
    }

    /**
     * Rejects a friend request.
     *
     * @param requestId the ID of the friend request
     * @param userId    the ID of the user rejecting the request
     */
    public void rejectFriendRequest(Long requestId, Integer userId) {

        FriendRequest request = validateResponse(requestId, userId);

        request.setStatus(FriendRequestStatus.REJECTED);
        requestRepo.update(request);

        notifyObservers();
    }

    /**
     * Retrieves all friend requests received by a specific user.
     *
     * @param userId the ID of the user
     * @return a list of friend requests received by the user
     */
    public List<FriendRequest> getReceivedFriendRequests(Integer userId) {
        List<FriendRequest> requests = new ArrayList<>();

        for (FriendRequest request : requestRepo.findAll()) {
            if (userId.equals(request.getSenderId()) ||
                    userId.equals(request.getReceiverId())) {
                requests.add(request);
            }
        }

        return requests;
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }

    /**
     * Retrieves a list of users who are available to send friend requests to the specified user.
     *
     * @param userId the ID of the user for whom to find available users
     * @return a list of available users
     */
    public List<User> getAvailableUsers(Integer userId) {

        List<User> availableUsers = new ArrayList<>();
        var friends = userService.getFriends(userId);

        Iterable<FriendRequest> requests = requestRepo.findAll();

        for (User user : userService.getAllUsers()) {

            if (user.getId().equals(userId)) {
                continue;
            }

            if (friends.contains(user.getName())) {
                continue;
            }

            boolean pendingRequest = false;

            for (FriendRequest request : requests) {

                boolean sameDirection =
                        userId.equals(request.getSenderId())
                                && user.getId().equals(request.getReceiverId());

                boolean oppositeDirection =
                        userId.equals(request.getReceiverId())
                                && user.getId().equals(request.getSenderId());

                if ((sameDirection || oppositeDirection)
                        && request.getStatus() == FriendRequestStatus.PENDING) {

                    pendingRequest = true;
                    break;
                }
            }

            if (!pendingRequest) {
                availableUsers.add(user);
            }
        }

        return availableUsers;
    }
}