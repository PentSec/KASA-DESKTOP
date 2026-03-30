package com.tplinkra.tpcommon.discovery;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.e;
import com.google.gson.j;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.schema.Nullable;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.Device;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.OnboardingSource;
import com.tplinkra.iot.devices.common.OnboardingStatus;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.tpcommon.tpclient.TPClientUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class TPDiscoveryUtils {
    private static final String CONTENT_USER_NAME = "username";
    private static final String METHOD_GET_INFO = "get_info";
    private static final String MODULE_CAMERA_CLOUD = "smartlife.cam.ipcamera.cloud";
    private static final String MODULE_CLOUD = "cnCloud";
    private static final String MODULE_COMMON_CLOUD = "smartlife.iot.common.cloud";
    private static SDKLogger logger = SDKLogger.v(TPDiscoveryUtils.class);
    public static final byte[] UDP_DISCOVERY_MAGIC_NUMBER = {10, -70, 16, 0};

    public static DeviceCategory getDeviceCategoryFromConfig(DeviceContext deviceContext) {
        try {
            Device deviceA = Configuration.getConfig().getFactory().getDevices().a(deviceContext.getDeviceType(), deviceContext.getModel());
            if (deviceA == null || Utils.h0(deviceA.getDeviceCategory())) {
                return null;
            }
            return DeviceCategory.fromValue(deviceA.getDeviceCategory());
        } catch (Exception e11) {
            logger.m(Utils.A(e11));
            return null;
        }
    }

    public static byte[] getLocalSendData() {
        j jVar = new j();
        j jVar2 = new j();
        jVar.o("system", jVar2);
        jVar2.o("get_sysinfo", new j());
        j jVar3 = new j();
        jVar.o("cnCloud", jVar3);
        jVar3.o(METHOD_GET_INFO, new j());
        j jVar4 = new j();
        jVar.o(MODULE_COMMON_CLOUD, jVar4);
        jVar4.o(METHOD_GET_INFO, new j());
        j jVar5 = new j();
        jVar.o(MODULE_CAMERA_CLOUD, jVar5);
        jVar5.o(METHOD_GET_INFO, new j());
        return TPClientUtils.encode(jVar.toString().getBytes());
    }

    public static byte[] getRELocalSendData() {
        return UDP_DISCOVERY_MAGIC_NUMBER;
    }

    public static boolean isReachable(DeviceContext deviceContext) {
        return Utils.O(deviceContext.isLocal(), false) || Utils.J(deviceContext.getCloudStatus(), 0) == 1;
    }

    public static byte[] onboardingGetLocalSendData() {
        j jVar = new j();
        j jVar2 = new j();
        jVar.o("system", jVar2);
        jVar2.o("get_sysinfo", new j());
        return TPClientUtils.encode(jVar.toString().getBytes());
    }

    public static j parse(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        return Utils.s0(new String(TPClientUtils.decode(bArr)));
    }

    @Nullable
    public static e parseChildren(j jVar) {
        j jVarU;
        j jVarU2 = jVar.u("system");
        if (jVarU2 == null || (jVarU = jVarU2.u("get_sysinfo")) == null || !jVarU.v("children")) {
            return null;
        }
        return jVarU.s("children").e();
    }

    public static String parseCloudUserName(j jVar) {
        j jVarU;
        j jVarU2;
        j jVarU3;
        if (jVar == null) {
            return null;
        }
        j jVarU4 = jVar.u("cnCloud");
        if (jVarU4 != null && jVarU4.v(METHOD_GET_INFO) && (jVarU3 = jVarU4.u(METHOD_GET_INFO)) != null && jVarU3.v("username")) {
            return jVarU3.s("username").j();
        }
        j jVarU5 = jVar.u(MODULE_COMMON_CLOUD);
        if (jVarU5 != null && jVarU5.v(METHOD_GET_INFO) && (jVarU2 = jVarU5.u(METHOD_GET_INFO)) != null && jVarU2.v("username")) {
            return jVarU2.s("username").j();
        }
        j jVarU6 = jVar.u(MODULE_CAMERA_CLOUD);
        if (jVarU6 == null || !jVarU6.v(METHOD_GET_INFO) || (jVarU = jVarU6.u(METHOD_GET_INFO)) == null || !jVarU.v("username")) {
            return null;
        }
        return jVarU.s("username").j();
    }

    public static String parseDeviceType(j jVar) {
        j jVarU = jVar.u("system");
        if (jVarU == null) {
            String rEDeviceType = parseREDeviceType(jVar);
            if (rEDeviceType == null) {
                return null;
            }
            return rEDeviceType;
        }
        j jVarU2 = jVarU.u("get_sysinfo");
        if (jVarU2 == null) {
            return null;
        }
        j jVarU3 = jVarU2.u("system");
        if (jVarU2.v("type")) {
            return jVarU2.s("type").j();
        }
        if (jVarU2.v("mic_type")) {
            return jVarU2.s("mic_type").j();
        }
        if (jVarU3 == null || !jVarU3.v("type")) {
            return null;
        }
        return jVarU3.s("type").j();
    }

    public static String parseHardwareVersion(j jVar) {
        j jVarU;
        j jVarU2 = jVar.u("system");
        if (jVarU2 == null || (jVarU = jVarU2.u("get_sysinfo")) == null) {
            return null;
        }
        j jVarU3 = jVarU.u("system");
        if (jVarU.v("hw_ver")) {
            return jVarU.s("hw_ver").j();
        }
        if (jVarU3 == null || !jVarU3.v("hw_ver")) {
            return null;
        }
        return jVarU3.s("hw_ver").j();
    }

    public static String parseModel(j jVar) {
        j jVarU = jVar.u("system");
        if (jVarU == null) {
            String rEModel = parseREModel(jVar);
            if (rEModel == null) {
                return null;
            }
            return rEModel;
        }
        j jVarU2 = jVarU.u("get_sysinfo");
        if (jVarU2 == null) {
            return null;
        }
        j jVarU3 = jVarU2.u("system");
        if (jVarU2.v("model")) {
            return jVarU2.s("model").j();
        }
        if (jVarU3 == null || !jVarU3.v("model")) {
            return null;
        }
        return jVarU3.s("model").j();
    }

    public static String parseREDeviceType(j jVar) {
        if (jVar.v("Device Type")) {
            return jVar.s("Device Type").j();
        }
        return null;
    }

    public static String parseREModel(j jVar) {
        if (jVar.v(ExifInterface.TAG_MODEL)) {
            return jVar.s(ExifInterface.TAG_MODEL).j();
        }
        return null;
    }

    public static boolean sanitizeDeviceContext(String str, DeviceContextImpl deviceContextImpl, DiscoveryAgentConfig discoveryAgentConfig, boolean z11) {
        if (deviceContextImpl == null) {
            return false;
        }
        deviceContextImpl.setIsRemote(Boolean.valueOf(z11));
        if (z11) {
            deviceContextImpl.setCloudTTL(discoveryAgentConfig.getRemoteTTL());
        }
        return sanitizeDeviceContext(str, deviceContextImpl);
    }

    public static void sanitizeDeviceContextList(String str, List<DeviceContext> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<DeviceContext> it = list.iterator();
        while (it.hasNext()) {
            sanitizeDeviceContext(str, (DeviceContextImpl) it.next());
        }
    }

    public static DeviceContextImpl toDeviceContext(j jVar) {
        String strJ;
        String strJ2;
        j jVarU = jVar.u("system").u("get_sysinfo");
        if (jVarU.v("system")) {
            jVarU = jVarU.u("system");
        }
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        String strJ3 = null;
        if (jVarU.v("type")) {
            strJ = jVarU.s("type").j();
        } else {
            if (!jVarU.v("mic_type")) {
                return null;
            }
            strJ = jVarU.s("mic_type").j();
        }
        deviceContextImpl.setDeviceType(DiscoveryUtils.b(strJ));
        if (jVarU.v("sw_ver")) {
            deviceContextImpl.setSoftwareVersion(jVarU.s("sw_ver").j());
        }
        if (jVarU.v("hw_ver")) {
            strJ2 = jVarU.s("hw_ver").j();
            deviceContextImpl.setHardwareVersion(strJ2);
        } else {
            strJ2 = null;
        }
        if (jVarU.v("model")) {
            deviceContextImpl.setModel(DiscoveryUtils.a(jVarU.s("model").j(), strJ2));
        }
        if (jVarU.v("model")) {
            deviceContextImpl.setDeviceModel(jVarU.s("model").j());
        }
        deviceContextImpl.setDeviceAddress(Utils.o(jVarU.v("mac") ? jVarU.s("mac").j() : jVarU.v("mic_mac") ? jVarU.s("mic_mac").j() : jVarU.v("ethernet_mac") ? jVarU.s("ethernet_mac").j() : null));
        deviceContextImpl.setDeviceId(Utils.W(jVarU, "deviceId"));
        deviceContextImpl.setHardwareId(Utils.W(jVarU, "hwId"));
        deviceContextImpl.setFirmwareId(Utils.W(jVarU, "fwId"));
        deviceContextImpl.setOemId(Utils.W(jVarU, com.tplinkra.db.android.model.Device.OEM_ID));
        deviceContextImpl.setDeviceAlias(Utils.W(jVarU, "alias"));
        if (jVarU.v("dev_name")) {
            strJ3 = jVarU.s("dev_name").j();
        } else if (jVarU.v("description")) {
            strJ3 = jVarU.s("description").j();
        }
        deviceContextImpl.setRSSI(Utils.U(jVarU, "rssi"));
        deviceContextImpl.setDeviceName(strJ3);
        deviceContextImpl.setIsLocal(Boolean.TRUE);
        deviceContextImpl.setIPAddress(Utils.W(jVar, com.tplinkra.db.android.model.Device.IP_ADDRESS));
        deviceContextImpl.setBoundEmail(Utils.W(jVarU, "cloud_bind_email"));
        deviceContextImpl.setTerminalId(Utils.W(jVarU, "tid"));
        if (jVarU.v("bind_status")) {
            deviceContextImpl.setIsBoundToCloud(Utils.R(jVarU, "bind_status"));
        }
        if (jVarU.v("account_id")) {
            deviceContextImpl.setBoundEmail(Utils.W(jVarU, "account_id"));
        }
        if (jVarU.v("status")) {
            deviceContextImpl.setOnboardingStatus(OnboardingStatus.fromValue(Utils.W(jVarU, "status")));
        }
        if (jVarU.v("obd_src")) {
            deviceContextImpl.setOnboardingSource(OnboardingSource.fromValue(Utils.W(jVarU, "obd_src")));
        }
        if (jVarU.v("rssi")) {
            deviceContextImpl.setRSSI(Utils.U(jVarU, "rssi"));
        }
        if (jVarU.v("dc_state")) {
            deviceContextImpl.setDeviceCheckState(Utils.U(jVarU, "dc_state"));
        }
        if (jVarU.v("max_thr")) {
            deviceContextImpl.setMaxThresholdEnable(Utils.U(jVarU, "max_thr"));
        }
        if (jVarU.v("lnk_on")) {
            deviceContextImpl.setLnkOn(Utils.U(jVarU, "lnk_on"));
        }
        if (jVarU.v(EnumTRVState.TRV_HOLD_ON)) {
            deviceContextImpl.setHoldOn(Utils.U(jVarU, EnumTRVState.TRV_HOLD_ON));
        }
        return deviceContextImpl;
    }

    public static DeviceContextImpl toREDeviceContext(j jVar) {
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        if (!jVar.v("Device Type")) {
            return null;
        }
        deviceContextImpl.setDeviceType(DiscoveryUtils.b(jVar.s("Device Type").j()));
        deviceContextImpl.setModel(DiscoveryUtils.a(jVar.s(ExifInterface.TAG_MODEL).j(), null));
        deviceContextImpl.setDeviceModel(jVar.s(ExifInterface.TAG_MODEL).j());
        deviceContextImpl.setFirmwareId(jVar.s("Firmware Version").j());
        deviceContextImpl.setHardwareVersion(jVar.s("Hardware Version").j());
        deviceContextImpl.setDeviceAlias(jVar.s("Device Name").j());
        deviceContextImpl.setDeviceName(jVar.s("Device Name").j());
        deviceContextImpl.setIPAddress(jVar.s(com.tplinkra.db.android.model.Device.IP_ADDRESS).j());
        return deviceContextImpl;
    }

    public static boolean sanitizeDeviceContext(String str, DeviceContextImpl deviceContextImpl) {
        if (deviceContextImpl == null) {
            return false;
        }
        deviceContextImpl.setModel(DiscoveryUtils.a(deviceContextImpl.getDeviceModel(), deviceContextImpl.getHardwareVersion()));
        deviceContextImpl.setDeviceType(DiscoveryUtils.b(deviceContextImpl.getDeviceType()));
        try {
            DeviceCategory deviceCategoryFromConfig = getDeviceCategoryFromConfig(deviceContextImpl);
            if (deviceCategoryFromConfig == null) {
                deviceCategoryFromConfig = DeviceFactory.resolve(deviceContextImpl.getDeviceType(), deviceContextImpl.getModel()).getDeviceCategory();
            }
            deviceContextImpl.setDeviceCategory(deviceCategoryFromConfig);
            return true;
        } catch (UnknownDeviceException e11) {
            logger.b(str, Utils.A(e11));
            return false;
        } catch (Exception e12) {
            logger.b(str, Utils.A(e12));
            return true;
        }
    }
}
