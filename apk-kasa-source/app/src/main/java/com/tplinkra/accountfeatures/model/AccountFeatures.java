package com.tplinkra.accountfeatures.model;

import com.tplinkra.iot.context.DeviceContextImpl;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AccountFeatures {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f72081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContextImpl f72083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<Feature> f72084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Date f72085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Date f72086f;

    public static final class AccountFeaturesBuilder {
        private AccountFeaturesBuilder() {
        }
    }

    public Long getAccountId() {
        return this.f72081a;
    }

    public Date getCreatedOn() {
        return this.f72085e;
    }

    public DeviceContextImpl getDeviceContext() {
        return this.f72083c;
    }

    public String getDeviceId() {
        return this.f72082b;
    }

    public List<Feature> getFeatures() {
        return this.f72084d;
    }

    public Date getUpdatedOn() {
        return this.f72086f;
    }

    public void setAccountId(Long l11) {
        this.f72081a = l11;
    }

    public void setCreatedOn(Date date) {
        this.f72085e = date;
    }

    public void setDeviceContext(DeviceContextImpl deviceContextImpl) {
        this.f72083c = deviceContextImpl;
    }

    public void setDeviceId(String str) {
        this.f72082b = str;
    }

    public void setFeatures(List<Feature> list) {
        this.f72084d = list;
    }

    public void setUpdatedOn(Date date) {
        this.f72086f = date;
    }
}
