package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActivityZoneOverviewSettingContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&J \u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH&J(\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH&J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u000eH&¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/c;", "Lcom/tplink/hellotp/ui/mvp/b;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/d;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", ExifInterface.LATITUDE_SOUTH, "t", "", "motionEnableStatus", "personEnableStatus", "X1", "isPatrolOn", "isTrackingOn", "", "presetIndex", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "position", "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface c extends com.tplink.hellotp.ui.mvp.b<d> {
    void S(DeviceContext deviceContext);

    void V(DeviceContext deviceContext, boolean z11, boolean z12, int i11);

    void X1(DeviceContext deviceContext, boolean z11, boolean z12);

    void h(DeviceContext deviceContext, int i11);

    void t(DeviceContext deviceContext);
}
