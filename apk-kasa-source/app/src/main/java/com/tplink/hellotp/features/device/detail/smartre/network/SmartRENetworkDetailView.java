package com.tplink.hellotp.features.device.detail.smartre.network;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.dialogfragment.REDisconnectedFromRouterDialogFragment;
import com.tplink.hellotp.features.clientlist.ClientListActivity;
import com.tplink.hellotp.features.locationassistant.IOTLocationAssistantActivity;
import com.tplink.hellotp.features.locationassistant.model.LocationAssistantEnum;
import com.tplink.hellotp.features.networkdetail.SmartReNetworkDetailsActivity;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.WirelessBand;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SmartRENetworkDetailView extends AbstractMvpLinearLayout<com.tplink.hellotp.features.device.detail.smartre.network.b, com.tplink.hellotp.features.device.detail.smartre.network.a> implements com.tplink.hellotp.features.device.detail.smartre.network.b {
    private View.OnClickListener A;
    private View.OnClickListener B;
    private View.OnClickListener H;
    private View.OnClickListener I;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f14568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f14569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f14570g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f14571i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f14572k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f14573o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f14574p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f14575q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f14576r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private DeviceContext f14577s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f14578v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f14579w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f14580x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private id.a f14581y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private AppCompatActivity f14582z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartRENetworkDetailView.this.w();
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ REDisconnectedFromRouterDialogFragment f14584a;

        b(REDisconnectedFromRouterDialogFragment rEDisconnectedFromRouterDialogFragment) {
            this.f14584a = rEDisconnectedFromRouterDialogFragment;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f14584a.dismiss();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Context context = SmartRENetworkDetailView.this.getContext();
            if (context != null) {
                context.startActivity(IOTLocationAssistantActivity.ph(context, (DeviceContextImpl) SmartRENetworkDetailView.this.f14577s));
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ClientListActivity.qh(SmartRENetworkDetailView.this.getContext(), SmartRENetworkDetailView.this.f14577s);
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartReNetworkDetailsActivity.sh(SmartRENetworkDetailView.this.getContext(), SmartRENetworkDetailView.this.f14577s);
        }
    }

    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14589a;

        static {
            int[] iArr = new int[LocationAssistantEnum.values().length];
            f14589a = iArr;
            try {
                iArr[LocationAssistantEnum.TOO_CLOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14589a[LocationAssistantEnum.TOO_FAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14589a[LocationAssistantEnum.NOT_CONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SmartRENetworkDetailView(Context context) {
        super(context);
        this.A = new a();
        this.B = new c();
        this.H = new d();
        this.I = new e();
    }

    private void set2GDownlinkView(AccessPoint accessPoint) {
        String ssid = accessPoint != null ? accessPoint.getSsid() : "";
        boolean z11 = accessPoint != null && org.apache.commons.lang.b.d(accessPoint.getEnabled());
        if (TextUtils.isEmpty(ssid)) {
            x(false, WirelessBand.BAND_2G);
        } else {
            this.f14579w.setText(ssid);
            x(z11, WirelessBand.BAND_2G);
        }
    }

    private void set5GDownlinkView(AccessPoint accessPoint) {
        String ssid = accessPoint != null ? accessPoint.getSsid() : "";
        boolean z11 = accessPoint != null && org.apache.commons.lang.b.d(accessPoint.getEnabled());
        if (TextUtils.isEmpty(ssid)) {
            x(false, WirelessBand.BAND_5G);
        } else {
            this.f14580x.setText(ssid);
            x(z11, WirelessBand.BAND_5G);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        REDisconnectedFromRouterDialogFragment rEDisconnectedFromRouterDialogFragment = new REDisconnectedFromRouterDialogFragment();
        rEDisconnectedFromRouterDialogFragment.Pc(new b(rEDisconnectedFromRouterDialogFragment));
        try {
            rEDisconnectedFromRouterDialogFragment.show(this.f14582z.getSupportFragmentManager(), "TAG_RE_DISCONNECTED_DIALOG_FRAGMENT");
        } catch (IllegalStateException e11) {
            r.g("TAG_RE_DISCONNECTED_DIALOG_FRAGMENT", Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.network.b
    public void Fd(LocationAssistantEnum locationAssistantEnum) {
        int i11 = f.f14589a[locationAssistantEnum.ordinal()];
        if (i11 == 1) {
            this.f14568e.setVisibility(4);
            return;
        }
        if (i11 == 2) {
            this.f14568e.setVisibility(0);
            this.f14569f.setVisibility(4);
            this.f14570g.setVisibility(0);
        } else {
            if (i11 != 3) {
                this.f14568e.setVisibility(4);
                return;
            }
            this.f14568e.setVisibility(0);
            this.f14569f.setVisibility(0);
            this.f14570g.setVisibility(4);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.network.b
    public void I9(int i11) {
        this.f14578v.setText(String.valueOf(i11));
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.network.b
    public void R(IOTResponse iOTResponse) {
        id.a aVar = this.f14581y;
        if (aVar != null) {
            aVar.a(iOTResponse);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.network.b
    public void Vg(AccessPoint accessPoint, WirelessBand wirelessBand) {
        if (wirelessBand == WirelessBand.BAND_2G) {
            set2GDownlinkView(accessPoint);
        } else if (wirelessBand == WirelessBand.BAND_5G) {
            set5GDownlinkView(accessPoint);
        }
    }

    public void X() {
        if (getPresenter() != null) {
            getPresenter().o(this.f14577s);
            getPresenter().f7();
            getPresenter().y0();
            getPresenter().Y1();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
        getPresenter().e();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f14582z = (AppCompatActivity) getContext();
        this.f14568e = findViewById(i.device_status_view);
        this.f14569f = findViewById(i.device_disconnected_status_view);
        this.f14570g = findViewById(i.device_poor_signal_status_view);
        this.f14571i = findViewById(i.clients_info_panel);
        this.f14572k = findViewById(i.down_link_panel);
        this.f14578v = (TextView) findViewById(i.clients_num);
        this.f14573o = this.f14572k.findViewById(i.down_link_panel_2_g_enable);
        this.f14574p = this.f14572k.findViewById(i.down_link_panel_2_g_disable);
        this.f14575q = this.f14572k.findViewById(i.down_link_panel_5_g_enable);
        this.f14576r = this.f14572k.findViewById(i.down_link_panel_5_g_disable);
        View viewFindViewById = findViewById(i.down_link_info_panel);
        this.f14579w = (TextView) viewFindViewById.findViewById(i.down_link_2_g_name);
        this.f14580x = (TextView) viewFindViewById.findViewById(i.down_link_5_g_name);
        this.f14569f.setOnClickListener(this.A);
        this.f14570g.setOnClickListener(this.B);
        this.f14571i.setOnClickListener(this.H);
        this.f14572k.setOnClickListener(this.I);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.smartre.network.a i1() {
        return new com.tplink.hellotp.features.device.detail.smartre.network.c(this.f14577s, zd0.a.s(getContext()), x7.i.u().c());
    }

    public void setDeviceContext(DeviceContext deviceContext) {
        this.f14577s = deviceContext;
        if (getPresenter() != null) {
            getPresenter().o(this.f14577s);
        }
    }

    public void setSmartREErrorDialog(id.a aVar) {
        this.f14581y = aVar;
    }

    public void x(boolean z11, WirelessBand wirelessBand) {
        if (wirelessBand == WirelessBand.BAND_2G) {
            this.f14573o.setVisibility(z11 ? 0 : 8);
            this.f14574p.setVisibility(z11 ? 8 : 0);
        } else if (wirelessBand == WirelessBand.BAND_5G) {
            this.f14575q.setVisibility(z11 ? 0 : 8);
            this.f14576r.setVisibility(z11 ? 8 : 0);
        }
    }

    public SmartRENetworkDetailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A = new a();
        this.B = new c();
        this.H = new d();
        this.I = new e();
    }

    public SmartRENetworkDetailView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.A = new a();
        this.B = new c();
        this.H = new d();
        this.I = new e();
    }
}
