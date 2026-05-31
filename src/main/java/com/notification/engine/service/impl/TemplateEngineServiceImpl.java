package com.notification.engine.service.impl;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.notification.engine.service.TemplateEngineService;

@Service
public class TemplateEngineServiceImpl
        implements TemplateEngineService {

    @Override
    public String processTemplate(
            String template,
            Map<String, String> variables) {

        String finalMessage = template;

        for (Map.Entry<String, String> entry
                : variables.entrySet()) {

            finalMessage = finalMessage.replace(
                    "{" + entry.getKey() + "}",
                    entry.getValue()
            );
        }

        return finalMessage;
    }
}