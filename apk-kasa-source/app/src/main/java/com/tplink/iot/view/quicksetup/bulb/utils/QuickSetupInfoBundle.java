package com.tplink.iot.view.quicksetup.bulb.utils;

import androidx.annotation.Nullable;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.libutility.enumerate.EnumDeviceType;
import ix.b;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class QuickSetupInfoBundle implements Serializable {
    private String bulbSSID;
    private QuickSetupComponentResult componentResult;
    private String deviceIdMD5;
    private String deviceModel;
    private boolean inNeedDisplayInherit;
    private boolean isFromQuickDiscovery;
    private boolean isFromTSS;
    private boolean isSelectFollowInherit;
    private boolean isSetInheritAndSuccess;
    private Integer latitude;
    private Integer longitude;
    private EnumOnboardingType onBoardingType;
    private long onboardingStartTime;

    @Nullable
    private String ssidForTSS;

    public QuickSetupInfoBundle() {
        this.onBoardingType = EnumOnboardingType.BULB_SOFT_AP;
        this.deviceModel = "";
        this.onboardingStartTime = 0L;
        this.isFromQuickDiscovery = false;
        this.isFromTSS = false;
        this.ssidForTSS = null;
    }

    public String getBulbSSID() {
        return this.bulbSSID;
    }

    @Nullable
    public QuickSetupComponentResult getComponentResult() {
        return this.componentResult;
    }

    public String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getDeviceType() {
        EnumDeviceType enumDeviceTypeFromType;
        QuickSetupComponentResult quickSetupComponentResult = this.componentResult;
        return (quickSetupComponentResult == null || quickSetupComponentResult.getExtraInfo() == null || (enumDeviceTypeFromType = EnumDeviceType.fromType(this.componentResult.getExtraInfo().getDeviceType())) == EnumDeviceType.UNKNOWN) ? b.l(this.deviceModel).getDeviceType() : enumDeviceTypeFromType.getDeviceType();
    }

    public Integer getLatitude() {
        return this.latitude;
    }

    public Integer getLongitude() {
        return this.longitude;
    }

    public EnumOnboardingType getOnBoardingType() {
        return this.onBoardingType;
    }

    public long getOnboardingStartTime() {
        return this.onboardingStartTime;
    }

    @Nullable
    public String getSsidForTSS() {
        return this.ssidForTSS;
    }

    public boolean inNeedDisplayInherit() {
        return this.inNeedDisplayInherit;
    }

    public boolean isFromQuickDiscovery() {
        return this.isFromQuickDiscovery;
    }

    public boolean isFromTSS() {
        return this.isFromTSS;
    }

    public boolean isSelectFollowInherit() {
        return this.isSelectFollowInherit;
    }

    public boolean isSetInheritAndSuccess() {
        return this.isSetInheritAndSuccess;
    }

    public void setBulbSSID(String str) {
        this.bulbSSID = str;
    }

    public void setComponentResult(QuickSetupComponentResult quickSetupComponentResult) {
        this.componentResult = quickSetupComponentResult;
    }

    public void setDeviceIdMD5(String str) {
        this.deviceIdMD5 = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setFromQuickDiscovery(boolean z11) {
        this.isFromQuickDiscovery = z11;
    }

    public void setFromTSS(boolean z11) {
        this.isFromTSS = z11;
    }

    public void setInheritAndSuccess(boolean z11) {
        this.isSetInheritAndSuccess = z11;
    }

    public void setLatitude(Integer num) {
        this.latitude = num;
    }

    public void setLongitude(Integer num) {
        this.longitude = num;
    }

    public void setNeedDisplayInherit(boolean z11) {
        this.inNeedDisplayInherit = z11;
    }

    public void setOnBoardingType(EnumOnboardingType enumOnboardingType) {
        this.onBoardingType = enumOnboardingType;
    }

    public void setOnboardingStartTime(long j11) {
        this.onboardingStartTime = j11;
    }

    public void setSelectFollowInherit(boolean z11) {
        this.isSelectFollowInherit = z11;
    }

    public void setSsidForTSS(@Nullable String str) {
        this.ssidForTSS = str;
    }

    public QuickSetupInfoBundle(Integer num, Integer num2) {
        this.onBoardingType = EnumOnboardingType.BULB_SOFT_AP;
        this.deviceModel = "";
        this.onboardingStartTime = 0L;
        this.isFromQuickDiscovery = false;
        this.isFromTSS = false;
        this.ssidForTSS = null;
        this.longitude = num;
        this.latitude = num2;
    }

    public QuickSetupInfoBundle(Integer num, Integer num2, String str, long j11) {
        this.onBoardingType = EnumOnboardingType.BULB_SOFT_AP;
        this.isFromQuickDiscovery = false;
        this.isFromTSS = false;
        this.ssidForTSS = null;
        this.longitude = num;
        this.latitude = num2;
        this.deviceModel = str;
        this.onboardingStartTime = j11;
    }
}
