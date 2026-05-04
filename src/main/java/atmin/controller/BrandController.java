package atmin.controller;

import atmin.model.Brand;
import atmin.service.BrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@Controller
@RequiredArgsConstructor
public class BrandController {
    private final BrandService brandService;

    @GetMapping("/brands")
    public String brands(Model model) {
        model.addAttribute("brands", brandService.findAll());
        return "list-brand";
    }

    @GetMapping("/brands/add")
    public String add(@ModelAttribute("brand") Brand brand) {
        return "form-brand";
    }

    @PostMapping("/brands/add")
    public String save(@Valid @ModelAttribute Brand brand, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "form-brand";
        }
        brandService.save(brand);
        return "redirect:/brands";
    }

    @GetMapping("/brands/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Brand brand = brandService.findById(id);
        if (brand == null) {
            return "redirect:/brands";
        }
        model.addAttribute("brand", brand);
        return "form-brand";
    }

    @PostMapping("/brands/update/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute Brand brand, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "form-brand";
        }
        Brand existing = brandService.findById(id);
        if (existing != null) {
            existing.setName(brand.getName());
            existing.setDescription(brand.getDescription());
            brandService.save(existing);
        }
        return "redirect:/brands";
    }

    @PostMapping("/brands/delete/{id}")
    public String delete(@PathVariable Long id) {
        brandService.delete(id);
        return "redirect:/brands";
    }
}
