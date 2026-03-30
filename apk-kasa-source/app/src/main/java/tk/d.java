package tk;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.core.util.Pair;
import androidx.work.WorkRequest;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.model.ScanNetwork;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.GetCloudInfoRequest;
import com.tplinkra.iot.devices.common.GetCloudInfoResponse;
import com.tplinkra.iot.devices.common.ResetRequest;
import com.tplinkra.iot.devices.common.ScanType;
import com.tplinkra.iot.devices.common.ScanWiFiRequest;
import com.tplinkra.iot.devices.common.ScanWiFiResponse;
import com.tplinkra.iot.devices.common.WirelessBand;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: PostConnectionTaskExecutor.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f90153c = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zd0.a f90154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f90155b;

    /* JADX INFO: compiled from: PostConnectionTaskExecutor.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f90156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AndroidResponseHandler f90157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.tplink.hellotp.features.onboarding.b f90158c;

        a(DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler, com.tplink.hellotp.features.onboarding.b bVar) {
            this.f90156a = deviceContext;
            this.f90157b = androidResponseHandler;
            this.f90158c = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            IOTResponseStatus status = d.this.k(this.f90156a).getStatus();
            IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
            if (status == iOTResponseStatus) {
                Pair pairM = d.this.m(d.this.f(this.f90156a));
                List list = (List) pairM.first;
                List listJ = d.this.j((List) pairM.second);
                if (listJ.size() > 0) {
                    this.f90157b.handle(listJ.get(0));
                } else {
                    this.f90157b.handle(new IOTResponse(iOTResponseStatus, d.this.l(this.f90158c, this.f90156a, list)));
                }
            }
        }
    }

    /* JADX INFO: compiled from: PostConnectionTaskExecutor.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f90160a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f90160a = iArr;
            try {
                iArr[DeviceType.IP_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public d(ExecutorService executorService, zd0.a aVar) {
        this.f90155b = executorService;
        this.f90154a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public List<pi.a> f(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        IOTContext iOTContextI = td0.c.i(this.f90154a, deviceContext);
        if (td0.b.J(deviceContext)) {
            ((UserContextImpl) iOTContextI.getUserContext()).setEmail("kasa@tp-link.net");
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new pi.a(smartDeviceResolve, i(iOTContextI), false));
        arrayList.add(new pi.a(smartDeviceResolve, g(iOTContextI)));
        return arrayList;
    }

    private IOTRequest g(IOTContext iOTContext) {
        return IOTRequest.builder().withRequest(new GetCloudInfoRequest()).withIotContext(iOTContext).build();
    }

    private IOTRequest h(DeviceContext deviceContext) {
        ResetRequest resetRequest = new ResetRequest();
        resetRequest.setFullReset(Boolean.FALSE);
        return IOTRequest.builder().withRequest(resetRequest).withIotContext(td0.c.i(this.f90154a, deviceContext)).build();
    }

    private IOTRequest i(IOTContext iOTContext) {
        ScanWiFiRequest scanWiFiRequest = new ScanWiFiRequest();
        scanWiFiRequest.setRefresh(Integer.valueOf(p(iOTContext.getDeviceContext()) ? 1 : 0));
        scanWiFiRequest.setScanType(ScanType.FAST);
        if (td0.b.j0(iOTContext.getDeviceContext())) {
            scanWiFiRequest.setBand(WirelessBand.BAND_2G);
        }
        return IOTRequest.builder().withRequest(scanWiFiRequest).withIotContext(iOTContext).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<IOTResponse> j(List<IOTResponse> list) {
        ArrayList arrayList = new ArrayList();
        for (IOTResponse iOTResponse : list) {
            if (!n(iOTResponse)) {
                arrayList.add(iOTResponse);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IOTResponse k(DeviceContext deviceContext) {
        DeviceContext deviceContextM129clone = deviceContext.m129clone();
        IOTResponse iOTResponse = new IOTResponse(IOTResponseStatus.SUCCESS);
        if (!td0.b.c(deviceContext) || !td0.b.B(deviceContext)) {
            return iOTResponse;
        }
        return DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(h(deviceContextM129clone));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.tplink.hellotp.features.onboarding.b l(com.tplink.hellotp.features.onboarding.b bVar, DeviceContext deviceContext, List<IOTResponse> list) {
        ScanNetwork scanNetwork = new ScanNetwork();
        for (IOTResponse iOTResponse : list) {
            if (td0.c.c(iOTResponse, GetCloudInfoResponse.class)) {
                GetCloudInfoResponse getCloudInfoResponse = (GetCloudInfoResponse) iOTResponse.getData();
                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
                deviceContextImpl.setIsBoundToCloud(getCloudInfoResponse.getIsBinded());
                deviceContextImpl.setBoundEmail(getCloudInfoResponse.getUsername() != null ? getCloudInfoResponse.getUsername() : "");
            } else if (td0.c.c(iOTResponse, ScanWiFiResponse.class)) {
                ScanWiFiResponse scanWiFiResponse = (ScanWiFiResponse) iOTResponse.getData();
                List<AccessPoint> accessPoints = scanWiFiResponse.getAccessPoints();
                Boolean wpa3Support = scanWiFiResponse.getWpa3Support();
                scanNetwork.setAccessPointList(accessPoints);
                scanNetwork.setWpa3Support(wpa3Support);
            }
        }
        return new c.b(bVar).p(deviceContext).r(scanNetwork).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    @WorkerThread
    public Pair<List<IOTResponse>, List<IOTResponse>> m(List<pi.a> list) {
        ExecutorCompletionService executorCompletionService = new ExecutorCompletionService(this.f90155b);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = list.size();
        for (pi.a aVar : list) {
            if (aVar.b()) {
                executorCompletionService.submit(aVar);
            } else {
                try {
                    try {
                        IOTResponse iOTResponse = (IOTResponse) executorCompletionService.submit(aVar).get(20000L, TimeUnit.MILLISECONDS);
                        if (iOTResponse.getStatus() == IOTResponseStatus.SUCCESS) {
                            arrayList.add(iOTResponse);
                        } else {
                            arrayList2.add(iOTResponse);
                        }
                    } catch (Throwable th2) {
                        executorCompletionService.poll();
                        throw th2;
                    }
                } catch (Exception e11) {
                    r.c(f90153c, e11.getMessage(), e11);
                }
                executorCompletionService.poll();
                size--;
            }
        }
        while (size > 0) {
            try {
                Future futurePoll = executorCompletionService.poll(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS);
                if (futurePoll != null) {
                    IOTResponse iOTResponse2 = (IOTResponse) futurePoll.get();
                    size--;
                    if (iOTResponse2 == null || iOTResponse2.getStatus() != IOTResponseStatus.SUCCESS) {
                        arrayList2.add(iOTResponse2);
                    } else {
                        arrayList.add(iOTResponse2);
                    }
                }
            } catch (Exception e12) {
                r.c(f90153c, e12.getMessage(), e12);
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    private boolean n(IOTResponse iOTResponse) {
        if (iOTResponse == null || iOTResponse.getRequest() == null || iOTResponse.getRequest().getData() == null) {
            return false;
        }
        String method = iOTResponse.getRequest().getData().getMethod();
        if (!AbstractSmartDevice.scanWiFi.equalsIgnoreCase(method)) {
            return false;
        }
        r.g(f90153c, "isResponseOptional: response from request" + method + " is optional.");
        return true;
    }

    private boolean p(DeviceContext deviceContext) {
        return b.f90160a[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()] == 1;
    }

    public void o(com.tplink.hellotp.features.onboarding.b bVar, DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
        this.f90155b.submit(new a(deviceContext, androidResponseHandler, bVar));
    }
}
