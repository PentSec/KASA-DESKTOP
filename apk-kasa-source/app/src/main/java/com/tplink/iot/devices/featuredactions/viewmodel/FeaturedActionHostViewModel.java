package com.tplink.iot.devices.featuredactions.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import bg0.d;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.libtapoiotnetwork.ThingContext;
import fg0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: FeaturedActionHostViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR#\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/viewmodel/FeaturedActionHostViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "a", "Lbg0/d;", "getBaseALIoTDeviceLiveData", "()Landroidx/lifecycle/LiveData;", "baseALIoTDeviceLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FeaturedActionHostViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f40019b = {m.h(new PropertyReference1Impl(FeaturedActionHostViewModel.class, "baseALIoTDeviceLiveData", "getBaseALIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d baseALIoTDeviceLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeaturedActionHostViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.baseALIoTDeviceLiveData = DelegateUtilsKt.a(iotDeviceContext);
    }
}
