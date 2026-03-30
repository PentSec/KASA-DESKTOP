package kk;

import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.UpdateStatus;
import com.tplink.hellotp.ui.mvp.e;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.FirmwareDownloadProgress;

/* JADX INFO: compiled from: PostSetupFirmwareUpdatePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends e<kk.b> implements kk.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f81062r = "c";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f81063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tplink.hellotp.domain.device.common.b f81064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.c f81065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f81066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f81067g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f81069k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CountDownTimer f81070o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private UpdateStatus f81068i = UpdateStatus.NOT_STARTED;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Handler f81071p = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private AndroidResponseHandler f81072q = new b();

    /* JADX INFO: compiled from: PostSetupFirmwareUpdatePresenter.java */
    class a implements com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.b {
        a() {
        }

        @Override // com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.b
        public void a() {
            c.this.f81068i = UpdateStatus.NOT_STARTED;
            if (c.this.C8()) {
                ((kk.b) c.this.B8()).jg();
            }
        }

        @Override // com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.b
        public void b() {
            if (c.this.C8()) {
                ((kk.b) c.this.B8()).La();
            }
        }
    }

    /* JADX INFO: compiled from: PostSetupFirmwareUpdatePresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: compiled from: PostSetupFirmwareUpdatePresenter.java */
        class a extends CountDownTimer {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Long f81075a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(long j11, long j12, Long l11) {
                super(j11, j12);
                this.f81075a = l11;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (c.this.C8()) {
                    ((kk.b) c.this.B8()).ac();
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j11) {
                if (c.this.C8()) {
                    ((kk.b) c.this.B8()).He(((int) (((this.f81075a.longValue() - j11) * 50) / this.f81075a.longValue())) + 50);
                }
            }
        }

        /* JADX INFO: renamed from: kk.c$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PostSetupFirmwareUpdatePresenter.java */
        class RunnableC0582b implements Runnable {

            /* JADX INFO: renamed from: kk.c$b$b$a */
            /* JADX INFO: compiled from: PostSetupFirmwareUpdatePresenter.java */
            class a extends mo.a {
                a(com.tplink.hellotp.util.b bVar) {
                    super(bVar);
                }

                @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
                public void h(IOTResponse iOTResponse) {
                    super.h(iOTResponse);
                    r.a(c.f81062r, "onFinish() - get device context info");
                }
            }

            RunnableC0582b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f81069k != null) {
                    c.this.f81064d.b(c.this.f81069k, true).c(new a(com.tplink.hellotp.util.b.a().j(td0.c.o(c.this.f81063c)).i(Boolean.FALSE).f()));
                }
            }
        }

        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            Long lValueOf = Long.valueOf((((long) Utils.J(c.this.f81066f, 60)) * 1000) + (((long) Utils.J(c.this.f81067g, 30)) * 1000));
            c.this.f81070o = new a(lValueOf.longValue(), 5000L, lValueOf);
            c.this.f81070o.start();
            c.this.f81071p.postDelayed(new RunnableC0582b(), lValueOf.longValue());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            c.this.f81068i = UpdateStatus.FAILED;
            if (!c.this.C8() || iOTResponse.getException() == null || TextUtils.isEmpty(iOTResponse.getException().getMessage())) {
                return;
            }
            ((kk.b) c.this.B8()).a(iOTResponse.getException().getMessage());
            c.this.Q8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            c.this.f81068i = UpdateStatus.FAILED;
            if (!c.this.C8() || iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
                return;
            }
            ((kk.b) c.this.B8()).a(iOTResponse.getMsg());
            c.this.Q8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void i(IOTResponse iOTResponse) {
            super.i(iOTResponse);
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof FirmwareDownloadProgress)) {
                return;
            }
            FirmwareDownloadProgress firmwareDownloadProgress = (FirmwareDownloadProgress) iOTResponse.getData();
            c.this.f81066f = Integer.valueOf(firmwareDownloadProgress.getRebootTime());
            c.this.f81067g = Integer.valueOf(firmwareDownloadProgress.getFlashTime());
            if (c.this.C8()) {
                ((kk.b) c.this.B8()).He(firmwareDownloadProgress.getDownloadProgress().intValue() / 2);
            }
        }
    }

    /* JADX INFO: renamed from: kk.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PostSetupFirmwareUpdatePresenter.java */
    static /* synthetic */ class C0583c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81079a;

        static {
            int[] iArr = new int[UpdateStatus.values().length];
            f81079a = iArr;
            try {
                iArr[UpdateStatus.UPDATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f81079a[UpdateStatus.SUCCEED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f81079a[UpdateStatus.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f81079a[UpdateStatus.NOT_STARTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public c(zd0.a aVar, com.tplink.hellotp.domain.device.common.b bVar) {
        this.f81063c = aVar;
        this.f81064d = bVar;
        bVar.c(this);
        this.f81065e = new com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.c(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q8() {
        UpdateStatus updateStatus = this.f81068i;
        if (updateStatus != null) {
            int i11 = C0583c.f81079a[updateStatus.ordinal()];
            if (i11 == 1) {
                if (C8()) {
                    ((kk.b) B8()).xd();
                }
            } else if (i11 == 2) {
                if (C8()) {
                    ((kk.b) B8()).ac();
                }
            } else if (i11 == 3) {
                if (C8()) {
                    ((kk.b) B8()).kb();
                }
            } else if (i11 == 4 && C8()) {
                ((kk.b) B8()).jg();
            }
        }
    }

    @Override // kk.a
    public void F5(DeviceContext deviceContext) {
        this.f81069k = deviceContext;
        this.f81068i = UpdateStatus.CHECK_NEW_FIRMWARE;
        this.f81065e.g(deviceContext, new a());
    }

    @Override // kk.a
    public void P2() {
        Q8();
    }

    @Override // kk.a
    public void l5(DeviceContext deviceContext, @Nullable AddDeviceViewType addDeviceViewType) {
        this.f81069k = deviceContext;
        if (this.f81068i == UpdateStatus.NOT_STARTED) {
            this.f81068i = UpdateStatus.UPDATING;
            this.f81065e.o(deviceContext, addDeviceViewType, this.f81072q);
        }
    }
}
