package com.example.farmer.controller;

import com.example.farmer.entity.Asset;
import com.example.farmer.service.AssetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/assets")
public class AssetController {

    @Autowired
    private AssetService assetService;

    @GetMapping
    public String listAssets(@RequestParam(required = false) String search, 
                           @RequestParam(required = false) String type, Model model) {
        if (search != null && !search.isEmpty()) {
            model.addAttribute("assets", assetService.searchAssets(search));
        } else if (type != null && !type.isEmpty()) {
            model.addAttribute("assets", assetService.getAssetsByType(Asset.AssetType.valueOf(type)));
        } else {
            model.addAttribute("assets", assetService.getAllAssets());
        }
        return "assets/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("asset", new Asset());
        return "assets/add";
    }

    @PostMapping("/add")
    public String addAsset(@Valid @ModelAttribute Asset asset, BindingResult result) {
        if (result.hasErrors()) {
            return "assets/add";
        }
        assetService.save(asset);
        return "redirect:/assets";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Asset asset = assetService.findById(id).orElse(null);
        if (asset == null) {
            return "redirect:/assets";
        }
        model.addAttribute("asset", asset);
        return "assets/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateAsset(@PathVariable Long id, @Valid @ModelAttribute Asset asset, BindingResult result) {
        if (result.hasErrors()) {
            return "assets/edit";
        }
        asset.setId(id);
        assetService.save(asset);
        return "redirect:/assets";
    }

    @PostMapping("/delete/{id}")
    public String deleteAsset(@PathVariable Long id) {
        assetService.deleteById(id);
        return "redirect:/assets";
    }
}