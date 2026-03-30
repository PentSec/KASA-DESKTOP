package jr;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import com.tplink.libtpnetwork.enumerate.EnumLightStripAvatarType;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.t;
import v00.HSB;

/* JADX INFO: compiled from: LightStripUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0004H\u0003J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0007J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007J\u0012\u0010\u0015\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007J\u001a\u0010\u0017\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\fH\u0007J\u001a\u0010\u0018\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\fH\u0007J\u0012\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0007J\u0012\u0010\u001c\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010\u001d\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\u0012\u0010\u001e\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¨\u0006!"}, d2 = {"Ljr/b;", "", "Lcom/tplink/libtpnetwork/enumerate/EnumLightStripAvatarType;", "sceneAvatar", "", "b", "c", "d", "iconType", "e", "", Device.DEVICE_MODEL, "", "i", "deviceIdMD5", "h", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/IoTLightStripDevice;", "lightStripDevice", "m", "", "colorTempRange", "n", "hasColorTempComponent", "k", "l", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/bulb/DesiredStatesBean;", "desiredStates", "f", "g", "j", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f80266a = new b();

    /* JADX INFO: compiled from: LightStripUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f80267a;

        static {
            int[] iArr = new int[EnumLightStripAvatarType.values().length];
            try {
                iArr[EnumLightStripAvatarType.LIGHT_STRIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumLightStripAvatarType.AQUARIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumLightStripAvatarType.BEHIND_MIRROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumLightStripAvatarType.BEHIND_SOFA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumLightStripAvatarType.BEHIND_TV.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumLightStripAvatarType.CEILING_COVE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumLightStripAvatarType.STAIR_RAIL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumLightStripAvatarType.UNDER_CABINET.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumLightStripAvatarType.UNDER_COUNTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumLightStripAvatarType.STAIR_TREAD.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f80267a = iArr;
        }
    }

    private b() {
    }

    @DrawableRes
    public static final int a(String deviceModel) {
        return deviceModel == null || deviceModel.length() == 0 ? R.mipmap.ic_fw_l900 : (StringsKt__StringsKt.F(deviceModel, "L920", false, 2, null) || StringsKt__StringsKt.F(deviceModel, "L930", false, 2, null)) ? R.mipmap.ic_fw_l920 : R.mipmap.ic_fw_l900;
    }

    public static final int b(EnumLightStripAvatarType sceneAvatar) {
        return e(sceneAvatar, 1);
    }

    public static final int c(EnumLightStripAvatarType sceneAvatar) {
        return e(sceneAvatar, 2);
    }

    public static final int d(EnumLightStripAvatarType sceneAvatar) {
        return e(sceneAvatar, 3);
    }

    private static final int e(EnumLightStripAvatarType sceneAvatar, int iconType) {
        int i11;
        int i12 = R.mipmap.iot_light_strip_70;
        int i13 = iconType != 1 ? iconType != 2 ? R.mipmap.iot_light_strip_70 : R.mipmap.iot_light_strip_48 : R.mipmap.iot_light_strip_36;
        switch (sceneAvatar == null ? -1 : a.f80267a[sceneAvatar.ordinal()]) {
            case 1:
                if (iconType == 1) {
                    i12 = R.mipmap.iot_light_strip_36;
                } else if (iconType == 2) {
                    i12 = R.mipmap.iot_light_strip_48;
                }
                return i12;
            case 2:
                if (iconType == 1) {
                    i11 = R.mipmap.iot_aquarium_36;
                } else if (iconType == 2) {
                    i11 = R.mipmap.iot_aquarium_48;
                } else {
                    i11 = R.mipmap.iot_aquarium_70;
                }
                break;
            case 3:
                if (iconType == 1) {
                    i11 = R.mipmap.iot_behind_mirror_36;
                } else if (iconType == 2) {
                    i11 = R.mipmap.iot_behind_mirror_48;
                } else {
                    i11 = R.mipmap.iot_behind_mirror_70;
                }
                break;
            case 4:
                if (iconType == 1) {
                    i11 = R.mipmap.iot_behind_sofa_36;
                } else if (iconType == 2) {
                    i11 = R.mipmap.iot_behind_sofa_48;
                } else {
                    i11 = R.mipmap.iot_behind_sofa_70;
                }
                break;
            case 5:
                if (iconType == 1) {
                    i11 = R.mipmap.iot_behind_tv_36;
                } else if (iconType == 2) {
                    i11 = R.mipmap.iot_behind_tv_48;
                } else {
                    i11 = R.mipmap.iot_behind_tv_70;
                }
                break;
            case 6:
                if (iconType == 1) {
                    i11 = R.mipmap.iot_ceiling_cove_36;
                } else if (iconType == 2) {
                    i11 = R.mipmap.iot_ceiling_cove_48;
                } else {
                    i11 = R.mipmap.iot_ceiling_cove_70;
                }
                break;
            case 7:
                if (iconType == 1) {
                    i11 = R.mipmap.iot_stair_rail_36;
                } else if (iconType == 2) {
                    i11 = R.mipmap.iot_stair_rail_48;
                } else {
                    i11 = R.mipmap.iot_stair_rail_70;
                }
                break;
            case 8:
                if (iconType == 1) {
                    i11 = R.mipmap.iot_under_cabinet_36;
                } else if (iconType == 2) {
                    i11 = R.mipmap.iot_under_cabinet_48;
                } else {
                    i11 = R.mipmap.iot_under_cabinet_70;
                }
                break;
            case 9:
                if (iconType == 1) {
                    i11 = R.mipmap.iot_under_counter_36;
                } else if (iconType == 2) {
                    i11 = R.mipmap.iot_under_counter_48;
                } else {
                    i11 = R.mipmap.iot_under_counter_70;
                }
                break;
            case 10:
                if (iconType == 1) {
                    i11 = R.mipmap.iot_under_stair_tread_36;
                } else if (iconType == 2) {
                    i11 = R.mipmap.iot_under_stair_tread_48;
                } else {
                    i11 = R.mipmap.iot_under_stair_tread_70;
                }
                break;
            default:
                return i13;
        }
        return i11;
    }

    public static final int f(DesiredStatesBean desiredStates) {
        if (desiredStates == null) {
            return 0;
        }
        if (!desiredStates.isOn()) {
            return Color.parseColor("#D4E2EE");
        }
        if (desiredStates.isAuto()) {
            return 0;
        }
        if (desiredStates.getColorTemp() != 0) {
            return -1;
        }
        return new HSB(desiredStates.getHue(), desiredStates.getSaturation(), 100).f();
    }

    public static final boolean g(String deviceModel) {
        if (deviceModel == null) {
            return false;
        }
        return t.C(deviceModel, "L900", false, 2, null);
    }

    public static final boolean h(String deviceIdMD5) {
        j.h(deviceIdMD5, "deviceIdMD5");
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(deviceIdMD5);
        if (baseALIoTDeviceW0 != null) {
            return baseALIoTDeviceW0.isTapoLightStrip();
        }
        return false;
    }

    public static final boolean i(String deviceModel) {
        return yc0.c.t(deviceModel);
    }

    public static final boolean j(String deviceModel) {
        if (deviceModel == null) {
            return false;
        }
        return t.C(deviceModel, "L920", false, 2, null) || t.C(deviceModel, "L930", false, 2, null);
    }

    public static final boolean k(int[] colorTempRange, boolean hasColorTempComponent) {
        int[] iArrN = n(colorTempRange);
        return hasColorTempComponent && iArrN[0] != iArrN[1];
    }

    public static final boolean l(int[] colorTempRange, boolean hasColorTempComponent) {
        int[] iArrN = n(colorTempRange);
        return hasColorTempComponent && iArrN[0] == iArrN[1];
    }

    @ColorInt
    public static final int m(IoTLightStripDevice lightStripDevice) {
        if (lightStripDevice != null && lightStripDevice.getColorTemp() == 0) {
            return new HSB(lightStripDevice.getHue(), lightStripDevice.getSaturation(), lightStripDevice.getBrightness()).g();
        }
        return -1;
    }

    public static final int[] n(int[] colorTempRange) {
        int[] iArr = {2500, 6500};
        return colorTempRange == null ? iArr : colorTempRange.length == 1 ? new int[]{colorTempRange[0], colorTempRange[0]} : colorTempRange.length >= 2 ? new int[]{colorTempRange[0], colorTempRange[1]} : iArr;
    }
}
