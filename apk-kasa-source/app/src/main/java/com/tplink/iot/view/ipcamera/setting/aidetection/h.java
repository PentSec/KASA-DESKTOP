package com.tplink.iot.view.ipcamera.setting.aidetection;

import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameranetwork.model.ComponentType;

/* JADX INFO: compiled from: AIDetectionFunctionItem.java */
/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ComponentType f53999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableLiveData<Boolean> f54001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f54002d;

    public h(ComponentType componentType, String str, MutableLiveData<Boolean> mutableLiveData, boolean z11) {
        this.f53999a = componentType;
        this.f54000b = str;
        this.f54001c = mutableLiveData;
        this.f54002d = z11;
    }

    public MutableLiveData<Boolean> a() {
        return this.f54001c;
    }

    public ComponentType b() {
        return this.f53999a;
    }

    public String c() {
        return this.f54000b;
    }

    public boolean d() {
        return this.f54002d;
    }
}
