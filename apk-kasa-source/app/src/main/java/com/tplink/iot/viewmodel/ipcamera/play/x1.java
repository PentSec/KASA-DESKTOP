package com.tplink.iot.viewmodel.ipcamera.play;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x1 implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MutableLiveData f59696a;

    public /* synthetic */ x1(MutableLiveData mutableLiveData) {
        this.f59696a = mutableLiveData;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.f59696a.setValue((Boolean) obj);
    }
}
