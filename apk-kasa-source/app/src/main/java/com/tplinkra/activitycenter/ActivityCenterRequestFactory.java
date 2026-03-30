package com.tplinkra.activitycenter;

import com.tplinkra.activitycenter.impl.CreateActivityRequest;
import com.tplinkra.activitycenter.impl.CreateActivityResponse;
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
import com.tplinkra.iot.AbstractRequestFactory;
import com.tplinkra.iot.compliance.AbstractCompliance;
import com.tplinkra.iot.compliance.impl.DeleteUserAccountRequest;
import com.tplinkra.iot.compliance.impl.DeleteUserAccountResponse;
import com.tplinkra.iot.compliance.impl.RetrieveUserAccountDataRequest;
import com.tplinkra.iot.compliance.impl.RetrieveUserAccountDataResponse;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCenterRequestFactory extends AbstractRequestFactory {
    public ActivityCenterRequestFactory() {
        super("activitycenter");
    }

    @Override // com.tplinkra.iot.AbstractRequestFactory
    protected void initialize() {
        this.requestClzMap.put("listActivities", ListActivitiesRequest.class);
        this.responseClzMap.put("listActivities", ListActivitiesResponse.class);
        this.requestClzMap.put("createActivity", CreateActivityRequest.class);
        this.responseClzMap.put("createActivity", CreateActivityResponse.class);
        this.requestClzMap.put("retrieveActivity", RetrieveActivityRequest.class);
        this.responseClzMap.put("retrieveActivity", RetrieveActivityResponse.class);
        this.requestClzMap.put("retrieveActivities", RetrieveActivitiesRequest.class);
        this.responseClzMap.put("retrieveActivities", RetrieveActivitiesResponse.class);
        this.requestClzMap.put("updateActivity", UpdateActivityRequest.class);
        this.responseClzMap.put("updateActivity", UpdateActivityResponse.class);
        this.requestClzMap.put("deleteActivity", DeleteActivityRequest.class);
        this.responseClzMap.put("deleteActivity", DeleteActivityResponse.class);
        this.requestClzMap.put("reindexActivities", ReindexActivitiesRequest.class);
        this.responseClzMap.put("reindexActivities", ReindexActivitiesResponse.class);
        this.requestClzMap.put("reindexActivity", ReindexActivityRequest.class);
        this.responseClzMap.put("reindexActivity", ReindexActivityResponse.class);
        this.requestClzMap.put(AbstractCompliance.retrieveUserAccountData, RetrieveUserAccountDataRequest.class);
        this.responseClzMap.put(AbstractCompliance.retrieveUserAccountData, RetrieveUserAccountDataResponse.class);
        this.requestClzMap.put(AbstractCompliance.deleteUserAccount, DeleteUserAccountRequest.class);
        this.responseClzMap.put(AbstractCompliance.deleteUserAccount, DeleteUserAccountResponse.class);
    }
}
