package com.tplinkra.iot.device.client;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.device.DeviceRequestFactory;
import com.tplinkra.iot.device.impl.ListDevicesRequest;
import com.tplinkra.iot.device.impl.ListDevicesResponse;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotclient.AbstractIOTCloudClient;
import com.tplinkra.iotclient.InvocationUrlBuilder;
import com.tplinkra.iotclient.Invoker;
import com.tplinkra.iotclient.IotCloudUtils;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceDiscoveryClient extends AbstractIOTCloudClient {
    private static final String MODULE = "device";
    private EndpointConfig endpoint;

    public DeviceDiscoveryClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        this.endpoint = endpointConfig;
        RequestFactory.d(new DeviceRequestFactory());
    }

    private void setDefaultSource(IOTRequest iOTRequest, String str) {
        if (Utils.k0(iOTRequest.getSource()) || Utils.h0(str)) {
            return;
        }
        iOTRequest.setSource(str);
    }

    public IOTResponse<ListDevicesResponse> discover(IOTRequest<ListDevicesRequest> iOTRequest) {
        ListDevicesRequest listDevicesRequest = (ListDevicesRequest) iOTRequest.getData();
        String str = this.endpoint.getEndpoint() + "/v1/iot/discovery";
        String strP = IOTUtils.p(iOTRequest);
        if (Utils.h0(strP)) {
            strP = this.endpoint.getBasicAuthentication().getUsername();
        }
        String strH = IOTUtils.h(iOTRequest);
        String strE = IOTUtils.E(iOTRequest);
        String requestId = iOTRequest.getRequestId();
        String strC = new InvocationUrlBuilder().g(str).d(strP).a(strH).i(strE).f(requestId).b(listDevicesRequest != null ? listDevicesRequest.getAppServerUrl() : null).c();
        setDefaultSource(iOTRequest, strP);
        iOTRequest.setTimeout(this.endpoint.getReadTimeout());
        return IotCloudUtils.a(iOTRequest, requestId, strC);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "device";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        throw new InvalidRequestException("Not Supported");
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        return discover(iOTRequest);
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient, com.tplinkra.iotclient.CloudClient
    public Invoker invoker() {
        throw new InvalidRequestException("Not Supported");
    }
}
