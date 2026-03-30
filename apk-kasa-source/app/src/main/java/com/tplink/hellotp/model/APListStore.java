package com.tplink.hellotp.model;

import com.tplinkra.iot.devices.common.APInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class APListStore {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static APListStore f21548c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<APInfo> f21549a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<APInfo> f21550b = new ArrayList<>();

    private APListStore() {
    }

    public static APListStore getInstance() {
        if (f21548c == null) {
            f21548c = new APListStore();
        }
        return f21548c;
    }

    public ArrayList<APInfo> get2GList() {
        return this.f21549a;
    }

    public ArrayList<APInfo> get5GList() {
        return this.f21550b;
    }

    public void set2GList(ArrayList<APInfo> arrayList) {
        this.f21549a = arrayList;
    }

    public void set5GList(ArrayList<APInfo> arrayList) {
        this.f21550b = arrayList;
    }
}
