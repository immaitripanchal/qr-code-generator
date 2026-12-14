package com.maitri.QrGen.controller;

import com.maitri.QrGen.service.QRCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AppController {

    @Autowired
    private QRCodeService qrCodeService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/generate")
    public String generateQRCode(@RequestParam("linkUrl") String linkUrl, Model model) {
        try {
            String qrCode = qrCodeService.generateQRCodeBase64(linkUrl);
            model.addAttribute("qrCode", qrCode);
            // Pass the URL back to the view so the input box doesn't clear out
            model.addAttribute("linkUrl", linkUrl);
        } catch (Exception e) {
            model.addAttribute("error", "Failed to generate QR Code");
        }
        return "index";
    }
}
