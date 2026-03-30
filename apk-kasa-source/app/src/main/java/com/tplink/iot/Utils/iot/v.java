package com.tplink.iot.Utils.iot;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.iot.adapter.iothub.HubEventLogItemBean;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.LoadInfoBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl;
import com.tplink.libtpnetwork.enumerate.EnumHubAvatarType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: HubUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class v {

    /* JADX INFO: compiled from: HubUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23528a;

        static {
            int[] iArr = new int[EnumHubAvatarType.values().length];
            f23528a = iArr;
            try {
                iArr[EnumHubAvatarType.HUB_H200.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23528a[EnumHubAvatarType.ALARM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23528a[EnumHubAvatarType.ALARM_2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23528a[EnumHubAvatarType.DOORBELL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23528a[EnumHubAvatarType.CLOCK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23528a[EnumHubAvatarType.CLOCK_2.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23528a[EnumHubAvatarType.GATEWAY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static boolean b(@Nullable BaseALIoTDevice baseALIoTDevice, @Nullable LoadInfoBean loadInfoBean, @Nullable List<BaseALIoTDevice> list) {
        if (loadInfoBean != null) {
            return loadInfoBean.getCurLoadNum() >= loadInfoBean.getMaxLoadNum();
        }
        if (baseALIoTDevice == null || list == null || list.isEmpty()) {
            return false;
        }
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        int iJ = 0;
        for (BaseALIoTDevice baseALIoTDevice2 : list) {
            if (!baseALIoTDevice2.isCamera() && baseALIoTDevice2.isSubDevice() && TextUtils.equals(baseALIoTDevice2.getParentDeviceIDMD5(), deviceIdMD5) && (iJ = iJ + j(baseALIoTDevice2)) >= 64) {
                break;
            }
        }
        return iJ >= 64;
    }

    @NonNull
    public static List<HubEventLogItemBean> c(@Nullable List<HubEventLogItemBean> list) {
        int i11;
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (HubEventLogItemBean hubEventLogItemBean : list) {
            if (hubEventLogItemBean.c()) {
                arrayList.add(hubEventLogItemBean);
            } else if (mq.b.h(hubEventLogItemBean.getEventLog())) {
                arrayList.add(hubEventLogItemBean);
            } else if (ThingEventLogRepositoryImpl.A(hubEventLogItemBean.getEventLog())) {
                arrayList.add(hubEventLogItemBean);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i12 = 0;
        while (true) {
            i11 = size - 1;
            if (i12 >= i11) {
                break;
            }
            HubEventLogItemBean hubEventLogItemBean2 = (HubEventLogItemBean) arrayList.get(i12);
            arrayList2.add(hubEventLogItemBean2);
            if (hubEventLogItemBean2.c() && ((HubEventLogItemBean) arrayList.get(i12 + 1)).c()) {
                arrayList2.add(new HubEventLogItemBean(2, null, ThingEventLogRepositoryImpl.j(hubEventLogItemBean2.getTimestamp().longValue() / 1000)));
            }
            i12++;
        }
        HubEventLogItemBean hubEventLogItemBean3 = (HubEventLogItemBean) arrayList.get(i11);
        arrayList2.add(hubEventLogItemBean3);
        if (hubEventLogItemBean3.c()) {
            arrayList2.add(new HubEventLogItemBean(2, null, ThingEventLogRepositoryImpl.j(hubEventLogItemBean3.getTimestamp().longValue() / 1000)));
        }
        return arrayList2;
    }

    private static int d(@Nullable String str, int i11) {
        int i12 = i11 == 1 ? R.mipmap.iot_hub_36 : i11 == 2 ? R.mipmap.iot_hub_48 : R.mipmap.iot_hub_70;
        if (yc0.c.f(EnumDeviceType.TAPO_HUB, str)) {
            return i11 == 1 ? R.mipmap.iot_hub_h200_36 : i11 == 2 ? R.mipmap.iot_hub_h200_48 : R.mipmap.iot_hub_h200_70;
        }
        return i12;
    }

    public static int e(String str) {
        return "high".equals(str) ? R.string.setting_load_level_high : LoadInfoBean.LoadLevel.MIDDLE.equals(str) ? R.string.setting_load_level_middle : R.string.setting_load_level_light;
    }

    public static int f(EnumHubAvatarType enumHubAvatarType, @Nullable String str) {
        return i(enumHubAvatarType, 1, str);
    }

    public static int g(EnumHubAvatarType enumHubAvatarType, @Nullable String str) {
        return i(enumHubAvatarType, 2, str);
    }

    public static int h(EnumHubAvatarType enumHubAvatarType, @Nullable String str) {
        return i(enumHubAvatarType, 3, str);
    }

    private static int i(EnumHubAvatarType enumHubAvatarType, int i11, @Nullable String str) {
        int i12;
        int iD = d(str, i11);
        if (enumHubAvatarType == null) {
            return iD;
        }
        switch (a.f23528a[enumHubAvatarType.ordinal()]) {
            case 1:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_hub_h200_70 : R.mipmap.iot_hub_h200_48 : R.mipmap.iot_hub_h200_36;
                break;
            case 2:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_alarm_70 : R.mipmap.iot_alarm_48 : R.mipmap.iot_alarm_36;
                break;
            case 3:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_alarm2_70 : R.mipmap.iot_alarm2_48 : R.mipmap.iot_alarm2_36;
                break;
            case 4:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_doorbell_70 : R.mipmap.iot_doorbell_48 : R.mipmap.iot_doorbell_36;
                break;
            case 5:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_clock_70 : R.mipmap.iot_clock_48 : R.mipmap.iot_clock_36;
                break;
            case 6:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_clock2_70 : R.mipmap.iot_clock2_48 : R.mipmap.iot_clock2_36;
                break;
            case 7:
                i12 = i11 != 1 ? i11 != 2 ? R.mipmap.iot_gateway_70 : R.mipmap.iot_gateway_48 : R.mipmap.iot_gateway_36;
                break;
            default:
                return iD;
        }
        return i12;
    }

    public static int j(@NonNull BaseALIoTDevice baseALIoTDevice) {
        return (tr.a.q(baseALIoTDevice) || rr.a.e(baseALIoTDevice)) ? 2 : 1;
    }

    public static boolean k(String str) {
        return "high".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(TPMaterialDialogV2.d dVar, View view) {
        if (dVar != null) {
            dVar.onClick(view);
        }
    }

    public static void m(@NonNull Context context) {
        n(context, null, true);
    }

    public static void n(@NonNull Context context, @Nullable TPMaterialDialogV2.d dVar, boolean z11) {
        new TPMaterialDialogV2.Builder(context).setMessage(R.string.subg_qs_hub_reach_max_devices).o(R.string.common_ok, R.color.common_iot_main_blue, dVar).setCancelable(z11).c(z11).show();
    }

    public static void o(@NonNull Context context, @Nullable final TPMaterialDialogV2.d dVar) {
        new TPMaterialDialogV2.Builder(context).setMessage(R.string.sensor_update_low_hub_version).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.sensor_go_to_update_hub, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.Utils.iot.u
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                v.l(dVar, view);
            }
        }).setCancelable(false).c(false).show();
    }
}
