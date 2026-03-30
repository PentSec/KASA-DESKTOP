package com.tplink.hellotp.features.device.detail.light_old;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ViewSwitcher;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.appsettings.location.SyncLocationDialogFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.NumberSeekBar;
import com.tplink.hellotp.ui.RadioButtonPlus;
import com.tplink.hellotp.ui.WhiteGradientView;
import com.tplink.hellotp.ui.d;
import com.tplink.hellotp.ui.g;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.common.LightMode;
import dd.n;
import dd.o;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartBulbTunableWhiteDetailFragment extends AbstractSmartBulbDetailFragment<o, n> implements o {
    public static final String M1 = "SmartBulbTunableWhiteDetailFragment";
    private RadioButtonPlus Q;
    private RadioButtonPlus W;
    private ViewSwitcher X;
    private WhiteGradientView Y;
    private SmartBulbDetailCircadianView Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private NumberSeekBar f14444b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private SyncLocationDialogFragment f14445i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private g f14446p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f14447p1 = false;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private View.OnClickListener f14448v1 = new a();

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private WhiteGradientView.b f14449x1 = new b();

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f14450y1 = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SmartBulbTunableWhiteDetailFragment.this.f14408q.a()) {
                return;
            }
            SmartBulbTunableWhiteDetailFragment.this.f14408q.setPowerState(true);
            SmartBulbTunableWhiteDetailFragment.this.f14408q.c(true);
            SmartBulbTunableWhiteDetailFragment.this.me(true);
            SmartBulbTunableWhiteDetailFragment.this.f14447p1 = true;
        }
    }

    class b implements WhiteGradientView.b {
        b() {
        }

        @Override // com.tplink.hellotp.ui.WhiteGradientView.b
        public void Xb(WhiteGradientView whiteGradientView, int i11, boolean z11) {
            boolean z12 = true;
            SmartBulbTunableWhiteDetailFragment.this.Y.setDrawColorPicker(true);
            boolean z13 = SmartBulbTunableWhiteDetailFragment.this.f14447p1;
            if (!z11 && !SmartBulbTunableWhiteDetailFragment.this.f14447p1) {
                z12 = false;
            }
            SmartBulbTunableWhiteDetailFragment.this.f14447p1 = false;
            ((n) ((AbstractMvpFragment) SmartBulbTunableWhiteDetailFragment.this).f22611g).X(i11, SmartBulbTunableWhiteDetailFragment.this.f14444b1.getNumber(), z12, z13);
        }
    }

    class c implements CompoundButton.OnCheckedChangeListener {
        c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            boolean zWf = SmartBulbTunableWhiteDetailFragment.this.wf();
            int iC = SmartBulbTunableWhiteDetailFragment.this.f14446p0.c();
            if (iC == i.whiteTab && !zWf) {
                SmartBulbTunableWhiteDetailFragment.this.X.showNext();
                return;
            }
            if (iC == i.circadianTab && zWf) {
                if (compoundButton.isPressed() && !vm.i.c(((TPFragment) SmartBulbTunableWhiteDetailFragment.this).f21517a.i().a().g())) {
                    SmartBulbTunableWhiteDetailFragment.this.Lf();
                    ((n) SmartBulbTunableWhiteDetailFragment.this.getPresenter()).a2();
                } else {
                    SmartBulbTunableWhiteDetailFragment.this.X.showNext();
                    if (SmartBulbTunableWhiteDetailFragment.this.f14408q.a()) {
                        ((n) ((AbstractMvpFragment) SmartBulbTunableWhiteDetailFragment.this).f22611g).G4(LightMode.CIRCADIAN);
                    }
                }
            }
        }
    }

    public static SmartBulbTunableWhiteDetailFragment Bf(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", str);
        SmartBulbTunableWhiteDetailFragment smartBulbTunableWhiteDetailFragment = new SmartBulbTunableWhiteDetailFragment();
        smartBulbTunableWhiteDetailFragment.setArguments(bundle);
        return smartBulbTunableWhiteDetailFragment;
    }

    private void Ff(ae.g gVar) {
        if (gVar.j() && gVar.g() == LightMode.CIRCADIAN) {
            this.Z.setCircadianRelayState(gVar.j());
        } else {
            this.Z.setCircadianRelayState(false);
        }
        this.Z.setCircadianModeState(gVar);
    }

    private void If(ae.g gVar) {
        Integer numD = gVar.d();
        if (numD != null) {
            this.Y.setCurrentColorTemp(numD.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Lf() {
        SyncLocationDialogFragment syncLocationDialogFragmentCd = SyncLocationDialogFragment.cd(getString(p.location_required_title), getString(p.location_required_text_circadian));
        this.f14445i1 = syncLocationDialogFragmentCd;
        syncLocationDialogFragmentCd.jd(getActivity(), "SmartBulbTunableWhiteDetailFragment.TAG_INFO_DIALOG_FRAGMENT");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean wf() {
        return this.X.getDisplayedChild() == 0;
    }

    @Override // com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment, dd.c
    public void Ya(ae.g gVar) {
        super.Ya(gVar);
        if (gVar.g() == LightMode.CIRCADIAN) {
            this.f14446p0.e(this.W);
        } else {
            this.f14446p0.e(this.Q);
        }
        zb(gVar);
    }

    @Override // com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment
    protected int je() {
        return j.fragment_lb_tunable_white_detail;
    }

    @Override // com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment
    protected void me(boolean z11) {
        super.me(z11);
        this.Y.setDrawColorPicker(z11);
        this.Y.setColorPanelOn(z11);
        this.Y.setActivated(z11);
    }

    @Override // com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        int i11 = i.whiteTab;
        this.Q = (RadioButtonPlus) viewOnCreateView.findViewById(i11);
        int i12 = i.circadianTab;
        this.W = (RadioButtonPlus) viewOnCreateView.findViewById(i12);
        WhiteGradientView whiteGradientView = (WhiteGradientView) viewOnCreateView.findViewById(i.whiteLightPanel);
        this.Y = whiteGradientView;
        whiteGradientView.g(d.a(false));
        this.Z = (SmartBulbDetailCircadianView) viewOnCreateView.findViewById(i.circadianModePanel);
        this.X = (ViewSwitcher) viewOnCreateView.findViewById(i.whiteCircadianSwitcher);
        this.f14444b1 = (NumberSeekBar) viewOnCreateView.findViewById(i.brightnessBar);
        g gVar = new g(viewOnCreateView, i11, i12);
        this.f14446p0 = gVar;
        gVar.d(this.f14450y1);
        this.f14446p0.e(this.Q);
        this.Y.setOnClickListener(this.f14448v1);
        this.Y.setOnColorChangedListener(this.f14449x1);
        return viewOnCreateView;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: tf, reason: merged with bridge method [inline-methods] */
    public n i1() {
        return new dd.p(this.f14413x, new dd.g(getActivity()));
    }

    @Override // com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment, dd.c
    public void zb(ae.g gVar) {
        super.zb(gVar);
        if (gVar.g() == LightMode.CIRCADIAN) {
            this.Y.setDrawColorPicker(false);
        } else if (gVar.j()) {
            this.Y.setDrawColorPicker(true);
        }
        If(gVar);
        Ff(gVar);
    }
}
