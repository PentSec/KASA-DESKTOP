package com.tplink.iot.viewmodel.home;

import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: HomeOnlineDeviceGroupSortListComparator.java */
/* JADX INFO: loaded from: classes5.dex */
public class h0 implements Comparator<nt.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f58493a;

    public h0(List<String> list) {
        qb0.a.q("HomeSort", "HomeOnlineDeviceGroupSortListComparator currentFamilyCommonSortList: " + xc0.b.g(list));
        this.f58493a = list;
    }

    private int b(nt.g gVar, nt.g gVar2) {
        String strF = gVar.f();
        String strF2 = gVar2.f();
        if (strF.isEmpty() && strF2.isEmpty()) {
            return 0;
        }
        if (strF.isEmpty()) {
            return Integer.MAX_VALUE;
        }
        if (strF2.isEmpty()) {
            return Integer.MIN_VALUE;
        }
        return strF.compareToIgnoreCase(strF2);
    }

    private int c(nt.g gVar) {
        if (gVar instanceof LocalDeviceBean) {
            return this.f58493a.indexOf("Device-" + gVar.d());
        }
        if (!(gVar instanceof HomeGroupBean)) {
            return -1;
        }
        return this.f58493a.indexOf("Group-" + gVar.d());
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(nt.g gVar, nt.g gVar2) {
        int iC = c(gVar);
        int iC2 = c(gVar2);
        if (iC != -1 && iC2 != -1) {
            return iC - iC2;
        }
        if (iC != -1) {
            return Integer.MIN_VALUE;
        }
        if (iC2 != -1) {
            return Integer.MAX_VALUE;
        }
        return b(gVar, gVar2);
    }
}
