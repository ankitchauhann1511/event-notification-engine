package com.notification.engine.service;

import java.util.Map;

public interface TemplateEngineService {

    String processTemplate(
            String template,
            Map<String, String> variables
    );
}