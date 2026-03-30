package com.tplink.hellotp.features.device.devicelisttapo;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import xa.a;

/* JADX INFO: compiled from: TapoDeviceListItemViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u0000 \u00162\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b$\u0010%J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016R$\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\"\u0010!\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 ¨\u0006&"}, d2 = {"Lcom/tplink/hellotp/features/device/devicelisttapo/TapoDeviceListItemViewModel;", "Lxa/a;", "", "getName", "getId", "", "other", "", "equals", "", "hashCode", "a", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "<set-?>", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "c", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "b", "Ljava/lang/String;", "getDeviceName", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", Device.DEVICE_NAME, "d", "h", FirebaseAnalytics.Param.LOCATION, "Z", "e", "()Z", "i", "(Z)V", "isNewDevice", "isLoading", "g", "<init>", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoDeviceListItemViewModel implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice baseALIoTDevice;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String deviceName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String location;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isNewDevice;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isLoading;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TapoDeviceListItemViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0007¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/device/devicelisttapo/TapoDeviceListItemViewModel$a;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "", Device.DEVICE_NAME, FirebaseAnalytics.Param.LOCATION, "", "isNewDevice", "isLoading", "Lcom/tplink/hellotp/features/device/devicelisttapo/TapoDeviceListItemViewModel;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final TapoDeviceListItemViewModel a(BaseALIoTDevice baseALIoTDevice, String deviceName, String location, boolean isNewDevice, boolean isLoading) {
            j.h(baseALIoTDevice, "baseALIoTDevice");
            TapoDeviceListItemViewModel tapoDeviceListItemViewModel = new TapoDeviceListItemViewModel(baseALIoTDevice);
            tapoDeviceListItemViewModel.f(deviceName);
            tapoDeviceListItemViewModel.h(location);
            tapoDeviceListItemViewModel.i(isNewDevice);
            tapoDeviceListItemViewModel.g(isLoading);
            return tapoDeviceListItemViewModel;
        }

        private Companion() {
        }
    }

    public TapoDeviceListItemViewModel(BaseALIoTDevice baseALIoTDevice) {
        j.h(baseALIoTDevice, "baseALIoTDevice");
        this.baseALIoTDevice = baseALIoTDevice;
    }

    public static final TapoDeviceListItemViewModel b(BaseALIoTDevice baseALIoTDevice, String str, String str2, boolean z11, boolean z12) {
        return INSTANCE.a(baseALIoTDevice, str, str2, z11, z12);
    }

    @Override // xa.a
    public boolean a() {
        return this.baseALIoTDevice.isOnline();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final BaseALIoTDevice getBaseALIoTDevice() {
        return this.baseALIoTDevice;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsNewDevice() {
        return this.isNewDevice;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !j.c(TapoDeviceListItemViewModel.class, other.getClass())) {
            return false;
        }
        return j.c(this.baseALIoTDevice, ((TapoDeviceListItemViewModel) other).baseALIoTDevice);
    }

    public final void f(String str) {
        this.deviceName = str;
    }

    public final void g(boolean z11) {
        this.isLoading = z11;
    }

    @Override // xa.a
    public String getId() {
        String deviceId = this.baseALIoTDevice.getDeviceId();
        j.g(deviceId, "baseALIoTDevice.deviceId");
        return deviceId;
    }

    @Override // xa.a
    public String getName() {
        String str = this.deviceName;
        return str == null ? "" : str;
    }

    public final void h(String str) {
        this.location = str;
    }

    public int hashCode() {
        return this.baseALIoTDevice.hashCode();
    }

    public final void i(boolean z11) {
        this.isNewDevice = z11;
    }
}
