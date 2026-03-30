package com.tplinkra.activitycenter.client;

import com.tplinkra.activitycenter.AbstractActivityCenter;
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
import com.tplinkra.activitycenter.impl.RetrieveActivityRequest;
import com.tplinkra.activitycenter.impl.RetrieveActivityResponse;
import com.tplinkra.activitycenter.impl.UpdateActivityRequest;
import com.tplinkra.activitycenter.impl.UpdateActivityResponse;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCenterProxy extends AbstractActivityCenter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ActivityCenterClient f72107a;

    public static final class ActivityCenterProxyBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected MessageBroker f72108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ActivityCenterClient f72109b;

        public ActivityCenterProxy a() {
            IOTUtils.b(this.f72109b, "ActivityCenterClient");
            ActivityCenterProxy activityCenterProxy = new ActivityCenterProxy(this.f72108a);
            activityCenterProxy.f72107a = this.f72109b;
            return activityCenterProxy;
        }

        public ActivityCenterProxyBuilder b(ActivityCenterClient activityCenterClient) {
            this.f72109b = activityCenterClient;
            return this;
        }

        private ActivityCenterProxyBuilder() {
        }
    }

    public ActivityCenterProxy(MessageBroker messageBroker) {
        super(messageBroker);
    }

    public static ActivityCenterProxyBuilder n() {
        return new ActivityCenterProxyBuilder();
    }

    @Override // com.tplinkra.activitycenter.AbstractActivityCenter
    public IOTResponse<CreateActivityResponse> d(IOTRequest<CreateActivityRequest> iOTRequest) {
        return this.f72107a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.activitycenter.AbstractActivityCenter
    public IOTResponse<DeleteActivitiesResponse> e(IOTRequest<DeleteActivitiesRequest> iOTRequest) {
        return this.f72107a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.activitycenter.AbstractActivityCenter
    public IOTResponse<DeleteActivityResponse> f(IOTRequest<DeleteActivityRequest> iOTRequest) {
        return this.f72107a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.activitycenter.AbstractActivityCenter
    public IOTResponse<ListActivitiesResponse> g(IOTRequest<ListActivitiesRequest> iOTRequest) {
        return this.f72107a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.activitycenter.AbstractActivityCenter
    public IOTResponse<ReindexActivitiesResponse> h(IOTRequest<ReindexActivitiesRequest> iOTRequest) {
        return this.f72107a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.activitycenter.AbstractActivityCenter
    public IOTResponse<RetrieveActivityResponse> k(IOTRequest<RetrieveActivityRequest> iOTRequest) {
        return this.f72107a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.activitycenter.AbstractActivityCenter
    public IOTResponse<UpdateActivityResponse> l(IOTRequest<UpdateActivityRequest> iOTRequest) {
        return this.f72107a.invoke(iOTRequest);
    }
}
