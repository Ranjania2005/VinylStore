package com.example.vinylstore.service;

import com.example.vinylstore.model.Vinyl;
import com.example.vinylstore.repository.VinylRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VinylServiceImpl implements VinylService {

    @Autowired
    private VinylRepository vinylRepository;

    @Override
    public Vinyl saveVinyl(Vinyl vinyl) {
        return vinylRepository.save(vinyl);
    }

    @Override
    public List<Vinyl> getAllVinyls() {
        return vinylRepository.findAll();
    }

    @Override
    public Vinyl getVinylById(Long id) {
        return vinylRepository.findById(id).orElse(null);
    }

    @Override
    public Vinyl updateVinyl(Long id, Vinyl vinyl) {
        Vinyl existing = vinylRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setTitle(vinyl.getTitle());
            existing.setArtist(vinyl.getArtist());
            existing.setPrice(vinyl.getPrice());
            existing.setStock(vinyl.getStock());

            return vinylRepository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteVinyl(Long id) {
        vinylRepository.deleteById(id);
    }
}