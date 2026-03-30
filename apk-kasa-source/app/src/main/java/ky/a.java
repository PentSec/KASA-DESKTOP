package ky;

import android.text.TextUtils;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.libiotcloud.bean.familymanager.DeviceBean;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: FamilyDeviceSortUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: ky.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FamilyDeviceSortUtils.java */
    class C0591a implements Comparator<DeviceBean> {
        C0591a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(DeviceBean deviceBean, DeviceBean deviceBean2) {
            String deviceType = deviceBean.getDeviceType();
            String deviceType2 = deviceBean2.getDeviceType();
            if (a.b(deviceType) < a.b(deviceType2)) {
                return -1;
            }
            if (a.b(deviceType) > a.b(deviceType2) || TextUtils.isEmpty(deviceBean.getDeviceName()) || TextUtils.isEmpty(deviceBean2.getDeviceName())) {
                return 1;
            }
            return deviceBean.getDeviceName().compareToIgnoreCase(deviceBean2.getDeviceName());
        }
    }

    /* JADX INFO: compiled from: FamilyDeviceSortUtils.java */
    class b implements Comparator<GroupInfo> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(GroupInfo groupInfo, GroupInfo groupInfo2) {
            if (TextUtils.isEmpty(groupInfo.getName()) || TextUtils.isEmpty(groupInfo2.getName())) {
                return 1;
            }
            return groupInfo.getName().compareToIgnoreCase(groupInfo2.getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(String str) {
        if (EnumDeviceType.TAPO_BULB == EnumDeviceType.fromType(str)) {
            return 1;
        }
        return (EnumDeviceType.TAPO_PLUG == EnumDeviceType.fromType(str) || EnumDeviceType.TAPO_REMODEL_KASA_PLUG == EnumDeviceType.fromType(str)) ? 2 : 3;
    }

    public static void c(List<DeviceBean> list) {
        Collections.sort(list, new C0591a());
    }

    public static void d(List<GroupInfo> list) {
        Collections.sort(list, new b());
    }
}
