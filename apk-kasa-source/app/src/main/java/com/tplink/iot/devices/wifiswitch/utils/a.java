package com.tplink.iot.devices.wifiswitch.utils;

import ag0.c;
import android.content.Intent;
import androidx.annotation.DrawableRes;
import com.tplink.iot.Utils.iot.r;
import com.tplink.iot.view.quicksetup.common.CommonQuickSetupBean;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: WiFiSwitchUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0007J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\u000e\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\fH\u0007J\u0010\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0017\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/devices/wifiswitch/utils/a;", "", "", Device.DEVICE_MODEL, "", "l", "", "d", "j", "i", "isFan", "f", "", "e", "h", "x", "totalTime", "g", "Landroid/content/Intent;", "intent", "b", "Lcom/tplink/iot/view/quicksetup/common/CommonQuickSetupBean;", "a", "c", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "k", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f41855a = new a();

    private a() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if (r1.equals(com.tplinkra.iot.devices.DeviceRegistry.SmartPlug.KS225) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r1.equals(com.tplinkra.iot.devices.DeviceRegistry.SmartPlug.HS220) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if (r1.equals("S505D") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r1.equals("S500D") == false) goto L18;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List<java.lang.String> d(java.lang.String r1) {
        /*
            java.lang.String r1 = com.tplink.iot.Utils.iot.r.h(r1)
            int r0 = r1.hashCode()
            switch(r0) {
                case 69015813: goto L27;
                case 71786381: goto L1e;
                case 78278850: goto L15;
                case 78279005: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto L37
        Lc:
            java.lang.String r0 = "S505D"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L30
            goto L37
        L15:
            java.lang.String r0 = "S500D"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L30
            goto L37
        L1e:
            java.lang.String r0 = "KS225"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L37
            goto L30
        L27:
            java.lang.String r0 = "HS220"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L30
            goto L37
        L30:
            com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType$a r1 = com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType.INSTANCE
            java.util.List r1 = r1.k()
            goto L3d
        L37:
            com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType$a r1 = com.tplink.libtpnetwork.enumerate.EnumSwitchAvatarType.INSTANCE
            java.util.List r1 = r1.j()
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.wifiswitch.utils.a.d(java.lang.String):java.util.List");
    }

    @DrawableRes
    public static final int e(String deviceModel) {
        String strH = r.h(deviceModel);
        int iHashCode = strH.hashCode();
        return (iHashCode == 71786381 ? !strH.equals(DeviceRegistry.SmartPlug.KS225) : iHashCode == 78278850 ? !strH.equals("S500D") : !(iHashCode == 78279005 && strH.equals("S505D"))) ? R.drawable.ic_fw_s500 : R.drawable.ic_fw_s500d;
    }

    public static final List<String> f(boolean isFan) {
        return isFan ? EnumSwitchAvatarType.INSTANCE.g() : EnumSwitchAvatarType.INSTANCE.f();
    }

    public static final int g(int x11, int totalTime) {
        float f11;
        float f12 = x11 / (totalTime / 2);
        if (0.0f <= f12 && f12 <= 0.6f) {
            f11 = f12 * 62.5f;
        } else {
            if (0.6f <= f12 && f12 <= 1.4f) {
                f11 = (f12 * 31.25f) + 18.75f;
            } else {
                f11 = 1.4f <= f12 && f12 <= 2.0f ? (f12 * 62.5f) - 25 : 100.0f;
            }
        }
        return c.b(f11);
    }

    public static final boolean h(String deviceModel) {
        return yc0.c.d(deviceModel);
    }

    public static final boolean i(String deviceModel) {
        return j.c(r.h(deviceModel), DeviceRegistry.SmartPlug.KS240);
    }

    public static final boolean j(String deviceModel) {
        return j.c(r.h(deviceModel), DeviceRegistry.SmartPlug.HS200) || j.c(r.h(deviceModel), DeviceRegistry.SmartPlug.HS220);
    }

    public static final boolean l(String deviceModel) {
        return yc0.c.D(deviceModel);
    }

    public final CommonQuickSetupBean a(Intent intent) {
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("common_quick_setup_bean") : null;
        if (serializableExtra instanceof CommonQuickSetupBean) {
            return (CommonQuickSetupBean) serializableExtra;
        }
        return null;
    }

    public final boolean b(Intent intent) {
        if (intent != null) {
            return intent.getBooleanExtra("Extra.FromOnboarding", false);
        }
        return false;
    }

    public final int c(Intent intent) {
        if (intent != null) {
            return intent.getIntExtra("max_light_level", 80);
        }
        return 80;
    }

    public final boolean k(BaseALIoTDevice baseALIoTDevice) {
        return l(baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
    }
}
