package g80;

import android.text.TextUtils;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.params.WirelessInfoParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SPSSIDUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class m {
    private static String a() {
        return w10.c.e();
    }

    public static List<WirelessInfoParams> b() {
        List<WirelessInfoParams> arrayList;
        try {
            arrayList = xc0.b.e(r10.d.H0().f(a(), ""), WirelessInfoParams.class);
        } catch (Exception unused) {
            arrayList = new ArrayList<>();
        }
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public static String c(String str) {
        List<WirelessInfoParams> arrayList;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            arrayList = xc0.b.e(r10.d.H0().f(a(), ""), WirelessInfoParams.class);
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            for (WirelessInfoParams wirelessInfoParams : arrayList) {
                if (TextUtils.equals(wirelessInfoParams.getSsid(), str)) {
                    return wirelessInfoParams.getPassword();
                }
            }
        }
        return null;
    }

    public static void d(WirelessInfoParams wirelessInfoParams) {
        List<WirelessInfoParams> listB = b();
        if (!listB.isEmpty()) {
            Iterator<WirelessInfoParams> it = listB.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (TextUtils.equals(it.next().getSsid(), wirelessInfoParams.getSsid())) {
                    it.remove();
                    break;
                }
            }
        }
        r10.d.H0().k(a(), xc0.b.g(listB));
    }

    public static void e(WirelessInfoParams wirelessInfoParams) {
        List<WirelessInfoParams> listB = b();
        if (!listB.isEmpty()) {
            Iterator<WirelessInfoParams> it = listB.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next().getSsid(), wirelessInfoParams.getSsid())) {
                    it.remove();
                }
            }
        }
        listB.add(0, wirelessInfoParams);
        r10.d.H0().k(a(), xc0.b.g(listB));
    }
}
