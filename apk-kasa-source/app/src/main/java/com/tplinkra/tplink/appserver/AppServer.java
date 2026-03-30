package com.tplinkra.tplink.appserver;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.Invokable;
import com.tplinkra.tplink.appserver.impl.GetDeviceListRequest;
import com.tplinkra.tplink.appserver.impl.GetDeviceListResponse;
import com.tplinkra.tplink.appserver.impl.PassthroughRequest;
import com.tplinkra.tplink.appserver.impl.PassthroughResponse;

/* JADX INFO: loaded from: classes7.dex */
public interface AppServer extends Invokable {
    IOTResponse<PassthroughResponse> c(IOTRequest<PassthroughRequest> iOTRequest);

    IOTResponse<GetDeviceListResponse> getDeviceList(IOTRequest<GetDeviceListRequest> iOTRequest);
}
