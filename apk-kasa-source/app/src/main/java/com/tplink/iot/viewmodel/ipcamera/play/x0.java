package com.tplink.iot.viewmodel.ipcamera.play;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class x0 implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediatorLiveData f59695a;

    public /* synthetic */ x0(MediatorLiveData mediatorLiveData) {
        this.f59695a = mediatorLiveData;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.f59695a.setValue((Boolean) obj);
    }
}
