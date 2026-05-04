package atmin.controller;

import atmin.model.Brand;
import atmin.model.Device;
import atmin.repository.BrandRepository;
import atmin.service.Impl.DeviceService;
import atmin.service.upload.UploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import jakarta.validation.Valid;

@Controller
@RequiredArgsConstructor
public class DeviceController {
    private final DeviceService deviceService;
    private final BrandRepository brandRepository;
    private final UploadService uploadService;

    @GetMapping("/")
    public String home(Model model, @PageableDefault(size = 5) Pageable pageable,
                       @RequestParam(name = "search", defaultValue = "") String search,
                       @RequestParam(value = "brandId", required = false) Long brandId) {

        search = search != null ? search.trim() : "";
        brandId = (brandId != null && brandId > 0) ? brandId : null;

        Page<Device> page = deviceService.filter(search.isEmpty() ? null : search, brandId, pageable);
        model.addAttribute("search", search);
        model.addAttribute("brandId", brandId != null ? brandId : 0);
        model.addAttribute("brands", brandRepository.findAll());
        model.addAttribute("page", page);
        return "list-device";
    }

    @GetMapping("/add")
    public String add(@ModelAttribute("device") Device device, Model model) {
        if (device.getBrand() == null) {
            device.setBrand(new Brand());
        }
        model.addAttribute("brands", brandRepository.findAll());
        return "form";
    }

    @PostMapping("/add")
    public String save(@Valid @ModelAttribute Device device, BindingResult bindingResult, 
                       @RequestParam("file") MultipartFile file,
                       @RequestParam(value = "brandId", required = false) Long brandId, 
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("brands", brandRepository.findAll());
            return "form";
        }
        handleDeviceImage(device, file);
        if (brandId != null && brandId > 0) {
            Brand brand = brandRepository.findById(brandId).orElse(null);
            device.setBrand(brand);
        }
        deviceService.save(device);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Device device = deviceService.findById(id);
        if (device == null) {
            return "redirect:/";
        }
        model.addAttribute("device", device);
        model.addAttribute("brands", brandRepository.findAll());
        return "form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute Device device, BindingResult bindingResult,
                         @RequestParam("file") MultipartFile file,
                         @RequestParam(value = "brandId", required = false) Long brandId,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("brands", brandRepository.findAll());
            return "form";
        }
        
        Device existing = deviceService.findById(id);
        if (existing == null) {
            return "redirect:/";
        }

        existing.setDeviceName(device.getDeviceName());
        existing.setPrice(device.getPrice());
        existing.setManufactureDate(device.getManufactureDate());
        existing.setIsAvailable(device.getIsAvailable());

        if (file != null && !file.isEmpty()) {
            handleDeviceImage(existing, file);
        }

        if (brandId != null && brandId > 0) {
            Brand brand = brandRepository.findById(brandId).orElse(null);
            existing.setBrand(brand);
        }

        deviceService.save(existing);
        return "redirect:/";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        deviceService.delete(id);
        return "redirect:/";
    }

    private void handleDeviceImage(Device device, MultipartFile file) {
        if (file != null && !file.isEmpty()) {
            String imageUrl = uploadService.uploadFile(file);
            if (imageUrl != null) {
                device.setProductImage(imageUrl);
            }
        }
        if (device.getProductImage() == null || device.getProductImage().isEmpty()) {
            device.setProductImage("https://via.placeholder.com/150");
        }
    }
}

