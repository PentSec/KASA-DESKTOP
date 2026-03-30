package com.tplink.iot.devices.camerahub.utils;

import android.text.TextUtils;
import com.tplink.iot.Utils.iot.v;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.q;
import com.tplink.libtapocameranetwork.model.LinkType;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceLoadInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.LoadInfoBean;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.devices.hub.AbstractHub;
import g80.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraHubUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ4\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0007J,\u0010\f\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\u0002J,\u0010\r\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\u0002J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0014H\u0007J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bJ\u001f\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/devices/camerahub/utils/a;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", AbstractHub.MODULE, "Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;", "loadInfo", "", "allIoTDevices", "Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo$LoadType;", "loadType", "", "a", "b", "c", "deviceLoadInfo", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/result/LoadInfoBean;", "i", "", Device.DEVICE_MODEL, "h", "Lcom/tplink/iot/view/quicksetup/sub/common/SubDeviceModel;", "g", "f", "", "e", "(Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo;Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceLoadInfo$LoadType;)Ljava/lang/Integer;", "connectType", "d", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f39635a = new a();

    /* JADX INFO: renamed from: com.tplink.iot.devices.camerahub.utils.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraHubUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class C0371a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39636a;

        static {
            int[] iArr = new int[DeviceLoadInfo.LoadType.values().length];
            try {
                iArr[DeviceLoadInfo.LoadType.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceLoadInfo.LoadType.IOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceLoadInfo.LoadType.ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f39636a = iArr;
        }
    }

    private a() {
    }

    public static final boolean a(BaseALIoTDevice hub, DeviceLoadInfo loadInfo, List<? extends BaseALIoTDevice> allIoTDevices, DeviceLoadInfo.LoadType loadType) {
        j.h(loadType, "loadType");
        qb0.a.b("checkIfReachedHubMaxSubDeviceCount loadType: " + loadType + ". loadInfo: " + l.h(loadInfo));
        int i11 = C0371a.f39636a[loadType.ordinal()];
        if (i11 == 1) {
            return f39635a.b(hub, loadInfo, allIoTDevices);
        }
        if (i11 == 2) {
            return f39635a.c(hub, loadInfo, allIoTDevices);
        }
        if (i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (!(loadInfo != null && loadInfo.hasValidIoTLoadInfo())) {
            return f39635a.b(hub, loadInfo, allIoTDevices);
        }
        a aVar = f39635a;
        return aVar.b(hub, loadInfo, allIoTDevices) && aVar.c(hub, loadInfo, allIoTDevices);
    }

    private final boolean b(BaseALIoTDevice hub, DeviceLoadInfo loadInfo, List<? extends BaseALIoTDevice> allIoTDevices) {
        if (loadInfo != null) {
            return loadInfo.getCamCurLoadNum() >= loadInfo.getCamMaxLoadNum();
        }
        if (hub != null) {
            List<? extends BaseALIoTDevice> list = allIoTDevices;
            if (!(list == null || list.isEmpty())) {
                String deviceIdMD5 = hub.getDeviceIdMD5();
                int i11 = 0;
                boolean z11 = false;
                for (BaseALIoTDevice baseALIoTDevice : allIoTDevices) {
                    if (baseALIoTDevice.isSubDevice() && TextUtils.equals(baseALIoTDevice.getParentDeviceIDMD5(), deviceIdMD5)) {
                        if (baseALIoTDevice.isCamera()) {
                            i11++;
                        }
                        z11 = i11 >= 4;
                        if (z11) {
                            break;
                        }
                    }
                }
                return z11;
            }
        }
        return false;
    }

    private final boolean c(BaseALIoTDevice hub, DeviceLoadInfo loadInfo, List<? extends BaseALIoTDevice> allIoTDevices) {
        return v.b(hub, i(loadInfo), allIoTDevices);
    }

    public static final DeviceLoadInfo.LoadType g(SubDeviceModel deviceModel) {
        j.h(deviceModel, "deviceModel");
        return deviceModel.isCamera() ? DeviceLoadInfo.LoadType.CAMERA : DeviceLoadInfo.LoadType.IOT;
    }

    public static final DeviceLoadInfo.LoadType h(String deviceModel) {
        SubDeviceModel subDeviceModelFromValue = SubDeviceModel.fromValue(deviceModel);
        j.g(subDeviceModelFromValue, "fromValue(deviceModel)");
        return g(subDeviceModelFromValue);
    }

    private final LoadInfoBean i(DeviceLoadInfo deviceLoadInfo) {
        LoadInfoBean loadInfoBean = null;
        if (deviceLoadInfo == null) {
            return null;
        }
        Integer curLoadNum = deviceLoadInfo.getCurLoadNum();
        Integer maxLoadNum = deviceLoadInfo.getMaxLoadNum();
        if (curLoadNum != null && maxLoadNum != null) {
            loadInfoBean = new LoadInfoBean();
            loadInfoBean.setCurLoadNum(curLoadNum.intValue());
            loadInfoBean.setMaxLoadNum(maxLoadNum.intValue());
            Integer usedMemory = deviceLoadInfo.getUsedMemory();
            loadInfoBean.setUsedMemory(usedMemory != null ? usedMemory.intValue() : 0);
            Integer totalMemory = deviceLoadInfo.getTotalMemory();
            loadInfoBean.setTotalMemory(totalMemory != null ? totalMemory.intValue() : 0);
            loadInfoBean.setLoadLevel(deviceLoadInfo.getLoadLevel());
        }
        return loadInfoBean;
    }

    public final String d(String connectType) {
        if (j.c(connectType, LinkType.WIFI.getValue())) {
            String strB = q.b(R.string.camera_onboarding_type_wireless);
            j.g(strB, "getString(R.string.camer…onboarding_type_wireless)");
            return strB;
        }
        if (!j.c(connectType, LinkType.ETHERNET.getValue())) {
            return "";
        }
        String strB2 = q.b(R.string.camera_onboarding_type_wired);
        j.g(strB2, "getString(R.string.camera_onboarding_type_wired)");
        return strB2;
    }

    public final Integer e(DeviceLoadInfo loadInfo, DeviceLoadInfo.LoadType loadType) {
        j.h(loadInfo, "loadInfo");
        j.h(loadType, "loadType");
        int i11 = C0371a.f39636a[loadType.ordinal()];
        if (i11 == 1) {
            return Integer.valueOf(loadInfo.getCamCurLoadNum());
        }
        if (i11 == 2) {
            return loadInfo.getCurLoadNum();
        }
        if (i11 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String f(DeviceLoadInfo loadInfo, DeviceLoadInfo.LoadType loadType) {
        j.h(loadInfo, "loadInfo");
        j.h(loadType, "loadType");
        int i11 = C0371a.f39636a[loadType.ordinal()];
        if (i11 == 1) {
            return loadInfo.getCamLoadLevel();
        }
        if (i11 != 2) {
            if (i11 == 3) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        LoadInfoBean loadInfoBeanI = i(loadInfo);
        if (loadInfoBeanI != null) {
            return loadInfoBeanI.getLoadLevel();
        }
        return null;
    }
}
