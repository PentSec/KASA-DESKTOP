package com.tplinkra.tpcommon.discovery;

import com.google.gson.j;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.discovery.DiscoveryAgentFactory;
import com.tplinkra.discovery.DiscoveryContext;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseHandler;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.Device;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugSystemInfoResponse;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.kasadevicecapability.KasaDeviceRegistry;
import com.tplinkra.network.protocol.SSLUtils;
import com.tplinkra.tpcommon.discovery.tdp.TDPIoTDevice;
import com.tplinkra.tpcommon.discovery.tdp.TDPParams;
import com.tplinkra.tpcommon.tpclient.klap.HandShakerClient;
import com.tplinkra.tpcommon.tpclient.klap.KLAPSessionManager;
import com.tplinkra.tplink.appserver.AppServer;
import com.tplinkra.tplink.appserver.AppServerFactory;
import com.tplinkra.tplink.appserver.impl.GetDeviceListRequest;
import com.tplinkra.tplink.appserver.impl.GetDeviceListResponse;
import df0.g;
import df0.l;
import df0.n;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import ze0.q;
import ze0.t;
import zp.a;

/* JADX INFO: loaded from: classes7.dex */
public class TPDeviceDiscovery {
    private static SDKLogger logger = SDKLogger.v(TPDeviceDiscovery.class);
    private static int POOL_SIZE = 5;
    private static ExecutorService executorService = ExecutorFactory.d("discovery.cloud", 5);
    private int executionTimeout = 20000;
    private boolean isTdpScanning = false;
    private TPDeviceUDPBroadcastClient udpClient = new TPDeviceUDPBroadcastClient(DiscoveryUtils.c());
    private TDPClient tdpClient = new TDPClient(DiscoveryUtils.c());

