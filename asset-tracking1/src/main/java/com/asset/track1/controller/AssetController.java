package com.asset.track1.controller;

import com.asset.track1.entities.Asset;
import com.asset.track1.service.impl.AssetService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/assets")
public class AssetController {

    private final AssetService service;

    public AssetController(AssetService service) {
        this.service = service;
    }

    @PostMapping
    public Asset create(@RequestBody Asset asset) {
        return service.create(asset);
    }

    @GetMapping
    public List<Asset> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Asset getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PatchMapping("/{id}")
    public Asset update(@PathVariable Long id, @RequestBody Asset asset) {
        return service.update(id, asset);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.softDelete(id);
    }

}
