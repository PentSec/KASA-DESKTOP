package hu;

import com.tplink.iot.robot.common.RobotDeviceModel;
import com.tplink.kasa_android.R;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotSetupResourceUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0012"}, d2 = {"Lhu/a;", "", "Lcom/tplink/iot/robot/common/RobotDeviceModel;", Device.DEVICE_MODEL, "", "a", "j", "i", "", "h", "g", "c", "b", "d", "f", "e", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f77534a = new a();

    /* JADX INFO: renamed from: hu.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RobotSetupResourceUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class C0517a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77535a;

        static {
            int[] iArr = new int[RobotDeviceModel.values().length];
            try {
                iArr[RobotDeviceModel.ROBOT_RV10.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotDeviceModel.ROBOT_RV10_LITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RobotDeviceModel.ROBOT_RV10_PLUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RobotDeviceModel.ROBOT_RV30.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RobotDeviceModel.ROBOT_RV30_PLUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f77535a = iArr;
        }
    }

    private a() {
    }

    public static final String a(RobotDeviceModel deviceModel) {
        j.h(deviceModel, "deviceModel");
        return "vac/vac_check_status_rv10.pag";
    }

    public static final int b(RobotDeviceModel deviceModel) {
        j.h(deviceModel, "deviceModel");
        int i11 = C0517a.f77535a[deviceModel.ordinal()];
        return (i11 == 1 || i11 == 2 || i11 == 3) ? R.drawable.robot_animate_rv10 : (i11 == 4 || i11 == 5) ? R.drawable.robot_animate_rv30 : R.drawable.robot_animate_rv10;
    }

    public static final int c(RobotDeviceModel deviceModel) {
        j.h(deviceModel, "deviceModel");
        int i11 = C0517a.f77535a[deviceModel.ordinal()];
        return (i11 == 1 || i11 == 2) ? R.drawable.vac_power_on_rv10 : i11 != 3 ? i11 != 4 ? i11 != 5 ? R.drawable.vac_power_on_rv10 : R.drawable.vac_power_on_rv30_plus : R.drawable.vac_power_on_rv30 : R.drawable.vac_power_on_rv10_plus;
    }

    public static final int d(RobotDeviceModel deviceModel) {
        j.h(deviceModel, "deviceModel");
        int i11 = C0517a.f77535a[deviceModel.ordinal()];
        return i11 != 3 ? i11 != 4 ? i11 != 5 ? R.drawable.robot_update_rv10 : R.drawable.robot_update_rv30_plus : R.drawable.robot_update_rv30 : R.drawable.robot_update_rv10_plus;
    }

    public static final int e(RobotDeviceModel deviceModel) {
        j.h(deviceModel, "deviceModel");
        RobotDeviceModel.Companion companion = RobotDeviceModel.INSTANCE;
        return R.drawable.robot_fail_rv10;
    }

    public static final int f(RobotDeviceModel deviceModel) {
        j.h(deviceModel, "deviceModel");
        RobotDeviceModel.Companion companion = RobotDeviceModel.INSTANCE;
        return R.drawable.robot_complete_rv10;
    }

    public static final int g(RobotDeviceModel deviceModel) {
        j.h(deviceModel, "deviceModel");
        int i11 = C0517a.f77535a[deviceModel.ordinal()];
        return (i11 == 1 || i11 == 2) ? R.drawable.vac_guide_install_rv10 : i11 != 3 ? i11 != 4 ? i11 != 5 ? R.drawable.vac_guide_install_rv10 : R.drawable.vac_guide_install_rv30_plus : R.drawable.vac_guide_install_rv30 : R.drawable.vac_guide_install_rv10_plus;
    }

    public static final int h(RobotDeviceModel deviceModel) {
        j.h(deviceModel, "deviceModel");
        int i11 = C0517a.f77535a[deviceModel.ordinal()];
        return (i11 == 1 || i11 == 2 || i11 == 3) ? R.drawable.vac_guide_remove_strips_rv10 : (i11 == 4 || i11 == 5) ? R.drawable.vac_guide_remove_strips_rv30 : R.drawable.vac_guide_remove_strips_rv10;
    }

    public static final String i(RobotDeviceModel deviceModel) {
        j.h(deviceModel, "deviceModel");
        return "vac/vac_reset_rv10.pag";
    }

    public static final String j(RobotDeviceModel deviceModel) {
        j.h(deviceModel, "deviceModel");
        return "vac/vac_check_status_rv10.pag";
    }
}
