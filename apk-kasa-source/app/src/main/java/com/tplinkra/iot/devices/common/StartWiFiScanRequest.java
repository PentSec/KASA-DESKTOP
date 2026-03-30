package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class StartWiFiScanRequest extends Request {
    WirelessBand band;
    ScanType scanType;

    public WirelessBand getBand() {
        return this.band;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "startWiFiScan";
    }

    public ScanType getScanType() {
        return this.scanType;
    }

    public void setBand(WirelessBand wirelessBand) {
        this.band = wirelessBand;
    }

    public void setScanType(ScanType scanType) {
        this.scanType = scanType;
    }
}
