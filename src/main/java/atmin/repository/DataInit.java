package atmin.repository;

import atmin.model.Brand;
import atmin.model.Device;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInit implements CommandLineRunner {

    private final BrandRepository brandRepository;
    private final DeviceRepository deviceRepository;

    @Override
    public void run(String @NonNull ... args) {
        if (!brandRepository.existsByName("Apple")) {
            Brand brand1 = new Brand(null, "Apple", "Apple Brand", null);
            Brand brand2 = new Brand(null, "Samsung", "Samsung Brand", null);

            brandRepository.saveAll(List.of(brand1, brand2));

            Device device1 = new Device(null, "Device 1", "ATMIN001", 20000000.0, LocalDate.now(),
                    "https://i.pravatar.cc/150?u=a", brand1, true);
            Device device2 = new Device(null, "Device 2", "ATMIN002", 20000000.0, LocalDate.now(),
                    "https://i.pravatar.cc/150?u=b", brand2, true);
            Device device3 = new Device(null, "Device 2", "ATMIN002", 20000000.0, LocalDate.now(),
                    "https://i.pravatar.cc/150?u=b", brand2, true);
            Device device4 = new Device(null, "Device 2", "ATMIN002", 20000000.0, LocalDate.now(),
                    "https://i.pravatar.cc/150?u=b", brand2, true);
            Device device5 = new Device(null, "Device 2", "ATMIN002", 20000000.0, LocalDate.now(),
                    "https://i.pravatar.cc/150?u=b", brand2, true);
            Device device6 = new Device(null, "Device 2", "ATMIN002", 20000000.0, LocalDate.now(),
                    "https://i.pravatar.cc/150?u=b", brand2, true);

            deviceRepository.saveAll(List.of(device1, device2, device3, device4, device5, device6));
        }
    }
}