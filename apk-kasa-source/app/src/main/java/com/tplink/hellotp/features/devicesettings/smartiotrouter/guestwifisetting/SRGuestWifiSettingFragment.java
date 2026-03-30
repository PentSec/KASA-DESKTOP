package com.tplink.hellotp.features.devicesettings.smartiotrouter.guestwifisetting;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.b;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.router.impl.PasswordChangeFrequency;
import com.tplinkra.iot.devices.router.impl.RouterDeviceState;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRGuestWifiSettingFragment extends AbstractMvpFragment<bh.b, bh.a> implements bh.b, View.OnClickListener {
    private TextViewPlus A;
    private TextViewPlus B;
    private TextViewPlus H;
    private TextViewPlus I;
    private TextViewPlus L;
    private TextViewPlus M;
    private RouterDeviceState P;
    private CompoundButton.OnCheckedChangeListener Q = new b();
    private CompoundButton.OnCheckedChangeListener W = new c();
    private CompoundButton.OnCheckedChangeListener X = new d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Toolbar f17435i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LinearLayout f17436k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LinearLayout f17437o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private bh.c f17438p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SwitchWithProgressView f17439q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private SwitchWithProgressView f17440r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private SwitchWithProgressView f17441s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private LinearLayout f17442v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private LinearLayout f17443w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private RelativeLayout f17444x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ImageView f17445y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f17446z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SRGuestWifiSettingFragment.this.getActivity().finish();
        }
    }

    class b implements CompoundButton.OnCheckedChangeListener {
        b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (SRGuestWifiSettingFragment.this.getPresenter() != null) {
                SRGuestWifiSettingFragment.this.f17439q.b();
                if (z11) {
                    SRGuestWifiSettingFragment.this.getPresenter().m8(WirelessBand.BAND_2G);
                } else {
                    SRGuestWifiSettingFragment.this.getPresenter().d1(WirelessBand.BAND_2G);
                }
            }
        }
    }

    class c implements CompoundButton.OnCheckedChangeListener {
        c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (SRGuestWifiSettingFragment.this.getPresenter() != null) {
                SRGuestWifiSettingFragment.this.f17440r.b();
                if (z11) {
                    SRGuestWifiSettingFragment.this.getPresenter().m8(WirelessBand.BAND_5G);
                } else {
                    SRGuestWifiSettingFragment.this.getPresenter().d1(WirelessBand.BAND_5G);
                }
            }
        }
    }

    class d implements CompoundButton.OnCheckedChangeListener {
        d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (SRGuestWifiSettingFragment.this.getPresenter() != null) {
                SRGuestWifiSettingFragment.this.f17441s.b();
                if (z11) {
                    SRGuestWifiSettingFragment.this.getPresenter().G0(WirelessBand.BAND_2G, PasswordChangeFrequency.DAILY, z11);
                } else {
                    SRGuestWifiSettingFragment.this.getPresenter().G0(WirelessBand.BAND_2G, PasswordChangeFrequency.NEVER, z11);
                }
            }
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17451a;

        static {
            int[] iArr = new int[PasswordChangeFrequency.values().length];
            f17451a = iArr;
            try {
                iArr[PasswordChangeFrequency.DAILY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17451a[PasswordChangeFrequency.WEEKLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17451a[PasswordChangeFrequency.MONTHLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17451a[PasswordChangeFrequency.NEVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private int Ld(PasswordChangeFrequency passwordChangeFrequency) {
        int i11 = e.f17451a[passwordChangeFrequency.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? p.guest_network_update_period_daily : p.guest_network_update_period_never : p.guest_network_update_period_monthly : p.guest_network_update_period_weekly : p.guest_network_update_period_daily;
    }

    private void Od() {
        DeviceContext deviceContextC = zd0.c.i().c();
        if (deviceContextC == null || !"IOT.ROUTER".equals(deviceContextC.getDeviceType()) || deviceContextC.getDeviceState() == null || !(deviceContextC.getDeviceState() instanceof RouterDeviceState)) {
            return;
        }
        RouterDeviceState routerDeviceState = (RouterDeviceState) deviceContextC.getDeviceState();
        this.P = routerDeviceState;
        AccessPoint guestAccessPoint2g = routerDeviceState.getGuestAccessPoint2g();
        AccessPoint guestAccessPoint5g = this.P.getGuestAccessPoint5g();
        int iIntValue = this.P.getGuestClientsCount().intValue();
        if (guestAccessPoint2g == null || guestAccessPoint5g == null || iIntValue < 0) {
            return;
        }
        boolean zBooleanValue = guestAccessPoint2g.isEnabled().booleanValue();
        boolean zBooleanValue2 = guestAccessPoint5g.isEnabled().booleanValue();
        this.f17439q.setEnableState(zBooleanValue, true);
        this.f17440r.setEnableState(zBooleanValue2, true);
        this.B.setText(guestAccessPoint2g.getSsid());
        this.H.setText(guestAccessPoint5g.getSsid());
        this.f17441s.setEnableState(Sd(guestAccessPoint2g.getPasswordChangeFrequency()), true);
        this.L.setText(guestAccessPoint2g.getPassword());
        this.M.setText(String.valueOf(iIntValue));
        je();
        le();
        fe(guestAccessPoint2g.getSsid(), guestAccessPoint5g.getSsid());
    }

    private boolean Sd(PasswordChangeFrequency passwordChangeFrequency) {
        return passwordChangeFrequency != PasswordChangeFrequency.NEVER;
    }

    private boolean Wd() {
        return (this.f17439q.isEnabled() || this.f17440r.isEnabled()) ? false : true;
    }

    public static SRGuestWifiSettingFragment ce() {
        return new SRGuestWifiSettingFragment();
    }

    private void de() {
        Toolbar toolbar = this.f17435i;
        if (toolbar != null) {
            toolbar.setNavigationIcon(h.icon_back);
            this.f17435i.setTitle(p.guest_network_title);
            this.f17435i.setNavigationOnClickListener(new a());
        }
    }

    private void fe(String str, String str2) {
        if (str.equalsIgnoreCase(str2)) {
            this.f17444x.setVisibility(8);
            this.A.setText(getString(p.network_wifi_name));
        } else {
            this.f17444x.setVisibility(0);
            this.A.setText(getString(p.guest_network_2G_wifi_name));
        }
    }

    private void initView() {
        this.f17435i = (Toolbar) this.f21518b.findViewById(i.toolbar);
        LinearLayout linearLayout = (LinearLayout) this.f21518b.findViewById(i.update_period_layout);
        this.f17436k = linearLayout;
        linearLayout.setOnClickListener(this);
        LinearLayout linearLayout2 = (LinearLayout) this.f21518b.findViewById(i.guest_password_layout);
        this.f17437o = linearLayout2;
        linearLayout2.setOnClickListener(this);
        SwitchWithProgressView switchWithProgressView = (SwitchWithProgressView) this.f21518b.findViewById(i.auto_switch);
        this.f17441s = switchWithProgressView;
        switchWithProgressView.setOnCheckedChangeListener(this.X);
        this.f17439q = (SwitchWithProgressView) this.f21518b.findViewById(i.two_ghz_switch);
        this.f17440r = (SwitchWithProgressView) this.f21518b.findViewById(i.five_ghz_switch);
        this.f17439q.setOnCheckedChangeListener(this.Q);
        this.f17440r.setOnCheckedChangeListener(this.W);
        this.f17442v = (LinearLayout) this.f21518b.findViewById(i.layout_network_name);
        this.f17443w = (LinearLayout) this.f21518b.findViewById(i.ll_layout_password);
        this.f17444x = (RelativeLayout) this.f21518b.findViewById(i.five_g_wifi_layout);
        this.f17445y = (ImageView) this.f21518b.findViewById(i.iv_password_arrow);
        this.f17446z = this.f21518b.findViewById(i.v_row_divider);
        this.A = (TextViewPlus) this.f21518b.findViewById(i.tv_two_g_label);
        this.B = (TextViewPlus) this.f21518b.findViewById(i.tv_2g_wifi_name);
        this.H = (TextViewPlus) this.f21518b.findViewById(i.tv_5g_wifi_name);
        this.M = (TextViewPlus) this.f21518b.findViewById(i.tv_connected_guest);
        this.I = (TextViewPlus) this.f21518b.findViewById(i.tv_update_period);
        this.L = (TextViewPlus) this.f21518b.findViewById(i.tv_password);
        de();
    }

    private void je() {
        if (Wd()) {
            this.f17442v.setVisibility(8);
            this.f17443w.setVisibility(8);
        } else {
            this.f17442v.setVisibility(0);
            this.f17443w.setVisibility(0);
        }
    }

    private void le() {
        if (!this.f17441s.isEnabled()) {
            this.f17436k.setVisibility(8);
            this.f17445y.setVisibility(0);
            this.f17446z.setVisibility(8);
        } else {
            this.f17436k.setVisibility(0);
            this.f17445y.setVisibility(8);
            this.f17446z.setVisibility(0);
            this.I.setText(getString(Ld(this.P.getGuestAccessPoint2g().getPasswordChangeFrequency())));
            this.L.setText(this.P.getGuestAccessPoint2g().getPassword());
        }
    }

    @Override // bh.b
    public void E2(boolean z11) {
        this.f17441s.setEnableState(z11, true);
        le();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public bh.a i1() {
        DeviceContext deviceContextC = zd0.c.i().c();
        return new bh.d(new b.C0358b().g(deviceContextC).j(td0.c.o(zd0.a.r())).i(Boolean.TRUE).f());
    }

    @Override // bh.b
    public void l4(WirelessBand wirelessBand, boolean z11) {
        if (wirelessBand == WirelessBand.BAND_2G) {
            this.f17439q.setEnableState(z11, true);
        } else {
            this.f17440r.setEnableState(z11, true);
        }
        je();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof bh.c) {
            this.f17438p = (bh.c) activity;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == i.update_period_layout) {
            bh.c cVar = this.f17438p;
            if (cVar != null) {
                cVar.dg();
                return;
            }
            return;
        }
        if (id2 == i.guest_password_layout && this.f17438p != null && this.f17445y.getVisibility() == 0) {
            this.f17438p.yd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_guest_wifi_setting, viewGroup, false);
        initView();
        Od();
        Yc(this.f21518b);
        return this.f21518b;
    }
}
