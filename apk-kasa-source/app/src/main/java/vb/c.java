package vb;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediatorLiveData f91303a;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.f91303a.setValue((p20.a) obj);
    }
}
