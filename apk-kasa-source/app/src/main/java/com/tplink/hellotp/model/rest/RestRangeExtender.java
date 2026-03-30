package com.tplink.hellotp.model.rest;

import androidx.exifinterface.media.ExifInterface;
import com.fasterxml.jackson.annotation.JsonProperty;

/* JADX INFO: loaded from: classes3.dex */
public class RestRangeExtender {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JsonProperty(ExifInterface.TAG_MODEL)
    public String f21773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JsonProperty("Device Name")
    public String f21774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JsonProperty("IP Address")
    public String f21775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JsonProperty("Ethernet Mac")
    public String f21776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @JsonProperty("W2g_uplink_enabled")
    public Integer f21777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @JsonProperty("W5g_uplink_enabled")
    public Integer f21778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @JsonProperty("W2g_downlink_enabled")
    public Integer f21779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @JsonProperty("W5g_downlink_enabled")
    public Integer f21780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @JsonProperty("W2g_uplink_connected")
    public String f21781i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @JsonProperty("W5g_uplink_connected")
    public String f21782j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @JsonProperty("W2g_client_count")
    public Integer f21783k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @JsonProperty("W5g_client_count")
    public Integer f21784l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @JsonProperty("W2g_uplink_time")
    public Integer f21785m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @JsonProperty("W5g_uplink_time")
    public Integer f21786n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f21787o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f21788p;

    @JsonProperty("2G Mac")
    public String get2GMac() {
        return this.f21787o;
    }

    @JsonProperty("5G Mac")
    public String get5GMac() {
        return this.f21788p;
    }

    @JsonProperty("W2.4G Mac")
    public String getMac2G() {
        return this.f21787o;
    }

    @JsonProperty("W5G Mac")
    public String getMac5G() {
        return this.f21788p;
    }

    public void set2GMac(String str) {
        this.f21787o = str;
    }

    public void set5GMac(String str) {
        this.f21788p = str;
    }

    public void setMac2G(String str) {
        this.f21787o = str;
    }

    public void setMac5G(String str) {
        this.f21788p = str;
    }
}
