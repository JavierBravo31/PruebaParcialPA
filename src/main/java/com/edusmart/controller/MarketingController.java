package com.edusmart.controller;

import com.edusmart.service.EduSmartAIService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MarketingController {

    private final EduSmartAIService aiService;

    public MarketingController(EduSmartAIService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/api/edusmart/publicidad/{tema}/{audiencia}")
    public String generarPublicidad(
            @PathVariable String tema,
            @PathVariable String audiencia) {

        return aiService.generarPublicidad(tema, audiencia);
    }
}