package ss;

import androidx.annotation.DrawableRes;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: KasaDeviceCommonUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007\u001a\u0012\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\u0006"}, d2 = {"", "category", "", "b", "Lcom/tplink/libtpnetwork/enumerate/EnumIoTCategory;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: compiled from: KasaDeviceCommonUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f89437a;

        static {
            int[] iArr = new int[EnumIoTCategory.values().length];
            try {
                iArr[EnumIoTCategory.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumIoTCategory.PLUG_POWER_STRIP_SUB_BULB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumIoTCategory.LIGHT_STRIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumIoTCategory.PLUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_PLUGSWITCH_PLUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumIoTCategory.PLUG_POWER_STRIP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumIoTCategory.PLUG_POWER_STRIP_SUB_PLUG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumIoTCategory.CAMERA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumIoTCategory.TAPODOORBELL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumIoTCategory.HUB.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumIoTCategory.HUB_PLUG.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumIoTCategory.SWITCH.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumIoTCategory.KASA_SWITCH_STRIP_SUB_DIMMER.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumIoTCategory.KASA_SWITCH_STRIP_SUB_FAN.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_PLUGSWITCH_SWITCH.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_BUTTON.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_MOTION_SENSOR.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_CONTACT_SENSOR.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_TEMP_HMDT_SENSOR.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_WATER_LEAK_SENSOR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRV.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumIoTCategory.ROBOT_VAC.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            f89437a = iArr;
        }
    }

    @DrawableRes
    public static final int a(EnumIoTCategory enumIoTCategory) {
        if (enumIoTCategory == null) {
            return R.drawable.ic_kasa_plug;
        }
        switch (a.f89437a[enumIoTCategory.ordinal()]) {
            case 1:
            case 2:
                return R.drawable.ic_kasa_bulb;
            case 3:
                return R.drawable.ic_kasa_light_strips_category;
            case 4:
            case 5:
            case 6:
            case 7:
                return R.drawable.ic_kasa_plug;
            case 8:
                return 2131233347;
            case 9:
                return R.drawable.ic_kasa_doorbell;
            case 10:
            case 11:
                return R.drawable.ic_kasa_hub;
            case 12:
            case 13:
            case 14:
            case 15:
                return R.drawable.ic_kasa_switch;
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
                return R.drawable.ic_kasa_sensor;
            case 21:
                return R.drawable.ic_kasa_thermostat;
            case 22:
                return R.drawable.robot_animate_rv10;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @DrawableRes
    public static final int b(String str) {
        return a(EnumIoTCategory.fromString(str));
    }
}
