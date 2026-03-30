package com.tplink.hellotp.features.devicesettings.camera.sirensettings;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.AlertSoundVolume;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.view.KCSirenDurationChoiceView;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.view.KCSirenVolumeChoiceView;
import com.tplink.hellotp.features.devicesettings.common.alertsound.globalsiren.GlobalSirenComponentView;
import com.tplink.hellotp.ui.CheckableContainerLayout;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.events.EventConstants;
import gh.b;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCSirenConfigFragment extends AbstractMvpFragment<c, com.tplink.hellotp.features.devicesettings.camera.sirensettings.b> implements c, pn.d, KCSirenVolumeChoiceView.c {
    public static final String Z = "KCSirenConfigFragment";

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private static final String f16730b1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final String f16731p0;
    private CameraSirenConfig A;
    private TextView H;
    private TextView I;
    private TextView L;
    private TextView M;
    private TextView P;
    private TextView Q;
    private View W;
    private GlobalSirenComponentView X;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private KCSirenVolumeChoiceView f16732i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private KCSirenDurationChoiceView f16733k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CheckableContainerLayout f16734o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CheckableContainerLayout f16735p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private gh.a f16736q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private gh.a f16737r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private gh.a f16738s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.tplink.hellotp.ui.c f16739v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private LinearLayout f16740w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f16741x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f16742y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private DeviceContext f16743z;
    private boolean B = true;
    private i Y = new b();

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            KCSirenConfigFragment.this.X.setGlobalSirenEnabled(z11);
        }
    }

    class b implements i<CheckableContainerLayout> {
        b() {
        }

        @Override // com.tplink.hellotp.ui.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void v9(CheckableContainerLayout checkableContainerLayout, boolean z11) {
            KCSirenConfigFragment.this.Wd(KCSirenConfigFragment.this.f16739v.d());
        }
    }

    static {
        String simpleName = KCSirenConfigFragment.class.getSimpleName();
        f16731p0 = simpleName + ".EXTRA_DEVICE_ID";
        f16730b1 = simpleName + ".EXTRA_SIREN_CONFIG";
    }

    private void Ld() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f16731p0;
            if (arguments.containsKey(str)) {
                this.f16742y = getArguments().getString(str);
            }
            Bundle arguments2 = getArguments();
            String str2 = f16730b1;
            if (arguments2.containsKey(str2)) {
                this.A = (CameraSirenConfig) getArguments().getSerializable(str2);
            }
        }
        if (TextUtils.isEmpty(this.f16742y)) {
            return;
        }
        this.f16743z = this.f21517a.c().z(this.f16742y);
    }

    private void Od() {
        this.H.setText(og.a.g(this.f16743z));
        this.I.setText(og.a.f(this.f16743z));
        this.L.setText(og.a.h(this.f16743z));
        this.M.setText(og.a.d(this.f16743z));
        this.P.setText(og.a.c(this.f16743z));
        this.f16736q.a(new b.C0502b().o(getString(og.a.e(this.f16743z))).n());
        this.f16737r.a(new b.C0502b().o(getString(og.a.b(this.f16743z))).n());
        com.tplink.hellotp.ui.c cVar = new com.tplink.hellotp.ui.c(this.f16734o, this.f16735p);
        this.f16739v = cVar;
        cVar.e(this.Y);
        pe();
        this.Q.setText(og.a.a(this.f16743z));
        this.f16738s.a(new b.C0502b().o(getString(p.camera_kc200_setting_sound_all_sirens)).u(new a()).n());
    }

    public static KCSirenConfigFragment Sd(String str, CameraSirenConfig cameraSirenConfig) {
        Bundle bundle = new Bundle();
        bundle.putString(f16731p0, str);
        bundle.putSerializable(f16730b1, cameraSirenConfig);
        KCSirenConfigFragment kCSirenConfigFragment = new KCSirenConfigFragment();
        kCSirenConfigFragment.setArguments(bundle);
        return kCSirenConfigFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd(int i11) {
        if (i11 == u7.i.radio_enable) {
            je();
        } else if (i11 == u7.i.radio_disable) {
            fe();
        }
    }

    private com.tplink.hellotp.features.devicesettings.camera.sirensettings.b ce() {
        UserContext userContextO = td0.c.o(zd0.a.r());
        return DeviceRegistry.IOT_HUB.equalsIgnoreCase(this.f16743z.getDeviceType()) ? new og.b(this.f21517a.c(), this.f21517a.g(), this.f16743z, userContextO) : new d(this.f21517a.c(), this.f16743z, userContextO);
    }

    private void de(CameraSirenConfig cameraSirenConfig) {
        String str = Z;
        r.a(str, "Siren state:" + cameraSirenConfig.isEnabled());
        r.a(str, "Siren volume:" + AlertSoundVolume.i(this.f16743z, cameraSirenConfig.getSirenVolume()));
        r.a(str, "Siren duration:" + SirenDuration.resolveSirenDurationTime(cameraSirenConfig.getSirenDuration()));
        le(cameraSirenConfig.isEnabled());
        this.f16732i.setSelectedSirenVolume(cameraSirenConfig.getSirenVolume());
        this.f16733k.setSelectedSirenDuration(cameraSirenConfig.getSirenDuration());
    }

    private void fe() {
        this.f16735p.setChecked(true);
        this.f16741x = false;
        ne();
        me(false);
    }

    private void je() {
        this.f16734o.setChecked(true);
        this.f16741x = true;
        ne();
        me(true);
    }

    private void le(boolean z11) {
        if (z11) {
            je();
        } else {
            fe();
        }
    }

    private void me(boolean z11) {
        View view = this.W;
        if (view != null) {
            view.setVisibility(z11 ? 0 : 8);
        }
    }

    private void ne() {
        if (this.f16741x) {
            this.f16740w.setVisibility(0);
        } else {
            this.f16740w.setVisibility(8);
        }
    }

    private void pe() {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_alert_sound_setting_begin").h());
        com.tplink.hellotp.tpanalytics.a.e(com.tplink.hellotp.tpanalytics.b.c().i("device_alert_sound_setting_end").h());
    }

    private void re() {
        AlertSoundVolume.Setting selectedSirenVolume = this.f16732i.getSelectedSirenVolume();
        com.tplink.hellotp.tpanalytics.a.a(com.tplink.hellotp.tpanalytics.b.c().i("device_alert_sound_setting_end").f(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, this.f16741x).e("volume", selectedSirenVolume != null ? selectedSirenVolume.getValue() : "").c("siren_duration", SirenDuration.resolveSirenDurationTime(this.f16733k.getSelectedSirenDuration())).h());
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sirensettings.c
    public void Bg() {
        this.B = false;
        f1(false);
        if (getActivity() != null) {
            getActivity().onBackPressed();
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sirensettings.view.KCSirenVolumeChoiceView.c
    public void G7(AlertSoundVolume.Setting setting) {
        if (getPresenter() != null) {
            getPresenter().J4(new CameraSirenConfig(this.f16741x, this.f16732i.getSelectedSirenVolume(), SirenDuration.resolveSirenDurationTime(this.f16733k.getSelectedSirenDuration())), false);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.camera.sirensettings.b i1() {
        return ce();
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sirensettings.c
    public void e9() {
        f1(false);
        this.B = false;
        if (getActivity() != null) {
            Toast.makeText(getActivity(), getString(p.error_try_again_later), 0).show();
            getActivity().onBackPressed();
        }
    }

    public void f1(boolean z11) {
        if (getActivity() != null) {
            if (z11) {
                ln.b.b((AppCompatActivity) getActivity(), ln.b.f82009a);
            } else {
                ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
            }
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        if (getPresenter() != null && this.B) {
            f1(true);
            getPresenter().J4(new CameraSirenConfig(this.f16741x, this.f16732i.getSelectedSirenVolume(), SirenDuration.resolveSirenDurationTime(this.f16733k.getSelectedSirenDuration())), true);
        }
        return this.B;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_camera_siren_settings, viewGroup, false);
        this.f16734o = (CheckableContainerLayout) viewInflate.findViewById(u7.i.radio_enable);
        this.f16735p = (CheckableContainerLayout) viewInflate.findViewById(u7.i.radio_disable);
        this.f16740w = (LinearLayout) viewInflate.findViewById(u7.i.kc_volume_duration_panel);
        this.f16736q = new gh.a(this.f16734o);
        this.f16737r = new gh.a(this.f16735p);
        this.W = viewInflate.findViewById(u7.i.kc_all_sirens_panel);
        this.f16738s = new gh.a(viewInflate.findViewById(u7.i.layout_all_sirens));
        this.X = (GlobalSirenComponentView) viewInflate.findViewById(u7.i.view_global_siren_component);
        this.Q = (TextView) viewInflate.findViewById(u7.i.text_all_sirens_description);
        KCSirenVolumeChoiceView kCSirenVolumeChoiceView = (KCSirenVolumeChoiceView) viewInflate.findViewById(u7.i.kc_siren_volume_panel);
        this.f16732i = kCSirenVolumeChoiceView;
        kCSirenVolumeChoiceView.setOnVolumeChangedListener(this);
        this.f16733k = (KCSirenDurationChoiceView) viewInflate.findViewById(u7.i.kc_siren_duration_panel);
        Ld();
        this.H = (TextView) viewInflate.findViewById(u7.i.text_title);
        this.I = (TextView) viewInflate.findViewById(u7.i.alert_sound_subtitle_text);
        this.L = (TextView) viewInflate.findViewById(u7.i.volume_section_header);
        this.M = (TextView) viewInflate.findViewById(u7.i.duration_section_header);
        this.P = (TextView) viewInflate.findViewById(u7.i.duration_section_footer);
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        pe();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        re();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Od();
        this.X.X();
        CameraSirenConfig cameraSirenConfig = this.A;
        if (cameraSirenConfig != null) {
            de(cameraSirenConfig);
        } else {
            f1(true);
            getPresenter().O6();
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sirensettings.c
    public void p8(CameraSirenConfig cameraSirenConfig) {
        f1(false);
        de(cameraSirenConfig);
    }
}
