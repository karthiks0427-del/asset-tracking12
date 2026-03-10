package com.asset.track1.service.impl;

import com.asset.track1.entities.Asset;
import com.asset.track1.repository.AssetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetService {

    private final AssetRepository repo;

    public AssetService(AssetRepository repo) {
        this.repo = repo;
    }

    public Asset create(Asset asset) {
        return repo.save(asset);
    }

    public List<Asset> getAll() {
        return repo.findByDeletedFalse();
    }

    public Asset getById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Asset update(Long id, Asset newAsset) {

        Asset asset = repo.findById(id).orElseThrow();

        if(newAsset.getName()!=null)
            asset.setName(newAsset.getName());

        if(newAsset.getType()!=null)
            asset.setType(newAsset.getType());

        if(newAsset.getSerialNumber()!=null)
            asset.setSerialNumber(newAsset.getSerialNumber());

        return repo.save(asset);
    }

    public void softDelete(Long id) {

        Asset asset = repo.findById(id).orElseThrow();
        asset.setDeleted(true);
        repo.save(asset);

    }

}
