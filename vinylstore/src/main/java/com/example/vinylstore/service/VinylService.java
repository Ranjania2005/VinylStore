package com.example.vinylstore.service;

import com.example.vinylstore.model.Vinyl;
import java.util.List;

public interface VinylService {

    Vinyl saveVinyl(Vinyl vinyl);

    List<Vinyl> getAllVinyls();

    Vinyl getVinylById(Long id);

    Vinyl updateVinyl(Long id, Vinyl vinyl);

    void deleteVinyl(Long id);
}