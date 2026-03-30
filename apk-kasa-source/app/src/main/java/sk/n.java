package sk;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.setup.OnboardingNetworkChecker;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplinkra.iot.devices.common.APInfo;

/* JADX INFO: compiled from: WiFiNetworkManagerAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f89100c = "n";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OnboardingNetworkChecker f89101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f89102b;

    public n(Context context, OnboardingNetworkChecker onboardingNetworkChecker) {
        this.f89102b = context.getApplicationContext();
        this.f89101a = onboardingNetworkChecker;
    }

    private APInfo b() {
        WifiInfo connectionInfo = ((WifiManager) this.f89102b.getApplicationContext().getSystemService(ResetParams.WIFI)).getConnectionInfo();
        if (connectionInfo == null) {
            return null;
        }
        return x7.l.x().t(connectionInfo);
    }

    private boolean g(String str, String str2) {
        String str3 = f89100c;
        r.a(str3, "isMacAddressWithinRange() mac1: " + str + " mac2: " + str2);
        if (!str.startsWith(str2.substring(0, 15)) || Math.abs(Long.parseLong(str.substring(15, 17), 16) - Long.parseLong(str2.substring(15, 17), 16)) > 5) {
            return false;
        }
        r.e(str3, "isMacAddressWithinRange() " + str + " and " + str2 + "'s hex value is within 5");
        return true;
    }

    @Nullable
    public APInfo a() {
        ScanResult scanResultZ = x7.l.x().z(this.f89102b, x7.l.x().v(this.f89102b));
        return scanResultZ != null ? x7.l.x().s(scanResultZ) : b();
    }

    public boolean c() {
        return x7.l.x().F(this.f89102b);
    }

    public boolean d(String str) {
        String strW = x7.l.x().w(this.f89102b);
        return (TextUtils.isEmpty(strW) || TextUtils.isEmpty(str) || !strW.equals(str)) ? false : true;
    }

    public boolean e() {
        return this.f89101a.d(this.f89102b);
    }

    public boolean f(DeviceType deviceType, String str) {
        return this.f89101a.e(this.f89102b, deviceType, str);
    }

    public boolean h(String str) {
        if (TextUtils.isEmpty(str)) {
            r.a(f89100c, "isMatchingMacAddress() targetMacAddress is empty");
            return false;
        }
        String strS = td0.c.s(x7.l.x().v(this.f89102b));
        String strS2 = td0.c.s(str);
        r.a(f89100c, "isMatchingMacAddress() currentConnectedBSSID: " + strS + " sanitizedTargetMacAddress: " + strS2);
        return g(strS2, strS);
    }
}
