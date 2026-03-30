package com.tplink.hellotp.features.kasacare.model.legacy;

import androidx.annotation.Nullable;
import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class DeviceKasaCareInfo {
    private String deviceId;
    private boolean isDeviceOnFreeTrial;
    private boolean isEligibleForCloudStorage;
    private boolean isEligibleForFreeBasicPlan;
    private boolean isEligibleForFreeTrial = false;
    private String kasaCareAvailabilityToUserRegion;
    private String kasaCareFeatureKey;
    private Map<String, KasaCareFeature> kasaCareFeatureMap;
    private String kasaCareId;
    private String kasaCareKey;

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getKasaCareAvailabilityToUserRegion() {
        return this.kasaCareAvailabilityToUserRegion;
    }

    public String getKasaCareFeatureKey() {
        return this.kasaCareFeatureKey;
    }

    @Nullable
    public Map<String, KasaCareFeature> getKasaCareFeatureMap() {
        return this.kasaCareFeatureMap;
    }

    @Nullable
    public String getKasaCareId() {
        return this.kasaCareId;
    }

    @Nullable
    public String getKasaCareKey() {
        return this.kasaCareKey;
    }

    public boolean isDeviceOnFreeTrial() {
        return this.isDeviceOnFreeTrial;
    }

    public boolean isEligibleForCloudStorage() {
        return this.isEligibleForCloudStorage;
    }

    public boolean isEligibleForFreeBasicPlan() {
        return this.isEligibleForFreeBasicPlan;
    }

    public boolean isEligibleForFreeTrial() {
        return this.isEligibleForFreeTrial;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceOnFreeTrial(boolean z11) {
        this.isDeviceOnFreeTrial = z11;
    }

    public void setEligibleForCloudStorage(boolean z11) {
        this.isEligibleForCloudStorage = z11;
    }

    public void setEligibleForFreeBasicPlan(boolean z11) {
        this.isEligibleForFreeBasicPlan = z11;
    }

    public void setEligibleForFreeTrial(boolean z11) {
        this.isEligibleForFreeTrial = z11;
    }

    public void setKasaCareAvailabilityToUserRegion(String str) {
        this.kasaCareAvailabilityToUserRegion = str;
    }

    public void setKasaCareFeatureKey(String str) {
        this.kasaCareFeatureKey = str;
    }

    public void setKasaCareFeatureMap(Map<String, KasaCareFeature> map) {
        this.kasaCareFeatureMap = map;
    }

    public void setKasaCareId(String str) {
        this.kasaCareId = str;
    }

    public void setKasaCareKey(String str) {
        this.kasaCareKey = str;
    }
}
