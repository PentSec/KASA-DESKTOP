package yr;

import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceRegistry;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.t;

/* JADX INFO: compiled from: TapoRemodelUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0004\u001a\u0006\u0010\u0007\u001a\u00020\u0004\u001a\u0006\u0010\b\u001a\u00020\u0004\u001a\u0012\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "model", "Lcom/tplink/hellotp/features/device/deviceavailability/AddDeviceViewType;", "f", "", "a", "c", "b", "d", Device.DEVICE_MODEL, "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class d {

    /* JADX INFO: compiled from: TapoRemodelUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f93450a;

        static {
            int[] iArr = new int[SubDeviceModel.values().length];
            try {
                iArr[SubDeviceModel.TRV_KE100.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubDeviceModel.TRV_KE110.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SubDeviceModel.SENSOR_T100.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SubDeviceModel.SENSOR_T110.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SubDeviceModel.SENSOR_T300.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SubDeviceModel.SENSOR_T310.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SubDeviceModel.SENSOR_T315.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SubDeviceModel.BUTTON_S200B.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SubDeviceModel.BUTTON_S200D.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f93450a = iArr;
        }
    }

    public static final String a(SubDeviceModel model) {
        j.h(model, "model");
        if (model.isKasa()) {
            return b() + model.value();
        }
        return d() + model.value();
    }

    public static final String b() {
        return "Kasa ";
    }

    public static final String c(String model) {
        j.h(model, "model");
        return StringsKt__StringsKt.F(model, b(), false, 2, null) ? t.w(model, b(), "", true) : StringsKt__StringsKt.F(model, d(), false, 2, null) ? t.w(model, d(), "", true) : model;
    }

    public static final String d() {
        return "Tapo ";
    }

    public static final AddDeviceViewType e(String str) {
        if (!(str == null || str.length() == 0) && j.c(qz.a.g(str), DeviceRegistry.Hub.KH100)) {
            return AddDeviceViewType.DEVICE_SMART_HUB_KH100;
        }
        return null;
    }

    public static final AddDeviceViewType f(SubDeviceModel model) {
        j.h(model, "model");
        switch (a.f93450a[model.ordinal()]) {
            case 1:
                return AddDeviceViewType.DEVICE_SMART_THERMOSTAT_KE100;
            case 2:
                return AddDeviceViewType.DEVICE_SMART_THERMOSTAT_KE110;
            case 3:
                return AddDeviceViewType.DEVICE_SMART_SENSOR_T100;
            case 4:
                return AddDeviceViewType.DEVICE_SMART_SENSOR_T110;
            case 5:
                return AddDeviceViewType.DEVICE_SMART_SENSOR_T300;
            case 6:
                return AddDeviceViewType.DEVICE_SMART_SENSOR_T310;
            case 7:
                return AddDeviceViewType.DEVICE_SMART_SENSOR_T315;
            case 8:
                return AddDeviceViewType.DEVICE_SMART_SENSOR_S200B;
            case 9:
                return AddDeviceViewType.DEVICE_SMART_SENSOR_S200D;
            default:
                return null;
        }
    }
}
