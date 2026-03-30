package com.tplink.hellotp.features.cameralist.item;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tplink.hellotp.features.device.detail.camera.CameraDetailActivity;
import com.tplink.hellotp.features.device.detail.camera.offlineoverlay.CameraOfflineView;
import com.tplink.hellotp.features.device.detail.camera.offoverlay.CameraOffOverlayView;
import com.tplink.hellotp.features.device.detail.camera.upgradefirmware.CameraUpgradeFwView;
import com.tplink.hellotp.features.media.snapshotpreview.CameraSnapshotView;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class CameraListItemView extends AbstractMvpLinearLayout<com.tplink.hellotp.features.cameralist.item.b, com.tplink.hellotp.features.cameralist.item.a> implements com.tplink.hellotp.features.cameralist.item.b {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f12261x = "CameraListItemView";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CameraOffOverlayView f12262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CameraOfflineView f12263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f12264g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CameraUpgradeFwView f12265i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CameraSnapshotView f12266k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f12267o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.tplink.hellotp.features.cameralist.a f12268p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f12269q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private com.tplink.hellotp.features.device.devicelist.item.camera.d f12270r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ia.a f12271s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ViewTreeObserver.OnPreDrawListener f12272v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnClickListener f12273w;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CameraListItemView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            int width = CameraListItemView.this.getWidth();
            int i11 = (width * 9) / 16;
            CameraListItemView cameraListItemView = CameraListItemView.this;
            cameraListItemView.W(cameraListItemView.f12266k, width, i11);
            CameraListItemView cameraListItemView2 = CameraListItemView.this;
            cameraListItemView2.W(cameraListItemView2.f12263f, width, i11);
            CameraListItemView cameraListItemView3 = CameraListItemView.this;
            cameraListItemView3.W(cameraListItemView3.f12262e, width, i11);
            CameraListItemView cameraListItemView4 = CameraListItemView.this;
            cameraListItemView4.W(cameraListItemView4.f12265i, width, i11);
            return true;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CameraDetailActivity.Fh((Activity) CameraListItemView.this.getContext(), CameraListItemView.this.f12267o, false, false);
        }
    }

    class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.tplink.hellotp.features.cameralist.a f12279a;

        d(com.tplink.hellotp.features.cameralist.a aVar) {
            this.f12279a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CameraListItemView.this.f12271s.a(this.f12279a.b());
        }
    }

    public CameraListItemView(Context context) {
        super(context);
        this.f12272v = new a();
        this.f12273w = new b();
    }

    private void B(long j11) {
        if (j11 == -1) {
            this.f12269q.setVisibility(4);
            return;
        }
        this.f12269q.setText(this.f12270r.c(j11));
        this.f12269q.setVisibility(0);
    }

    private void N(com.tplink.hellotp.features.cameralist.a aVar, boolean z11) {
        this.f12266k.c(aVar.b().getDeviceId(), z11);
    }

    private void O() {
        this.f12266k.setVisibility(8);
        this.f12263f.setVisibility(8);
        this.f12262e.setVisibility(0);
        this.f12265i.setVisibility(8);
    }

    private void P() {
        this.f12266k.setVisibility(8);
        this.f12263f.setVisibility(0);
        this.f12262e.setVisibility(8);
        this.f12265i.setVisibility(8);
    }

    private void V() {
        this.f12266k.setVisibility(8);
        this.f12263f.setVisibility(8);
        this.f12262e.setVisibility(8);
        this.f12265i.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(View view, int i11, int i12) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i11;
        layoutParams.height = i12;
        view.setLayoutParams(layoutParams);
    }

    private void setCameraFirmwareUpdateView(com.tplink.hellotp.features.cameralist.a aVar) {
        this.f12265i.k(aVar.b());
        this.f12265i.p(aVar.b(), new e(aVar));
    }

    private void setCameraName(com.tplink.hellotp.features.cameralist.a aVar) {
        this.f12264g.setText(aVar.a());
    }

    private void setCameraOffOverlayView(com.tplink.hellotp.features.cameralist.a aVar) {
        this.f12262e.k(aVar.b());
        this.f12262e.setTurnOnButtonClickListener(new c(aVar));
    }

    private void setCameraOfflineView(com.tplink.hellotp.features.cameralist.a aVar) {
        this.f12263f.a(aVar.b());
        this.f12263f.setLearnMoreButtonOnClickListener(new d(aVar));
    }

    private void setCameraSnapshotTimeStamp(com.tplink.hellotp.features.cameralist.a aVar) {
        if (aVar.b() != null) {
            li.a aVarF4 = getPresenter().f4(this.f12267o);
            if (aVarF4 != null) {
                B(aVarF4.d());
            } else {
                this.f12269q.setVisibility(4);
            }
        }
    }

    public void E(com.tplink.hellotp.features.cameralist.a aVar) {
        if (aVar == null || aVar.b() == null) {
            r.g(f12261x, "Unable to bindItem");
            return;
        }
        r.a(f12261x, "bindItem for: " + aVar.b().getDeviceAddress());
        this.f12268p = aVar;
        this.f12267o = aVar.b();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.cameralist.item.a i1() {
        return new com.tplink.hellotp.features.cameralist.item.c(i.u().p().a(), td0.c.o(zd0.a.s(getContext())));
    }

    public void K(com.tplink.hellotp.features.cameralist.a aVar, boolean z11) {
        if (aVar == null) {
            r.g(f12261x, "CameraListItemViewModel is null");
            return;
        }
        setCameraName(aVar);
        setCameraSnapshotTimeStamp(aVar);
        if (aVar.e()) {
            P();
            setCameraOfflineView(aVar);
            return;
        }
        if (aVar.c()) {
            O();
            setCameraOffOverlayView(aVar);
        } else if (aVar.d()) {
            V();
            setCameraFirmwareUpdateView(aVar);
        } else {
            S();
            N(aVar, z11);
            getPresenter().r3(aVar.b());
        }
    }

    public void M() {
        getPresenter().x2();
    }

    public void S() {
        this.f12266k.setVisibility(0);
        this.f12263f.setVisibility(8);
        this.f12262e.setVisibility(8);
        this.f12265i.setVisibility(8);
    }

    @Override // com.tplink.hellotp.features.cameralist.item.b
    public void Tb(DeviceContext deviceContext) {
        this.f12268p.f(deviceContext);
        E(this.f12268p);
        K(this.f12268p, false);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f12266k = (CameraSnapshotView) findViewById(u7.i.camera_list_item_online_view);
        this.f12262e = (CameraOffOverlayView) findViewById(u7.i.camera_list_item_off_view);
        this.f12263f = (CameraOfflineView) findViewById(u7.i.camera_list_item_offline_view);
        this.f12265i = (CameraUpgradeFwView) findViewById(u7.i.camera_list_item_fw_upgrade_view);
        this.f12264g = (TextView) findViewById(u7.i.name);
        this.f12269q = (TextView) findViewById(u7.i.tv_last_activity);
        this.f12270r = new com.tplink.hellotp.features.device.devicelist.item.camera.d(getContext());
        this.f12266k.setOnClickListener(this.f12273w);
        getViewTreeObserver().addOnPreDrawListener(this.f12272v);
    }

    public void setCameraListContainerDelegate(ia.a aVar) {
        this.f12271s = aVar;
    }

    public CameraListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12272v = new a();
        this.f12273w = new b();
    }

    public CameraListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f12272v = new a();
        this.f12273w = new b();
    }

    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.tplink.hellotp.features.cameralist.a f12276a;

        c(com.tplink.hellotp.features.cameralist.a aVar) {
            this.f12276a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CameraListItemView.this.f12262e.p(this.f12276a.b(), new a());
        }

        class a extends AndroidResponseHandler {
            a() {
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                c cVar = c.this;
                CameraListItemView.this.E(cVar.f12276a);
                c cVar2 = c.this;
                CameraListItemView.this.K(cVar2.f12276a, true);
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
            }
        }
    }

    class e extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.tplink.hellotp.features.cameralist.a f12281c;

        e(com.tplink.hellotp.features.cameralist.a aVar) {
            this.f12281c = aVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            CameraListItemView.this.E(this.f12281c);
            CameraListItemView.this.K(this.f12281c, true);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
        }
    }
}
