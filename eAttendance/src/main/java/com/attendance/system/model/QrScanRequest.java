package com.attendance.system.model;

import lombok.Data;

@Data
public class QrScanRequest {
    private String qrCode;   // the scanned QR text (raw encoded string)
    private Long studentId;  // student who scanned (optional if session-based)
}