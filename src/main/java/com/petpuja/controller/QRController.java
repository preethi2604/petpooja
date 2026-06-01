package com.petpuja.controller;

import com.petpuja.model.QRTable;
import com.petpuja.service.QRService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/qr")
public class QRController {

    @Autowired
    private QRService qrService;

    // GENERATE QR
    @PostMapping("/generate")
    public String generateQR(
            @RequestBody QRTable qrTable) {

        return qrService.generateTableQR(qrTable);
    }
}