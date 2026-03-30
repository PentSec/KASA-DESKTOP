package com.tplink.iot.Utils;

import androidx.annotation.Nullable;
import com.tplink.iot.model.home.HomeCacheBean;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ListUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class o {
    public static List<HomeCacheBean> a(List<HomeCacheBean> list) {
        ArrayList arrayList = new ArrayList();
        for (HomeCacheBean homeCacheBean : list) {
            HomeCacheBean homeCacheBean2 = new HomeCacheBean();
            homeCacheBean2.cloneHomeCacheBean(homeCacheBean);
            arrayList.add(homeCacheBean2);
        }
        return arrayList;
    }

    public static boolean b(List list) {
        return list == null || list.isEmpty();
    }

    @Nullable
    public static List<BaseALIoTDevice> c(@Nullable List<BaseALIoTDevice> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<BaseALIoTDevice> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
