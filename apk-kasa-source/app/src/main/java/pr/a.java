package pr;

import androidx.annotation.DrawableRes;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment;
import com.tplink.iot.devices.switches.view.SwitchReplaceBatteryFragment;
import com.tplink.iot.devices.switches.view.SwitchResetDeviceFragment;
import com.tplink.iot.devices.switches.view.SwitchRestartGuideFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yc0.c;

/* JADX INFO: compiled from: SwitchUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001c\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001c\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J$\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003J\u001a\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003J\u0012\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\u0018\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\u0014\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0018\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\u001d"}, d2 = {"Lpr/a;", "", "Lcom/tplink/libtpnetwork/enumerate/EnumSwitchAvatarType;", "sceneAvatar", "", Device.DEVICE_MODEL, "", "d", "e", "f", "iconType", "g", "a", "", "h", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lpf0/j;", "i", "j", "l", "Lcom/tplink/iot/devicecommon/view/subg/BaseRestartGuideFragment;", "c", "k", "b", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f86751a = new a();

    /* JADX INFO: renamed from: pr.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SwitchUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class C0681a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f86752a;

        static {
            int[] iArr = new int[EnumSwitchAvatarType.values().length];
            try {
                iArr[EnumSwitchAvatarType.SWITCH_S220.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumSwitchAvatarType.SWITCH_S210.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumSwitchAvatarType.TABLE_LAMP_1.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumSwitchAvatarType.TABLE_LAMP_2.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumSwitchAvatarType.TABLE_LAMP_3.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumSwitchAvatarType.TABLE_LAMP_4.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumSwitchAvatarType.TABLE_LAMP_5.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumSwitchAvatarType.FLOOR_LAMP_1.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumSwitchAvatarType.FLOOR_LAMP_2.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumSwitchAvatarType.FLOOR_LAMP_3.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumSwitchAvatarType.HANG_LAMP_1.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumSwitchAvatarType.HANG_LAMP_2.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumSwitchAvatarType.HANG_LAMP_3.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumSwitchAvatarType.TABLE_LAMP.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumSwitchAvatarType.CEILING_LAMP.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumSwitchAvatarType.TAPE_LIGHTS.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumSwitchAvatarType.WALL_LAMP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumSwitchAvatarType.SOUND.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumSwitchAvatarType.RADIO.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumSwitchAvatarType.HUMIDIFIER.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumSwitchAvatarType.KETTLE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumSwitchAvatarType.COFFEE_MAKER.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[EnumSwitchAvatarType.JUICER.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[EnumSwitchAvatarType.EGG_BOILER.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[EnumSwitchAvatarType.BREAD_MAKER.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[EnumSwitchAvatarType.HOUSE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[EnumSwitchAvatarType.FAN.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[EnumSwitchAvatarType.CEILING_FAN.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[EnumSwitchAvatarType.SWITCH_S500D.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[EnumSwitchAvatarType.SWITCH_S500.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            f86752a = iArr;
        }
    }

    private a() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r4 == 1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        if (r4 == 2) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        if (r5.equals(com.tplinkra.iot.devices.DeviceRegistry.SmartPlug.KS225) == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        if (r5.equals(com.tplinkra.iot.devices.DeviceRegistry.SmartPlug.HS220) == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0076, code lost:
    
        if (r5.equals("S505") == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007f, code lost:
    
        if (r5.equals("S500") == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        if (r4 == 1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0084, code lost:
    
        if (r4 == 2) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r5.equals("S505D") == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        if (r5.equals("S500D") == false) goto L51;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final int a(int r4, java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pr.a.a(int, java.lang.String):int");
    }

    public static final int d(EnumSwitchAvatarType sceneAvatar, String deviceModel) {
        return g(sceneAvatar, 1, deviceModel);
    }

    public static final int e(EnumSwitchAvatarType sceneAvatar, String deviceModel) {
        return g(sceneAvatar, 2, deviceModel);
    }

    public static final int f(EnumSwitchAvatarType sceneAvatar, String deviceModel) {
        return g(sceneAvatar, 3, deviceModel);
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01a5, code lost:
    
        if (r12 != 2) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01ab, code lost:
    
        if (r12 != 2) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:?, code lost:
    
        return com.tplink.kasa_android.R.mipmap.iot_switch_s210_70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:?, code lost:
    
        return com.tplink.kasa_android.R.mipmap.iot_switch_s210_48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:?, code lost:
    
        return com.tplink.kasa_android.R.mipmap.iot_switch_70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:?, code lost:
    
        return com.tplink.kasa_android.R.mipmap.iot_switch_48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
    
        if (r12 != 2) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
    
        if (r12 != 2) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final int g(com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType r11, int r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pr.a.g(com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType, int, java.lang.String):int");
    }

    public static final boolean h(String deviceModel) {
        return c.x(deviceModel);
    }

    @DrawableRes
    public final int b(String deviceModel) {
        j.h(deviceModel, "deviceModel");
        return j.c(deviceModel, "S220") ? R.drawable.check_status_switch_s220_open_v2 : R.drawable.check_status_switch_s210_open;
    }

    public final BaseRestartGuideFragment<?> c(String deviceModel) {
        if (deviceModel == null) {
            deviceModel = "S210";
        }
        return SwitchRestartGuideFragment.INSTANCE.a(deviceModel);
    }

    public final void i(FragmentManager fragmentManager, BaseALIoTDevice baseALIoTDevice) {
        j.h(fragmentManager, "fragmentManager");
        j(fragmentManager, baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
    }

    public final void j(FragmentManager fragmentManager, String str) {
        j.h(fragmentManager, "fragmentManager");
        if (str == null) {
            str = "S210";
        }
        SwitchReplaceBatteryFragment.INSTANCE.a(str).showSingle(fragmentManager);
    }

    public final void k(FragmentManager fragmentManager, BaseALIoTDevice baseALIoTDevice) {
        j.h(fragmentManager, "fragmentManager");
        String deviceModel = baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null;
        if (deviceModel == null) {
            deviceModel = "S210";
        }
        SwitchResetDeviceFragment.INSTANCE.a(deviceModel).showSingle(fragmentManager);
    }

    public final void l(FragmentManager fragmentManager, BaseALIoTDevice baseALIoTDevice) {
        j.h(fragmentManager, "fragmentManager");
        c(baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null).showSingle(fragmentManager);
    }
}
