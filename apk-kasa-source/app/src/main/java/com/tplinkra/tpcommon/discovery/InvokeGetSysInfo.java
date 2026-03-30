package com.tplinkra.tpcommon.discovery;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.schema.Nullable;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.discovery.DiscoveryContext;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.GetAccountInfoRequest;
import com.tplinkra.iot.authentication.impl.GetAccountInfoResponse;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.device.impl.ListChildDevicesRequest;
import com.tplinkra.iot.device.impl.ListChildDevicesResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import qb0.a;

/* JADX INFO: loaded from: classes7.dex */
public class InvokeGetSysInfo implements Callable<DeviceContext> {
    private static SDKLogger logger = SDKLogger.v(InvokeGetSysInfo.class);
    private DeviceContextImpl deviceContext;
    private DiscoveryAgentConfig discoveryAgentConfig;
    private DiscoveryContext discoveryContext;
    private String requestId;
    private boolean useIOTCloudData = true;
    private UserContext userContext;

    public static final class InvokeGetSysInfoBuilder {
        private DeviceContextImpl deviceContext;
        private DiscoveryAgentConfig discoveryAgentConfig;
        private DiscoveryContext discoveryContext;
        private String requestId;
        private boolean useIOTCloudData;
        private UserContext userContext;

        public static InvokeGetSysInfoBuilder anInvokeGetSysInfo() {
            return new InvokeGetSysInfoBuilder();
        }

        public InvokeGetSysInfo build() {
            InvokeGetSysInfo invokeGetSysInfo = new InvokeGetSysInfo();
            invokeGetSysInfo.setUseIOTCloudData(this.useIOTCloudData);
            if (!Utils.h0(this.requestId)) {
                invokeGetSysInfo.requestId = this.requestId;
            }
            invokeGetSysInfo.discoveryContext = this.discoveryContext;
            invokeGetSysInfo.userContext = this.userContext;
            invokeGetSysInfo.deviceContext = this.deviceContext;
            invokeGetSysInfo.discoveryAgentConfig = this.discoveryAgentConfig;
            return invokeGetSysInfo;
        }

        public InvokeGetSysInfoBuilder deviceContext(DeviceContextImpl deviceContextImpl) {
            this.deviceContext = deviceContextImpl;
            return this;
        }

        public InvokeGetSysInfoBuilder discoveryAgentConfig(DiscoveryAgentConfig discoveryAgentConfig) {
            this.discoveryAgentConfig = discoveryAgentConfig;
            return this;
        }

        public InvokeGetSysInfoBuilder discoveryContext(DiscoveryContext discoveryContext) {
            this.discoveryContext = discoveryContext;
            return this;
        }

        public InvokeGetSysInfoBuilder requestId(String str) {
            this.requestId = str;
            return this;
        }

        public InvokeGetSysInfoBuilder useIOTCloudData(boolean z11) {
            this.useIOTCloudData = z11;
            return this;
        }

        public InvokeGetSysInfoBuilder userContext(UserContext userContext) {
            this.userContext = userContext;
            return this;
        }

        private InvokeGetSysInfoBuilder() {
            this.useIOTCloudData = true;
        }
    }

    private static class InvokeResponse {
        DeviceContextImpl device;
        boolean isInvokeSuccess;

        private InvokeResponse() {
            this.isInvokeSuccess = false;
        }
    }

    public InvokeGetSysInfo() {
        if (Utils.h0(this.requestId)) {
            this.requestId = DiscoveryUtils.c();
        }
    }

    public static InvokeGetSysInfoBuilder builder() {
        return new InvokeGetSysInfoBuilder();
    }

