package com.tplink.hellotp.features.onboarding.softap;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationManagerCompat;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.features.setup.OnboardingNetworkChecker;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.s;
import sk.k;
import sk.l;
import sk.n;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import uk.b;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class ManualJoinDeviceFragment extends TPFragment implements l, b.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f19560v = "ManualJoinDeviceFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f19561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private xk.a f19562g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k f19563i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private n f19564k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private uk.b f19565o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f19566p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f19567q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f19568r = new c();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f19569s = new View.OnClickListener() { // from class: sk.h
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f89096a.Ed(view);
        }
    };

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ManualJoinDeviceFragment.this.f19563i != null) {
                ManualJoinDeviceFragment.this.f19563i.d();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ManualJoinDeviceFragment.this.f19563i != null) {
                ManualJoinDeviceFragment.this.f19563i.c0();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            x7.l.x().g(ManualJoinDeviceFragment.this.f19565o);
            ManualJoinDeviceFragment.this.Gd();
        }
    }

    private void Cd() {
        NotificationManagerCompat.from(getActivity()).cancelAll();
        x7.l.x().S(this.f19565o);
    }

    private boolean Dd() {
        DeviceType deviceType = this.f19561f.e0().getDeviceType();
        String model = this.f19561f.getModel();
        boolean zD = this.f19561f.i0() != null ? this.f19564k.d(this.f19561f.i0().getSSID()) : true;
        boolean zF = this.f19564k.f(deviceType, model);
        r.a(f19560v, "isConnectedToCorrectDevice: isConnectedToDefaultSmartDeviceSSID = " + zF + "isDeviceMatchesUserSelected = " + zD);
        return zF && zD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ed(View view) {
        Sd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gd() {
        Intent intent = new Intent("android.settings.WIFI_SETTINGS");
        intent.addFlags(268435456);
        startActivity(intent);
    }

    public static ManualJoinDeviceFragment Ld(@NonNull com.tplink.hellotp.features.onboarding.b bVar) {
        Bundle bundle = new Bundle();
        d.d(bundle, bVar);
        ManualJoinDeviceFragment manualJoinDeviceFragment = new ManualJoinDeviceFragment();
        manualJoinDeviceFragment.setArguments(bundle);
        return manualJoinDeviceFragment;
    }

    private int Od() {
        AddDeviceViewType addDeviceViewTypeE0 = this.f19561f.e0();
        return addDeviceViewTypeE0 == null ? h.ic_soft_ap_artwork : addDeviceViewTypeE0.getDeviceType() == DeviceType.IP_CAMERA ? h.ic_soft_ap_cam_artwork : h.ic_soft_ap_artwork;
    }

    private void Sd() {
        com.tplink.hellotp.features.onboarding.c cVarK = new c.b(this.f19561f).l(this.f19564k.a()).k();
        this.f19561f = cVarK;
        if (this.f19563i == null || !this.f21519c || cVarK.i0() == null) {
            return;
        }
        this.f19563i.h(this.f19561f);
        this.f19563i.b();
    }

    private int getLayoutId() {
        return s.f(this.f19561f) ? j.fragment_page_ob_opt_special_device : j.fragment_common_page_with_center_image_template;
    }

    @Override // uk.b.a
    public void A5() {
        if (Dd()) {
            uk.a.a(getActivity(), this.f19561f);
        }
    }

    @Override // sk.l
    /* JADX INFO: renamed from: f */
    public String getTAG() {
        return f19560v;
    }

    @Override // sk.l
    public void ma(k kVar) {
        this.f19563i = kVar;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        k kVar = this.f19563i;
        if (kVar == null) {
            return false;
        }
        kVar.c0();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f19564k = new n(getContext(), new OnboardingNetworkChecker());
        this.f19565o = new uk.b(x7.l.x(), this);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f19561f = d.b(getArguments());
        return layoutInflater.inflate(getLayoutId(), viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Cd();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Cd();
        if (Dd()) {
            Sd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19562g = new xk.a(view);
        this.f19562g.d(new b.C0802b().f0(getString(p.wifi_setup_manual_title)).c0(getString(p.wifi_setup_manual_text, getString(p.text_mobile_device), this.f19561f.e0().getDisplayString(getContext()))).V(getString(p.button_open_settings)).T(this.f19568r).J(this.f19569s).L(getString(p.wifi_setup_manual_already_connected)).H(Od()).R(this.f19567q).E());
        View viewFindViewById = view.findViewById(i.button_link_text_second);
        if (viewFindViewById == null || !(viewFindViewById instanceof TextView)) {
            return;
        }
        ((TextView) viewFindViewById).setText(getString(p.ob_opt_device_wifi_not_find));
        viewFindViewById.setOnClickListener(this.f19566p);
    }
}
