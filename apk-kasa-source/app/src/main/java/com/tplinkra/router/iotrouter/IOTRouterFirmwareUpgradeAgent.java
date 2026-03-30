package com.tplinkra.router.iotrouter;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractFirmwareUpgradeAgent;
import com.tplinkra.iot.devices.common.FirmwareDownloadProgress;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.exceptions.FirmwareUpgradeException;
import com.tplinkra.router.iotrouter.api.IOTRouterResponse;
import com.tplinkra.router.iotrouter.api.IOTRouterUtils;
import com.tplinkra.router.iotrouter.api.SOAPAction;
import com.tplinkra.router.iotrouter.xml.GetFirmwareUpgradeStatus;
import com.tplinkra.router.iotrouter.xml.GetFirmwareUpgradeStatusResponse;
import com.tplinkra.router.iotrouter.xml.MobileDeviceInfo;
import com.tplinkra.router.iotrouter.xml.StartFirmwareUpgrade;
import com.tplinkra.router.iotrouter.xml.StartFirmwareUpgradeResponse;

/* JADX INFO: loaded from: classes7.dex */
public class IOTRouterFirmwareUpgradeAgent extends AbstractFirmwareUpgradeAgent {
    public IOTRouterFirmwareUpgradeAgent(IOTRequest<UpdateFwRequest> iOTRequest) {
        super(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void downloadFirmware() {
        StartFirmwareUpgrade startFirmwareUpgrade = new StartFirmwareUpgrade();
        MobileDeviceInfo mobileDeviceInfo = IOTRouterUtils.getMobileDeviceInfo(this.iotContext);
        if (mobileDeviceInfo != null) {
            startFirmwareUpgrade.setMobileDeviceInfo(mobileDeviceInfo);
        }
        startFirmwareUpgrade.setFwUrl(this.updateFwRequest.getFwUrl());
        IOTRouterResponse iOTRouterResponseSend = IOTRouterUtils.getClient(this.iotRequest, SOAPAction.START_FIRMWARE_UPGRADE, startFirmwareUpgrade, StartFirmwareUpgradeResponse.class).send();
        StartFirmwareUpgradeResponse startFirmwareUpgradeResponse = (StartFirmwareUpgradeResponse) iOTRouterResponseSend.getResponse();
        IOTResponse iOTResponseCheckError = IOTRouterUtils.checkError(this.iotRequest, iOTRouterResponseSend);
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(iOTResponseCheckError.getMsg());
        }
        if (!"OK".equalsIgnoreCase(startFirmwareUpgradeResponse.getStartFirmwareUpgradeResult())) {
            throw new FirmwareUpgradeException("Start download failed");
        }
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public FirmwareDownloadProgress getFirmwareDownloadProgress() {
        GetFirmwareUpgradeStatus getFirmwareUpgradeStatus = new GetFirmwareUpgradeStatus();
        MobileDeviceInfo mobileDeviceInfo = IOTRouterUtils.getMobileDeviceInfo(this.iotContext);
        if (mobileDeviceInfo != null) {
            getFirmwareUpgradeStatus.setMobileDeviceInfo(mobileDeviceInfo);
        }
        IOTRouterResponse iOTRouterResponseSend = IOTRouterUtils.getClient(this.iotRequest, SOAPAction.GET_FIRMWARE_UPGRADE_STATUS, getFirmwareUpgradeStatus, GetFirmwareUpgradeStatusResponse.class).send();
        IOTResponse iOTResponseCheckError = IOTRouterUtils.checkError(this.iotRequest, iOTRouterResponseSend);
        GetFirmwareUpgradeStatusResponse getFirmwareUpgradeStatusResponse = (GetFirmwareUpgradeStatusResponse) iOTRouterResponseSend.getResponse();
        if (iOTResponseCheckError != null) {
            throw new FirmwareUpgradeException(iOTResponseCheckError.getMsg());
        }
        if (!"OK".equalsIgnoreCase(getFirmwareUpgradeStatusResponse.getGetFirmwareUpgradeStatusResult())) {
            throw new FirmwareUpgradeException("Get download status failed");
        }
        FirmwareDownloadProgress firmwareDownloadProgress = new FirmwareDownloadProgress();
        firmwareDownloadProgress.setFlashTime(getFirmwareUpgradeStatusResponse.getLcdReflashTime().intValue() + getFirmwareUpgradeStatusResponse.getRouterReflashTime().intValue());
        firmwareDownloadProgress.setRebootTime(getFirmwareUpgradeStatusResponse.getRouterRebootTime().intValue());
        int iIntValue = getFirmwareUpgradeStatusResponse.getStatus().intValue();
        if (iIntValue < 0) {
            firmwareDownloadProgress.setDownloadProgress(50);
            firmwareDownloadProgress.setFwUpdateStatus(IOTRouterUtils.getFirmwareUpdateStatusMessage(iIntValue));
            firmwareDownloadProgress.setFailed(Boolean.TRUE);
        } else if (iIntValue < 2) {
            firmwareDownloadProgress.setDownloadProgress(50);
        } else {
            firmwareDownloadProgress.setDownloadProgress(100);
        }
        return firmwareDownloadProgress;
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void flashFirmware() {
    }
}
