package com.tplink.hellotp.features.device.detail.common.preset_old;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.detail.dimmer.preset.SmartDimmerPresetSelectionFragment;
import com.tplink.hellotp.features.device.detail.light.preset_old.LightPresetSelectionFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: PresetSelectionFragmentFactory.java */
/* JADX INFO: loaded from: classes3.dex */
class a {

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.common.preset_old.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PresetSelectionFragmentFactory.java */
    static /* synthetic */ class C0253a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13540a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f13540a = iArr;
            try {
                iArr[DeviceType.SMART_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13540a[DeviceType.SMART_DIMMER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13540a[DeviceType.SMART_BULB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Nullable
    private static Fragment a(DeviceContext deviceContext) {
        int i11 = C0253a.f13540a[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
        if (i11 == 1 || i11 == 2) {
            return SmartDimmerPresetSelectionFragment.le(deviceContext);
        }
        if (i11 != 3) {
            return null;
        }
        return LightPresetSelectionFragment.Ke(deviceContext);
    }

    @Nullable
    public static Fragment b(DeviceContext deviceContext) {
        return a(deviceContext);
    }
}
