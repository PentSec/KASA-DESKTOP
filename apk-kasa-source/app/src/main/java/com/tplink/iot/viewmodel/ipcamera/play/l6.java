package com.tplink.iot.viewmodel.ipcamera.play;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtapocameranetwork.model.WhiteLampStatus;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l6 implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediatorLiveData f59609a;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.f59609a.postValue((WhiteLampStatus) obj);
    }
}
