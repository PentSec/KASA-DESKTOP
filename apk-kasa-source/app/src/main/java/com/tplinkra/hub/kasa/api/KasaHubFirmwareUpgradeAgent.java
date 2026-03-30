package com.tplinkra.hub.kasa.api;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.hub.kasa.api.KasaHubCommand;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractFirmwareUpgradeAgent;
import com.tplinkra.iot.devices.common.FirmwareDownloadProgress;
import com.tplinkra.iot.exceptions.FirmwareUpgradeException;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.methods.DownloadStatus;
import com.tplinkra.tpcommon.tpclient.TPClientUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;

/* JADX INFO: loaded from: classes7.dex */
public class KasaHubFirmwareUpgradeAgent extends AbstractFirmwareUpgradeAgent {
    private static final int DEFAULT_FLASH_TIME = 45;
    private static final int DEFAULT_REBOOT_TIME = 30;
    private static final SDKLogger logger = SDKLogger.v(KasaHubFirmwareUpgradeAgent.class);
    private int flashTime;
    private int rebootTime;

    public KasaHubFirmwareUpgradeAgent(IOTRequest iOTRequest) {
        super(iOTRequest);
        this.flashTime = 45;
        this.rebootTime = 30;
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void downloadFirmware() {
        KasaHubCommand kasaHubCommandNewUpgradeCommand = KasaHubUtils.newUpgradeCommand(KasaHubCommand.Upgrade.SetDownloadFirmware.class);
        kasaHubCommandNewUpgradeCommand.upgrade.set_download_firmware.url = this.updateFwRequest.getFwUrl();
        TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(this.iotRequest, kasaHubCommandNewUpgradeCommand).send();
        KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
        IOTResponse iOTResponseCheckError = TPClientUtils.checkError(this.iotRequest, tPDeviceResponseSend, response != null ? response.upgrade.set_download_firmware : null);
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(iOTResponseCheckError.getMsg());
        }
        this.flashTime = response.upgrade.set_download_firmware.flash_sec.intValue();
        this.rebootTime = response.upgrade.set_download_firmware.reboot_sec.intValue();
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public FirmwareDownloadProgress getFirmwareDownloadProgress() {
        TPDeviceResponse tPDeviceResponseSend = KasaHubUtils.getClient(this.iotRequest, KasaHubUtils.newUpgradeCommand(DownloadStatus.class)).send();
        KasaHubCommand response = KasaHubUtils.getResponse(tPDeviceResponseSend.getResponse());
        IOTResponse iOTResponseCheckError = TPClientUtils.checkError(this.iotRequest, tPDeviceResponseSend, response != null ? response.upgrade.get_download_status : null);
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(!Utils.h0(iOTResponseCheckError.getMsg()) ? iOTResponseCheckError.getMsg() : "Unable to fetch download state");
        }
        FirmwareDownloadProgress firmwareDownloadProgress = new FirmwareDownloadProgress();
        firmwareDownloadProgress.setDownloadProgress(response.upgrade.get_download_status.ratio);
        firmwareDownloadProgress.setFwUpdateStatus(response.upgrade.get_download_status.status);
        Integer num = response.upgrade.get_download_status.flash_sec;
        if (num != null) {
            this.flashTime = num.intValue();
        }
        Integer num2 = response.upgrade.get_download_status.reboot_sec;
        if (num2 != null) {
            this.rebootTime = num2.intValue();
        }
        firmwareDownloadProgress.setFlashTime(this.flashTime);
        firmwareDownloadProgress.setRebootTime(this.rebootTime);
        String str = response.upgrade.get_download_status.status;
        if (str.equalsIgnoreCase("done") || str.equalsIgnoreCase("idle")) {
            firmwareDownloadProgress.setDownloadProgress(100);
        } else if (!str.equalsIgnoreCase("downloading")) {
            firmwareDownloadProgress.setFailed(Boolean.TRUE);
        }
        return firmwareDownloadProgress;
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void flashFirmware() {
    }
}
