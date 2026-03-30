package com.tplink.iot.Utils.iot;

import androidx.annotation.DrawableRes;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.view.quicksetup.base.EnumCountry;
import com.tplink.kasa_android.R;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;

/* JADX INFO: compiled from: DevicePhysicalImageResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\u001a&\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000H\u0007\u001a\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003\u001a\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003\u001a\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003\u001a\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003\u001a\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003\u001a\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003\u001a\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003\u001a\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003\u001a\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003\u001a\b\u0010\u0011\u001a\u00020\u0004H\u0003\u001a\b\u0010\u0012\u001a\u00020\u0004H\u0003\u001a\b\u0010\u0013\u001a\u00020\u0004H\u0003\u001a\b\u0010\u0014\u001a\u00020\u0004H\u0003\u001a\b\u0010\u0015\u001a\u00020\u0004H\u0003\u001a\b\u0010\u0016\u001a\u00020\u0004H\u0003\u001a\b\u0010\u0017\u001a\u00020\u0004H\u0003\u001a\b\u0010\u0018\u001a\u00020\u0004H\u0003\u001a\b\u0010\u0019\u001a\u00020\u0004H\u0003\u001a\b\u0010\u001a\u001a\u00020\u0004H\u0003\u001a\b\u0010\u001b\u001a\u00020\u0004H\u0003\u001a\b\u0010\u001c\u001a\u00020\u0004H\u0003\u001a\b\u0010\u001d\u001a\u00020\u0004H\u0003\u001a\b\u0010\u001e\u001a\u00020\u0004H\u0003\u001a\b\u0010\u001f\u001a\u00020\u0004H\u0002\u001a\b\u0010 \u001a\u00020\u0004H\u0002\u001a\b\u0010!\u001a\u00020\u0004H\u0003\u001a\b\u0010\"\u001a\u00020\u0004H\u0003\u001a\b\u0010#\u001a\u00020\u0004H\u0003\u001a\b\u0010$\u001a\u00020\u0004H\u0003\u001a\b\u0010%\u001a\u00020\u0004H\u0003\u001a\b\u0010&\u001a\u00020\u0004H\u0003\u001a\b\u0010'\u001a\u00020\u0004H\u0003\u001a\b\u0010(\u001a\u00020\u0004H\u0003\u001a\b\u0010)\u001a\u00020\u0004H\u0003\u001a\b\u0010*\u001a\u00020\u0004H\u0003\u001a\b\u0010+\u001a\u00020\u0004H\u0003\u001a\b\u0010,\u001a\u00020\u0004H\u0003\u001a\b\u0010-\u001a\u00020\u0004H\u0003\u001a\b\u0010.\u001a\u00020\u0004H\u0003\u001a\b\u0010/\u001a\u00020\u0004H\u0003\u001a\b\u00100\u001a\u00020\u0004H\u0003\u001a\b\u00101\u001a\u00020\u0004H\u0003¨\u00062"}, d2 = {"", "deviceType", Device.DEVICE_MODEL, "specs", "", "a", "Lcom/tplink/iot/view/quicksetup/base/EnumCountry;", "enumCountry", "u", "v", "w", "x", "y", "z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "n", "o", "p", "q", "r", "s", "t", "b", "c", "e", "f", "d", "g", "h", "i", "j", "k", "l", "m", "M", "N", "O", "P", "Q", "H", "I", "J", "K", "L", "D", ExifInterface.LONGITUDE_EAST, "F", "G", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class s {

    /* JADX INFO: compiled from: DevicePhysicalImageResolver.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f23519b;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            try {
                iArr[EnumDeviceType.TAPO_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumDeviceType.TAPO_BULB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumDeviceType.TAPO_CAMERA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumDeviceType.TAPO_DOORBELL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumDeviceType.TAPO_HUB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumDeviceType.TAPO_SENSOR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumDeviceType.TAPO_SWITCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumDeviceType.TAPO_ENERGY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumDeviceType.ROBOVAC.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumDeviceType.UNKNOWN.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumDeviceType.KASA_PLUG.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumDeviceType.KASA_BULB.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumDeviceType.KASA_CAMERA.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumDeviceType.KASA_RE_PLUG.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumDeviceType.KASA_HUB.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumDeviceType.KASA_SMART_ROUTER.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumDeviceType.KASA_RANGE_EXTENDER.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            f23518a = iArr;
            int[] iArr2 = new int[EnumCountry.values().length];
            try {
                iArr2[EnumCountry.EU.ordinal()] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[EnumCountry.FR.ordinal()] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[EnumCountry.JP.ordinal()] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[EnumCountry.UK.ordinal()] = 4;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[EnumCountry.US.ordinal()] = 5;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[EnumCountry.AU.ordinal()] = 6;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[EnumCountry.IT.ordinal()] = 7;
            } catch (NoSuchFieldError unused28) {
            }
            f23519b = iArr2;
        }
    }

    @DrawableRes
    private static final int A(EnumCountry enumCountry) {
        int i11 = a.f23519b[enumCountry.ordinal()];
        return 2131234803;
    }

    @DrawableRes
    private static final int B(EnumCountry enumCountry) {
        int i11 = a.f23519b[enumCountry.ordinal()];
        return R.mipmap.plug_category_new_p306_eu;
    }

    @DrawableRes
    private static final int C(EnumCountry enumCountry) {
        int i11 = a.f23519b[enumCountry.ordinal()];
        return R.mipmap.plug_category_new_p400_eu;
    }

    @DrawableRes
    private static final int D() {
        return R.drawable.vac_physical_rv10;
    }

    @DrawableRes
    private static final int E() {
        return R.drawable.vac_physical_rv10_plus;
    }

    @DrawableRes
    private static final int F() {
        return R.drawable.vac_physical_rv30;
    }

    @DrawableRes
    private static final int G() {
        return R.drawable.vac_physical_rv30_plus;
    }

    @DrawableRes
    private static final int H() {
        return R.drawable.iot_physical_s200b;
    }

    @DrawableRes
    private static final int I() {
        return R.drawable.iot_physical_s210;
    }

    @DrawableRes
    private static final int J() {
        return R.drawable.iot_physical_s220;
    }

    @DrawableRes
    private static final int K() {
        return 2131234807;
    }

    @DrawableRes
    private static final int L() {
        return 2131234808;
    }

    @DrawableRes
    private static final int M() {
        return R.drawable.iot_physical_t100;
    }

    @DrawableRes
    private static final int N() {
        return R.drawable.iot_physical_t110;
    }

    @DrawableRes
    private static final int O() {
        return R.drawable.iot_physical_t300;
    }

    @DrawableRes
    private static final int P() {
        return R.drawable.iot_physical_t310;
    }

    @DrawableRes
    private static final int Q() {
        return R.drawable.iot_physical_t315;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x020e, code lost:
    
        if (r2.equals("C320WS") == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0218, code lost:
    
        if (r2.equals("TC70") == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0222, code lost:
    
        if (r2.equals("TC65") == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x022c, code lost:
    
        if (r2.equals("TC60") == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0283, code lost:
    
        if (r2.equals("C310") == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02a1, code lost:
    
        if (r2.equals("C210") == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x02aa, code lost:
    
        if (r2.equals("C200") == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x02b9, code lost:
    
        if (r2.equals("C110") == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x02c2, code lost:
    
        if (r2.equals("C100") == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x02e0, code lost:
    
        if (r2.equals("TL33") == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02ea, code lost:
    
        if (r2.equals("TL31") == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x02f4, code lost:
    
        if (r2.equals("L930") == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x02fe, code lost:
    
        if (r2.equals("L920") == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x031c, code lost:
    
        if (r2.equals("L630") == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x032b, code lost:
    
        if (r2.equals("L610") == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0386, code lost:
    
        if (r2.equals("P125M") == false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0390, code lost:
    
        if (r2.equals("P100M") == false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x039a, code lost:
    
        if (r2.equals("TP10") == false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x03d0, code lost:
    
        if (r2.equals("P125") == false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        if (r2.equals("RV10") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x03fa, code lost:
    
        if (r2.equals("P105") == false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0408, code lost:
    
        if (r2.equals("P100") == false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:?, code lost:
    
        return D();
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:?, code lost:
    
        return L();
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:?, code lost:
    
        return K();
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:?, code lost:
    
        return H();
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:?, code lost:
    
        return e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:?, code lost:
    
        return c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:?, code lost:
    
        return b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:?, code lost:
    
        return t();
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:?, code lost:
    
        return r();
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:?, code lost:
    
        return q();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0091, code lost:
    
        if (r2.equals("RV10 Lite") != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:?, code lost:
    
        return y(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:?, code lost:
    
        return v(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:?, code lost:
    
        return u(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b2, code lost:
    
        if (r2.equals("S505D") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00bc, code lost:
    
        if (r2.equals("S500D") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00db, code lost:
    
        if (r2.equals(com.tplinkra.iot.devices.DeviceRegistry.SmartPlug.KS225) == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e4, code lost:
    
        if (r2.equals(com.tplinkra.iot.devices.DeviceRegistry.SmartPlug.KS205) == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ed, code lost:
    
        if (r2.equals(com.tplinkra.iot.devices.DeviceRegistry.SmartPlug.HS220) == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f0, code lost:
    
        return com.tplink.kasa_android.R.drawable.ic_ks225_on;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00fb, code lost:
    
        if (r2.equals(com.tplinkra.iot.devices.DeviceRegistry.SmartPlug.HS200) == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00fe, code lost:
    
        return com.tplink.kasa_android.R.drawable.ic_ks205_on;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0109, code lost:
    
        if (r2.equals("S505") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0112, code lost:
    
        if (r2.equals("S500") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x014e, code lost:
    
        if (r2.equals("S200D") == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0157, code lost:
    
        if (r2.equals("S200B") == false) goto L111;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @androidx.annotation.DrawableRes
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int a(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
        /*
            Method dump skipped, instruction units count: 1348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.Utils.iot.s.a(java.lang.String, java.lang.String, java.lang.String):int");
    }

    @DrawableRes
    private static final int b() {
        return R.drawable.iot_physical_c100;
    }

    @DrawableRes
    private static final int c() {
        return R.drawable.iot_physical_c200;
    }

    @DrawableRes
    private static final int d() {
        return R.drawable.iot_physical_c220;
    }

    @DrawableRes
    private static final int e() {
        return R.drawable.iot_physical_c310;
    }

    @DrawableRes
    private static final int f() {
        return R.drawable.iot_physical_c325;
    }

    @DrawableRes
    private static final int g() {
        return R.drawable.iot_physical_c400;
    }

    @DrawableRes
    private static final int h() {
        return R.drawable.iot_physical_c420;
    }

    private static final int i() {
        return R.drawable.iot_physical_c500;
    }

    private static final int j() {
        return R.drawable.iot_physical_c720;
    }

    @DrawableRes
    private static final int k() {
        return R.drawable.iot_physical_d230;
    }

    @DrawableRes
    private static final int l() {
        return R.drawable.iot_physical_h100;
    }

    @DrawableRes
    private static final int m() {
        return R.drawable.iot_physical_h200;
    }

    @DrawableRes
    private static final int n() {
        return R.drawable.iot_physical_l510e;
    }

    @DrawableRes
    private static final int o() {
        return R.drawable.iot_physical_l520;
    }

    @DrawableRes
    private static final int p() {
        return R.drawable.iot_physical_l530e;
    }

    @DrawableRes
    private static final int q() {
        return R.drawable.iot_physical_l610;
    }

    @DrawableRes
    private static final int r() {
        return R.drawable.iot_physical_l630;
    }

    @DrawableRes
    private static final int s() {
        return R.drawable.iot_physical_l900;
    }

    @DrawableRes
    private static final int t() {
        return R.drawable.iot_physical_l920;
    }

    @DrawableRes
    private static final int u(EnumCountry enumCountry) {
        switch (a.f23519b[enumCountry.ordinal()]) {
            case 1:
            default:
                return R.drawable.iot_physical_p100_eu;
            case 2:
                return R.drawable.iot_physical_p100_fr;
            case 3:
                return R.drawable.iot_physical_p100_jp;
            case 4:
                return R.drawable.iot_physical_p100_uk;
            case 5:
                return R.drawable.iot_physical_p100_us;
            case 6:
                return R.drawable.iot_physical_p100_au;
        }
    }

    @DrawableRes
    private static final int v(EnumCountry enumCountry) {
        int i11 = a.f23519b[enumCountry.ordinal()];
        return i11 != 3 ? i11 != 4 ? (i11 == 5 || i11 != 7) ? R.drawable.iot_physical_p105_us : R.drawable.iot_physical_p105_it : R.drawable.iot_physical_p105_uk : R.drawable.iot_physical_p105_jp;
    }

    @DrawableRes
    private static final int w(EnumCountry enumCountry) {
        return u(enumCountry);
    }

    @DrawableRes
    private static final int x(EnumCountry enumCountry) {
        int i11 = a.f23519b[enumCountry.ordinal()];
        return R.drawable.iot_physical_p115_eu;
    }

    @DrawableRes
    private static final int y(EnumCountry enumCountry) {
        int i11 = a.f23519b[enumCountry.ordinal()];
        return 2131234801;
    }

    @DrawableRes
    private static final int z(EnumCountry enumCountry) {
        int i11 = a.f23519b[enumCountry.ordinal()];
        return R.drawable.iot_physical_p135_us;
    }
}
