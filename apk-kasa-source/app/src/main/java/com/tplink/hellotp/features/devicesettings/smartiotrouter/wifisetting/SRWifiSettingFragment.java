package com.tplink.hellotp.features.devicesettings.smartiotrouter.wifisetting;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.WirelessBand;
import dh.f;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SRWifiSettingFragment extends TPFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private LinearLayout f17540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private LinearLayout f17541g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SRWifiSwitchWithProgressView f17542i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SRWifiSwitchWithProgressView f17543k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private f f17544o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageView f17545p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Boolean f17546q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Boolean f17547r;

    private void initView() {
        this.f17540f = (LinearLayout) this.f21518b.findViewById(i.wifi_name_layout);
        this.f17541g = (LinearLayout) this.f21518b.findViewById(i.wifi_password_layout);
        this.f17542i = (SRWifiSwitchWithProgressView) this.f21518b.findViewById(i.two_ghz_switch);
        this.f17543k = (SRWifiSwitchWithProgressView) this.f21518b.findViewById(i.five_ghz_switch);
        this.f17545p = (ImageView) this.f21518b.findViewById(i.iv_back_arrow);
        this.f17540f.setOnClickListener(this);
        this.f17541g.setOnClickListener(this);
        this.f17545p.setOnClickListener(this);
        this.f17542i.setWirelessBand(WirelessBand.BAND_2G);
        this.f17543k.setWirelessBand(WirelessBand.BAND_5G);
        this.f17542i.p();
        this.f17543k.p();
    }

    private void td() {
        Boolean bool;
        Boolean bool2;
        SRWifiSwitchWithProgressView sRWifiSwitchWithProgressView = this.f17542i;
        if (sRWifiSwitchWithProgressView != null && (bool2 = this.f17546q) != null) {
            sRWifiSwitchWithProgressView.setEnableState(bool2.booleanValue(), false);
        }
        SRWifiSwitchWithProgressView sRWifiSwitchWithProgressView2 = this.f17543k;
        if (sRWifiSwitchWithProgressView2 == null || (bool = this.f17547r) == null) {
            return;
        }
        sRWifiSwitchWithProgressView2.setEnableState(bool.booleanValue(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21517a = x7.i.u();
        if (activity instanceof f) {
            this.f17544o = (f) activity;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        f fVar;
        int id2 = view.getId();
        if (id2 == i.wifi_name_layout) {
            f fVar2 = this.f17544o;
            if (fVar2 != null) {
                fVar2.C9();
                return;
            }
            return;
        }
        if (id2 == i.wifi_password_layout) {
            f fVar3 = this.f17544o;
            if (fVar3 != null) {
                fVar3.qd();
                return;
            }
            return;
        }
        if (id2 != i.iv_back_arrow || (fVar = this.f17544o) == null) {
            return;
        }
        fVar.m();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_sr_wifi_setting, viewGroup, false);
        initView();
        td();
        Yc(this.f21518b);
        return this.f21518b;
    }

    public void ud(boolean z11, boolean z12) {
        this.f17546q = Boolean.valueOf(z11);
        this.f17547r = Boolean.valueOf(z12);
        td();
    }
}
