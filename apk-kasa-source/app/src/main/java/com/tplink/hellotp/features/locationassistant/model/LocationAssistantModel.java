package com.tplink.hellotp.features.locationassistant.model;

import android.text.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import org.apache.commons.lang.b;

/* JADX INFO: loaded from: classes3.dex */
public class LocationAssistantModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f18344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f18346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f18348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f18350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f18351h;

    enum BandStatus {
        VALID_RSSI,
        NOT_VALID,
        NOT_CONNECTED
    }

    public LocationAssistantModel() {
    }

    private LocationAssistantEnum b(int i11) {
        return f(i11) < 30 ? LocationAssistantEnum.TOO_FAR : f(i11) > 80 ? LocationAssistantEnum.TOO_CLOSE : LocationAssistantEnum.GOOD_LOCATION;
    }

    private LocationAssistantEnum c(int i11, int i12) {
        return (f(i11) < 30 || f(i12) < 30) ? LocationAssistantEnum.TOO_FAR : (f(i11) <= 80 || f(i12) <= 80) ? LocationAssistantEnum.GOOD_LOCATION : LocationAssistantEnum.TOO_CLOSE;
    }

    public static LocationAssistantModel d(RangeExtenderDeviceState rangeExtenderDeviceState) {
        return new LocationAssistantModel(b.d(rangeExtenderDeviceState.getEnabledUplink2G()), b.d(rangeExtenderDeviceState.getEnabledUplink5G()), !TextUtils.isEmpty(rangeExtenderDeviceState.getSsid2g()), !TextUtils.isEmpty(rangeExtenderDeviceState.getSsid5g()), b.d(rangeExtenderDeviceState.getConnectedUplink2G()), b.d(rangeExtenderDeviceState.getConnectedUplink5G()), Utils.J(rangeExtenderDeviceState.getRssi2G(), 0), Utils.J(rangeExtenderDeviceState.getRssi5G(), 0));
    }

    private BandStatus e(boolean z11, boolean z12, boolean z13) {
        return !z11 ? BandStatus.NOT_VALID : !z12 ? BandStatus.NOT_VALID : !z13 ? BandStatus.NOT_CONNECTED : BandStatus.VALID_RSSI;
    }

    private int f(int i11) {
        int i12 = (i11 + 90) * 2;
        if (i12 > 100) {
            return 100;
        }
        if (i12 < 0) {
            return 0;
        }
        return i12;
    }

    public LocationAssistantEnum a() {
        BandStatus bandStatusE = e(g(), i(), h());
        BandStatus bandStatusE2 = e(j(), l(), k());
        BandStatus bandStatus = BandStatus.NOT_CONNECTED;
        if (bandStatusE.equals(bandStatus) && bandStatusE2.equals(bandStatus)) {
            return LocationAssistantEnum.NOT_CONNECTED;
        }
        BandStatus bandStatus2 = BandStatus.NOT_VALID;
        if (bandStatusE.equals(bandStatus2) && bandStatusE2.equals(bandStatus)) {
            return LocationAssistantEnum.NOT_CONNECTED;
        }
        if (bandStatusE.equals(bandStatus) && bandStatusE2.equals(bandStatus2)) {
            return LocationAssistantEnum.NOT_CONNECTED;
        }
        BandStatus bandStatus3 = BandStatus.VALID_RSSI;
        return (bandStatusE.equals(bandStatus3) && bandStatusE2.equals(bandStatus3)) ? c(this.f18350g, this.f18351h) : (bandStatusE.equals(bandStatus3) && bandStatusE2.equals(bandStatus)) ? LocationAssistantEnum.NOT_CONNECTED : (bandStatusE.equals(bandStatus) && bandStatusE2.equals(bandStatus3)) ? LocationAssistantEnum.NOT_CONNECTED : (!bandStatusE.equals(bandStatus3) || bandStatusE2.equals(bandStatus3)) ? (bandStatusE.equals(bandStatus3) || !bandStatusE2.equals(bandStatus3)) ? LocationAssistantEnum.TOO_FAR : b(this.f18351h) : b(this.f18350g);
    }

    public boolean g() {
        return this.f18346c;
    }

    public boolean h() {
        return this.f18348e;
    }

    public boolean i() {
        return this.f18344a;
    }

    public boolean j() {
        return this.f18347d;
    }

    public boolean k() {
        return this.f18349f;
    }

    public boolean l() {
        return this.f18345b;
    }

    public void m(int i11) {
        this.f18350g = i11;
    }

    public void n(int i11) {
        this.f18351h = i11;
    }

    public void o(boolean z11) {
        this.f18346c = z11;
    }

    public void p(boolean z11) {
        this.f18348e = z11;
    }

    public void q(boolean z11) {
        this.f18344a = z11;
    }

    public void r(boolean z11) {
        this.f18347d = z11;
    }

    public void s(boolean z11) {
        this.f18349f = z11;
    }

    public void t(boolean z11) {
        this.f18345b = z11;
    }

    public LocationAssistantModel(boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, int i11, int i12) {
        this.f18344a = z11;
        this.f18345b = z12;
        this.f18346c = z13;
        this.f18347d = z14;
        this.f18348e = z15;
        this.f18349f = z16;
        this.f18350g = i11;
        this.f18351h = i12;
    }
}
