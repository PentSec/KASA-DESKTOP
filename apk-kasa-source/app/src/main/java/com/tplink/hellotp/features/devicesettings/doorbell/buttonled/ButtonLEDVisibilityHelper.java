package com.tplink.hellotp.features.devicesettings.doorbell.buttonled;

import android.text.TextUtils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: ButtonLEDVisibilityHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/doorbell/buttonled/ButtonLEDVisibilityHelper;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/device/a;", "b", "", "model", "a", "d", "", "c", "Ljava/util/HashSet;", "Ljava/util/HashSet;", "SUPPORTED_DEVICE_DISPLAY_CRITERIA_SET", "DEVICE_MODEL_FILTER_LIST", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ButtonLEDVisibilityHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ButtonLEDVisibilityHelper f16962a = new ButtonLEDVisibilityHelper();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final HashSet<com.tplink.hellotp.features.device.a> SUPPORTED_DEVICE_DISPLAY_CRITERIA_SET = new HashSet<com.tplink.hellotp.features.device.a>() { // from class: com.tplink.hellotp.features.devicesettings.doorbell.buttonled.ButtonLEDVisibilityHelper$SUPPORTED_DEVICE_DISPLAY_CRITERIA_SET$1
        {
            add(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KD110));
        }

        public /* bridge */ boolean contains(com.tplink.hellotp.features.device.a aVar) {
            return super.contains((Object) aVar);
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ boolean remove(com.tplink.hellotp.features.device.a aVar) {
            return super.remove((Object) aVar);
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof com.tplink.hellotp.features.device.a) {
                return contains((com.tplink.hellotp.features.device.a) obj);
            }
            return false;
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean remove(Object obj) {
            if (obj == null ? true : obj instanceof com.tplink.hellotp.features.device.a) {
                return remove((com.tplink.hellotp.features.device.a) obj);
            }
            return false;
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final HashSet<String> DEVICE_MODEL_FILTER_LIST = new HashSet<String>() { // from class: com.tplink.hellotp.features.devicesettings.doorbell.buttonled.ButtonLEDVisibilityHelper$DEVICE_MODEL_FILTER_LIST$1
        {
            add(DeviceRegistry.IPCamera.KD110);
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof String) {
                return contains((String) obj);
            }
            return false;
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ boolean remove(Object obj) {
            if (obj == null ? true : obj instanceof String) {
                return remove((String) obj);
            }
            return false;
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ int size() {
            return getSize();
        }

        public /* bridge */ boolean contains(String str) {
            return super.contains((Object) str);
        }

        public /* bridge */ boolean remove(String str) {
            return super.remove((Object) str);
        }
    };

    private ButtonLEDVisibilityHelper() {
    }

    private final String a(String model) {
        if (TextUtils.isEmpty(model)) {
            return null;
        }
        String strD = d(model);
        if (DEVICE_MODEL_FILTER_LIST.contains(strD)) {
            return strD;
        }
        return null;
    }

    private final com.tplink.hellotp.features.device.a b(DeviceContext deviceContext) {
        String strA;
        String deviceType = deviceContext.getDeviceType();
        if (TextUtils.isEmpty(deviceContext.getModel())) {
            String deviceModel = deviceContext.getDeviceModel();
            strA = deviceModel != null ? f16962a.a(deviceModel) : null;
        } else {
            String model = deviceContext.getModel();
            j.g(model, "deviceContext.model");
            strA = a(model);
        }
        return new com.tplink.hellotp.features.device.a(deviceType, strA);
    }

    private final String d(String model) {
        return StringsKt__StringsKt.F(model, ".", false, 2, null) ? ((String[]) new Regex("[.]").split(model, 0).toArray(new String[0]))[0] : model;
    }

    public final boolean c(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return SUPPORTED_DEVICE_DISPLAY_CRITERIA_SET.contains(b(deviceContext));
    }
}