    private InvokeResponse callInvoke() {
        GetDeviceContextResponse getDeviceContextResponse;
        GetSystemInfoResponse getSystemInfoResponse;
        DeviceContextImpl deviceContextImpl;
        SmartDevice smartDeviceResolve = null;
        InvokeResponse invokeResponse = new InvokeResponse();
        try {
            invokeResponse.isInvokeSuccess = false;
            smartDeviceResolve = DeviceFactory.resolve(this.deviceContext.getDeviceType(), this.deviceContext.getModel());
            IOTResponse iOTResponseInvokeGetSysInfo = invokeGetSysInfo(smartDeviceResolve);
            IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
            if (iOTResponseStatus == iOTResponseInvokeGetSysInfo.getStatus() && (getSystemInfoResponse = (GetSystemInfoResponse) iOTResponseInvokeGetSysInfo.getData()) != null && (deviceContextImpl = (DeviceContextImpl) getSystemInfoResponse.getDeviceContext()) != null) {
                invokeResponse.isInvokeSuccess = true;
                invokeResponse.device = deviceContextImpl;
            }
            if (!invokeResponse.isInvokeSuccess && iOTResponseInvokeGetSysInfo.getErrorCode() != null && iOTResponseInvokeGetSysInfo.getErrorCode().equals(-99001)) {
                iOTResponseInvokeGetSysInfo = invokeGetDeviceContext(smartDeviceResolve);
                if (iOTResponseStatus == iOTResponseInvokeGetSysInfo.getStatus() && (getDeviceContextResponse = (GetDeviceContextResponse) iOTResponseInvokeGetSysInfo.getData()) != null && getDeviceContextResponse.getDeviceContext() != null) {
                    invokeResponse.device = (DeviceContextImpl) getDeviceContextResponse.getDeviceContext();
                    invokeResponse.isInvokeSuccess = true;
                }
            }
            if (!invokeResponse.isInvokeSuccess) {
                invokeResponse.device = this.deviceContext;
                logger.b(this.requestId, iOTResponseInvokeGetSysInfo.getMsg());
            }
        } catch (Exception e11) {
            invokeResponse.device = this.deviceContext;
            if (logger.y()) {
                logger.c(this.requestId, Utils.A(e11), e11);
            } else {
                logger.b(this.requestId, Utils.A(e11));
            }
        }
        if (this.deviceContext.isBoundToCloud() != null) {
            invokeResponse.device.setIsBoundToCloud(this.deviceContext.isBoundToCloud());
        }
        if (this.deviceContext.isSameRegion() != null) {
            invokeResponse.device.setIsSameRegion(this.deviceContext.isSameRegion());
        }
        DeviceCategory deviceCategoryFromConfig = TPDiscoveryUtils.getDeviceCategoryFromConfig(invokeResponse.device);
        if (deviceCategoryFromConfig == null && smartDeviceResolve != null) {
            deviceCategoryFromConfig = smartDeviceResolve.getDeviceCategory();
        }
        if (deviceCategoryFromConfig != null) {
            invokeResponse.device.setDeviceCategory(deviceCategoryFromConfig);
        }
        invokeResponse.device.setEnvironment(resolveUserContext().getEnvironment());
        invokeResponse.device.setBoundEmail(resolveUserContext().getEmail());
        invokeResponse.device.setAppServerUrl(this.deviceContext.getAppServerUrl());
        invokeResponse.device.setCloudStatus(this.deviceContext.getCloudStatus());
        return invokeResponse;
    }

    @Nullable
    private DeviceContextImpl findChild(String str, List<DeviceContextImpl> list) {
        for (DeviceContextImpl deviceContextImpl : list) {
            if (str.equalsIgnoreCase(deviceContextImpl.getDeviceId())) {
                return deviceContextImpl;
            }
        }
        return null;
    }

    private IOTResponse<GetAccountInfoResponse> getKasaAccountId() {
        GetAccountInfoRequest getAccountInfoRequest = new GetAccountInfoRequest();
        getAccountInfoRequest.setToken(this.userContext.getAccountToken());
        return ClientFactory.getAuthenticationClient().invoke(IOTRequest.builder().request(getAccountInfoRequest).userContext(this.userContext).build());
    }

