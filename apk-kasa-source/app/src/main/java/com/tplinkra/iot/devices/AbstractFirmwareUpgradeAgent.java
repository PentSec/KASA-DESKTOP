package com.tplinkra.iot.devices;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.device.DeviceClient;
import com.tplinkra.iot.devices.common.FirmwareDownloadProgress;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.devices.common.UpdateFwResponse;
import com.tplinkra.iot.exceptions.FirmwareUpgradeException;
import com.tplinkra.network.response.ResponseHandler;
import org.apache.commons.lang.b;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractFirmwareUpgradeAgent implements FirmwareUpgradeAgent, DeviceClient<IOTResponse<UpdateFwResponse>> {
    protected static final int MAX_ERRORS = 5;
    private static final SDKLogger logger = SDKLogger.v(AbstractFirmwareUpgradeAgent.class);
    protected int errorCount;
    protected IOTContext iotContext;
    protected IOTRequest iotRequest;
    protected ResponseHandler progressHandler;
    protected UpdateFwRequest updateFwRequest;

    public AbstractFirmwareUpgradeAgent(IOTRequest<UpdateFwRequest> iOTRequest) {
        this.iotRequest = iOTRequest;
        this.iotContext = iOTRequest.getIotContext();
        this.updateFwRequest = (UpdateFwRequest) iOTRequest.getData();
        this.progressHandler = iOTRequest.getResponseHandler();
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public Integer getFlashFirmwareTimeInSeconds() {
        return 20;
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public Integer getRebootTimeInSeconds() {
        return 20;
    }

    protected void postProgress(Object obj) {
        if (this.progressHandler == null) {
            return;
        }
        this.progressHandler.handle(obj instanceof Response ? this.iotRequest.clone(IOTResponseStatus.PROGRESS, (Response) obj) : obj instanceof Exception ? this.iotRequest.clone(IOTResponseStatus.PROGRESS, (Exception) obj) : null);
    }

    @Override // java.util.concurrent.Callable
    public IOTResponse<UpdateFwResponse> call() {
        return send();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public IOTResponse<UpdateFwResponse> send() {
        try {
            logger.info("Is Local: " + Utils.O(this.iotContext.getDeviceContext().isLocal(), false) + ", Is Bound To Cloud: " + Utils.O(this.iotContext.getDeviceContext().isBoundToCloud(), false));
            prepareFirmwareUpgrade();
            if (this.updateFwRequest.getRequireFwDownload() == null || b.d(this.updateFwRequest.getRequireFwDownload())) {
                downloadFirmware();
                Thread.sleep(this.updateFwRequest.getPullingInterval() == null ? 4000L : this.updateFwRequest.getPullingInterval().longValue());
            }
            if (this.updateFwRequest.getRequireDownloadStatus() == null || b.d(this.updateFwRequest.getRequireDownloadStatus())) {
                this.errorCount = 0;
                int iJ = 1;
                boolean zO = false;
                FirmwareDownloadProgress firmwareDownloadProgress = null;
                while (iJ != 0 && !zO && this.errorCount <= 5) {
                    try {
                        firmwareDownloadProgress = getFirmwareDownloadProgress();
                        postProgress(firmwareDownloadProgress);
                        iJ = Utils.J(firmwareDownloadProgress.getDownloadProgress(), 0);
                        iJ = iJ < 100 ? 1 : 0;
                        zO = Utils.O(firmwareDownloadProgress.getFailed(), false);
                        if (iJ != 0 && !zO) {
                            Thread.sleep(this.updateFwRequest.getPullingInterval() == null ? 4000L : this.updateFwRequest.getPullingInterval().longValue());
                        }
                    } catch (Exception e11) {
                        logger.n(e11.getMessage(), e11);
                        this.errorCount++;
                    }
                }
                if (zO || Utils.J(firmwareDownloadProgress.getDownloadProgress(), 0) < 100) {
                    throw new FirmwareUpgradeException("Unable to check for firmware download progress");
                }
            }
            if (this.updateFwRequest.getRequireFlash() == null || b.d(this.updateFwRequest.getRequireFlash())) {
                flashFirmware();
            }
            return this.iotRequest.clone(IOTResponseStatus.SUCCESS, (Response) null);
        } catch (Exception e12) {
            logger.n(e12.getMessage(), e12);
            return this.iotRequest.clone(e12);
        }
    }

    protected void postProgress(IOTResponse iOTResponse) {
        if (this.progressHandler == null) {
            return;
        }
        iOTResponse.setStatus(IOTResponseStatus.PROGRESS);
        this.progressHandler.handle(iOTResponse);
    }

    @Override // com.tplinkra.iot.devices.FirmwareUpgradeAgent
    public void prepareFirmwareUpgrade() {
    }
}
