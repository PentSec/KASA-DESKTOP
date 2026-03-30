package com.tplink.hellotp.feedback.model;

import android.text.TextUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import java.util.ArrayList;
import tm.a;

/* JADX INFO: loaded from: classes3.dex */
public class FaqsParamBean {
    private String appVersion;
    private String area;
    private String contentCategory;
    private String country;
    private String firmwareVersion;
    private String hardwareVersion;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f21204id;
    private String mobileOsVersion;
    private String mobileType;
    private String modelType;
    private String name;
    private String productModel;
    private String productType;
    private String timeStamp;
    private String token;

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getArea() {
        return this.area;
    }

    public String getContentCategory() {
        return this.contentCategory;
    }

    public String getCountry() {
        return this.country;
    }

    public String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public String getId() {
        return this.f21204id;
    }

    public String getMobileOsVersion() {
        return this.mobileOsVersion;
    }

    public String getMobileType() {
        return this.mobileType;
    }

    public String getModelType() {
        return this.modelType;
    }

    public String getName() {
        return this.name;
    }

    public String getProductModel() {
        return this.productModel;
    }

    public String getProductType() {
        return this.productType;
    }

    public String getTimeStamp() {
        return this.timeStamp;
    }

    public String getToken() {
        return this.token;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setArea(String str) {
        this.area = str;
    }

    public void setContentCategory(String str) {
        this.contentCategory = str;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public void setFirmwareVersion(String str) {
        this.firmwareVersion = str;
    }

    public void setHardwareVersion(String str) {
        this.hardwareVersion = str;
    }

    public void setId(String str) {
        this.f21204id = str;
    }

    public void setMobileOsVersion(String str) {
        this.mobileOsVersion = str;
    }

    public void setMobileType(String str) {
        this.mobileType = str;
    }

    public void setModeltype(String str) {
        this.modelType = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setProductModel(String str) {
        this.productModel = str;
    }

    public void setProductType(String str) {
        this.productType = str;
    }

    public void setTimeStamp(String str) {
        this.timeStamp = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (TextUtils.isEmpty(this.modelType)) {
            arrayList.add("modeltype");
            arrayList2.add("Tether");
        } else {
            arrayList.add("modeltype");
            arrayList2.add(this.modelType);
        }
        if (TextUtils.isEmpty(this.area)) {
            arrayList.add("area");
            arrayList2.add("");
        } else {
            arrayList.add("area");
            arrayList2.add(this.area);
        }
        if (TextUtils.isEmpty(this.timeStamp)) {
            arrayList.add("timeStamp");
            arrayList2.add("");
        } else {
            arrayList.add("timeStamp");
            arrayList2.add(this.timeStamp);
        }
        if (TextUtils.isEmpty(this.country)) {
            arrayList.add(AuthenticationConstants.FACET_COUNTRY);
            arrayList2.add("");
        } else {
            arrayList.add(AuthenticationConstants.FACET_COUNTRY);
            arrayList2.add(this.country);
        }
        if (TextUtils.isEmpty(this.appVersion)) {
            arrayList.add("appVersion");
            arrayList2.add("");
        } else {
            arrayList.add("appVersion");
            arrayList2.add(this.appVersion);
        }
        if (TextUtils.isEmpty(this.mobileOsVersion)) {
            arrayList.add("mobileOsVersion");
            arrayList2.add("");
        } else {
            arrayList.add("mobileOsVersion");
            arrayList2.add(this.mobileOsVersion);
        }
        if (TextUtils.isEmpty(this.f21204id)) {
            arrayList.add("id");
            arrayList2.add("");
        } else {
            arrayList.add("id");
            arrayList2.add(this.f21204id);
        }
        if (TextUtils.isEmpty(this.name)) {
            arrayList.add(AppMeasurementSdk.ConditionalUserProperty.NAME);
            arrayList2.add("");
        } else {
            arrayList.add(AppMeasurementSdk.ConditionalUserProperty.NAME);
            arrayList2.add(this.name);
        }
        if (TextUtils.isEmpty(this.productModel)) {
            arrayList.add("productModel");
            arrayList2.add("");
        } else {
            arrayList.add("productModel");
            arrayList2.add(this.productModel);
        }
        if (TextUtils.isEmpty(this.hardwareVersion)) {
            arrayList.add(Device.HARDWARE_VERSION);
            arrayList2.add("");
        } else {
            arrayList.add(Device.HARDWARE_VERSION);
            arrayList2.add(this.hardwareVersion);
        }
        if (TextUtils.isEmpty(this.firmwareVersion)) {
            arrayList.add("firmwareVersion");
            arrayList2.add("");
        } else {
            arrayList.add("firmwareVersion");
            arrayList2.add(this.firmwareVersion);
        }
        if (TextUtils.isEmpty(this.mobileType)) {
            arrayList.add("mobileType");
            arrayList2.add("");
        } else {
            arrayList.add("mobileType");
            arrayList2.add(this.mobileType);
        }
        if (TextUtils.isEmpty(this.token)) {
            arrayList.add("token");
            arrayList2.add("");
        } else {
            arrayList.add("token");
            arrayList2.add(this.token);
        }
        if (TextUtils.isEmpty(this.productType)) {
            arrayList.add("productType");
            arrayList2.add("");
        } else {
            arrayList.add("productType");
            arrayList2.add(this.productType);
        }
        if (TextUtils.isEmpty(this.contentCategory)) {
            arrayList.add("contentCategory");
            arrayList2.add("");
        } else {
            arrayList.add("contentCategory");
            arrayList2.add(this.contentCategory);
        }
        return a.a(arrayList, arrayList2);
    }
}
