package es;

import androidx.fragment.app.FragmentManager;
import com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVReplaceBatteryFragment;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVRestartGuideFragment;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.enumerate.EnumKasaTRVAvatarType;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.text.t;

/* JADX INFO: compiled from: KasaTRVDeviceUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J$\u0010\u000e\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u0004H\u0007J\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007J\f\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0007J\u0010\u0010\u0015\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0016\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¨\u0006\u0019"}, d2 = {"Les/g;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "alIoTDevice", "", "e", "", Device.DEVICE_MODEL, "f", "c", "Lcom/tplink/libtpnetwork/enumerate/EnumKasaTRVAvatarType;", "avatarType", "isActivated", "", "a", "Landroidx/fragment/app/FragmentManager;", "fm", "Lpf0/j;", "g", "Lcom/tplink/iot/devicecommon/view/subg/BaseRestartGuideFragment;", "b", "d", "h", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f75388a = new g();

    /* JADX INFO: compiled from: KasaTRVDeviceUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75389a;

        static {
            int[] iArr = new int[EnumKasaTRVAvatarType.values().length];
            try {
                iArr[EnumKasaTRVAvatarType.KASA_TRV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_BABY_ROOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_BALCONY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_BATHROOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_BEDROOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_CAT_TREE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_COAT_ROOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_DINING_ROOM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_DOG_HOUSE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_ENTRANCE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_FIREPLACE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_GARAGE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_GYM.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_HOME.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_KITCHEN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_LIVING_ROOM.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_OFFICE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_OUTDOOR.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_SAFE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_SHOP.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_STUDY.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_SWIMMING_POOL.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_WAREHOUSE.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_WINDOW.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[EnumKasaTRVAvatarType.KASA_HALLWAY.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            f75389a = iArr;
        }
    }

    private g() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:?, code lost:
    
        return com.tplink.kasa_android.R.drawable.kasa_iot_icon_ke100_on;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:?, code lost:
    
        return com.tplink.kasa_android.R.drawable.kasa_iot_icon_ke100_off;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0148, code lost:
    
        if (r6 != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x014e, code lost:
    
        if (r6 != false) goto L89;
     */
    @androidx.annotation.DrawableRes
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int a(com.tplink.libtpnetwork.enumerate.EnumKasaTRVAvatarType r4, java.lang.String r5, boolean r6) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: es.g.a(com.tplink.libtpnetwork.enumerate.EnumKasaTRVAvatarType, java.lang.String, boolean):int");
    }

    public static final BaseRestartGuideFragment<?> b() {
        return new KasaTRVRestartGuideFragment();
    }

    public static final boolean c(BaseALIoTDevice alIoTDevice) {
        return f75388a.d(alIoTDevice != null ? alIoTDevice.getDeviceModel() : null);
    }

    public static final boolean e(BaseALIoTDevice alIoTDevice) {
        return f(alIoTDevice != null ? alIoTDevice.getDeviceModel() : null);
    }

    public static final boolean f(String deviceModel) {
        if (deviceModel == null || deviceModel.length() == 0) {
            return false;
        }
        List listD = q.d(DeviceRegistry.Energy.KE100);
        if (!(listD instanceof Collection) || !listD.isEmpty()) {
            Iterator it = listD.iterator();
            while (it.hasNext()) {
                if (t.C(deviceModel, (String) it.next(), false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void g(FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            return;
        }
        new KasaTRVReplaceBatteryFragment().showSingle(fragmentManager);
    }

    public final boolean d(String deviceModel) {
        if (deviceModel == null || deviceModel.length() == 0) {
            return false;
        }
        List listD = q.d(DeviceRegistry.Energy.KE110);
        if (!(listD instanceof Collection) || !listD.isEmpty()) {
            Iterator it = listD.iterator();
            while (it.hasNext()) {
                if (t.C(deviceModel, (String) it.next(), false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void h(FragmentManager fragmentManager) {
        if (fragmentManager == null) {
            return;
        }
        b().showSingle(fragmentManager);
    }
}
