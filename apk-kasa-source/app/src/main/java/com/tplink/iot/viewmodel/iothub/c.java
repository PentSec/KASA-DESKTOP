package com.tplink.iot.viewmodel.iothub;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediatorLiveData f58749a;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.f58749a.postValue((List) obj);
    }
}
