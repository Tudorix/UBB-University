package Validator;

import Domain.FriendRequest;

public class FriendRequestValidator implements Validator<FriendRequest> {
    @Override
    public void validate(FriendRequest entity) {
        if (entity.getSenderId() <= 0) {
            throw new IllegalArgumentException("Sender ID must be a positive integer.");
        }
        if (entity.getReceiverId() <= 0) {
            throw new IllegalArgumentException("Receiver ID must be a positive integer.");
        }
        if (entity.getSenderId() == entity.getReceiverId()) {
            throw new IllegalArgumentException("Sender and receiver cannot be the same user.");
        }

        if (entity.getStatus() == null) {
            throw new IllegalArgumentException("Status cannot be null.");
        }

        if (entity.getTimestamp() == null) {
            throw new IllegalArgumentException("Timestamp cannot be null.");
        }
    }
}
