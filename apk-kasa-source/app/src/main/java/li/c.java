package li;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.request.f;
import com.tplink.hellotp.ui.blur.CameraSnapshotBlurImageView;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseHandler;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.GetPreviewSnapshotRequest;
import com.tplinkra.iot.devices.camera.impl.GetPreviewSnapshotResponse;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.network.transport.http.HttpClient;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import o0.k;

/* JADX INFO: compiled from: CameraSnapshotRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f81917f = "c";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Integer f81918g = 10;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Integer f81919h = 30;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Integer f81920i = 1000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f81923c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, li.a> f81922b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScheduledExecutorService f81921a = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, ScheduledFuture> f81924d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HttpClient f81925e = new HttpClient();

    /* JADX INFO: compiled from: CameraSnapshotRepository.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f81926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserContext f81927b;

        a(List list, UserContext userContext) {
            this.f81926a = list;
            this.f81927b = userContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f81926a.iterator();
            while (it.hasNext()) {
                c.this.a((DeviceContext) it.next(), this.f81927b, null);
            }
        }
    }

    /* JADX INFO: compiled from: CameraSnapshotRepository.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f81929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserContext f81930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ li.d f81931c;

        b(List list, UserContext userContext, li.d dVar) {
            this.f81929a = list;
            this.f81930b = userContext;
            this.f81931c = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f81929a.iterator();
            while (it.hasNext()) {
                c.this.a((DeviceContext) it.next(), this.f81930b, this.f81931c);
            }
        }
    }

    /* JADX INFO: renamed from: li.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraSnapshotRepository.java */
    class RunnableC0598c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f81933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UserContext f81934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ li.d f81935c;

        RunnableC0598c(DeviceContext deviceContext, UserContext userContext, li.d dVar) {
            this.f81933a = deviceContext;
            this.f81934b = userContext;
            this.f81935c = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.a(this.f81933a, this.f81934b, this.f81935c);
        }
    }

    /* JADX INFO: compiled from: CameraSnapshotRepository.java */
    class d implements f<Bitmap> {
        d() {
        }

        @Override // com.bumptech.glide.request.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(Bitmap bitmap, Object obj, k<Bitmap> kVar, DataSource dataSource, boolean z11) {
            qb0.a.d(c.f81917f, "onPreResourceReady");
            return false;
        }

        @Override // com.bumptech.glide.request.f
        public boolean j(@Nullable GlideException glideException, Object obj, k<Bitmap> kVar, boolean z11) {
            if (glideException == null) {
                qb0.a.d(c.f81917f, "onPreLoadFailed");
                return false;
            }
            qb0.a.d(c.f81917f, "onPreLoadFailed " + glideException.getMessage());
            return false;
        }
    }

    /* JADX INFO: compiled from: CameraSnapshotRepository.java */
    private class e extends IOTResponseHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f81938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final li.d f81939b;

        public e(String str, li.d dVar) {
            this.f81938a = str;
            this.f81939b = dVar;
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onComplete(IOTResponse iOTResponse) {
            r.e(c.f81917f, "KC GetPreviewSnapshot onComplete: deviceId:" + this.f81938a + "Response: " + Utils.A0(iOTResponse));
            if (iOTResponse.getData() instanceof GetPreviewSnapshotResponse) {
                GetPreviewSnapshotResponse getPreviewSnapshotResponse = (GetPreviewSnapshotResponse) iOTResponse.getData();
                String strK = c.this.k(getPreviewSnapshotResponse);
                Long timeStamp = getPreviewSnapshotResponse.getTimeStamp();
                if (TextUtils.isEmpty(strK)) {
                    return;
                }
                r.e(c.f81917f, "CameraSnapshot onDownload: deviceId:  " + this.f81938a + " imageUrl: " + strK);
                try {
                    Thread.sleep(c.f81920i.intValue());
                    c.this.i(strK, timeStamp, this.f81939b, this.f81938a);
                } catch (InterruptedException e11) {
                    r.b(c.f81917f, e11.getMessage());
                }
            }
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onException(IOTResponse iOTResponse) {
            r.b(c.f81917f, "KC GetPreviewSnapshot onException: " + Utils.A0(iOTResponse));
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onFailed(IOTResponse iOTResponse) {
            li.d dVar;
            r.b(c.f81917f, "KC GetPreviewSnapshot onFailed: " + Utils.A0(iOTResponse));
            if (!c.this.m(iOTResponse) || (dVar = this.f81939b) == null) {
                return;
            }
            dVar.b();
        }
    }

    public c(Context context) {
        this.f81923c = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(DeviceContext deviceContext, UserContext userContext, li.d dVar) {
        IOTRequest iOTRequest = new IOTRequest(new IOTContextImpl(userContext, deviceContext), new GetPreviewSnapshotRequest());
        try {
            SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
            r.e(f81917f, "CameraSnapshot Refresh on : deviceAddress:  " + deviceContext.getDeviceAddress() + " Timestamp: " + new Date());
            smartDeviceResolve.invoke(iOTRequest, new e(deviceContext.getDeviceId(), dVar));
        } catch (UnknownDeviceException unused) {
            r.b(f81917f, "Cannot resolve smart device");
        }
    }

    private long h(String str) {
        try {
            return new SimpleDateFormat("E, dd MMM yyyy HH:mm:ss zzz", Locale.ENGLISH).parse(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(String str, Long l11, li.d dVar, String str2) {
        long jConvert;
        if (l11 == null) {
            this.f81925e.setUrl(str);
            this.f81925e.setRequestMethod(SSLClient.HTTP_GET);
            Map<String, List<String>> headers = this.f81925e.k().getHeaders();
            jConvert = headers.containsKey("Last-Modified") ? h(headers.get("Last-Modified").get(0)) : -1L;
        } else {
            jConvert = TimeUnit.MILLISECONDS.convert(l11.longValue(), TimeUnit.SECONDS);
        }
        r(str2, null, str, jConvert);
        if (dVar != null) {
            r.e(f81917f, "CameraSnapshot show on UI : deviceId:  " + str2 + " Timestamp: " + new Date());
            dVar.a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String k(GetPreviewSnapshotResponse getPreviewSnapshotResponse) {
        String apiServerURL = getPreviewSnapshotResponse.getApiServerURL();
        String path = getPreviewSnapshotResponse.getPath();
        zd0.a aVarS = zd0.a.s(this.f81923c);
        return li.a.a(apiServerURL, path, aVarS.Y(), aVarS.X(), aVarS.K());
    }

    private List<DeviceContext> l(List<DeviceContext> list) {
        ArrayList arrayList = new ArrayList();
        for (DeviceContext deviceContext : list) {
            if (this.f81922b.isEmpty() || !this.f81922b.containsKey(deviceContext.getDeviceId())) {
                arrayList.add(deviceContext);
            } else if (n(j(deviceContext.getDeviceId()))) {
                arrayList.add(deviceContext);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m(IOTResponse iOTResponse) {
        return (iOTResponse == null || iOTResponse.getErrorCode() == null || iOTResponse.getErrorCode().intValue() != -40919) ? false : true;
    }

    private boolean n(li.a aVar) {
        return aVar.c() == null || aVar.d() < 0 || (System.currentTimeMillis() - aVar.d()) / 1000 > ((long) f81918g.intValue());
    }

    private void r(String str, Bitmap bitmap, String str2, long j11) {
        try {
            this.f81922b.put(str, new li.a(bitmap, j11, str2));
            com.bumptech.glide.c.u(this.f81923c).f().R0(str2).n0(new CameraSnapshotBlurImageView.a(str2 + j11)).K0(new d()).j(h.f2864a).U0();
            r.e(f81917f, "CameraSnapshot onSave: deviceId:  " + str + " imageUrl: " + str2);
        } catch (Exception e11) {
            r.c(f81917f, "KC save snapshot exception", e11);
        }
    }

    public li.a j(String str) {
        Map<String, li.a> map;
        if (TextUtils.isEmpty(str) || (map = this.f81922b) == null || !map.containsKey(str)) {
            return null;
        }
        li.a aVar = this.f81922b.get(str);
        if (aVar != null && !TextUtils.isEmpty(aVar.c())) {
            r.e(f81917f, "CameraSnapshot onGet: deviceId:  " + str + " imageUrl: " + aVar.c());
        }
        return aVar;
    }

    public synchronized void o(List<DeviceContext> list, UserContext userContext) {
        List<DeviceContext> listL = l(list);
        if (listL.size() > 0) {
            try {
                this.f81921a.submit(new a(listL, userContext));
            } catch (Exception e11) {
                r.c(f81917f, "KC GetPreviewSnapshot failed", e11);
            }
        }
    }

    public synchronized void p(List<DeviceContext> list, UserContext userContext, li.d dVar) {
        List<DeviceContext> listL = l(list);
        if (listL.size() > 0) {
            try {
                this.f81921a.submit(new b(listL, userContext, dVar));
            } catch (Exception e11) {
                r.c(f81917f, "KC GetPreviewSnapshot failed", e11);
            }
        }
    }

    public void q(DeviceContext deviceContext, UserContext userContext, li.d dVar) {
        try {
            ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = this.f81921a.scheduleAtFixedRate(new RunnableC0598c(deviceContext, userContext, dVar), 0L, f81919h.intValue(), TimeUnit.SECONDS);
            this.f81924d.remove(deviceContext.getDeviceId());
            this.f81924d.put(deviceContext.getDeviceId(), scheduledFutureScheduleAtFixedRate);
        } catch (Exception e11) {
            r.c(f81917f, "KC RefreshSnapshot failed", e11);
        }
    }

    public void s(DeviceContext deviceContext) {
        Map<String, ScheduledFuture> map = this.f81924d;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Map.Entry<String, ScheduledFuture> entry : this.f81924d.entrySet()) {
            if (entry.getKey().equals(deviceContext.getDeviceId())) {
                entry.getValue().cancel(true);
                this.f81924d.remove(deviceContext.getDeviceId());
                return;
            }
        }
    }
}
