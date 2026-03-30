package com.tplinkra.iot;

import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class IOTResponseHandler<T> implements ResponseHandler {

    /* JADX INFO: renamed from: com.tplinkra.iot.IOTResponseHandler$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplinkra$iot$IOTResponseStatus;

        static {
            int[] iArr = new int[IOTResponseStatus.values().length];
            $SwitchMap$com$tplinkra$iot$IOTResponseStatus = iArr;
            try {
                iArr[IOTResponseStatus.PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$IOTResponseStatus[IOTResponseStatus.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$IOTResponseStatus[IOTResponseStatus.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$IOTResponseStatus[IOTResponseStatus.CANCELLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$IOTResponseStatus[IOTResponseStatus.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // com.tplinkra.network.response.ResponseHandler
    public void handle(Object... objArr) {
        IOTResponse<T> iOTResponse = (IOTResponse) objArr[0];
        int i11 = AnonymousClass1.$SwitchMap$com$tplinkra$iot$IOTResponseStatus[iOTResponse.getStatus().ordinal()];
        if (i11 == 1) {
            onProgress(iOTResponse);
            return;
        }
        if (i11 == 2) {
            onComplete(iOTResponse);
            return;
        }
        if (i11 == 3) {
            onFailed(iOTResponse);
        } else if (i11 == 4) {
            onCancelled(iOTResponse);
        } else {
            if (i11 != 5) {
                return;
            }
            onException(iOTResponse);
        }
    }

    public abstract void onComplete(IOTResponse<T> iOTResponse);

    public abstract void onException(IOTResponse<T> iOTResponse);

    public abstract void onFailed(IOTResponse<T> iOTResponse);

    public void onCancelled(IOTResponse<T> iOTResponse) {
    }

    public void onProgress(IOTResponse<T> iOTResponse) {
    }
}
