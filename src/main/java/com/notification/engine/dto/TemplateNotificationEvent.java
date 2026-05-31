package com.notification.engine.dto;

import java.util.Map;

public class TemplateNotificationEvent {

    private String eventType;

    private String userId;

    private String channel;

    private String templateName;

    private Map<String, String> variables;

    public TemplateNotificationEvent() {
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

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getTemplateName() {
        return templateName;
    }

    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }

    public Map<String, String> getVariables() {
        return variables;
    }

    public void setVariables(Map<String, String> variables) {
        this.variables = variables;
    }

    @Override
    public String toString() {
        return "TemplateNotificationEvent{" +
                "eventType='" + eventType + '\'' +
                ", userId='" + userId + '\'' +
                ", channel='" + channel + '\'' +
                ", templateName='" + templateName + '\'' +
                ", variables=" + variables +
                '}';
    }
}