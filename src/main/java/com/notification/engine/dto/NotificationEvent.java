package com.notification.engine.dto;

public class NotificationEvent {

    private String eventType;

    private String userId;

    private String message;

    private String channel;

    public NotificationEvent() {
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    @Override
    public String toString() {

        return "NotificationEvent{" +
                "eventType='" + eventType + '\'' +
                ", userId='" + userId + '\'' +
                ", message='" + message + '\'' +
                ", channel='" + channel + '\'' +
                '}';
    }
}