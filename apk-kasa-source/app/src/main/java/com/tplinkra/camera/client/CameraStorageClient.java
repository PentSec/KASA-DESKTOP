package com.tplinkra.camera.client;

import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.camera.CameraStorageRequestFactory;
import com.tplinkra.camera.impl.AccountSummaryRequest;
import com.tplinkra.camera.impl.AccountSummaryResponse;
import com.tplinkra.camera.impl.RetrieveActivityRequest;
import com.tplinkra.camera.impl.UpdateActivityRequest;
import com.tplinkra.camera.impl.UpdateActivityResponse;
import com.tplinkra.camera.model.CameraStorageMeta;
import com.tplinkra.camera.model.MotionRegion;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.config.RegionEndpointConfig;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotclient.AbstractIOTCloudClient;
import com.tplinkra.iotclient.InvocationUrlBuilder;
import com.tplinkra.network.transport.http.HttpClient;
import com.tplinkra.network.transport.http.HttpFormDataClient;
import com.tplinkra.network.transport.http.HttpResponse;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CameraStorageClient extends AbstractIOTCloudClient {
    private static final String URL = "/v1/ipc/storage";

    public CameraStorageClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new CameraStorageRequestFactory());
    }

    private String getEndpoint(IOTRequest iOTRequest) {
        RegionEndpointConfig regionEndpointConfigA;
        String endpoint = Configuration.getConfig().getIot().getIotCloud().getEndpoint();
        return (iOTRequest.hasAccountRegion() && (regionEndpointConfigA = Configuration.getConfig().getIot().getIotCloud().a(IOTUtils.g(iOTRequest))) != null && Utils.k0(regionEndpointConfigA.getEndpoint())) ? regionEndpointConfigA.getEndpoint() : endpoint;
    }

    public IOTResponse<AccountSummaryResponse> accountSummary(IOTRequest<AccountSummaryRequest> iOTRequest) {
        try {
            String str = getEndpoint(iOTRequest) + URL + "/account";
            String clientId = Configuration.getConfig().getIot().getIotCloud().getClientId();
            if (Utils.h0(clientId)) {
                clientId = IOTUtils.p(iOTRequest);
            }
            String strH = IOTUtils.h(iOTRequest);
            String strE = IOTUtils.E(iOTRequest);
            String requestId = iOTRequest.getRequestId();
            HttpClient httpClient = new HttpClient(requestId, new InvocationUrlBuilder().g(str).d(clientId).a(strH).i(strE).f(requestId).c());
            httpClient.setTestContext(IOTUtils.F(iOTRequest));
            HttpResponse httpResponse = httpClient.get();
            if (httpResponse.getResponseCode() != 200) {
                return IOTResponse.builder().request(iOTRequest).exception(httpResponse.getException()).build();
            }
            j jVarS0 = Utils.s0(httpResponse.getData());
            if (jVarS0 == null) {
                throw new GeneralException("Invalid response");
            }
            j jVarU = jVarS0.u("result");
            if (jVarU == null) {
                throw new GeneralException("Invalid response");
            }
            List listF = JsonUtils.f(jVarU.t("listing"), CameraStorageMeta.class);
            AccountSummaryResponse accountSummaryResponse = new AccountSummaryResponse();
            accountSummaryResponse.setListing(listF);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, accountSummaryResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "camera-storage";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return URL;
    }

    public IOTResponse<UpdateActivityResponse> updateActivitySnapshot(IOTRequest<UpdateActivityRequest> iOTRequest) {
        return updateActivitySnapshot(iOTRequest, 10000, 10000);
    }

    public IOTResponse<UpdateActivityResponse> updateActivitySnapshot(IOTRequest<UpdateActivityRequest> iOTRequest, int i11, int i12) {
        try {
            UpdateActivityRequest updateActivityRequest = (UpdateActivityRequest) iOTRequest.getData();
            String endpoint = getEndpoint(iOTRequest);
            String deviceId = updateActivityRequest.getDeviceId();
            String eventId = updateActivityRequest.getEventId();
            HttpFormDataClient httpFormDataClient = new HttpFormDataClient(eventId, new InvocationUrlBuilder().g(endpoint + URL + "/device/" + deviceId + "/activity/" + eventId + "/snapshot").a(IOTUtils.h(iOTRequest)).e(updateActivityRequest.getParentEventId()).c());
            httpFormDataClient.setContentType(HttpHeaders.Values.MULTIPART_FORM_DATA);
            httpFormDataClient.setConnectionTimeout(i11);
            httpFormDataClient.setReadTimeout(i12);
            httpFormDataClient.u(RetrieveActivityRequest.DATA_TYPE_SNAPSHOT, "image.jpg", "image/jpeg", updateActivityRequest.getSnapshotStream());
            MotionRegion motionRegion = updateActivityRequest.getMotionRegion();
            if (motionRegion != null) {
                httpFormDataClient.v(AuthenticationConstants.FACET_REGION, Utils.A0(motionRegion));
            }
            HttpResponse httpResponseI = httpFormDataClient.i();
            if (httpResponseI.getException() == null && httpResponseI.getResponseCode() == 200) {
                j jVarS0 = Utils.s0(httpResponseI.getData());
                if (jVarS0 == null) {
                    throw new GeneralException("Invalid response");
                }
                j jVarU = jVarS0.u("result");
                if (jVarU == null) {
                    throw new GeneralException("Invalid response");
                }
                h hVarS = jVarU.s("accountId");
                if (hVarS == null) {
                    throw new GeneralException("Invalid response");
                }
                UpdateActivityResponse updateActivityResponse = new UpdateActivityResponse();
                updateActivityResponse.setAccountId(Long.valueOf(hVarS.h()));
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, updateActivityResponse);
            }
            return IOTResponse.builder().request(iOTRequest).requestId(iOTRequest.getRequestId()).exception(httpResponseI.getException()).build();
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }
}
