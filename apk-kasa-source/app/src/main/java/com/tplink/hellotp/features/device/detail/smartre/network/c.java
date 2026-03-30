package com.tplink.hellotp.features.device.detail.smartre.network;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.locationassistant.model.LocationAssistantModel;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.NetworkType;
import com.tplinkra.iot.devices.common.RssiInfo;
import com.tplinkra.iot.devices.common.WirelessBand;
import com.tplinkra.iot.devices.rangeextender.impl.Client;
import com.tplinkra.iot.devices.rangeextender.impl.GetClientsRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetClientsResponse;
import com.tplinkra.iot.devices.rangeextender.impl.GetDownlinkWiFiInfoRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetDownlinkWiFiInfoResponse;
import com.tplinkra.iot.devices.rangeextender.impl.GetUplinkWiFiInfoRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetUplinkWiFiInfoResponse;
import com.tplinkra.iot.devices.rangeextender.impl.GetUplinkWiFiRSSIRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetUplinkWiFiRSSIResponse;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: SmartRENetworkDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.device.detail.smartre.network.b> implements com.tplink.hellotp.features.device.detail.smartre.network.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f14590e = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f14591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f14592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AppManager f14593d;

    /* JADX INFO: compiled from: SmartRENetworkDetailPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                ConcurrentMap concurrentMapK8 = c.this.K8(iOTResponse);
                Iterator it = concurrentMapK8.values().iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    i11 += ((AtomicInteger) it.next()).get();
                }
                RangeExtenderDeviceState rangeExtenderDeviceStateR8 = c.this.R8();
                NetworkType networkType = NetworkType.WIFI2G;
                if (concurrentMapK8.containsKey(networkType) && rangeExtenderDeviceStateR8 != null) {
                    rangeExtenderDeviceStateR8.setClientNum2G(Integer.valueOf(((AtomicInteger) concurrentMapK8.get(networkType)).get()));
                }
                NetworkType networkType2 = NetworkType.WIFI5G;
                if (concurrentMapK8.containsKey(networkType2) && rangeExtenderDeviceStateR8 != null) {
                    rangeExtenderDeviceStateR8.setClientNum5G(Integer.valueOf(((AtomicInteger) concurrentMapK8.get(networkType2)).get()));
                }
                c.this.B8().I9(i11);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f14590e, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().R(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f14590e, "Failed to resolve wireless clients - " + iOTResponse.getMsg());
            if (c.this.C8()) {
                c.this.B8().R(iOTResponse);
            }
        }
    }

    /* JADX INFO: compiled from: SmartRENetworkDetailPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: compiled from: SmartRENetworkDetailPresenter.java */
        class a extends AsyncTask<Void, Void, Void> {
            a() {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                c.this.f14593d.g0();
                return null;
            }
        }

        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            List<AccessPoint> downlinkWifiInfo = ((GetDownlinkWiFiInfoResponse) iOTResponse.getData()).getDownlinkWifiInfo();
            if (downlinkWifiInfo == null) {
                downlinkWifiInfo = Collections.emptyList();
            }
            RangeExtenderDeviceState rangeExtenderDeviceStateR8 = c.this.R8();
            c cVar = c.this;
            WirelessBand wirelessBand = WirelessBand.BAND_2G;
            AccessPoint accessPointP8 = cVar.P8(downlinkWifiInfo, wirelessBand);
            if (accessPointP8 != null) {
                boolean zD = org.apache.commons.lang.b.d(accessPointP8.getEnabled());
                if (rangeExtenderDeviceStateR8 != null) {
                    rangeExtenderDeviceStateR8.setDownlinkSsid2g(accessPointP8.getSsid());
                    rangeExtenderDeviceStateR8.setEnabledDownlink2G(Boolean.valueOf(zD));
                }
                if (c.this.C8()) {
                    c.this.B8().Vg(accessPointP8, wirelessBand);
                }
            }
            c cVar2 = c.this;
            WirelessBand wirelessBand2 = WirelessBand.BAND_5G;
            AccessPoint accessPointP82 = cVar2.P8(downlinkWifiInfo, wirelessBand2);
            if (accessPointP82 != null) {
                boolean zD2 = org.apache.commons.lang.b.d(accessPointP82.getEnabled());
                if (rangeExtenderDeviceStateR8 != null) {
                    rangeExtenderDeviceStateR8.setDownlinkSsid5g(accessPointP82.getSsid());
                    rangeExtenderDeviceStateR8.setEnabledDownlink5G(Boolean.valueOf(zD2));
                }
                if (c.this.C8()) {
                    c.this.B8().Vg(accessPointP82, wirelessBand2);
                }
            }
            new a().execute(null);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f14590e, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().R(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f14590e, "Failed to resolve downlink info clients - " + iOTResponse.getMsg());
            if (c.this.C8()) {
                c.this.B8().R(iOTResponse);
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.smartre.network.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SmartRENetworkDetailPresenter.java */
    class RunnableC0266c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f14597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LocationAssistantModel f14598b;

        /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.smartre.network.c$c$a */
        /* JADX INFO: compiled from: SmartRENetworkDetailPresenter.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.this.C8()) {
                    c.this.B8().Fd(RunnableC0266c.this.f14598b.a());
                }
            }
        }

        RunnableC0266c(CountDownLatch countDownLatch, LocationAssistantModel locationAssistantModel) {
            this.f14597a = countDownLatch;
            this.f14598b = locationAssistantModel;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f14597a.await();
                new Handler(Looper.getMainLooper()).post(new a());
            } catch (InterruptedException e11) {
                r.c(c.f14590e, "Get Status exception", e11);
            }
        }
    }

    /* JADX INFO: compiled from: SmartRENetworkDetailPresenter.java */
    class d extends AsyncTask<Void, Void, Void> {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            c.this.f14593d.g0();
            return null;
        }
    }

    /* JADX INFO: compiled from: SmartRENetworkDetailPresenter.java */
    class e extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LocationAssistantModel f14602c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f14603d;

        e(LocationAssistantModel locationAssistantModel, CountDownLatch countDownLatch) {
            this.f14602c = locationAssistantModel;
            this.f14603d = countDownLatch;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetUplinkWiFiRSSIResponse)) {
                return;
            }
            List<RssiInfo> rssiInfoList = ((GetUplinkWiFiRSSIResponse) iOTResponse.getData()).getRssiInfoList();
            if (rssiInfoList != null) {
                RangeExtenderDeviceState rangeExtenderDeviceStateR8 = c.this.R8();
                for (RssiInfo rssiInfo : rssiInfoList) {
                    if (rssiInfo.getBand().equals(WirelessBand.BAND_2G)) {
                        if (rssiInfo.getRssi() != null) {
                            this.f14602c.m(rssiInfo.getRssi().intValue());
                        }
                        this.f14602c.p(org.apache.commons.lang.b.d(rssiInfo.getConnected()));
                        if (rangeExtenderDeviceStateR8 != null) {
                            rangeExtenderDeviceStateR8.setConnectedUplink2G(Boolean.valueOf(org.apache.commons.lang.b.d(rssiInfo.getConnected())));
                        }
                    } else if (rssiInfo.getBand().equals(WirelessBand.BAND_5G)) {
                        if (rssiInfo.getRssi() != null) {
                            this.f14602c.n(rssiInfo.getRssi().intValue());
                        }
                        this.f14602c.s(org.apache.commons.lang.b.d(rssiInfo.getConnected()));
                        if (rangeExtenderDeviceStateR8 != null) {
                            rangeExtenderDeviceStateR8.setConnectedUplink5G(Boolean.valueOf(org.apache.commons.lang.b.d(rssiInfo.getConnected())));
                        }
                    }
                }
            }
            c.this.V8(rssiInfoList);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f14590e, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().R(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f14590e, "Failed to resolve rssi - " + iOTResponse.getMsg());
            if (c.this.C8()) {
                c.this.B8().R(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            this.f14603d.countDown();
        }
    }

    /* JADX INFO: compiled from: SmartRENetworkDetailPresenter.java */
    class f extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LocationAssistantModel f14605c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f14606d;

        f(LocationAssistantModel locationAssistantModel, CountDownLatch countDownLatch) {
            this.f14605c = locationAssistantModel;
            this.f14606d = countDownLatch;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetUplinkWiFiInfoResponse)) {
                return;
            }
            GetUplinkWiFiInfoResponse getUplinkWiFiInfoResponse = (GetUplinkWiFiInfoResponse) iOTResponse.getData();
            if (getUplinkWiFiInfoResponse.getUplinkWifiInfo() != null) {
                Iterator<AccessPoint> it = getUplinkWiFiInfoResponse.getUplinkWifiInfo().iterator();
                while (it.hasNext()) {
                    c.this.N8(it.next(), this.f14605c);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().R(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f14590e, "Failed to get uplink info - " + iOTResponse.getMsg());
            if (c.this.C8()) {
                c.this.B8().R(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            this.f14606d.countDown();
        }
    }

    public c(DeviceContext deviceContext, zd0.a aVar, AppManager appManager) {
        this.f14591b = deviceContext;
        this.f14592c = aVar;
        this.f14593d = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ConcurrentMap<NetworkType, AtomicInteger> K8(IOTResponse iOTResponse) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        List<Client> clients = ((GetClientsResponse) iOTResponse.getData()).getClients();
        if (clients == null) {
            clients = Collections.emptyList();
        }
        for (Client client : clients) {
            if (!client.getNetworkType().equals(NetworkType.ETHERNET)) {
                concurrentHashMap.putIfAbsent(client.getNetworkType(), new AtomicInteger(0));
                ((AtomicInteger) concurrentHashMap.get(client.getNetworkType())).incrementAndGet();
            }
        }
        return concurrentHashMap;
    }

    private void L8(CountDownLatch countDownLatch, LocationAssistantModel locationAssistantModel) {
        GetUplinkWiFiRSSIRequest getUplinkWiFiRSSIRequest = new GetUplinkWiFiRSSIRequest();
        getUplinkWiFiRSSIRequest.setBand(WirelessBand.BAND_BOTH);
        IOTRequest iOTRequest = new IOTRequest(td0.c.i(this.f14592c, this.f14591b), getUplinkWiFiRSSIRequest);
        AbstractSmartDevice abstractSmartDeviceQ8 = Q8();
        if (abstractSmartDeviceQ8 != null) {
            abstractSmartDeviceQ8.invoke(iOTRequest, new e(locationAssistantModel, countDownLatch));
            return;
        }
        r.b(f14590e, "Failed to resolve device - " + this.f14591b.getDeviceAlias());
    }

    private void M8(CountDownLatch countDownLatch, LocationAssistantModel locationAssistantModel) {
        IOTRequest iOTRequestL = td0.c.l(td0.c.i(this.f14592c, this.f14591b), new GetUplinkWiFiInfoRequest());
        AbstractSmartDevice abstractSmartDeviceQ8 = Q8();
        if (abstractSmartDeviceQ8 != null) {
            abstractSmartDeviceQ8.invoke(iOTRequestL, new f(locationAssistantModel, countDownLatch));
            return;
        }
        r.b(f14590e, "Failed to resolve device - " + this.f14591b.getDeviceAlias());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N8(AccessPoint accessPoint, LocationAssistantModel locationAssistantModel) {
        boolean z11 = !TextUtils.isEmpty(accessPoint.getSsid());
        RangeExtenderDeviceState rangeExtenderDeviceStateR8 = R8();
        if (WirelessBand.BAND_2G.getValue().equalsIgnoreCase(accessPoint.getWirelessBand()) && rangeExtenderDeviceStateR8 != null) {
            locationAssistantModel.o(z11);
            locationAssistantModel.q(accessPoint.getEnabled().booleanValue());
            rangeExtenderDeviceStateR8.setSsid2g(accessPoint.getSsid());
            rangeExtenderDeviceStateR8.setEnabledUplink2G(accessPoint.getEnabled());
            return;
        }
        if (!WirelessBand.BAND_5G.getValue().equalsIgnoreCase(accessPoint.getWirelessBand()) || rangeExtenderDeviceStateR8 == null) {
            return;
        }
        locationAssistantModel.r(z11);
        locationAssistantModel.t(accessPoint.getEnabled().booleanValue());
        rangeExtenderDeviceStateR8.setSsid5g(accessPoint.getSsid());
        rangeExtenderDeviceStateR8.setEnabledUplink5G(accessPoint.getEnabled());
    }

    private AccessPoint O8(RangeExtenderDeviceState rangeExtenderDeviceState, WirelessBand wirelessBand) {
        AccessPoint accessPoint = new AccessPoint();
        if (wirelessBand == WirelessBand.BAND_2G) {
            accessPoint.setSsid(rangeExtenderDeviceState.getDownlinkSsid2g());
            accessPoint.setEnabled(Boolean.valueOf(org.apache.commons.lang.b.d(rangeExtenderDeviceState.getEnabledDownlink2G())));
        } else if (wirelessBand == WirelessBand.BAND_5G) {
            accessPoint.setSsid(rangeExtenderDeviceState.getDownlinkSsid5g());
            accessPoint.setEnabled(Boolean.valueOf(org.apache.commons.lang.b.d(rangeExtenderDeviceState.getEnabledDownlink5G())));
        }
        return accessPoint;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AccessPoint P8(List<AccessPoint> list, WirelessBand wirelessBand) {
        for (AccessPoint accessPoint : list) {
            if (accessPoint.getWirelessBand().equals(wirelessBand.getValue())) {
                return accessPoint;
            }
        }
        return null;
    }

    @Nullable
    private AbstractSmartDevice Q8() {
        try {
            DeviceContext deviceContext = this.f14591b;
            if (deviceContext != null) {
                return (AbstractSmartDevice) DeviceFactory.resolve("IOT.RANGEEXTENDER.SMARTPLUG", td0.c.t(deviceContext.getModel()));
            }
            return null;
        } catch (UnknownDeviceException | ClassCastException e11) {
            r.b(f14590e, Log.getStackTraceString(e11));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public RangeExtenderDeviceState R8() {
        return (RangeExtenderDeviceState) td0.b.k(this.f14591b, RangeExtenderDeviceState.class, "IOT.RANGEEXTENDER.SMARTPLUG");
    }

    private void S8() {
        LocationAssistantModel locationAssistantModelD = LocationAssistantModel.d(R8());
        if (!C8() || locationAssistantModelD == null) {
            return;
        }
        B8().Fd(locationAssistantModelD.a());
    }

    private void T8() {
        RangeExtenderDeviceState rangeExtenderDeviceStateR8 = R8();
        if (rangeExtenderDeviceStateR8 == null || !C8()) {
            return;
        }
        WirelessBand wirelessBand = WirelessBand.BAND_2G;
        B8().Vg(O8(rangeExtenderDeviceStateR8, wirelessBand), wirelessBand);
        WirelessBand wirelessBand2 = WirelessBand.BAND_5G;
        B8().Vg(O8(rangeExtenderDeviceStateR8, wirelessBand2), wirelessBand2);
    }

    private void U8() {
        RangeExtenderDeviceState rangeExtenderDeviceStateR8 = R8();
        int iJ = rangeExtenderDeviceStateR8 != null ? Utils.J(rangeExtenderDeviceStateR8.getClientNum2G(), 0) + Utils.J(rangeExtenderDeviceStateR8.getClientNum5G(), 0) : 0;
        if (C8()) {
            B8().I9(iJ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V8(List<RssiInfo> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        RangeExtenderDeviceState rangeExtenderDeviceStateR8 = R8();
        for (RssiInfo rssiInfo : list) {
            if (rssiInfo.getBand() == WirelessBand.BAND_2G && rangeExtenderDeviceStateR8 != null) {
                rangeExtenderDeviceStateR8.setConnectedUplink2G(Boolean.valueOf(org.apache.commons.lang.b.d(rssiInfo.getConnected())));
                if (rssiInfo.getRssi() != null) {
                    rangeExtenderDeviceStateR8.setRssi2G(Integer.valueOf(rssiInfo.getRssi().intValue()));
                }
            } else if (rssiInfo.getBand() == WirelessBand.BAND_5G && rangeExtenderDeviceStateR8 != null) {
                rangeExtenderDeviceStateR8.setConnectedUplink5G(Boolean.valueOf(org.apache.commons.lang.b.d(rssiInfo.getConnected())));
                if (rssiInfo.getRssi() != null) {
                    rangeExtenderDeviceStateR8.setRssi5G(Integer.valueOf(rssiInfo.getRssi().intValue()));
                }
            }
        }
        new d().execute(null);
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.network.a
    public void Y1() {
        LocationAssistantModel locationAssistantModel = new LocationAssistantModel();
        CountDownLatch countDownLatch = new CountDownLatch(2);
        M8(countDownLatch, locationAssistantModel);
        L8(countDownLatch, locationAssistantModel);
        new Thread(new RunnableC0266c(countDownLatch, locationAssistantModel)).start();
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.network.a
    public void e() {
        U8();
        T8();
        S8();
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.network.a
    public void f7() {
        IOTRequest iOTRequest = new IOTRequest(td0.c.i(this.f14592c, this.f14591b), new GetDownlinkWiFiInfoRequest());
        AbstractSmartDevice abstractSmartDeviceQ8 = Q8();
        if (abstractSmartDeviceQ8 != null) {
            abstractSmartDeviceQ8.invoke(iOTRequest, new b());
            return;
        }
        r.b(f14590e, "Failed to resolve device - " + this.f14591b.getDeviceAlias());
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.network.a
    public void o(DeviceContext deviceContext) {
        this.f14591b = deviceContext;
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.network.a
    public void y0() {
        IOTRequest iOTRequest = new IOTRequest(td0.c.i(this.f14592c, this.f14591b), new GetClientsRequest());
        AbstractSmartDevice abstractSmartDeviceQ8 = Q8();
        if (abstractSmartDeviceQ8 != null) {
            abstractSmartDeviceQ8.invoke(iOTRequest, new a());
            return;
        }
        r.b(f14590e, "Failed to resolve device - " + this.f14591b.getDeviceAlias());
    }
}
