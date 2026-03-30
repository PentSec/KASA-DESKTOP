package dl;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.work.WorkRequest;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.AccountSyncRequest;
import com.tplinkra.iot.devices.common.DeleteAllAwayModeScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllTimersRequest;
import com.tplinkra.iot.devices.common.EraseRuntimeStatsRequest;
import com.tplinkra.iot.devices.common.ResetRequest;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.UnbindCloudRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.ResetDimmerSettingsRequest;
import com.tplinkra.iot.devices.light.impl.ErasePowerConsumptionStatsRequest;
import dl.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import vm.f;

/* JADX INFO: compiled from: PreconfiguredDevicePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<dl.c> implements dl.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f74787i = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f74788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ExecutorService f74789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zd0.a f74790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f74791e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f74792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TimeZoneInfo f74793g;

    /* JADX INFO: compiled from: PreconfiguredDevicePresenter.java */
    class a implements a.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f74794a;

        a(List list) {
            this.f74794a = list;
        }

        @Override // dl.a.c
        public void onComplete() {
            d.this.S8(this.f74794a);
        }
    }

    /* JADX INFO: compiled from: PreconfiguredDevicePresenter.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.this.C8()) {
                d.this.B8().a4(true);
            }
        }
    }

    /* JADX INFO: compiled from: PreconfiguredDevicePresenter.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f74797a;

        c(List list) {
            this.f74797a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.R8(this.f74797a);
        }
    }

    /* JADX INFO: renamed from: dl.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PreconfiguredDevicePresenter.java */
    static /* synthetic */ class C0454d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f74799a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f74799a = iArr;
            try {
                iArr[DeviceType.IP_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f74799a[DeviceType.SMART_DIMMER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f74799a[DeviceType.SMART_PLUG_MINI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f74799a[DeviceType.SMART_SWITCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f74799a[DeviceType.SMART_BULB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f74799a[DeviceType.SMART_PLUG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public d(ExecutorService executorService, zd0.a aVar, DeviceContext deviceContext, f fVar, TimeZoneInfo timeZoneInfo) {
        this.f74789c = executorService;
        this.f74788b = deviceContext;
        this.f74790d = aVar;
        this.f74792f = fVar;
        this.f74793g = timeZoneInfo;
    }

    @NonNull
    private List<pi.a> F8(boolean z11) {
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(this.f74788b.getDeviceType(), this.f74788b.getModel());
        IOTContext iOTContextI = td0.c.i(this.f74790d, this.f74788b);
        if (td0.b.J(this.f74788b)) {
            ((UserContextImpl) iOTContextI.getUserContext()).setEmail("kasa@tp-link.net");
        }
        ArrayList arrayList = new ArrayList();
        if (C0454d.f74799a[DeviceType.getDeviceTypeFrom(this.f74788b).ordinal()] == 1) {
            arrayList.add(new pi.a(smartDeviceResolve, Q8(iOTContextI)));
            arrayList.add(new pi.a(smartDeviceResolve, N8(iOTContextI, false)));
        }
        if (!z11) {
            arrayList.add(new pi.a(smartDeviceResolve, Q8(iOTContextI)));
        } else if (td0.b.J(this.f74788b)) {
            arrayList.add(new pi.a(smartDeviceResolve, P8(iOTContextI)));
        }
        return arrayList;
    }

    @NonNull
    private List<pi.a> G8() {
        DeviceContext deviceContext = this.f74788b;
        if (deviceContext == null) {
            return new ArrayList();
        }
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), this.f74788b.getModel());
        IOTContext iOTContextI = td0.c.i(this.f74790d, this.f74788b);
        ArrayList arrayList = new ArrayList();
        switch (C0454d.f74799a[DeviceType.getDeviceTypeFrom(this.f74788b).ordinal()]) {
            case 1:
                arrayList.add(new pi.a(smartDeviceResolve, Q8(iOTContextI)));
                arrayList.add(new pi.a(smartDeviceResolve, N8(iOTContextI, true)));
                return arrayList;
            case 2:
                arrayList.add(new pi.a(smartDeviceResolve, O8(iOTContextI)));
                arrayList.add(new pi.a(smartDeviceResolve, I8(iOTContextI)));
                arrayList.add(new pi.a(smartDeviceResolve, J8(iOTContextI)));
                arrayList.add(new pi.a(smartDeviceResolve, H8(iOTContextI)));
                arrayList.add(new pi.a(smartDeviceResolve, L8(iOTContextI)));
                arrayList.add(new pi.a(smartDeviceResolve, M8(iOTContextI)));
                arrayList.add(new pi.a(smartDeviceResolve, Q8(iOTContextI)));
                return arrayList;
            case 3:
            case 4:
                arrayList.add(new pi.a(smartDeviceResolve, O8(iOTContextI)));
                arrayList.add(new pi.a(smartDeviceResolve, I8(iOTContextI)));
                arrayList.add(new pi.a(smartDeviceResolve, J8(iOTContextI)));
                arrayList.add(new pi.a(smartDeviceResolve, H8(iOTContextI)));
                arrayList.add(new pi.a(smartDeviceResolve, L8(iOTContextI)));
                arrayList.add(new pi.a(smartDeviceResolve, Q8(iOTContextI)));
                if (DeviceRegistry.SmartPlug.KS200M.equals(this.f74788b.getModel())) {
                    arrayList.add(new pi.a(smartDeviceResolve, N8(iOTContextI, false)));
                }
                return arrayList;
            case 5:
                arrayList.add(new pi.a(smartDeviceResolve, N8(iOTContextI, false)));
                arrayList.add(new pi.a(smartDeviceResolve, Q8(iOTContextI)));
                return arrayList;
            case 6:
                if (td0.b.y(this.f74788b)) {
                    arrayList.add(new pi.a(smartDeviceResolve, N8(iOTContextI, false)));
                    arrayList.add(new pi.a(smartDeviceResolve, Q8(iOTContextI)));
                } else {
                    arrayList.add(new pi.a(smartDeviceResolve, O8(iOTContextI)));
                    arrayList.add(new pi.a(smartDeviceResolve, I8(iOTContextI)));
                    arrayList.add(new pi.a(smartDeviceResolve, J8(iOTContextI)));
                    arrayList.add(new pi.a(smartDeviceResolve, H8(iOTContextI)));
                    arrayList.add(new pi.a(smartDeviceResolve, L8(iOTContextI)));
                    arrayList.add(new pi.a(smartDeviceResolve, K8(iOTContextI)));
                    arrayList.add(new pi.a(smartDeviceResolve, Q8(iOTContextI)));
                }
                return arrayList;
            default:
                arrayList.add(new pi.a(smartDeviceResolve, Q8(iOTContextI)));
                arrayList.add(new pi.a(smartDeviceResolve, N8(iOTContextI, false)));
                return arrayList;
        }
    }

    private IOTRequest H8(IOTContext iOTContext) {
        return td0.c.l(iOTContext, new DeleteAllAwayModeScheduledEventsRequest());
    }

    private IOTRequest I8(IOTContext iOTContext) {
        return td0.c.l(iOTContext, new DeleteAllScheduledEventsRequest());
    }

    private IOTRequest J8(IOTContext iOTContext) {
        return td0.c.l(iOTContext, new DeleteAllTimersRequest());
    }

    private IOTRequest K8(IOTContext iOTContext) {
        return td0.c.l(iOTContext, new ErasePowerConsumptionStatsRequest());
    }

    private IOTRequest L8(IOTContext iOTContext) {
        return td0.c.l(iOTContext, new EraseRuntimeStatsRequest());
    }

    private IOTRequest M8(IOTContext iOTContext) {
        return td0.c.l(iOTContext, new ResetDimmerSettingsRequest());
    }

    private IOTRequest N8(IOTContext iOTContext, boolean z11) {
        ResetRequest resetRequest = new ResetRequest();
        resetRequest.setFullReset(Boolean.valueOf(z11));
        resetRequest.setNoReboot(1);
        return td0.c.l(iOTContext, resetRequest);
    }

    private IOTRequest O8(IOTContext iOTContext) {
        SetDeviceAliasRequest setDeviceAliasRequest = new SetDeviceAliasRequest();
        setDeviceAliasRequest.setAlias("");
        return td0.c.l(iOTContext, setDeviceAliasRequest);
    }

    private IOTRequest P8(IOTContext iOTContext) {
        if (iOTContext.getDeviceContext().getKlapVer() != null && iOTContext.getDeviceContext().getKlapVer().intValue() >= 1) {
            AccountSyncRequest accountSyncRequest = new AccountSyncRequest();
            accountSyncRequest.setNewKlap(Boolean.TRUE);
            zp.a aVarG = u10.a.g();
            String strI = ac0.a.i(iOTContext.getUserContext().getEmail());
            if (aVarG != null && aVarG.e() != null && aVarG.e().getCloudUserName() != null) {
                strI = ac0.a.i(aVarG.e().getCloudUserName());
            }
            String strI2 = ac0.a.i(u10.a.j());
            accountSyncRequest.setUsernameSha1(strI);
            if (!TextUtils.a(u10.a.j())) {
                accountSyncRequest.setPasswordSha1(strI2);
                return td0.c.l(iOTContext, accountSyncRequest);
            }
            qb0.a.f(f74787i, "sync account onFailed for password is null...");
        }
        return null;
    }

    private IOTRequest Q8(IOTContext iOTContext) {
        return td0.c.l(iOTContext, new UnbindCloudRequest());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public void R8(List<pi.a> list) {
        ExecutorCompletionService executorCompletionService = new ExecutorCompletionService(this.f74789c);
        list.size();
        Iterator<pi.a> it = list.iterator();
        while (it.hasNext()) {
            executorCompletionService.submit(it.next());
            try {
                executorCompletionService.poll(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS);
            } catch (Exception e11) {
                r.c(f74787i, e11.getMessage(), e11);
            }
        }
        T8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S8(List<pi.a> list) {
        this.f74789c.submit(new c(list));
    }

    private void T8() {
        this.f74791e.post(new b());
    }

    @Override // dl.b
    public void reset() {
        List<pi.a> listG8 = G8();
        if (listG8.isEmpty() && C8()) {
            B8().a4(true);
        } else {
            new dl.a(this.f74790d, this.f74792f, this.f74793g).b(this.f74788b, new a(listG8));
        }
    }

    @Override // dl.b
    public void z1(boolean z11) {
        List<pi.a> listF8 = F8(z11);
        if (listF8.isEmpty() && C8()) {
            B8().a4(true);
        } else {
            S8(listF8);
        }
    }
}
