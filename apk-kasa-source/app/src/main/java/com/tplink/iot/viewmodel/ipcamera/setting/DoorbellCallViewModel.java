package com.tplink.iot.viewmodel.ipcamera.setting;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: DoorbellCallViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/DoorbellCallViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "p", "Landroidx/databinding/ObservableBoolean;", "a", "Landroidx/databinding/ObservableBoolean;", "o", "()Landroidx/databinding/ObservableBoolean;", "doorbellCallEnabled", "", "b", "Ljava/lang/String;", "getDeviceIdMd5", "()Ljava/lang/String;", "deviceIdMd5", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "context", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DoorbellCallViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean doorbellCallEnabled;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String deviceIdMd5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoorbellCallViewModel(Application application, TPCameraDeviceContext context) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(context, "context");
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.doorbellCallEnabled = observableBoolean;
        String deviceIdMD5 = context.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "context.deviceIdMD5");
        this.deviceIdMd5 = deviceIdMD5;
        observableBoolean.set(w10.e.e(deviceIdMD5));
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final ObservableBoolean getDoorbellCallEnabled() {
        return this.doorbellCallEnabled;
    }

    public final void p() {
        boolean z11 = !this.doorbellCallEnabled.get();
        w10.e.s(this.deviceIdMd5, z11);
        this.doorbellCallEnabled.set(z11);
    }
}
