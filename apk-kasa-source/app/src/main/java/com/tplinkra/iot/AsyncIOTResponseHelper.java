package com.tplinkra.iot;

import androidx.work.WorkRequest;
import com.tplinkra.common.helpers.AsyncHelper;

/* JADX INFO: loaded from: classes7.dex */
public class AsyncIOTResponseHelper extends IOTResponseHandler {
    private AsyncHelper asyncHelper = new AsyncHelper(1);

    public IOTResponse getResponse() {
        this.asyncHelper.await(WorkRequest.MIN_BACKOFF_MILLIS);
        return (IOTResponse) this.asyncHelper.getObject(0);
    }

    @Override // com.tplinkra.iot.IOTResponseHandler
    public void onComplete(IOTResponse iOTResponse) {
        this.asyncHelper.addObject(iOTResponse);
        this.asyncHelper.countDown();
    }

    @Override // com.tplinkra.iot.IOTResponseHandler
    public void onException(IOTResponse iOTResponse) {
        this.asyncHelper.addObject(iOTResponse);
        this.asyncHelper.countDown();
    }

    @Override // com.tplinkra.iot.IOTResponseHandler
    public void onFailed(IOTResponse iOTResponse) {
        this.asyncHelper.addObject(iOTResponse);
        this.asyncHelper.countDown();
    }
}
