package com.example.farmer.service;

import com.example.farmer.entity.Asset;
import com.example.farmer.repository.AssetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AssetService {
    
    @Autowired
    private AssetRepository assetRepository;
    
    public Asset save(Asset asset) {
        return assetRepository.save(asset);
    }
    
    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }
    
    public List<Asset> getAvailableAssets() {
        return assetRepository.findByStatus(Asset.AssetStatus.AVAILABLE);
    }
    
    public Optional<Asset> findById(Long id) {
        return assetRepository.findById(id);
    }
    
    public void deleteById(Long id) {
        assetRepository.deleteById(id);
    }
    
    public List<Asset> getAssetsByType(Asset.AssetType type) {
        return assetRepository.findByType(type);
    }

    public List<Asset> searchAssets(String keyword) {
        return assetRepository.findByNameContainingIgnoreCase(keyword);
    }
}