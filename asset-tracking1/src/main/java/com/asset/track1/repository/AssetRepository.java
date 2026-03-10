package com.asset.track1.repository;
import com.asset.track1.entities.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssetRepository extends JpaRepository<Asset, Long> {

    List<Asset> findByDeletedFalse();

}
