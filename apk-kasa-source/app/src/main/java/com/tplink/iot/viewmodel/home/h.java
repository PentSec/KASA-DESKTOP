package com.tplink.iot.viewmodel.home;

import android.text.TextUtils;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.model.home.HomeCacheBean;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: HomeDataCombineUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class h {
    static void a(Map<String, LocalDeviceBean> map, List<BaseALIoTDevice> list) {
        if (list == null || list.isEmpty()) {
            map.clear();
            return;
        }
        if (map.isEmpty()) {
            for (BaseALIoTDevice baseALIoTDevice : list) {
                map.put(baseALIoTDevice.getDeviceIdMD5(), new LocalDeviceBean(baseALIoTDevice));
            }
            return;
        }
        HashSet hashSet = new HashSet(map.keySet());
        for (BaseALIoTDevice baseALIoTDevice2 : list) {
            LocalDeviceBean localDeviceBean = map.get(baseALIoTDevice2.getDeviceIdMD5());
            if (localDeviceBean != null) {
                localDeviceBean.v(baseALIoTDevice2);
            } else {
                LocalDeviceBean localDeviceBean2 = new LocalDeviceBean(baseALIoTDevice2);
                localDeviceBean2.A(Integer.MIN_VALUE);
                map.put(baseALIoTDevice2.getDeviceIdMD5(), localDeviceBean2);
            }
            hashSet.remove(baseALIoTDevice2.getDeviceIdMD5());
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            map.remove((String) it.next());
        }
    }

    static void b(Map<String, HomeGroupBean> map, List<GroupInfo> list) {
        if (list == null || list.isEmpty()) {
            map.clear();
            return;
        }
        if (map.isEmpty()) {
            for (GroupInfo groupInfo : list) {
                String strH = ac0.a.h(groupInfo.getId());
                if (!TextUtils.isEmpty(strH)) {
                    map.put(strH, new HomeGroupBean(new GroupBean(groupInfo)));
                }
            }
            return;
        }
        HashSet hashSet = new HashSet(map.keySet());
        for (GroupInfo groupInfo2 : list) {
            if (groupInfo2 != null) {
                String strH2 = ac0.a.h(groupInfo2.getId());
                HomeGroupBean homeGroupBean = map.get(strH2);
                if (homeGroupBean != null) {
                    homeGroupBean.l(groupInfo2);
                } else {
                    map.put(strH2, new HomeGroupBean(new GroupBean(groupInfo2)));
                }
                hashSet.remove(strH2);
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            map.remove((String) it.next());
        }
    }

    static void c(Map<String, LocalDeviceBean> map, List<HomeCacheBean> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (map.isEmpty()) {
            for (HomeCacheBean homeCacheBean : list) {
                map.put(homeCacheBean.getDeviceIdMD5(), new LocalDeviceBean(homeCacheBean));
            }
            return;
        }
        for (HomeCacheBean homeCacheBean2 : list) {
            LocalDeviceBean localDeviceBean = map.get(homeCacheBean2.getDeviceIdMD5());
            if (localDeviceBean != null) {
                localDeviceBean.x(homeCacheBean2);
            } else {
                map.put(homeCacheBean2.getDeviceIdMD5(), new LocalDeviceBean(homeCacheBean2));
            }
        }
    }
}
