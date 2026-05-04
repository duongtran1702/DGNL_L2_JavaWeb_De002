package atmin.service;

import atmin.model.Device;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;

public interface IDeviceService {
    Page<Device> filter(
            @Param("name") String name,
            @Param("brandId") Long brandId,
            Pageable pageable);
    void save(Device device);
    Device findById(Long id);
    void delete(Long id);
}
