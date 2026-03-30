package com.tplink.iot.viewmodel.home;

import android.text.TextUtils;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.model.home.HomeGroupBean;
import com.tplink.iot.model.home.LocalDeviceBean;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: HomeDeviceSortUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<BaseALIoTDevice> f58500a = new g0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Comparator<LocalDeviceBean> f58501b = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Comparator<BaseALIoTDevice> f58502c = new com.tplink.iot.viewmodel.home.a();

    /* JADX INFO: compiled from: HomeDeviceSortUtils.java */
    class a implements Comparator<HomeGroupBean> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(HomeGroupBean homeGroupBean, HomeGroupBean homeGroupBean2) {
            long createTime = homeGroupBean.h() == null ? 0L : homeGroupBean.h().getCreateTime();
            long createTime2 = homeGroupBean2.h() != null ? homeGroupBean2.h().getCreateTime() : 0L;
            if (createTime < createTime2) {
                return 1;
            }
            return createTime > createTime2 ? -1 : 0;
        }
    }

    /* JADX INFO: compiled from: HomeDeviceSortUtils.java */
    class b implements Comparator<HomeGroupBean> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(HomeGroupBean homeGroupBean, HomeGroupBean homeGroupBean2) {
            String name = homeGroupBean.h() == null ? null : homeGroupBean.h().getName();
            String name2 = homeGroupBean2.h() != null ? homeGroupBean2.h().getName() : null;
            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(name2)) {
                return 0;
            }
            return name.compareToIgnoreCase(name2);
        }
    }

    /* JADX INFO: compiled from: HomeDeviceSortUtils.java */
    class c implements Comparator<GroupInfo> {
        c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(GroupInfo groupInfo, GroupInfo groupInfo2) {
            long jLongValue = 0;
            long jLongValue2 = (groupInfo == null || groupInfo.getCtime() == null) ? 0L : groupInfo.getCtime().longValue();
            if (groupInfo2 != null && groupInfo2.getCtime() != null) {
                jLongValue = groupInfo2.getCtime().longValue();
            }
            if (jLongValue2 < jLongValue) {
                return 1;
            }
            return jLongValue2 > jLongValue ? -1 : 0;
        }
    }

    public static int a(BaseALIoTDevice baseALIoTDevice, BaseALIoTDevice baseALIoTDevice2) {
        if (baseALIoTDevice == null && baseALIoTDevice2 == null) {
            return 0;
        }
        if (baseALIoTDevice == null) {
            return Integer.MAX_VALUE;
        }
        if (baseALIoTDevice2 == null) {
            return Integer.MIN_VALUE;
        }
        int iD = d(baseALIoTDevice);
        int iD2 = d(baseALIoTDevice2);
        if (iD < iD2) {
            return -1;
        }
        if (iD > iD2) {
            return 1;
        }
        return b(baseALIoTDevice, baseALIoTDevice2);
    }

    public static int b(BaseALIoTDevice baseALIoTDevice, BaseALIoTDevice baseALIoTDevice2) {
        if (baseALIoTDevice == null && baseALIoTDevice2 == null) {
            return 0;
        }
        if (baseALIoTDevice == null) {
            return Integer.MAX_VALUE;
        }
        if (baseALIoTDevice2 == null) {
            return Integer.MIN_VALUE;
        }
        String deviceName = baseALIoTDevice.getDeviceName();
        String deviceName2 = baseALIoTDevice2.getDeviceName();
        if (deviceName == null) {
            deviceName = "";
        }
        if (deviceName2 == null) {
            deviceName2 = "";
        }
        if (deviceName.isEmpty() && deviceName2.isEmpty()) {
            return 0;
        }
        if (deviceName.isEmpty()) {
            return Integer.MAX_VALUE;
        }
        if (deviceName2.isEmpty()) {
            return Integer.MIN_VALUE;
        }
        return deviceName.compareToIgnoreCase(deviceName2);
    }

    public static String c(BaseALIoTDevice baseALIoTDevice) {
        return com.tplink.iot.Utils.iot.a0.s(baseALIoTDevice) ? EnumDeviceType.TAPO_SWITCH.getDeviceType() : baseALIoTDevice.getDeviceType();
    }

    public static int d(BaseALIoTDevice baseALIoTDevice) {
        return e(c(baseALIoTDevice), baseALIoTDevice.getDeviceModel());
    }

    public static int e(String str, String str2) {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(str);
        if (enumDeviceTypeFromType == null) {
            return Integer.MAX_VALUE;
        }
        if (enumDeviceTypeFromType == EnumDeviceType.TAPO_CAMERA || enumDeviceTypeFromType == EnumDeviceType.KASA_CAMERA) {
            return 0;
        }
        if (enumDeviceTypeFromType == EnumDeviceType.TAPO_BULB || enumDeviceTypeFromType == EnumDeviceType.KASA_BULB) {
            return 1;
        }
        if (enumDeviceTypeFromType == EnumDeviceType.TAPO_SWITCH || enumDeviceTypeFromType == EnumDeviceType.TAPO_REMODEL_KASA_SWITCH || qz.a.e(enumDeviceTypeFromType, str2)) {
            return 2;
        }
        if (enumDeviceTypeFromType == EnumDeviceType.TAPO_ENERGY || enumDeviceTypeFromType == EnumDeviceType.TAPO_REMODEL_KASA_ENERGY) {
            return 3;
        }
        if (enumDeviceTypeFromType == EnumDeviceType.TAPO_PLUG || enumDeviceTypeFromType == EnumDeviceType.KASA_PLUG || enumDeviceTypeFromType == EnumDeviceType.TAPO_REMODEL_KASA_PLUG) {
            return 4;
        }
        if (enumDeviceTypeFromType == EnumDeviceType.TAPO_SENSOR) {
            return 5;
        }
        return (enumDeviceTypeFromType == EnumDeviceType.TAPO_HUB || enumDeviceTypeFromType == EnumDeviceType.KASA_HUB || enumDeviceTypeFromType == EnumDeviceType.TAPO_REMODEL_KASA_HUB) ? 6 : Integer.MAX_VALUE;
    }

    public static void f(List<BaseALIoTDevice> list) {
        Collections.sort(list, f58502c);
    }

    public static void g(List<GroupInfo> list) {
        Collections.sort(list, new c());
    }

    public static void h(List<LocalDeviceBean> list) {
        Collections.sort(list, f58501b);
    }

    public static void i(List<HomeGroupBean> list) {
        Collections.sort(list, new a());
    }

    public static void j(List<HomeGroupBean> list) {
        Collections.sort(list, new b());
    }

    public static void k(List<BaseALIoTDevice> list) {
        Collections.sort(list, f58500a);
    }

    public static void l(List<nt.g> list, List<String> list2) {
        Collections.sort(list, new h0(list2));
    }

    public static void m(List<LocalDeviceBean> list) {
        qb0.a.q("HomeSort", "HomeDeviceSortUtils.sortHomeOnlineDeviceList DefaultOrder");
        Collections.sort(list, f58501b);
    }
}
