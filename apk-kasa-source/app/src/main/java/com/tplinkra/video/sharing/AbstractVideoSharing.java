package com.tplinkra.video.sharing;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.compliance.ComplianceService;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.video.sharing.impl.CreateSharedVideoRequest;
import com.tplinkra.video.sharing.impl.CreateSharedVideoResponse;
import com.tplinkra.video.sharing.impl.DeleteSharedVideoRequest;
import com.tplinkra.video.sharing.impl.DeleteSharedVideoResponse;
import com.tplinkra.video.sharing.impl.ListSharedVideosRequest;
import com.tplinkra.video.sharing.impl.ListSharedVideosResponse;
import com.tplinkra.video.sharing.impl.RetrieveSharedVideoRequest;
import com.tplinkra.video.sharing.impl.RetrieveSharedVideoResponse;
import com.tplinkra.video.sharing.impl.UpdateSharedVideoRequest;
import com.tplinkra.video.sharing.impl.UpdateSharedVideoResponse;
import com.tplinkra.video.sharing.impl.ViewSharedVideosRequest;
import com.tplinkra.video.sharing.impl.ViewSharedVideosResponse;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractVideoSharing extends ComplianceService implements VideoSharing {
    public IOTResponse<CreateSharedVideoResponse> d(IOTRequest<CreateSharedVideoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteSharedVideoResponse> e(IOTRequest<DeleteSharedVideoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListSharedVideosResponse> f(IOTRequest<ListSharedVideosRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveSharedVideoResponse> g(IOTRequest<RetrieveSharedVideoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public String getModule() {
        return "video-sharing";
    }

    public IOTResponse<UpdateSharedVideoResponse> h(IOTRequest<UpdateSharedVideoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ViewSharedVideosResponse> i(IOTRequest<ViewSharedVideosRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "retrieveSharedVideo":
                return g(iOTRequest);
            case "viewSharedVideos":
                return i(iOTRequest);
            case "updateSharedVideo":
                return h(iOTRequest);
            case "deleteSharedVideo":
                return e(iOTRequest);
            case "createSharedVideo":
                return d(iOTRequest);
            case "listSharedVideos":
                return f(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }
}
