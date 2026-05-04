package atmin.service.Impl;

import atmin.model.Device;
import atmin.repository.DeviceRepository;
import atmin.service.IDeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeviceService implements IDeviceService {
    private final DeviceRepository deviceRepository;

    @Override
    public Page<Device> filter(String name, Long brandId, Pageable pageable) {

        if ((name == null || name.trim().isEmpty()) && (brandId == null || brandId <= 0)) {
            return deviceRepository.findAll(pageable);
        }
        
        String searchName = (name != null && !name.trim().isEmpty()) ? name.trim() : null;
        Long searchBrandId = (brandId != null && brandId > 0) ? brandId : null;
        
        return deviceRepository.filter(searchName, searchBrandId, pageable);
    }

    @Override
    public void save(Device device) {
        deviceRepository.save(device);
    }

    @Override
    public Device findById(Long id) {
        return deviceRepository.findById(id).orElse(null);
    }

    @Override
    public void delete(Long id) {
        deviceRepository.deleteById(id);
    }
}
