package com.tplinkra.rangeextender.re350k;

import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class RangeExtenderResponseHandler implements ResponseHandler {
    @Override // com.tplinkra.network.response.ResponseHandler
    public void handle(Object... objArr) {
        onResponse((RangeExtenderResponse) objArr[0]);
    }

    public abstract void onResponse(RangeExtenderResponse rangeExtenderResponse);
}
