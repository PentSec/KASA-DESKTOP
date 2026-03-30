package com.tplink.iot.view.quicksetup.base;

import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.QuickSetupComponentResult;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class QuickSetupInfoBean implements Serializable {
    private QuickSetupComponentResult componentResult;
    private String deviceIdMD5;
    private boolean isKeepInherit;
    private Integer latitude;
    private Integer longitude;
    private long onboardingStartTime;
    private String resultDeviceId;
    private String resultDeviceIdMD5;
    private String ssid;

    public QuickSetupInfoBean(String str, long j11) {
        this.deviceIdMD5 = str;
        this.onboardingStartTime = j11;
    }

    public QuickSetupComponentResult getComponentResult() {
        return this.componentResult;
    }

    public String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    public String getDeviceModel() {
        QuickSetupComponentResult quickSetupComponentResult = this.componentResult;
        return (quickSetupComponentResult == null || quickSetupComponentResult.getExtraInfo() == null) ? "P100" : this.componentResult.getExtraInfo().getDeviceModel();
    }

    public String getDeviceType() {
        String deviceType = EnumDeviceType.TAPO_PLUG.getDeviceType();
        QuickSetupComponentResult quickSetupComponentResult = this.componentResult;
        return (quickSetupComponentResult == null || quickSetupComponentResult.getExtraInfo() == null) ? deviceType : this.componentResult.getExtraInfo().getDeviceType();
    }

    public Integer getLatitude() {
        return this.latitude;
    }

    public Integer getLongitude() {
        return this.longitude;
    }

    public long getOnboardingStartTime() {
        return this.onboardingStartTime;
    }

    public String getResultDeviceId() {
        return this.resultDeviceId;
    }

    public String getResultDeviceIdMD5() {
        return this.resultDeviceIdMD5;
    }

    public String getSsid() {
        return this.ssid;
    }

    public boolean isKeepInherit() {
        return this.isKeepInherit;
    }

    public void setComponentResult(QuickSetupComponentResult quickSetupComponentResult) {
        this.componentResult = quickSetupComponentResult;
    }

    public void setDeviceIdMD5(String str) {
        this.deviceIdMD5 = str;
    }

    public void setKeepInherit(boolean z11) {
        this.isKeepInherit = z11;
    }

    public void setLatitude(Integer num) {
        this.latitude = num;
    }

    public void setLongitude(Integer num) {
        this.longitude = num;
    }

    public void setOnboardingStartTime(long j11) {
        this.onboardingStartTime = j11;
    }

    public void setResultDeviceId(String str) {
        this.resultDeviceId = str;
    }

    public void setResultDeviceIdMD5(String str) {
        this.resultDeviceIdMD5 = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }

    public QuickSetupInfoBean(String str, String str2, long j11) {
        this.deviceIdMD5 = str;
        this.ssid = str2;
        this.onboardingStartTime = j11;
    }
}
