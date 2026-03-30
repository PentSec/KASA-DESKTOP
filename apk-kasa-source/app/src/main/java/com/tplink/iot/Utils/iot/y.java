package com.tplink.iot.Utils.iot;

import android.text.TextUtils;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.devices.sensor.view.ButtonReplaceBatteryFragment;
import com.tplink.iot.model.iot.EnumDeviceNicknameType;
import com.tplink.iot.view.quicksetup.base.EnumCountry;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.parent.PlugRepository;
import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumPowerProtectionStatus;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.ElectricityPriceConfig;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.enumerate.EnumIoTAvatarType;
import com.tplink.libtpnetwork.enumerate.EnumPlugBillType;

/* JADX INFO: compiled from: PlugUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class y {

    /* JADX INFO: compiled from: PlugUtil.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f23541b;

        static {
            int[] iArr = new int[EnumCountry.values().length];
            f23541b = iArr;
            try {
                iArr[EnumCountry.US.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23541b[EnumCountry.UK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23541b[EnumCountry.JP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23541b[EnumCountry.FR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23541b[EnumCountry.AU.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23541b[EnumCountry.IT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[EnumIoTAvatarType.values().length];
            f23540a = iArr2;
            try {
                iArr2[EnumIoTAvatarType.PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f23540a[EnumIoTAvatarType.FAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f23540a[EnumIoTAvatarType.TABLE_LAMP.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f23540a[EnumIoTAvatarType.CEILING_LAMP.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f23540a[EnumIoTAvatarType.TAPE_LIGHTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f23540a[EnumIoTAvatarType.WALL_LAMP.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f23540a[EnumIoTAvatarType.SOUND.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f23540a[EnumIoTAvatarType.RADIO.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f23540a[EnumIoTAvatarType.HUMIDIFIER.ordinal()] = 9;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f23540a[EnumIoTAvatarType.KETTLE.ordinal()] = 10;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f23540a[EnumIoTAvatarType.COFFEE_MAKER.ordinal()] = 11;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f23540a[EnumIoTAvatarType.JUICER.ordinal()] = 12;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f23540a[EnumIoTAvatarType.EGG_BOILER.ordinal()] = 13;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f23540a[EnumIoTAvatarType.BREAD_MAKER.ordinal()] = 14;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f23540a[EnumIoTAvatarType.HOUSE.ordinal()] = 15;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f23540a[EnumIoTAvatarType.TABLE_LAMP_1.ordinal()] = 16;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f23540a[EnumIoTAvatarType.TABLE_LAMP_2.ordinal()] = 17;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f23540a[EnumIoTAvatarType.TABLE_LAMP_3.ordinal()] = 18;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f23540a[EnumIoTAvatarType.TABLE_LAMP_4.ordinal()] = 19;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f23540a[EnumIoTAvatarType.TABLE_LAMP_5.ordinal()] = 20;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f23540a[EnumIoTAvatarType.FLOOR_LAMP_1.ordinal()] = 21;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f23540a[EnumIoTAvatarType.FLOOR_LAMP_2.ordinal()] = 22;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f23540a[EnumIoTAvatarType.FLOOR_LAMP_3.ordinal()] = 23;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f23540a[EnumIoTAvatarType.HANG_LAMP_1.ordinal()] = 24;
            } catch (NoSuchFieldError unused30) {
            }
        }
    }

    public static boolean a(@Nullable BaseALIoTDevice baseALIoTDevice, EnumPowerProtectionStatus enumPowerProtectionStatus) {
        if (baseALIoTDevice != null && (baseALIoTDevice.getLocalIoTDevice() instanceof IoTPlugDevice) && (baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.POWER_PROTECTION)) {
            return TextUtils.equals(enumPowerProtectionStatus.getValue(), ((IoTPlugDevice) baseALIoTDevice.getLocalIoTDevice()).getPowerProtectionStatus());
        }
        return false;
    }

    @DrawableRes
    public static int b(EnumCountry enumCountry, String str) {
        if (enumCountry == null) {
            return R.mipmap.specs_eu;
        }
        int i11 = a.f23541b[enumCountry.ordinal()];
        if (i11 == 1) {
            return com.tplink.iot.view.quicksetup.base.c.J1(str) ? R.mipmap.specs_p125_us : R.mipmap.specs_us;
        }
        if (i11 == 2) {
            return com.tplink.iot.view.quicksetup.base.c.H1(str) ? R.mipmap.specs_p105_uk : R.mipmap.specs_uk;
        }
        if (i11 == 3) {
            return R.mipmap.specs_jp;
        }
        if (i11 == 4) {
            return R.mipmap.specs_fr;
        }
        if (i11 != 6) {
            return com.tplink.iot.view.quicksetup.base.c.I1(str) ? R.mipmap.specs_p115_eu : com.tplink.iot.view.quicksetup.base.c.K1(str) ? R.mipmap.specs_p135 : R.mipmap.specs_eu;
        }
        com.tplink.iot.view.quicksetup.base.c.H1(str);
        return R.mipmap.specs_p105_it;
    }

    private static int c(int i11) {
        return com.tplink.libbaseui.base.core.m.i() ? R.drawable.icon_p105_us_2 : i11 == 1 ? R.mipmap.iot_plug_36 : i11 == 2 ? R.mipmap.iot_plug_48 : R.mipmap.iot_plug_70;
    }

    private static int d(int i11, EnumCountry enumCountry) {
        int i12;
        int iC = c(i11);
        if (enumCountry == null) {
            return iC;
        }
        if (com.tplink.libbaseui.base.core.m.i()) {
            int i13 = a.f23541b[enumCountry.ordinal()];
            return i13 != 1 ? i13 != 2 ? i13 != 3 ? i13 != 4 ? i13 != 5 ? R.drawable.icon_p100_eu : R.drawable.icon_p100_au : R.drawable.icon_p100_fr : R.drawable.icon_p100_jp : R.drawable.icon_p100_uk : R.drawable.icon_p105_us_2;
        }
        int i14 = a.f23541b[enumCountry.ordinal()];
        if (i14 == 1) {
            i12 = i11 == 1 ? R.mipmap.iot_plug_36 : i11 == 2 ? R.mipmap.iot_plug_48 : R.mipmap.iot_plug_70;
        } else if (i14 == 2) {
            i12 = i11 == 1 ? R.mipmap.iot_plug_uk_36 : i11 == 2 ? R.mipmap.iot_plug_uk_48 : R.mipmap.iot_plug_uk_70;
        } else if (i14 == 3) {
            i12 = i11 == 1 ? R.mipmap.iot_plug_jp_36 : i11 == 2 ? R.mipmap.iot_plug_jp_48 : R.mipmap.iot_plug_jp_70;
        } else if (i14 != 4) {
            if (i14 != 5) {
                i12 = i11 == 1 ? R.mipmap.iot_plug_eu_36 : i11 == 2 ? R.mipmap.iot_plug_eu_48 : R.mipmap.iot_plug_eu_70;
            } else if (i11 == 1) {
                i12 = R.mipmap.iot_plug_au_36;
            } else {
                if (i11 != 2) {
                    return R.mipmap.iot_plug_fr_70;
                }
                i12 = R.mipmap.iot_plug_au_48;
            }
        } else if (i11 == 1) {
            i12 = R.mipmap.iot_plug_fr_36;
        } else {
            if (i11 != 2) {
                return R.mipmap.iot_plug_fr_70;
            }
            i12 = R.mipmap.iot_plug_fr_48;
        }
        return i12;
    }

    private static int e(int i11, String str, @Nullable String str2) {
        EnumCountry enumCountryFromString = EnumCountry.fromString(str2);
        if (enumCountryFromString == null) {
            enumCountryFromString = com.tplink.iot.view.quicksetup.base.f.a();
        }
        return com.tplink.iot.view.quicksetup.base.c.G1(str) ? R.drawable.icon_kp125m : com.tplink.iot.view.quicksetup.base.c.H1(str) ? f(i11, enumCountryFromString) : com.tplink.iot.view.quicksetup.base.c.I1(str) ? g(i11, enumCountryFromString) : com.tplink.iot.view.quicksetup.base.c.J1(str) ? h(i11, enumCountryFromString) : com.tplink.iot.view.quicksetup.base.c.K1(str) ? i(i11, enumCountryFromString) : com.tplink.iot.view.quicksetup.base.c.N1(str) ? R.drawable.icon_ep40a : d(i11, enumCountryFromString);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        if (r8 == 2) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0068, code lost:
    
        if (r8 == 2) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        return com.tplink.kasa_android.R.mipmap.iot_plug_p105_us_48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:?, code lost:
    
        return com.tplink.kasa_android.R.mipmap.iot_plug_p105_us_70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int f(int r8, com.tplink.iot.view.quicksetup.base.EnumCountry r9) {
        /*
            int r0 = d(r8, r9)
            com.tplink.iot.view.quicksetup.base.EnumCountry r1 = com.tplink.iot.view.quicksetup.base.EnumCountry.IT
            r2 = 2
            r3 = 1
            if (r9 != r1) goto L26
            boolean r9 = com.tplink.libbaseui.base.core.m.i()
            if (r9 == 0) goto L15
            r0 = 2131234458(0x7f080e9a, float:1.8085082E38)
            goto L6b
        L15:
            if (r8 != r3) goto L1c
            r8 = 2131690386(0x7f0f0392, float:1.9009814E38)
        L1a:
            r0 = r8
            goto L6b
        L1c:
            if (r8 != r2) goto L22
            r8 = 2131690387(0x7f0f0393, float:1.9009816E38)
            goto L1a
        L22:
            r8 = 2131690388(0x7f0f0394, float:1.9009818E38)
            goto L1a
        L26:
            com.tplink.iot.view.quicksetup.base.EnumCountry r1 = com.tplink.iot.view.quicksetup.base.EnumCountry.US
            r4 = 2131690390(0x7f0f0396, float:1.9009822E38)
            r5 = 2131690391(0x7f0f0397, float:1.9009824E38)
            r6 = 2131690389(0x7f0f0395, float:1.900982E38)
            r7 = 2131234460(0x7f080e9c, float:1.8085086E38)
            if (r9 != r1) goto L48
            boolean r9 = com.tplink.libbaseui.base.core.m.i()
            if (r9 == 0) goto L3e
        L3c:
            r0 = r7
            goto L6b
        L3e:
            if (r8 != r3) goto L42
        L40:
            r0 = r6
            goto L6b
        L42:
            if (r8 != r2) goto L46
        L44:
            r0 = r4
            goto L6b
        L46:
            r0 = r5
            goto L6b
        L48:
            boolean r1 = com.tplink.libbaseui.base.core.m.i()
            if (r1 == 0) goto L5e
            com.tplink.iot.view.quicksetup.base.EnumCountry r8 = com.tplink.iot.view.quicksetup.base.EnumCountry.JP
            if (r9 != r8) goto L56
            r0 = 2131234459(0x7f080e9b, float:1.8085084E38)
            goto L6b
        L56:
            com.tplink.iot.view.quicksetup.base.EnumCountry r8 = com.tplink.iot.view.quicksetup.base.EnumCountry.UK
            if (r9 != r8) goto L6b
            r0 = 2131234457(0x7f080e99, float:1.808508E38)
            goto L6b
        L5e:
            boolean r9 = com.tplink.libbaseui.base.core.m.i()
            if (r9 == 0) goto L65
            goto L3c
        L65:
            if (r8 != r3) goto L68
            goto L40
        L68:
            if (r8 != r2) goto L46
            goto L44
        L6b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.Utils.iot.y.f(int, com.tplink.iot.view.quicksetup.base.EnumCountry):int");
    }

    private static int g(int i11, EnumCountry enumCountry) {
        return i11 == 1 ? R.mipmap.iot_plug_p115_eu_36 : i11 == 2 ? R.mipmap.iot_plug_p115_eu_48 : R.mipmap.iot_plug_p115_eu_70;
    }

    private static int h(int i11, EnumCountry enumCountry) {
        return com.tplink.libbaseui.base.core.m.i() ? R.drawable.icon_p125_us : i11 == 1 ? R.mipmap.iot_plug_p125_us_36 : i11 == 2 ? R.mipmap.iot_plug_p125_us_48 : R.mipmap.iot_plug_p125_us_70;
    }

    private static int i(int i11, EnumCountry enumCountry) {
        return i11 == 1 ? R.mipmap.iot_plug_p135_36 : i11 == 2 ? R.mipmap.iot_plug_p135_48 : R.mipmap.iot_plug_p135_70;
    }

    private static String j(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice != null && !baseALIoTDevice.isUserRoleTypeDevice()) {
            String familyId = baseALIoTDevice.getFamilyId();
            String roomId = baseALIoTDevice.getRoomId();
            if (!TextUtils.isEmpty(familyId) && !TextUtils.isEmpty(roomId)) {
                String strP0 = ((FamilyManagerRepository) s7.b.a(u10.a.g(), FamilyManagerRepository.class)).p0(familyId, roomId);
                return TextUtils.isEmpty(strP0) ? "" : strP0;
            }
        }
        return "";
    }

    private static String k(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        EnumDeviceNicknameType enumDeviceNicknameTypeFromString = EnumDeviceNicknameType.fromString(str);
        return enumDeviceNicknameTypeFromString == null ? ac0.a.a(str) : EnumDeviceNicknameType.fromType(enumDeviceNicknameTypeFromString);
    }

    public static String l(BaseALIoTDevice baseALIoTDevice) {
        return (baseALIoTDevice == null || baseALIoTDevice.isFirmwareSupportIoTCloud()) ? j(baseALIoTDevice) : k(baseALIoTDevice.getDeviceLocation());
    }

    private static int m(EnumIoTAvatarType enumIoTAvatarType, int i11, String str, @Nullable String str2) {
        int i12;
        int iE = e(i11, str, str2);
        if (enumIoTAvatarType == null) {
            return iE;
        }
        switch (a.f23540a[enumIoTAvatarType.ordinal()]) {
            case 1:
                return e(i11, str, str2);
            case 2:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_fan_70 : R.mipmap.iot_fan_48 : R.mipmap.iot_fan_36;
                break;
            case 3:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_table_lamp_70 : R.mipmap.iot_table_lamp_48 : R.mipmap.iot_table_lamp_36;
                break;
            case 4:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_ceiling_lamp_70 : R.mipmap.iot_ceiling_lamp_48 : R.mipmap.iot_ceiling_lamp_36;
                break;
            case 5:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_tape_lights_70 : R.mipmap.iot_tape_lights_48 : R.mipmap.iot_tape_lights_36;
                break;
            case 6:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_wall_lamp_70 : R.mipmap.iot_wall_lamp_48 : R.mipmap.iot_wall_lamp_36;
                break;
            case 7:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_sound_70 : R.mipmap.iot_sound_48 : R.mipmap.iot_sound_36;
                break;
            case 8:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_radio_70 : R.mipmap.iot_radio_48 : R.mipmap.iot_radio_36;
                break;
            case 9:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_humidifier_70 : R.mipmap.iot_humidifier_48 : R.mipmap.iot_humidifier_36;
                break;
            case 10:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_kettle_70 : R.mipmap.iot_kettle_48 : R.mipmap.iot_kettle_36;
                break;
            case 11:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_coffee_maker_70 : R.mipmap.iot_coffee_maker_48 : R.mipmap.iot_coffee_maker_36;
                break;
            case 12:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_juicer_70 : R.mipmap.iot_juicer_48 : R.mipmap.iot_juicer_36;
                break;
            case 13:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_egg_boiler_70 : R.mipmap.iot_egg_boiler_48 : R.mipmap.iot_egg_boiler_36;
                break;
            case 14:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_bread_maker_70 : R.mipmap.iot_bread_maker_48 : R.mipmap.iot_bread_maker_36;
                break;
            case 15:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_house_70 : R.mipmap.iot_house_48 : R.mipmap.iot_house_36;
                break;
            case 16:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_table_lamp_1_70 : R.mipmap.iot_table_lamp_1_48 : R.mipmap.iot_table_lamp_1_36;
                break;
            case 17:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_table_lamp_2_70 : R.mipmap.iot_table_lamp_2_48 : R.mipmap.iot_table_lamp_2_36;
                break;
            case 18:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_table_lamp_3_70 : R.mipmap.iot_table_lamp_3_48 : R.mipmap.iot_table_lamp_3_36;
                break;
            case 19:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_table_lamp_4_70 : R.mipmap.iot_table_lamp_4_48 : R.mipmap.iot_table_lamp_4_36;
                break;
            case 20:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_table_lamp_5_70 : R.mipmap.iot_table_lamp_5_48 : R.mipmap.iot_table_lamp_5_36;
                break;
            case 21:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_floor_lamp_1_70 : R.mipmap.iot_floor_lamp_1_48 : R.mipmap.iot_floor_lamp_1_36;
                break;
            case 22:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_floor_lamp_2_70 : R.mipmap.iot_floor_lamp_2_48 : R.mipmap.iot_floor_lamp_2_36;
                break;
            case 23:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_floor_lamp_3_70 : R.mipmap.iot_floor_lamp_3_48 : R.mipmap.iot_floor_lamp_3_36;
                break;
            case 24:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_hang_lamp_1_70 : R.mipmap.iot_hang_lamp_1_48 : R.mipmap.iot_hang_lamp_1_36;
                break;
            default:
                return iE;
        }
        return i12;
    }

    public static int n(EnumIoTAvatarType enumIoTAvatarType, String str, @Nullable String str2) {
        return com.tplink.libbaseui.base.core.m.i() ? q(enumIoTAvatarType, 1, str, str2) : m(enumIoTAvatarType, 1, str, str2);
    }

    public static int o(EnumIoTAvatarType enumIoTAvatarType, String str, @Nullable String str2) {
        return com.tplink.libbaseui.base.core.m.i() ? q(enumIoTAvatarType, 2, str, str2) : m(enumIoTAvatarType, 2, str, str2);
    }

    public static int p(EnumIoTAvatarType enumIoTAvatarType, String str, @Nullable String str2) {
        return com.tplink.libbaseui.base.core.m.i() ? q(enumIoTAvatarType, 3, str, str2) : m(enumIoTAvatarType, 3, str, str2);
    }

    private static int q(EnumIoTAvatarType enumIoTAvatarType, int i11, String str, @Nullable String str2) {
        int iE = e(i11, str, str2);
        if (enumIoTAvatarType == null) {
            return iE;
        }
        switch (a.f23540a[enumIoTAvatarType.ordinal()]) {
            case 1:
                return e(i11, str, str2);
            case 2:
                return R.drawable.icon_fan;
            case 3:
                return R.drawable.icon_desklamp;
            case 4:
                return R.drawable.icon_fllamp;
            case 5:
                return R.drawable.icon_xmaslites;
            case 6:
                return R.drawable.icon_lamp;
            case 7:
                return R.drawable.icon_ac;
            case 8:
                return R.drawable.icon_radio;
            case 9:
                return R.drawable.icon_humidifier;
            case 10:
                return R.drawable.icon_kettle;
            case 11:
                return R.drawable.icon_powercord;
            case 12:
                return R.drawable.icon_fishtank;
            case 13:
                return R.drawable.icon_cooker;
            case 14:
                return R.drawable.icon_heater;
            case 15:
                return R.drawable.icon_xmasgnome;
            default:
                return iE;
        }
    }

    public static boolean r(String str) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        return baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isTapoDimmerPlug();
    }

    public static boolean s(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("P110") || str.startsWith("P115");
    }

    public static boolean t(ElectricityPriceConfig electricityPriceConfig) {
        if (electricityPriceConfig == null) {
            return false;
        }
        return electricityPriceConfig.getType() == null || (TextUtils.equals(EnumPlugBillType.CONSTANT.getType(), electricityPriceConfig.getType()) && (electricityPriceConfig.getConstantPrice() == null || electricityPriceConfig.getConstantPrice().intValue() == 0)) || (TextUtils.equals(EnumPlugBillType.TIME_OF_USE.getType(), electricityPriceConfig.getType()) && electricityPriceConfig.getTimeOfUseConfig() == null);
    }

    public static void u(String str) {
        ((PlugRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, PlugRepository.class)).E3();
    }

    public static void v(@Nullable FragmentManager fragmentManager, @Nullable BaseALIoTDevice baseALIoTDevice) {
        if (fragmentManager == null || baseALIoTDevice == null || !baseALIoTDevice.isPlug()) {
            return;
        }
        w(fragmentManager, baseALIoTDevice.getDeviceModel());
    }

    public static void w(@Nullable FragmentManager fragmentManager, @Nullable String str) {
        if (fragmentManager == null || TextUtils.isEmpty(str) || !r(str)) {
            return;
        }
        ButtonReplaceBatteryFragment.qd(str).showSingle(fragmentManager);
    }
}