    /* JADX INFO: Access modifiers changed from: private */
    public boolean deviceLocalDiscoveryDisabled(DiscoveryContext discoveryContext, DeviceContext deviceContext) {
        if (discoveryContext != null && deviceContext != null && !TextUtils.a(deviceContext.getDeviceType()) && Utils.O(discoveryContext.getDisableRequestedDeviceLocalDiscovery(), false)) {
            Iterator<String> it = DiscoveryAgentFactory.getDisabledLocalDiscoveryDeviceTypes().iterator();
            while (it.hasNext()) {
                if (deviceContext.getDeviceType().equals(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getTdpDeviceSysInfo(String str, final TDPIoTDevice tDPIoTDevice, final DiscoveryContext discoveryContext, final DiscoveryAgentConfig discoveryAgentConfig) {
        if (tDPIoTDevice == null || discoveryContext == null || discoveryAgentConfig == null) {
            return;
        }
        String deviceType = tDPIoTDevice.getDeviceType();
        String deviceModel = tDPIoTDevice.getDeviceModel();
        if (deviceType != null) {
            deviceType = DiscoveryUtils.b(deviceType);
        }
        if (deviceModel != null) {
            deviceModel = DiscoveryUtils.a(deviceModel, tDPIoTDevice.getHardwareVersion());
        }
        if (deviceType == null) {
            return;
        }
        try {
            String owner = tDPIoTDevice.getOwner();
            String email = discoveryContext.getUserContext() == null ? null : discoveryContext.getUserContext().getEmail();
            a aVarG = u10.a.g();
            if (email == null && aVarG != null && aVarG.e() != null && aVarG.e().getCloudUserName() != null) {
                email = aVarG.e().getCloudUserName();
            }
            String strJ = u10.a.j();
            boolean zA = TextUtils.a(owner);
            boolean zA2 = TextUtils.a(email);
            if (zA || zA2 || owner.equalsIgnoreCase(Utils.Y(email))) {
                if (zA) {
                    email = "kasa@tp-link.net";
                    strJ = "kasaSetup";
                }
                UserContextImpl userContextImplBuild = UserContextImpl.builder().email(email).password(strJ).build();
                DeviceContextImpl iPAddress = DeviceContextImpl.builder().deviceId(tDPIoTDevice.getDeviceId()).build().setIPAddress(tDPIoTDevice.getIp());
                Boolean bool = Boolean.TRUE;
                DeviceContextImpl model = iPAddress.setIsLocal(bool).setKlap(bool).setKlapVer(tDPIoTDevice.getKlapVersion()).setANS(Boolean.valueOf(tDPIoTDevice.getANS())).setDeviceType(deviceType).setModel(deviceModel);
                if (new HandShakerClient(new IOTRequest(new IOTContextImpl(userContextImplBuild, model)), model.getDeviceId(), tDPIoTDevice.getKlapVersion(), model.getANS()).l()) {
                    final IOTRequest iOTRequestBuild = IOTRequest.builder().deviceContext(model).userContext(userContextImplBuild).request(new GetSystemInfoRequest()).build();
                    final SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceType, deviceModel);
                    if (smartDeviceResolve != null) {
                        smartDeviceResolve.invoke(iOTRequestBuild, new IOTResponseHandler() { // from class: com.tplinkra.tpcommon.discovery.TPDeviceDiscovery.6
                            @Override // com.tplinkra.iot.IOTResponseHandler
                            public void onComplete(IOTResponse iOTResponse) {
                                DeviceContextImpl deviceContextImpl;
                                TPDeviceDiscovery.logger.info("getSystemInfo tab: onComplete");
                                new DeviceContextImpl();
                                if ("IOT.SMARTPLUGSWITCH".equals(smartDeviceResolve.getDeviceType())) {
                                    deviceContextImpl = (DeviceContextImpl) ((SmartPlugSystemInfoResponse) iOTResponse.getData()).getDeviceContext();
                                    qb0.a.d("klap_accept", "isSmartPlugSystemInfoResponse, deviceContext: " + deviceContextImpl.getChildDevices());
                                } else {
                                    deviceContextImpl = (DeviceContextImpl) ((GetSystemInfoResponse) iOTResponse.getData()).getDeviceContext();
                                }
                                Device deviceA = Configuration.getConfig().getFactory().getDevices().a(deviceContextImpl.getDeviceType(), deviceContextImpl.getModel());
                                if (deviceA == null || Utils.h0(deviceA.getDeviceCategory())) {
                                    deviceContextImpl.setDeviceCategory(smartDeviceResolve.getDeviceCategory());
                                } else {
                                    deviceContextImpl.setDeviceCategory(DeviceCategory.fromValue(deviceA.getDeviceCategory()));
                                }
                                Boolean bool2 = Boolean.TRUE;
                                deviceContextImpl.setIsLocal(bool2);
                                deviceContextImpl.setLocalTTL(discoveryAgentConfig.getLocalTTL());
                                deviceContextImpl.setIPAddress(tDPIoTDevice.getIp());
                                deviceContextImpl.setKlap(bool2);
                                deviceContextImpl.setKlapVer(tDPIoTDevice.getKlapVersion());
                                deviceContextImpl.setANS(Boolean.valueOf(tDPIoTDevice.getANS()));
                                if (discoveryContext.getDeviceCollector() != null) {
                                    if (DiscoveryAgentFactory.shouldAddDiscoveredIPAddressToHostnameVerifier()) {
                                        SSLUtils.b(tDPIoTDevice.getIp());
                                    }
                                    if (TPDeviceDiscovery.this.deviceLocalDiscoveryDisabled(discoveryContext, deviceContextImpl)) {
                                        return;
                                    }
                                    List<DeviceContext> childDevices = deviceContextImpl.getChildDevices();
                                    if (childDevices != null && !childDevices.isEmpty()) {
                                        deviceContextImpl.setIsParent(bool2);
                                        Iterator<DeviceContext> it = childDevices.iterator();
                                        while (it.hasNext()) {
                                            DeviceContextImpl deviceContextImpl2 = (DeviceContextImpl) it.next();
                                            deviceContextImpl2.setDeviceCategory(smartDeviceResolve.getDeviceCategory());
                                            Boolean bool3 = Boolean.TRUE;
                                            deviceContextImpl2.setIsLocal(bool3);
                                            deviceContextImpl2.setLocalTTL(discoveryAgentConfig.getLocalTTL());
                                            deviceContextImpl2.setIPAddress(tDPIoTDevice.getIp());
                                            deviceContextImpl2.setKlap(bool3);
                                            deviceContextImpl2.setKlapVer(tDPIoTDevice.getKlapVersion());
                                            deviceContextImpl2.setANS(Boolean.valueOf(tDPIoTDevice.getANS()));
                                        }
                                    }
                                    discoveryContext.getDeviceCollector().f(deviceContextImpl);
                                }
                            }

                            @Override // com.tplinkra.iot.IOTResponseHandler
                            public void onException(IOTResponse iOTResponse) {
                                TPDeviceDiscovery.logger.m("getSystemInfo tab: onException");
                            }

                            @Override // com.tplinkra.iot.IOTResponseHandler
                            public void onFailed(IOTResponse iOTResponse) {
                                TPDeviceDiscovery.logger.m("getSystemInfo tab: onFailed");
                                if (iOTResponse.getErrorCode().intValue() == 403) {
                                    KLAPSessionManager.INSTANCE.removeSessionInfoByDeviceId(iOTRequestBuild.getIotContext().getDeviceContext().getDeviceId());
                                }
                            }
                        });
                    }
                }
            }
        } catch (Exception e11) {
            logger.d(str, e11);
        }
    }

    public void broadcastDiscovery(String str, DiscoveryContext discoveryContext, DiscoveryAgentConfig discoveryAgentConfig, byte[] bArr, int i11, String str2, int i12, boolean z11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                this.udpClient.open();
                this.udpClient.broadcast(bArr, i11, str2);
                logger.e(str, "broadcast discovery: " + discoveryAgentConfig.getKey());
                while (true) {
                    byte[] bArrReceive = this.udpClient.receive(500);
                    if (bArrReceive != null && bArrReceive.length > 0) {
                        j jVarS0 = z11 ? TPDiscoveryUtils.parse(bArrReceive) : Utils.s0(new String(bArrReceive).replaceAll("\t|\n", ""));
                        jVarS0.r(com.tplinkra.db.android.model.Device.IP_ADDRESS, this.udpClient.getPeerIp());
                        String deviceType = TPDiscoveryUtils.parseDeviceType(jVarS0);
                        String model = TPDiscoveryUtils.parseModel(jVarS0);
                        String hardwareVersion = TPDiscoveryUtils.parseHardwareVersion(jVarS0);
                        if (deviceType != null) {
                            deviceType = DiscoveryUtils.b(deviceType);
                        }
                        if (model != null) {
                            model = DiscoveryUtils.a(model, hardwareVersion);
                        }
                        if (deviceType != null) {
                            try {
                                SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceType, model);
                                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) smartDeviceResolve.getDeviceContext(jVarS0.toString());
                                Device deviceA = Configuration.getConfig().getFactory().getDevices().a(deviceContextImpl.getDeviceType(), deviceContextImpl.getModel());
                                if (deviceA == null || Utils.h0(deviceA.getDeviceCategory())) {
                                    deviceContextImpl.setDeviceCategory(smartDeviceResolve.getDeviceCategory());
                                } else {
                                    deviceContextImpl.setDeviceCategory(DeviceCategory.fromValue(deviceA.getDeviceCategory()));
                                }
                                Boolean bool = Boolean.TRUE;
                                deviceContextImpl.setIsLocal(bool);
                                deviceContextImpl.setLocalTTL(discoveryAgentConfig.getLocalTTL());
                                deviceContextImpl.setIPAddress(this.udpClient.getPeerIp());
                                if (discoveryContext.getDeviceCollector() != null) {
                                    if (DiscoveryAgentFactory.shouldAddDiscoveredIPAddressToHostnameVerifier()) {
                                        SSLUtils.b(this.udpClient.getPeerIp());
                                    }
                                    if (!deviceLocalDiscoveryDisabled(discoveryContext, deviceContextImpl)) {
                                        if (deviceContextImpl.getLnkOn() != null && deviceContextImpl.getLnkOn().intValue() == 1) {
                                            return;
                                        }
                                        List<DeviceContext> childDevices = deviceContextImpl.getChildDevices();
                                        if (childDevices != null && !childDevices.isEmpty()) {
                                            deviceContextImpl.setIsParent(bool);
                                            Iterator<DeviceContext> it = childDevices.iterator();
                                            while (it.hasNext()) {
                                                DeviceContextImpl deviceContextImpl2 = (DeviceContextImpl) it.next();
                                                deviceContextImpl2.setDeviceCategory(smartDeviceResolve.getDeviceCategory());
                                                deviceContextImpl2.setIsLocal(Boolean.TRUE);
                                                deviceContextImpl2.setLocalTTL(discoveryAgentConfig.getLocalTTL());
                                                deviceContextImpl2.setIPAddress(this.udpClient.getPeerIp());
                                                discoveryContext.getDeviceCollector().f(deviceContextImpl2);
                                            }
                                        }
                                        discoveryContext.getDeviceCollector().f(deviceContextImpl);
                                    }
                                }
                            } catch (UnknownDeviceException e11) {
                                logger.d(str, e11);
                            }
                        }
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (bArrReceive == null && jCurrentTimeMillis2 >= (((long) i12) + jCurrentTimeMillis) - 1) {
                        break;
                    }
                }
            } catch (Exception e12) {
                logger.d(str, e12);
            }
            this.udpClient.close();
            long jCurrentTimeMillis3 = (jCurrentTimeMillis + ((long) i12)) - System.currentTimeMillis();
            if (jCurrentTimeMillis3 > 0) {
                try {
                    logger.info("sleeping for: " + jCurrentTimeMillis3);
                    Thread.sleep(jCurrentTimeMillis3);
                } catch (InterruptedException e13) {
                    logger.d(str, e13);
                }
            }
        } finally {
            this.udpClient.close();
        }
    }

    public void discoverCloud(String str, DiscoveryContext discoveryContext, DiscoveryAgentConfig discoveryAgentConfig) {
        List<UserContext> arrayList;
        logger.e(str, "cloud discovery: " + discoveryAgentConfig.getKey());
        AppServer appServerFactory = AppServerFactory.getInstance();
        if (discoveryContext.getUserContextProvider() != null) {
            arrayList = discoveryContext.getUserContextProvider().b();
        } else {
            arrayList = new ArrayList<>();
            arrayList.add(discoveryContext.getUserContext());
        }
        for (UserContext userContext : arrayList) {
            GetDeviceListRequest getDeviceListRequest = new GetDeviceListRequest();
            getDeviceListRequest.setAppServerUrl(userContext.getAppServerUrl());
            IOTResponse<GetDeviceListResponse> deviceList = appServerFactory.getDeviceList(IOTRequest.builder().withRequest(getDeviceListRequest).withAccountToken(userContext.getAccountToken()).withRequestId(str).build());
            if (deviceList.getStatus() != IOTResponseStatus.SUCCESS) {
                discoveryContext.getDeviceCollector().d(discoveryContext.getDiscoveryKey(), discoveryContext.getDiscoveryType());
            } else {
                GetDeviceListResponse data = deviceList.getData();
                if (data != null && data.getListing() != null) {
                    List<DeviceContextImpl> listing = data.getListing();
                    ExecutorCompletionService executorCompletionService = new ExecutorCompletionService(executorService);
                    int size = listing.size();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<DeviceContextImpl> it = listing.iterator();
                    while (it.hasNext()) {
                        executorCompletionService.submit(InvokeGetSysInfo.builder().userContext(userContext).deviceContext(it.next()).discoveryContext(discoveryContext).discoveryAgentConfig(discoveryAgentConfig).build());
                    }
                    while (size > 0) {
                        try {
                            Future futurePoll = executorCompletionService.poll(this.executionTimeout, TimeUnit.MILLISECONDS);
                            if (futurePoll != null) {
                                DeviceContext deviceContext = (DeviceContext) futurePoll.get();
                                size--;
                                if (deviceContext != null) {
                                    arrayList2.add(deviceContext);
                                    List<DeviceContext> childDevices = deviceContext.getChildDevices();
                                    if (childDevices != null && !childDevices.isEmpty()) {
                                        ((DeviceContextImpl) deviceContext).setIsParent(Boolean.TRUE);
                                        for (DeviceContext deviceContext2 : childDevices) {
                                            ((DeviceContextImpl) deviceContext2).setBoundEmail(userContext.getEmail());
                                            ((DeviceContextImpl) deviceContext2).setEnvironment(userContext.getEnvironment());
                                            arrayList2.add(deviceContext2);
                                            discoveryContext.getDeviceCollector().f(deviceContext2);
                                        }
                                    }
                                }
                            }
                        } catch (Exception e11) {
                            logger.d(str, e11);
                        }
                    }
                    for (DeviceContextImpl deviceContextImpl : listing) {
                        if (!arrayList2.contains(deviceContextImpl) && (TPDiscoveryUtils.sanitizeDeviceContext(str, deviceContextImpl, discoveryAgentConfig, false) || Utils.O(Boolean.valueOf(DeviceFactory.discoverUnknownDevices()), true))) {
                            deviceContextImpl.setBoundEmail(userContext.getEmail());
                            deviceContextImpl.setEnvironment(userContext.getEnvironment());
                            discoveryContext.getDeviceCollector().f(deviceContextImpl);
                            arrayList2.add(deviceContextImpl);
                        }
                    }
                    if (arrayList2.size() > 0) {
                        discoveryContext.getDeviceCollector().b(arrayList2, discoveryContext.getDiscoveryKey(), discoveryContext.getDiscoveryType());
                    }
                }
            }
        }
    }

    public void tdpBroadcastDiscovery(final String str, final DiscoveryContext discoveryContext, final DiscoveryAgentConfig discoveryAgentConfig) {
        if (this.isTdpScanning) {
            return;
        }
        this.tdpClient.startTDPBroadcast(new TDPParams((byte) 2, TDPIoTDevice.class, "255.255.255.255", 2, 300, 1800)).p(new ArrayList()).t0(new ArrayList()).X0(1).H(new g<b>() { // from class: com.tplinkra.tpcommon.discovery.TPDeviceDiscovery.5
            @Override // df0.g
            public void accept(b bVar) {
                TPDeviceDiscovery.this.isTdpScanning = true;
            }
        }).P(new l<List<TDPIoTDevice>, t<TDPIoTDevice>>() { // from class: com.tplinkra.tpcommon.discovery.TPDeviceDiscovery.4
            @Override // df0.l
            public t<TDPIoTDevice> apply(List<TDPIoTDevice> list) {
                return q.a0(list);
            }
        }).N(new n<TDPIoTDevice>() { // from class: com.tplinkra.tpcommon.discovery.TPDeviceDiscovery.3
            @Override // df0.n
            public boolean test(TDPIoTDevice tDPIoTDevice) throws Exception {
                qb0.a.f("klap_test", "TDPIoTDevice:\n" + xc0.b.k(tDPIoTDevice));
                DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
                deviceContextImpl.setModel(tDPIoTDevice.getDeviceModel());
                deviceContextImpl.setHardwareVersion(tDPIoTDevice.getHardwareVersion());
                deviceContextImpl.setDeviceType(tDPIoTDevice.getDeviceType());
                return KasaDeviceRegistry.e(deviceContextImpl);
            }
        }).G(new g<TDPIoTDevice>() { // from class: com.tplinkra.tpcommon.discovery.TPDeviceDiscovery.2
            @Override // df0.g
            public void accept(TDPIoTDevice tDPIoTDevice) {
                qb0.a.f("klap_discover", "TDPIoTDevice:\n" + xc0.b.k(tDPIoTDevice));
                TPDeviceDiscovery.this.getTdpDeviceSysInfo(str, tDPIoTDevice, discoveryContext, discoveryAgentConfig);
            }
        }).A(new df0.a() { // from class: com.tplinkra.tpcommon.discovery.TPDeviceDiscovery.1
            @Override // df0.a
            public void run() {
                TPDeviceDiscovery.this.isTdpScanning = false;
            }
        }).L0();
    }
}
