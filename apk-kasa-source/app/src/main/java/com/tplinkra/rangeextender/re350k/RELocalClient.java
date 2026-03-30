package com.tplinkra.rangeextender.re350k;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.network.transport.http.HttpResponse;
import com.tplinkra.network.transport.http.SoapClient;
import com.tplinkra.router.iotrouter.api.IOTRouterLocalClient;

/* JADX INFO: loaded from: classes7.dex */
public class RELocalClient extends AbstractREClient {
    private static final SDKLogger logger = SDKLogger.v(RELocalClient.class);

    public RELocalClient(IOTRequest iOTRequest, String str, Object obj, Class cls) {
        super(iOTRequest, str, obj, cls);
    }

    private String getRepeaterUrl() {
        String iPAddress = this.iotContext.getDeviceContext().getIPAddress();
        if (Utils.h0(iPAddress)) {
            iPAddress = "tplinkrepeater.net";
        }
        return String.format(IOTRouterLocalClient.ROUTER_URL, iPAddress);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public RangeExtenderResponse send() {
        RangeExtenderResponse rangeExtenderResponse;
        try {
            String strMarshall = marshall(this.request);
            SoapClient soapClient = new SoapClient(this.iotRequest.getRequestId(), getRepeaterUrl(), this.soapAction, strMarshall);
            soapClient.a(this.iotContext.getDeviceContext().getUsername(), this.iotContext.getDeviceContext().getPassword());
            HttpResponse httpResponseK = soapClient.k();
            if (httpResponseK.getResponseCode() == 200) {
                String data = httpResponseK.getData();
                rangeExtenderResponse = data != null ? new RangeExtenderResponse(strMarshall, data, null, unmarshall(data)) : new RangeExtenderResponse(strMarshall);
            } else {
                rangeExtenderResponse = httpResponseK.getException() != null ? new RangeExtenderResponse(strMarshall, null, httpResponseK.getException(), null) : new RangeExtenderResponse(strMarshall, httpResponseK.getData(), null, null);
            }
            return rangeExtenderResponse;
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return new RangeExtenderResponse(null, null, e11, null);
        }
    }
}