    private IOTResponse<GetDeviceContextResponse> invokeGetDeviceContext(SmartDevice smartDevice) {
        return smartDevice.invoke(IOTRequest.builder().withDeviceContext(this.deviceContext).withUserContext(resolveUserContext()).withRequestId(this.requestId).withRequest(new GetDeviceContextRequest()).build());
    }

    private IOTResponse<GetSystemInfoResponse> invokeGetSysInfo(SmartDevice smartDevice) {
        return smartDevice.invoke(IOTRequest.builder().withDeviceContext(this.deviceContext).withUserContext(resolveUserContext()).withRequestId(this.requestId).withRequest(new GetSystemInfoRequest()).build());
    }

    private IOTResponse<ListChildDevicesResponse> invokeListChildDevices(DeviceContext deviceContext) {
        CloudClient deviceClient = ClientFactory.getDeviceClient();
        ListChildDevicesRequest listChildDevicesRequest = new ListChildDevicesRequest();
        ArrayList arrayList = new ArrayList();
        arrayList.add(deviceContext.getDeviceId());
        listChildDevicesRequest.setDeviceIds(arrayList);
        listChildDevicesRequest.setAccountIdNeedToVerify(getKasaAccountId().getData().getAccountId());
        return deviceClient.invoke(IOTRequest.builder().withUserContext(resolveUserContext()).withRequest(listChildDevicesRequest).withRequestId(this.requestId).build());
    }

    private DeviceContext mergeListChildCloudResponse(DeviceContextImpl deviceContextImpl, IOTResponse<ListChildDevicesResponse> iOTResponse) {
        if (!IOTResponseStatus.SUCCESS.equals(iOTResponse.getStatus())) {
            logger.b(this.requestId, iOTResponse.getMsg());
            return deviceContextImpl;
        }
        List<DeviceContextImpl> listing = iOTResponse.getData().getListing();
        if (listing != null) {
            a.f("wwww", "wwww: mergeListChildCloudResponse cloudChildren = " + listing.size());
        } else {
            a.f("wwww", "wwww: mergeListChildCloudResponse cloudChildren = null");
        }
        if (listing != null && !listing.isEmpty()) {
            List<DeviceContext> childDevices = deviceContextImpl.getChildDevices();
            List<DeviceContext> arrayList = new ArrayList<>();
            if (childDevices == null || childDevices.isEmpty()) {
                for (DeviceContextImpl deviceContextImpl2 : listing) {
                    deviceContextImpl2.setParentDeviceContext(deviceContextImpl);
                    arrayList.add(deviceContextImpl2);
                }
            } else {
                for (DeviceContext deviceContext : childDevices) {
                    DeviceContextImpl deviceContextImplFindChild = findChild(deviceContext.getDeviceId(), listing);
                    if (deviceContextImplFindChild != null) {
                        ((DeviceContextImpl) deviceContext).mergeFrom(deviceContextImplFindChild);
                        arrayList.add(deviceContext);
                    }
                }
            }
            deviceContextImpl.setChildDevices(arrayList);
        }
        return deviceContextImpl;
    }

    private Long resolveAccountId() {
        if (resolveUserContext() != null) {
            return resolveUserContext().getAccountId();
        }
        return null;
    }

    private UserContext resolveUserContext() {
        UserContext userContext = this.userContext;
        return userContext != null ? userContext : this.discoveryContext.getUserContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tplinkra.iot.devices.DeviceContext invoke() {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplinkra.tpcommon.discovery.InvokeGetSysInfo.invoke():com.tplinkra.iot.devices.DeviceContext");
    }

    public boolean isUseIOTCloudData() {
        return this.useIOTCloudData;
    }

    public void setUseIOTCloudData(boolean z11) {
        this.useIOTCloudData = z11;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public DeviceContext call() throws Exception {
        return invoke();
    }
}
