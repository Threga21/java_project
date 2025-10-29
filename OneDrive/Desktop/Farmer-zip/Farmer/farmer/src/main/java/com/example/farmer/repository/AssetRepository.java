package com.example.farmer.repository;

import com.example.farmer.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AssetRepository extends JpaRepository<Asset, Long> {
    List<Asset> findByStatus(Asset.AssetStatus status);
    List<Asset> findByType(Asset.AssetType type);
    List<Asset> findByNameContainingIgnoreCase(String name);
}