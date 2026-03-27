package com.example.vinylstore.controller;

import com.example.vinylstore.model.Vinyl;
import com.example.vinylstore.service.VinylService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vinyls")
public class VinylController {

    @Autowired
    private VinylService vinylService;

    // Add Vinyl
    @PostMapping
    public Vinyl addVinyl(@RequestBody Vinyl vinyl) {
        return vinylService.saveVinyl(vinyl);
    }

    // Get All Vinyls
    @GetMapping
    public List<Vinyl> getAllVinyls() {
        return vinylService.getAllVinyls();
    }

    // Get Vinyl by ID
    @GetMapping("/{id}")
    public Vinyl getVinyl(@PathVariable Long id) {
        return vinylService.getVinylById(id);
    }

    // Update Vinyl
    @PutMapping("/{id}")
    public Vinyl updateVinyl(@PathVariable Long id,
                             @RequestBody Vinyl vinyl) {
        return vinylService.updateVinyl(id, vinyl);
    }

    // Delete Vinyl
    @DeleteMapping("/{id}")
    public String deleteVinyl(@PathVariable Long id) {
        vinylService.deleteVinyl(id);
        return "Vinyl deleted successfully";
    }
}