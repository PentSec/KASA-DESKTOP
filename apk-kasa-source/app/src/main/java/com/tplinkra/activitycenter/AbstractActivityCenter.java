package com.tplinkra.activitycenter;

import com.tplinkra.activitycenter.impl.CreateActivityRequest;
import com.tplinkra.activitycenter.impl.CreateActivityResponse;
import com.tplinkra.activitycenter.impl.DeleteActivitiesRequest;
import com.tplinkra.activitycenter.impl.DeleteActivitiesResponse;
import com.tplinkra.activitycenter.impl.DeleteActivityRequest;
import com.tplinkra.activitycenter.impl.DeleteActivityResponse;
import com.tplinkra.activitycenter.impl.ListActivitiesRequest;
import com.tplinkra.activitycenter.impl.ListActivitiesResponse;
import com.tplinkra.activitycenter.impl.ReindexActivitiesRequest;
import com.tplinkra.activitycenter.impl.ReindexActivitiesResponse;
import com.tplinkra.activitycenter.impl.ReindexActivityRequest;
import com.tplinkra.activitycenter.impl.ReindexActivityResponse;
import com.tplinkra.activitycenter.impl.RetrieveActivitiesRequest;
import com.tplinkra.activitycenter.impl.RetrieveActivitiesResponse;
import com.tplinkra.activitycenter.impl.RetrieveActivityRequest;
import com.tplinkra.activitycenter.impl.RetrieveActivityResponse;
import com.tplinkra.activitycenter.impl.UpdateActivityRequest;
import com.tplinkra.activitycenter.impl.UpdateActivityResponse;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.compliance.ComplianceService;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractActivityCenter extends ComplianceService implements ActivityCenter {
    public AbstractActivityCenter(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new ActivityCenterRequestFactory());
    }

    public IOTResponse<CreateActivityResponse> d(IOTRequest<CreateActivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteActivitiesResponse> e(IOTRequest<DeleteActivitiesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteActivityResponse> f(IOTRequest<DeleteActivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListActivitiesResponse> g(IOTRequest<ListActivitiesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public String getModule() {
        return "activitycenter";
    }

    public IOTResponse<ReindexActivitiesResponse> h(IOTRequest<ReindexActivitiesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ReindexActivityResponse> i(IOTRequest<ReindexActivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<RetrieveActivitiesResponse> j(IOTRequest<RetrieveActivitiesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveActivityResponse> k(IOTRequest<RetrieveActivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateActivityResponse> l(IOTRequest<UpdateActivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "retrieveActivities":
                return j(iOTRequest);
            case "reindexActivities":
                return h(iOTRequest);
            case "updateActivity":
                return l(iOTRequest);
            case "createActivity":
                return d(iOTRequest);
            case "reindexActivity":
                return i(iOTRequest);
            case "listActivities":
                return g(iOTRequest);
            case "retrieveActivity":
                return k(iOTRequest);
            case "deleteActivities":
                return e(iOTRequest);
            case "deleteActivity":
                return f(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }
}
