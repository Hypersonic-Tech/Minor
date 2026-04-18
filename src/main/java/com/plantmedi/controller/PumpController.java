package com.plantmedi.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pump")
@CrossOrigin
public class PumpController {

    @PostMapping("/{plantId}")
    public String controlPump(@PathVariable String plantId,
                              @RequestParam boolean status) {

        if (status) {
            return "Pump ON for plant " + plantId;
        } else {
            return "Pump OFF for plant " + plantId;
        }
    }
}