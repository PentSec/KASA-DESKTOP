package za;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.view.TextureView;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationManagerCompat;
import androidx.lifecycle.Lifecycle;
import bb.j;
import com.tplink.hellotp.util.r;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.factory.ContextFactory;
import ji.o;
import ji.q;
import ji.v;
import za.f;
import za.g;

/* JADX INFO: compiled from: AbstractStreamPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<V extends za.f> extends com.tplink.hellotp.ui.mvp.a<V> implements za.e<V> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f93706w = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected UserContext f93707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f93708c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected ji.a f93711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected DeviceContext f93712g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected zd0.a f93713i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected boolean f93714k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected StreamType f93715o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected za.g f93716p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    protected Lifecycle f93717q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected q f93718r = new d();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected ji.b f93719s = new e();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected v f93720v = new f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected fb.h f93709d = fb.h.k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected o f93710e = o.b();

    /* JADX INFO: renamed from: za.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractStreamPresenter.java */
    class RunnableC0823a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MediaStreamResponse f93721a;

        RunnableC0823a(MediaStreamResponse mediaStreamResponse) {
            this.f93721a = mediaStreamResponse;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.C8()) {
                ((za.f) a.this.B8()).r1(this.f93721a);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractStreamPresenter.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MediaData f93723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f93724b;

        b(MediaData mediaData, boolean z11) {
            this.f93723a = mediaData;
            this.f93724b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaData mediaData;
            if (a.this.C8() && a.this.E8(this.f93723a)) {
                ((za.f) a.this.B8()).ka(this.f93723a);
                ((za.f) a.this.B8()).c5(false);
                return;
            }
            if (a.this.C8() && this.f93723a != null && this.f93724b) {
                ((za.f) a.this.B8()).ka(this.f93723a);
                ((za.f) a.this.B8()).c5(false);
            } else if (a.this.C8() && (mediaData = this.f93723a) != null && mediaData.getStreamType() == StreamType.AUDIO) {
                ((za.f) a.this.B8()).ka(this.f93723a);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractStreamPresenter.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MediaStreamResponse f93726a;

        c(MediaStreamResponse mediaStreamResponse) {
            this.f93726a = mediaStreamResponse;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.C8()) {
                ((za.f) a.this.B8()).B1(this.f93726a);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractStreamPresenter.java */
    class d implements q {

        /* JADX INFO: renamed from: za.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractStreamPresenter.java */
        class RunnableC0824a implements Runnable {
            RunnableC0824a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.this.C8()) {
                    ((za.f) a.this.B8()).c5(true);
                }
            }
        }

        d() {
        }

        @Override // ji.q
        public void B1(MediaStreamResponse mediaStreamResponse) {
            a.this.I8(mediaStreamResponse);
        }

        @Override // ji.q
        public void Yb(MediaData mediaData, boolean z11) {
            a.this.J8(mediaData, z11);
        }

        @Override // ji.q
        public void f9(boolean z11) {
            a.this.L8(new RunnableC0824a());
        }

        @Override // ji.q
        public void r1(MediaStreamResponse mediaStreamResponse) {
            a.this.H8(mediaStreamResponse);
        }
    }

    /* JADX INFO: compiled from: AbstractStreamPresenter.java */
    class e implements ji.b {

        /* JADX INFO: renamed from: za.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractStreamPresenter.java */
        class RunnableC0825a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ byte[] f93731a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f93732b;

            RunnableC0825a(byte[] bArr, long j11) {
                this.f93731a = bArr;
                this.f93732b = j11;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.this.C8()) {
                    ((za.f) a.this.B8()).m0(this.f93731a, this.f93732b);
                }
            }
        }

        e() {
        }

        @Override // ji.b
        public void m0(byte[] bArr, long j11) {
            a.this.L8(new RunnableC0825a(bArr, j11));
        }
    }

    /* JADX INFO: compiled from: AbstractStreamPresenter.java */
    class f implements v {
        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(Uri uri, String str) {
            if (a.this.C8()) {
                ((za.f) a.this.B8()).s1(uri, str);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(long j11) {
            if (a.this.C8()) {
                ((za.f) a.this.B8()).d1(j11);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(int i11, Uri uri, String str) {
            if (a.this.C8()) {
                ((za.f) a.this.B8()).y0(i11, uri, str);
            }
        }

        @Override // ji.v
        public void d1(final long j11) {
            a.this.L8(new Runnable() { // from class: za.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f93742a.e(j11);
                }
            });
        }

        @Override // ji.v
        public void s1(final Uri uri, final String str) {
            a.this.L8(new Runnable() { // from class: za.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f93739a.d(uri, str);
                }
            });
        }

        @Override // ji.v
        public void y0(final int i11, final Uri uri, final String str) {
            a.this.L8(new Runnable() { // from class: za.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f93744a.f(i11, uri, str);
                }
            });
        }
    }

    /* JADX INFO: compiled from: AbstractStreamPresenter.java */
    class g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MediaStreamResponse f93735a;

        g(MediaStreamResponse mediaStreamResponse) {
            this.f93735a = mediaStreamResponse;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((za.f) a.this.B8()).B1(this.f93735a);
        }
    }

    /* JADX INFO: compiled from: AbstractStreamPresenter.java */
    class h implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPStreamingContext f93737a;

        h(TPStreamingContext tPStreamingContext) {
            this.f93737a = tPStreamingContext;
        }

        @Override // za.g.a
        public boolean a() {
            boolean zF8 = a.this.F8();
            if (!zF8) {
                a.this.G8();
                if (a.this.f93712g != null) {
                    j.d().b(a.this.f93712g.getDeviceId());
                }
            }
            return zF8;
        }

        @Override // za.g.a
        public void b() {
            a.this.G8();
            if (a.this.f93712g != null) {
                j.d().b(a.this.f93712g.getDeviceId());
            }
        }

        @Override // za.g.a
        public void c(MediaStreamResponse mediaStreamResponse) {
            a aVar = a.this;
            aVar.f93709d.B(aVar.f93711f.getTpStreamingContext(), a.this.f93711f.getIotContext());
            this.f93737a.e();
            boolean z11 = mediaStreamResponse.getResponseCode() != null && 503 == mediaStreamResponse.getResponseCode().intValue();
            if (!z11 && StreamNetworkType.PROXY_LOCAL == mediaStreamResponse.getStreamNatType()) {
                this.f93737a.setDisableLocalProxy(true);
                a aVar2 = a.this;
                aVar2.f93709d.A(this.f93737a, aVar2.f93711f.getIotContext());
            } else {
                if (z11) {
                    this.f93737a.setDisableLocalConn(true);
                }
                a aVar3 = a.this;
                a.this.f93709d.A(this.f93737a, aVar3.D8(aVar3.f93711f.getIotContext()));
            }
        }
    }

    public a(UserContext userContext, Handler handler, Context context, StreamType streamType, @Nullable Lifecycle lifecycle) {
        this.f93707b = userContext;
        this.f93708c = handler;
        this.f93713i = zd0.a.s(context);
        this.f93715o = streamType;
        this.f93717q = lifecycle;
    }

    @Override // za.e
    public void A4() {
        ji.a aVar = this.f93711f;
        if (aVar != null) {
            aVar.y(StreamType.AUDIO, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public IOTContext D8(IOTContext iOTContext) {
        if (iOTContext == null || iOTContext.getDeviceContext() == null) {
            return iOTContext;
        }
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) iOTContext.getDeviceContext().m129clone();
        deviceContextImpl.setIsLocal(Boolean.FALSE);
        return new IOTContextImpl(iOTContext.getUserContext(), deviceContextImpl);
    }

    protected boolean E8(MediaData mediaData) {
        return (mediaData == null || mediaData.getTimeLeft() == null || mediaData.getTimeLeft().intValue() != 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    public boolean F8() {
        ji.a aVar = this.f93711f;
        if (aVar == null) {
            return false;
        }
        IOTContext iOTContextA = ContextFactory.a(aVar.getIotContext(), false);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetDeviceContextRequest()).withIotContext(iOTContextA).build();
        DeviceContext deviceContext = iOTContextA.getDeviceContext();
        try {
            SmartDevice smartDeviceN = td0.c.n(deviceContext.getDeviceType(), deviceContext.getModel());
            if (smartDeviceN == null) {
                return false;
            }
            IOTResponse iOTResponseInvoke = smartDeviceN.invoke(iOTRequestBuild);
            if (iOTResponseInvoke != null) {
                com.tplink.common.j.b(f93706w, "GetDeviceContextRequest Response error " + iOTResponseInvoke.getErrorCode() + " exception " + iOTResponseInvoke.getException());
            } else {
                com.tplink.common.j.b(f93706w, "GetDeviceContextRequest error: response null");
            }
            boolean zC = td0.c.c(iOTResponseInvoke, GetDeviceContextResponse.class);
            com.tplink.common.j.b(f93706w, "GetDeviceContextRequest checkIfResponseSucceed " + zC);
            return zC;
        } catch (Exception e11) {
            r.c(f93706w, "Failed to resolve device ", e11);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void G8() {
        MediaStreamResponse mediaStreamResponse = new MediaStreamResponse();
        mediaStreamResponse.setResponseCode(Integer.valueOf(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED));
        if (C8()) {
            L8(new g(mediaStreamResponse));
        }
    }

    protected void H8(MediaStreamResponse mediaStreamResponse) {
        L8(new RunnableC0823a(mediaStreamResponse));
    }

    protected void I8(MediaStreamResponse mediaStreamResponse) {
        String str = f93706w;
        r.f(str, "onMediaError, isRunning:" + this.f93714k);
        if (this.f93717q != null) {
            r.f(str, "onMediaError, lifecycle:" + this.f93717q.getCurrentState());
        } else {
            r.f(str, "onMediaError, lifecycle is nil");
        }
        if (this.f93714k) {
            Lifecycle lifecycle = this.f93717q;
            if ((lifecycle == null || !lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) && !this.f93717q.getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                ji.a aVar = this.f93711f;
                if (aVar != null) {
                    this.f93709d.B(aVar.getTpStreamingContext(), this.f93711f.getIotContext());
                }
                this.f93714k = false;
            } else {
                r.f(str, "Restart Streaming");
                K8(mediaStreamResponse);
            }
        }
        L8(new c(mediaStreamResponse));
    }

    protected void J8(MediaData mediaData, boolean z11) {
        za.g gVar = this.f93716p;
        if (gVar != null) {
            gVar.a();
        }
        L8(new b(mediaData, z11));
    }

    protected void K8(MediaStreamResponse mediaStreamResponse) {
        DeviceContext deviceContext;
        if (this.f93711f == null && (deviceContext = this.f93712g) != null) {
            this.f93711f = this.f93710e.c(deviceContext, this.f93715o);
        }
        ji.a aVar = this.f93711f;
        if (aVar == null) {
            MediaStreamResponse mediaStreamResponse2 = new MediaStreamResponse();
            mediaStreamResponse2.setResponseCode(-1);
            I8(mediaStreamResponse2);
        } else {
            TPStreamingContext tpStreamingContext = aVar.getTpStreamingContext();
            if (this.f93716p == null) {
                this.f93716p = new za.g(new h(tpStreamingContext));
            }
            this.f93716p.b(mediaStreamResponse);
        }
    }

    protected void L8(Runnable runnable) {
        this.f93708c.post(runnable);
    }

    protected void M8(ji.a aVar) {
        this.f93710e.d(this.f93712g, this.f93715o, aVar);
    }

    public boolean U6() {
        return false;
    }

    public boolean g3() {
        return false;
    }

    public void k6(TextureView textureView) {
        ji.a aVar = this.f93711f;
        if (aVar != null) {
            this.f93709d.B(aVar.getTpStreamingContext(), this.f93711f.getIotContext());
            this.f93711f.x(textureView);
        }
        ji.a aVar2 = this.f93711f;
        if (aVar2 != null) {
            this.f93710e.d(aVar2.getIotContext().getDeviceContext(), this.f93715o, null);
        }
        this.f93714k = false;
    }

    @Override // za.e
    public void n2(DeviceContext deviceContext, TextureView textureView) {
        this.f93712g = deviceContext;
        if (deviceContext != null) {
            this.f93711f = this.f93710e.c(deviceContext, this.f93715o);
        }
        ji.a aVar = this.f93711f;
        if (aVar == null) {
            r.b(f93706w, "sMediaBox is null for recreateView");
            return;
        }
        aVar.s(this.f93718r);
        this.f93711f.r(this.f93719s);
        this.f93711f.u(this.f93720v);
        this.f93711f.q(textureView);
        this.f93714k = true;
    }

    public void e1() {
    }
}
