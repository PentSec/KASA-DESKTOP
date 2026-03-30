package com.tplink.iot.cloud.bean.cloudvideo.common;

import com.tplink.iot.cloud.bean.cloudvideo.result.Feature;
import com.tplink.iot.cloud.bean.cloudvideo.result.TrialResult;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceCloudProduct {
    private boolean autoRenew;
    private String deviceId;
    private long endTime;
    private List<Feature> featureList;
    private List<Feature> features;
    private long gracePeriod;
    private String orderId;
    private String productDescription;
    private String productId;
    private String productName;
    private String status;
    private String subscriptionCloudType;
    private long timestamp;
    private TrialResult trial;
    private boolean trialQualified;

    public String getDeviceId() {
        return this.deviceId;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public List<Feature> getFeatureList() {
        return this.featureList;
    }

    public List<Feature> getFeatures() {
        return this.features;
    }

    public long getGracePeriod() {
        return this.gracePeriod;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getProductDescription() {
        return this.productDescription;
    }

    public String getProductId() {
        return this.productId;
    }

    public String getProductName() {
        return this.productName;
    }

    public String getStatus() {
        return this.status;
    }

    public String getSubscriptionCloudType() {
        return this.subscriptionCloudType;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public TrialResult getTrial() {
        return this.trial;
    }

    public boolean getTrialQualified() {
        return this.trialQualified;
    }

    public boolean isAutoRenew() {
        return this.autoRenew;
    }

    public void setAutoRenew(boolean z11) {
        this.autoRenew = z11;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setEndTime(long j11) {
        this.endTime = j11;
    }

    public void setFeatureList(List<Feature> list) {
        this.featureList = list;
    }

    public void setFeatures(List<Feature> list) {
        this.features = list;
    }

    public void setGracePeriod(long j11) {
        this.gracePeriod = j11;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setProductDescription(String str) {
        this.productDescription = str;
    }

    public void setProductId(String str) {
        this.productId = str;
    }

    public void setProductName(String str) {
        this.productName = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setSubscriptionCloudType(String str) {
        this.subscriptionCloudType = str;
    }

    public void setTimestamp(long j11) {
        this.timestamp = j11;
    }

    public void setTrial(TrialResult trialResult) {
        this.trial = trialResult;
    }

    public void setTrialQualified(boolean z11) {
        this.trialQualified = z11;
    }
}
