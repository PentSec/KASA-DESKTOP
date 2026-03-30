package com.tplinkra.video.analytics;

import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.video.analytics.impl.CreateTplinkVideoFileAnalyticsRequest;
import com.tplinkra.video.analytics.impl.CreateTplinkVideoFileAnalyticsResponse;
import com.tplinkra.video.analytics.impl.CreateVideoSummaryRequest;
import com.tplinkra.video.analytics.impl.CreateVideoSummaryResponse;
import com.tplinkra.video.analytics.impl.ListVideoAnalyticsEventsRequest;
import com.tplinkra.video.analytics.impl.ListVideoAnalyticsEventsResponse;
import com.tplinkra.video.analytics.impl.RetrieveVideoAnalyticsStateRequest;
import com.tplinkra.video.analytics.impl.RetrieveVideoAnalyticsStateResponse;
import com.tplinkra.video.analytics.impl.RetrieveVideoSummaryMetadataRequest;
import com.tplinkra.video.analytics.impl.RetrieveVideoSummaryMetadataResponse;
import com.tplinkra.video.analytics.impl.RetrieveVideoSummaryStateRequest;
import com.tplinkra.video.analytics.impl.RetrieveVideoSummaryStateResponse;
import com.tplinkra.video.analytics.impl.StartTplinkVideoFileAnalyticsRequest;
import com.tplinkra.video.analytics.impl.StartTplinkVideoFileAnalyticsResponse;
import com.tplinkra.video.analytics.impl.StartVideoAnalyticsRequest;
import com.tplinkra.video.analytics.impl.StartVideoAnalyticsResponse;
import com.tplinkra.video.analytics.impl.UpdateTplinkVideoFileAnalyticsStateRequest;
import com.tplinkra.video.analytics.impl.UpdateTplinkVideoFileAnalyticsStateResponse;
import com.tplinkra.video.analytics.impl.UpdateVideoAnalyticsStateRequest;
import com.tplinkra.video.analytics.impl.UpdateVideoAnalyticsStateResponse;
import com.tplinkra.video.analytics.impl.UpdateVideoSummaryRequest;
import com.tplinkra.video.analytics.impl.UpdateVideoSummaryResponse;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractVideoAnalytics extends Base implements VideoAnalytics {
    public IOTResponse<CreateTplinkVideoFileAnalyticsResponse> d(IOTRequest<CreateTplinkVideoFileAnalyticsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateVideoSummaryResponse> e(IOTRequest<CreateVideoSummaryRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListVideoAnalyticsEventsResponse> f(IOTRequest<ListVideoAnalyticsEventsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveVideoAnalyticsStateResponse> g(IOTRequest<RetrieveVideoAnalyticsStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "video-analytics";
    }

    public IOTResponse<RetrieveVideoSummaryMetadataResponse> h(IOTRequest<RetrieveVideoSummaryMetadataRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveVideoSummaryStateResponse> i(IOTRequest<RetrieveVideoSummaryStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<StartTplinkVideoFileAnalyticsResponse> j(IOTRequest<StartTplinkVideoFileAnalyticsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<StartVideoAnalyticsResponse> k(IOTRequest<StartVideoAnalyticsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateTplinkVideoFileAnalyticsStateResponse> l(IOTRequest<UpdateTplinkVideoFileAnalyticsStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateVideoAnalyticsStateResponse> m(IOTRequest<UpdateVideoAnalyticsStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateVideoSummaryResponse> n(IOTRequest<UpdateVideoSummaryRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "startVideoAnalytics":
                return k(iOTRequest);
            case "startTplinkVideoFileAnalytics":
                return j(iOTRequest);
            case "updateVideoAnalyticsState":
                return m(iOTRequest);
            case "createVideoSummary":
                return e(iOTRequest);
            case "retrieveVideoSummaryMetadata":
                return h(iOTRequest);
            case "createTplinkVideoFileAnalytics":
                return d(iOTRequest);
            case "listVideoAnalyticsEvents":
                return f(iOTRequest);
            case "updateVideoSummary":
                return n(iOTRequest);
            case "retrieveVideoAnalyticsState":
                return g(iOTRequest);
            case "updateTplinkVideoFileAnalyticsState":
                return l(iOTRequest);
            case "retrieveVideoSummaryState":
                return i(iOTRequest);
            default:
                return null;
        }
    }
}
