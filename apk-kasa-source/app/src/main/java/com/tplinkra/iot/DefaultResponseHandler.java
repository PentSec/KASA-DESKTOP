package com.tplinkra.iot;

import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.logging.SDKLogger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DefaultResponseHandler<T> extends IOTResponseHandler<T> {
    private static final SDKLogger logger = SDKLogger.v(DefaultResponseHandler.class);

    @Override // com.tplinkra.iot.IOTResponseHandler
    public void onCancelled(IOTResponse<T> iOTResponse) {
        logger.info("Cancelled: %s" + JsonUtils.r(iOTResponse));
    }

    @Override // com.tplinkra.iot.IOTResponseHandler
    public void onComplete(IOTResponse<T> iOTResponse) {
        logger.x("Complete: %s", JsonUtils.r(iOTResponse));
    }

    @Override // com.tplinkra.iot.IOTResponseHandler
    public void onException(IOTResponse<T> iOTResponse) {
        logger.o("Exception: %s", JsonUtils.r(iOTResponse));
    }

    @Override // com.tplinkra.iot.IOTResponseHandler
    public void onFailed(IOTResponse<T> iOTResponse) {
        logger.o("Failed: %s", JsonUtils.r(iOTResponse));
    }

    @Override // com.tplinkra.iot.IOTResponseHandler
    public void onProgress(IOTResponse<T> iOTResponse) {
        logger.x("Progress: %s", JsonUtils.r(iOTResponse));
    }
}
