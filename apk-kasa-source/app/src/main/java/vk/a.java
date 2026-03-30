package vk;

import com.tplinkra.iot.devices.common.APInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SelectDeviceItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final APInfo f91623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f91624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f91625c;

    public a(APInfo aPInfo) {
        this.f91623a = aPInfo;
        this.f91624b = aPInfo.getSSID();
        this.f91625c = aPInfo.getBSSID();
    }

    public static List<a> a(List<APInfo> list) {
        if (list == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<APInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new a(it.next()));
        }
        return arrayList;
    }

    public APInfo b() {
        return this.f91623a;
    }

    public String c() {
        return this.f91625c;
    }

    public String d() {
        return this.f91624b;
    }
}
