package bl;

import com.tplinkra.iot.devices.common.AccessPoint;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import x7.l;

/* JADX INFO: compiled from: AccessPointUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Comparator<AccessPoint> f1319a = new C0034a();

    /* JADX INFO: renamed from: bl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AccessPointUtils.java */
    class C0034a implements Comparator<AccessPoint> {
        C0034a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AccessPoint accessPoint, AccessPoint accessPoint2) {
            if (accessPoint == null || accessPoint2 == null || accessPoint2.getRssi() == null || accessPoint.getRssi() == null) {
                return -1;
            }
            return accessPoint2.getRssi().compareTo(accessPoint.getRssi());
        }
    }

    public static List<AccessPoint> a(List<AccessPoint> list) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            AccessPoint accessPoint = list.get(i11);
            String ssid = accessPoint.getSsid();
            boolean[] zArr = {false, false};
            if (accessPoint.getChannel() != null) {
                boolean zE = l.x().E(accessPoint.getChannel().intValue());
                if (map.containsKey(ssid)) {
                    boolean[] zArr2 = (boolean[]) map.get(accessPoint.getSsid());
                    Boolean boolValueOf = Boolean.valueOf(((boolean[]) map.get(accessPoint.getSsid()))[0]);
                    Boolean boolValueOf2 = Boolean.valueOf(((boolean[]) map.get(accessPoint.getSsid()))[1]);
                    if (boolValueOf.booleanValue() == zE || boolValueOf2.booleanValue() == (!zE)) {
                        arrayList.add(accessPoint);
                    } else {
                        if (zE) {
                            zArr2[0] = true;
                        } else {
                            zArr2[1] = true;
                        }
                        map.put(ssid, zArr2);
                    }
                } else {
                    if (zE) {
                        zArr[0] = true;
                    } else {
                        zArr[1] = true;
                    }
                    map.put(ssid, zArr);
                }
            } else if (map.containsKey(ssid)) {
                arrayList.add(accessPoint);
            } else {
                map.put(ssid, zArr);
            }
        }
        return arrayList;
    }

    public static List<AccessPoint> b(List<AccessPoint> list) {
        Collections.sort(list, f1319a);
        list.removeAll(a(list));
        return list;
    }
}
