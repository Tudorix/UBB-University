package Domain;

import java.time.LocalDateTime;

public class FriendRequest extends Entity<Long> {

    private final int senderId;
    private final int receiverId;
    private FriendRequestStatus status;
    private final LocalDateTime timestamp;

    public FriendRequest(Long id, int senderId, int receiverId, FriendRequestStatus status, LocalDateTime timestamp) {
        super(id);
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.timestamp = timestamp;
        this.status = status;
    }

    public Long getId() {
        return super.getId();
    }

    public int getSenderId() {
        return senderId;
    }

    public int getReceiverId() {
        return receiverId;
    }

    public FriendRequestStatus getStatus() {
        return status;
    }

    public void setStatus(FriendRequestStatus status) {
        this.status = status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
