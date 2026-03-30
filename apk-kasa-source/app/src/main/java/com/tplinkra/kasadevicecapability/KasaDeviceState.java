package com.tplinkra.kasadevicecapability;

import com.tplinkra.devicecapability.state.State;

/* JADX INFO: loaded from: classes7.dex */
public class KasaDeviceState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static State f73165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static State f73166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static State f73167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static State f73168d;

    static {
        a();
    }

    private static void a() {
        f73165a = State.a().d("device.state.OnOff").e("On-Off device state").c("").b();
        f73168d = State.a().d("device.state.Brightness").e("Brightness device state").c("").b();
        f73166b = State.a().d("device.state.ColorTemperature").e("Color Temperature device state").c("").b();
        f73167c = State.a().d("device.state.ColorHSB").e("ColorHSB device state").c("").b();
    }
}
