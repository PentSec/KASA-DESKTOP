package com.tplinkra.iot.devices;

import com.tplinkra.iot.devices.common.FirmwareDownloadProgress;

/* JADX INFO: loaded from: classes7.dex */
public interface FirmwareUpgradeAgent {
    void downloadFirmware();

    void flashFirmware();

    FirmwareDownloadProgress getFirmwareDownloadProgress();

    Integer getFlashFirmwareTimeInSeconds();

    Integer getRebootTimeInSeconds();

    void prepareFirmwareUpgrade();
}
