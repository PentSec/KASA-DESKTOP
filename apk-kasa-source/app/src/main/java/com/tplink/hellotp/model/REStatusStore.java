package com.tplink.hellotp.model;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class REStatusStore {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static REStatusStore f21697c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<UplinkInfo> f21698a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<DownlinkInfo> f21699b = new ArrayList<>();

    private REStatusStore() {
    }

    public static REStatusStore getInstance() {
        if (f21697c == null) {
            f21697c = new REStatusStore();
        }
        return f21697c;
    }

    public ArrayList<DownlinkInfo> getDownlinkInfo() {
        return this.f21699b;
    }

    public ArrayList<UplinkInfo> getmUplinkInfo() {
        return this.f21698a;
    }

    public void setDownlinkInfo(ArrayList<DownlinkInfo> arrayList) {
        this.f21699b = arrayList;
    }

    public void setUplinkInfo(ArrayList<UplinkInfo> arrayList) {
        this.f21698a = arrayList;
    }
}
