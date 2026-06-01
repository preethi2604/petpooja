package com.petpuja.service;

import com.petpuja.model.QRTable;
import com.petpuja.util.QRGenerator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QRService {

    @Autowired
    private QRGenerator qrGenerator;

    public String generateTableQR(QRTable qrTable) {

        // FULL CLICKABLE URL
        String menuUrl =
            "http://192.168.31.182:8083/menu/table/"
            + qrTable.getId();

        // QR IMAGE PATH
        String filePath =
            "qrcodes/table_"
            + qrTable.getId()
            + ".png";

        qrTable.setQrCodePath(filePath);

        return qrGenerator.generateQRCode(
                menuUrl,
                filePath
        );
    }
}