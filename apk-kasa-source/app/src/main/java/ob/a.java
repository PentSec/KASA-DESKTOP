package ob;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.gson.e;
import com.google.gson.h;
import com.google.gson.j;
import com.tplink.hellotp.util.d;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: SmartRouterDeviceCompatibility.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements nb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f84038a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, String> f84039b = new HashMap();

    private void b(j jVar) {
        f84039b.put(c(jVar.s("model").j()), jVar.toString());
    }

    private boolean d(String str, DeviceContext deviceContext) {
        try {
            j jVarS0 = Utils.s0(str);
            if (jVarS0 != null) {
                String strJ = jVarS0.s("model").j();
                String strJ2 = jVarS0.s("make").j();
                if (TextUtils.isEmpty(deviceContext.getManufacturer())) {
                    if (strJ.equalsIgnoreCase(deviceContext.getModel()) || strJ.equalsIgnoreCase(deviceContext.getDeviceModel())) {
                        return true;
                    }
                } else if (strJ2.equalsIgnoreCase(deviceContext.getManufacturer()) && (strJ.equalsIgnoreCase(deviceContext.getModel()) || strJ.equalsIgnoreCase(deviceContext.getDeviceModel()))) {
                    return true;
                }
            }
            return false;
        } catch (IllegalStateException | UnsupportedOperationException e11) {
            r.b(f84038a, Log.getStackTraceString(e11));
            return false;
        }
    }

    private boolean e(DeviceContext deviceContext) {
        Map<String, String> map = f84039b;
        if (map == null) {
            return false;
        }
        Iterator<String> it = map.values().iterator();
        while (it.hasNext()) {
            if (d(it.next(), deviceContext)) {
                return true;
            }
        }
        return false;
    }

    private void g(e eVar) {
        if (eVar == null) {
            return;
        }
        Iterator<h> it = eVar.iterator();
        while (it.hasNext()) {
            try {
                b(it.next().f());
            } catch (IllegalStateException | UnsupportedOperationException e11) {
                r.b(f84038a, Log.getStackTraceString(e11));
            }
        }
    }

    @Nullable
    private e h(Context context) {
        try {
            return Utils.s0(d.a(context.getAssets(), "certified_devices.json")).t("devices");
        } catch (Exception e11) {
            r.b(f84038a, Log.getStackTraceString(e11));
            return null;
        }
    }

    @Override // nb.a
    public boolean a(DeviceContext deviceContext, String str) {
        boolean zD;
        if (f84039b == null) {
            return false;
        }
        String strC = c(TextUtils.isEmpty(deviceContext.getDeviceModel()) ? deviceContext.getModel() : deviceContext.getDeviceModel());
        boolean zContainsKey = f84039b.containsKey(strC);
        if (zContainsKey) {
            zD = d(f84039b.get(strC), deviceContext);
        } else {
            zContainsKey = e(deviceContext);
            zD = zContainsKey;
        }
        return zContainsKey && zD;
    }

    public void f(Context context) {
        Map<String, String> map = f84039b;
        if (map == null || map.isEmpty()) {
            g(h(context));
        }
    }

    private String c(String str) {
        return str;
    }
}
