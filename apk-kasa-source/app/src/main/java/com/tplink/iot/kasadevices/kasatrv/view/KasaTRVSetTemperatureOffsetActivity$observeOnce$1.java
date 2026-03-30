package com.tplink.iot.kasadevices.kasatrv.view;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVSetTemperatureOffsetActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/KasaTRVSetTemperatureOffsetActivity$observeOnce$1", "Landroidx/lifecycle/Observer;", "value", "Lpf0/j;", "onChanged", "(Ljava/lang/Object;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVSetTemperatureOffsetActivity$observeOnce$1 implements Observer<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ yf0.l<Object, pf0.j> f43439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LiveData<Object> f43440b;

    @Override // androidx.lifecycle.Observer
    public void onChanged(Object value) {
        this.f43439a.invoke(value);
        this.f43440b.removeObserver(this);
    }
}
