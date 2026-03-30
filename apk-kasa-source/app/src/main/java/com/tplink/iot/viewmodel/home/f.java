package com.tplink.iot.viewmodel.home;

import com.tplink.iot.model.home.LocalDeviceBean;
import java.util.Comparator;

/* JADX INFO: compiled from: HomeAllDeviceListComparator.java */
/* JADX INFO: loaded from: classes5.dex */
public class f implements Comparator<LocalDeviceBean> {
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(LocalDeviceBean localDeviceBean, LocalDeviceBean localDeviceBean2) {
        return j.a(localDeviceBean.g(), localDeviceBean2.g());
    }
}
