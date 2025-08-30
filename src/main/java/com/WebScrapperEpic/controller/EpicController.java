package com.WebScrapperEpic.controller;

import com.WebScrapperEpic.model.Game;
import com.WebScrapperEpic.service.EpicService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/epic")
public class EpicController {

    private final EpicService epicService;

    public EpicController(EpicService epicService) {
        this.epicService = epicService;
    }

    @GetMapping("/game/search")
    public List<Game> searchGame(@RequestParam String name) throws Exception {
        return epicService.searchGameByName(name);
    }
}
