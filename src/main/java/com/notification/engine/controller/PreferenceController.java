package com.notification.engine.controller;

import com.notification.engine.entity.NotificationPreference;
import com.notification.engine.repository.NotificationPreferenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/preferences")
@RequiredArgsConstructor
public class PreferenceController {

    private final NotificationPreferenceRepository repository;

    @PostMapping
    public ResponseEntity<NotificationPreference>
    savePreference(
            @RequestBody NotificationPreference preference) {

        return ResponseEntity.ok(
                repository.save(preference)
        );
    }
}