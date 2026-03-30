package com.tplink.hellotp.features.device.detail.smartre;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment;
import com.tplink.hellotp.features.device.detail.smartre.network.SmartRENetworkDetailView;
import com.tplink.hellotp.features.device.detail.smartre.plug.SmartREPlugDetailView;
import com.tplink.hellotp.features.devicesettings.base.DeviceSettingActivity;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.RadioButtonPlus;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.WirelessBand;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartREDetailFragment extends AbstractMvpFragment<com.tplink.hellotp.features.device.detail.smartre.b, com.tplink.hellotp.features.device.detail.smartre.a> implements com.tplink.hellotp.features.device.detail.smartre.b {
    public static final String Z = "SmartREDetailFragment";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final String f14535p0 = SmartREDetailFragment.class.getSimpleName() + "_TAG_ERROR_DIALOG";
    private SmartRENetworkDetailView A;
    private DeviceContext B;
    private AlertStyleDialogFragment H;
    private SmartREAuthenticationDialogFragment I;
    private boolean L = false;
    private id.a M = new c();
    private View.OnClickListener P = new e();
    private View.OnClickListener Q = new f();
    private CompoundButton.OnCheckedChangeListener W = new g();
    private View.OnClickListener X = new h();
    private Runnable Y = new i();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Toolbar f14536i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f14537k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f14538o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ViewSwitcher f14539p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private DevicePowerButtonView f14540q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DevicePowerButtonView f14541r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f14542s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private RadioButtonPlus f14543v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private RadioButtonPlus f14544w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ViewSwitcher f14545x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.tplink.hellotp.ui.g f14546y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private SmartREPlugDetailView f14547z;

    class c implements id.a {

        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i11) {
                SmartREDetailFragment.this.L = false;
                dialogInterface.dismiss();
            }
        }

        class b implements SmartREAuthenticationDialogFragment.d {
            b() {
            }

            @Override // com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment.d
            public void a() {
                r.g(SmartREDetailFragment.Z, "Cancel authenticate with device - ");
                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) SmartREDetailFragment.this.B;
                deviceContextImpl.setPassword("");
                SmartREDetailFragment.this.getPresenter().H(deviceContextImpl);
                if (TextUtils.isEmpty(deviceContextImpl.getPassword())) {
                    SmartREDetailFragment.this.getActivity().finish();
                }
            }

            @Override // com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment.d
            public void b(String str) {
                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) SmartREDetailFragment.this.B;
                deviceContextImpl.setUsername("admin");
                deviceContextImpl.setPassword(str);
                SmartREDetailFragment.this.qf(deviceContextImpl);
                SmartREDetailFragment.this.Ff(true);
                SmartREDetailFragment.this.getPresenter().H(deviceContextImpl);
            }
        }

        c() {
        }

        private void b() {
            if (SmartREDetailFragment.this.I == null) {
                SmartREDetailFragment smartREDetailFragment = SmartREDetailFragment.this;
                smartREDetailFragment.I = SmartREAuthenticationDialogFragment.kd(smartREDetailFragment.B);
                SmartREDetailFragment.this.I.pd(new b());
            }
            SmartREDetailFragment.this.I.sd((AppCompatActivity) SmartREDetailFragment.this.getActivity());
        }

        private void c() {
            if (SmartREDetailFragment.this.H == null) {
                AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(SmartREDetailFragment.this.getActivity());
                String string = SmartREDetailFragment.this.getResources().getString(p.alert_device_unreachable_title);
                String string2 = SmartREDetailFragment.this.getResources().getString(p.alert_device_unreachable_message);
                builderTc.setPositiveButton(p.button_ok_uppercase, new a());
                SmartREDetailFragment.this.H = AlertStyleDialogFragment.gd(string, string2, builderTc);
                SmartREDetailFragment.this.H.setCancelable(false);
            }
            if (SmartREDetailFragment.this.H.isVisible() || !((TPFragment) SmartREDetailFragment.this).f21519c) {
                return;
            }
            try {
                SmartREDetailFragment.this.H.sd(SmartREDetailFragment.this.getActivity(), SmartREDetailFragment.f14535p0);
                SmartREDetailFragment.this.L = true;
            } catch (IllegalStateException e11) {
                r.b(SmartREDetailFragment.Z, Log.getStackTraceString(e11));
                SmartREDetailFragment.this.L = false;
            }
        }

        @Override // id.a
        public void a(IOTResponse iOTResponse) {
            if (wa.a.a(iOTResponse)) {
                SmartREDetailFragment.this.Ff(false);
                b();
            } else {
                if (SmartREDetailFragment.this.L) {
                    return;
                }
                c();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartREDetailFragment.this.getActivity().finish();
            w00.a.i(SmartREDetailFragment.this.getActivity());
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean zA = SmartREDetailFragment.this.f14540q.a();
            SmartREDetailFragment.this.f14540q.c(true);
            SmartREDetailFragment.this.getPresenter().G1(zA);
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean zA = SmartREDetailFragment.this.f14541r.a();
            SmartREDetailFragment.this.f14541r.setPowerState(zA);
            SmartREDetailFragment.this.getPresenter().B3(zA);
        }
    }

    class g implements CompoundButton.OnCheckedChangeListener {
        g() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (SmartREDetailFragment.this.f14546y.c() == u7.i.plugTab) {
                SmartREDetailFragment.this.f14545x.setDisplayedChild(0);
                SmartREDetailFragment.this.f14539p.setDisplayedChild(0);
            } else {
                SmartREDetailFragment.this.f14545x.setDisplayedChild(1);
                SmartREDetailFragment.this.f14539p.setDisplayedChild(1);
            }
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceSettingActivity.zh(SmartREDetailFragment.this.getActivity(), (DeviceContextImpl) SmartREDetailFragment.this.B);
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartREDetailFragment.this.Ke();
            if (SmartREDetailFragment.this.getView() != null) {
                SmartREDetailFragment.this.getView().postDelayed(SmartREDetailFragment.this.Y, 120000L);
            }
            SmartREDetailFragment.this.X();
        }
    }

    private void Bf() {
        this.Y.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ff(boolean z11) {
        if (z11) {
            Bf();
        } else {
            Ke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ke() {
        if (getView() != null) {
            getView().removeCallbacks(this.Y);
        }
    }

    private void Ve() {
        if (getArguments() != null) {
            String string = getArguments().getString("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(string)) {
                this.B = x7.i.u().c().z(string);
            }
        }
        if (this.B == null) {
            this.B = new DeviceContextImpl();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() {
        if (getPresenter() != null) {
            getPresenter().k5();
        }
        SmartREPlugDetailView smartREPlugDetailView = this.f14547z;
        if (smartREPlugDetailView != null) {
            smartREPlugDetailView.X();
        }
        SmartRENetworkDetailView smartRENetworkDetailView = this.A;
        if (smartRENetworkDetailView != null) {
            smartRENetworkDetailView.X();
        }
    }

    private void Ye() {
        jf();
        nf();
        getPresenter().e();
    }

    public static SmartREDetailFragment Ze(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", str);
        SmartREDetailFragment smartREDetailFragment = new SmartREDetailFragment();
        smartREDetailFragment.setArguments(bundle);
        return smartREDetailFragment;
    }

    private void ff() {
        this.B = x7.i.u().c().z(this.B.getDeviceId());
    }

    private void jf() {
        this.f14537k.setText(this.B.getDeviceAlias());
    }

    private void nf() {
        this.f14538o.setVisibility(org.apache.commons.lang.b.d(this.B.isLocal()) && !org.apache.commons.lang.b.d(this.B.isBoundToCloud()) ? 0 : 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qf(DeviceContext deviceContext) {
        SmartREPlugDetailView smartREPlugDetailView = this.f14547z;
        if (smartREPlugDetailView != null) {
            smartREPlugDetailView.setDeviceContext(deviceContext);
        }
        SmartRENetworkDetailView smartRENetworkDetailView = this.A;
        if (smartRENetworkDetailView != null) {
            smartRENetworkDetailView.setDeviceContext(deviceContext);
        }
    }

    private void tf(id.a aVar) {
        SmartREPlugDetailView smartREPlugDetailView = this.f14547z;
        if (smartREPlugDetailView != null) {
            smartREPlugDetailView.setSmartREErrorDialog(aVar);
        }
        SmartRENetworkDetailView smartRENetworkDetailView = this.A;
        if (smartRENetworkDetailView != null) {
            smartRENetworkDetailView.setSmartREErrorDialog(aVar);
        }
    }

    private void wf() {
        Toolbar toolbar = this.f14536i;
        if (toolbar != null) {
            toolbar.setNavigationIcon(u7.h.icon_back);
            this.f14536i.setNavigationOnClickListener(new d());
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.b
    public void Ag(boolean z11) {
        this.f14540q.c(false);
        this.f14540q.setPowerState(z11);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Le, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.smartre.a i1() {
        x7.i iVarU = x7.i.u();
        return new com.tplink.hellotp.features.device.detail.smartre.c(this.B, zd0.a.s(getContext()), iVarU.c());
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.b
    public void R(IOTResponse iOTResponse) {
        this.f14540q.c(false);
        this.f14541r.c(false);
        this.M.a(iOTResponse);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Ve();
        View viewInflate = layoutInflater.inflate(j.fragment_smartre_detail, viewGroup, false);
        this.f14536i = (Toolbar) viewInflate.findViewById(u7.i.toolbar);
        this.f14542s = viewInflate.findViewById(u7.i.device_setting);
        this.f14537k = (TextView) viewInflate.findViewById(u7.i.device_title);
        this.f14538o = (TextView) viewInflate.findViewById(u7.i.local_only);
        ViewSwitcher viewSwitcher = (ViewSwitcher) viewInflate.findViewById(u7.i.powerViewSwitcher);
        this.f14539p = viewSwitcher;
        this.f14540q = (DevicePowerButtonView) viewSwitcher.findViewById(u7.i.plug_power_button);
        this.f14541r = (DevicePowerButtonView) this.f14539p.findViewById(u7.i.network_power_button);
        int i11 = u7.i.plugTab;
        this.f14543v = (RadioButtonPlus) viewInflate.findViewById(i11);
        int i12 = u7.i.networkTab;
        this.f14544w = (RadioButtonPlus) viewInflate.findViewById(i12);
        this.f14545x = (ViewSwitcher) viewInflate.findViewById(u7.i.plugNetworkSwitcher);
        SmartREPlugDetailView smartREPlugDetailView = (SmartREPlugDetailView) viewInflate.findViewById(u7.i.plugDetailsView);
        this.f14547z = smartREPlugDetailView;
        smartREPlugDetailView.setViewGroupMvpDelegateListener(new a());
        SmartRENetworkDetailView smartRENetworkDetailView = (SmartRENetworkDetailView) viewInflate.findViewById(u7.i.networkDetailsView);
        this.A = smartRENetworkDetailView;
        smartRENetworkDetailView.setViewGroupMvpDelegateListener(new b());
        qf(this.B);
        tf(this.M);
        com.tplink.hellotp.ui.g gVar = new com.tplink.hellotp.ui.g(viewInflate, i11, i12);
        this.f14546y = gVar;
        gVar.d(this.W);
        this.f14546y.e(this.f14543v);
        this.f14542s.setOnClickListener(this.X);
        wf();
        this.f14540q.setOnClickListener(this.P);
        this.f14541r.setOnClickListener(this.Q);
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        Ff(false);
        super.onPause();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ff();
        qf(this.B);
        Ye();
        Ff(true);
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.b
    public void tc() {
        SmartREPlugDetailView smartREPlugDetailView = this.f14547z;
        if (smartREPlugDetailView != null) {
            smartREPlugDetailView.tc();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.smartre.b
    public void xc(boolean z11) {
        this.f14541r.c(false);
        this.f14541r.setPowerState(z11);
        this.A.x(z11, WirelessBand.BAND_2G);
        this.A.x(z11, WirelessBand.BAND_5G);
    }

    class a implements com.tplink.hellotp.ui.mvp.f {
        a() {
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onAttachedToWindow() {
            SmartREDetailFragment.this.f14547z.X();
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onDetachedFromWindow() {
        }
    }

    class b implements com.tplink.hellotp.ui.mvp.f {
        b() {
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onAttachedToWindow() {
            SmartREDetailFragment.this.A.X();
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onDetachedFromWindow() {
        }
    }
}
