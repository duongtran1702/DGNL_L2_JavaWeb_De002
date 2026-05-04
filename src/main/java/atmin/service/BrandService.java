package atmin.service;

import atmin.model.Brand;
import atmin.repository.BrandRepository;
import atmin.repository.DeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BrandService {
    private final BrandRepository brandRepository;
    private final DeviceRepository deviceRepository;

    public Brand findById(Long id) {
        return brandRepository.findById(id).orElse(null);
    }

    public List<Brand> findAll() {
        return brandRepository.findAll();
    }

    public void save(Brand brand) {
        brandRepository.save(brand);
    }

    @org.springframework.transaction.annotation.Transactional
    public void delete(Long brandId) {
        if (brandId != null && brandRepository.existsById(brandId)) {
            deviceRepository.updateBrandToNullByBrandId(brandId);
            brandRepository.deleteById(brandId);
        }
    }
}

