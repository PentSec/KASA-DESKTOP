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
import com.tplink.hellotp.ui.ColorGradientView;
import com.tplink.hellotp.ui.RadioButtonPlus;
import com.tplink.hellotp.ui.WhiteGradientView;
import com.tplink.hellotp.ui.g;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.common.LightMode;
import dd.e;
import dd.f;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartBulbColorDetailFragment extends AbstractSmartBulbDetailFragment<e, dd.d> implements e {

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public static final String f14425i2 = "SmartBulbColorDetailFragment";
    private RadioButtonPlus Q;
    private RadioButtonPlus W;
    private RadioButtonPlus X;
    private View Y;
    private SmartBulbDetailCircadianView Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private ViewSwitcher f14426b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private WhiteGradientView f14428i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private g f14429p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private ColorGradientView f14430p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private SyncLocationDialogFragment f14431v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f14432x1 = new a();

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f14433y1 = false;
    private View.OnClickListener M1 = new b();
    private WhiteGradientView.b V1 = new c();

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private ColorGradientView.b f14427b2 = new d();

    class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            boolean zIf = SmartBulbColorDetailFragment.this.If();
            int iC = SmartBulbColorDetailFragment.this.f14429p0.c();
            if (iC == i.colorTab) {
                SmartBulbColorDetailFragment.this.Xf(true);
                if (!zIf) {
                    SmartBulbColorDetailFragment.this.f14426b1.showNext();
                }
                SmartBulbColorDetailFragment.this.Vf();
                return;
            }
            if (iC == i.whiteTab) {
                SmartBulbColorDetailFragment.this.Xf(true);
                if (zIf) {
                    SmartBulbColorDetailFragment.this.f14426b1.showNext();
                }
                SmartBulbColorDetailFragment.this.Vf();
                return;
            }
            if (iC == i.circadianTab) {
                if (compoundButton.isPressed() && !vm.i.c(((TPFragment) SmartBulbColorDetailFragment.this).f21517a.i().a().g())) {
                    SmartBulbColorDetailFragment.this.ag();
                    ((dd.d) SmartBulbColorDetailFragment.this.getPresenter()).a2();
                } else {
                    SmartBulbColorDetailFragment.this.Xf(false);
                    if (SmartBulbColorDetailFragment.this.f14408q.a()) {
                        ((dd.d) ((AbstractMvpFragment) SmartBulbColorDetailFragment.this).f22611g).G4(LightMode.CIRCADIAN);
                    }
                }
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SmartBulbColorDetailFragment.this.f14408q.a()) {
                return;
            }
            SmartBulbColorDetailFragment.this.f14408q.setPowerState(true);
            SmartBulbColorDetailFragment.this.f14408q.c(true);
            SmartBulbColorDetailFragment.this.me(true);
            SmartBulbColorDetailFragment.this.f14433y1 = true;
        }
    }

    class c implements WhiteGradientView.b {
        c() {
        }

        @Override // com.tplink.hellotp.ui.WhiteGradientView.b
        public void Xb(WhiteGradientView whiteGradientView, int i11, boolean z11) {
            SmartBulbColorDetailFragment.this.f14430p1.setDrawColorPicker(false);
            SmartBulbColorDetailFragment.this.f14430p1.setCurrentHueSaturation(0, 0);
            boolean z12 = true;
            SmartBulbColorDetailFragment.this.f14409r.setActivated(true);
            SmartBulbColorDetailFragment.this.f14428i1.setDrawColorPicker(true);
            boolean z13 = SmartBulbColorDetailFragment.this.f14433y1;
            if (!z11 && !SmartBulbColorDetailFragment.this.f14433y1) {
                z12 = false;
            }
            SmartBulbColorDetailFragment.this.f14433y1 = false;
            ((dd.d) ((AbstractMvpFragment) SmartBulbColorDetailFragment.this).f22611g).X(i11, SmartBulbColorDetailFragment.this.f14409r.getNumber(), z12, z13);
        }
    }

    class d implements ColorGradientView.b {
        d() {
        }

        @Override // com.tplink.hellotp.ui.ColorGradientView.b
        public void oa(ColorGradientView colorGradientView, int i11, int i12, int i13, boolean z11) {
            SmartBulbColorDetailFragment.this.f14428i1.setDrawColorPicker(false);
            SmartBulbColorDetailFragment.this.f14428i1.setCurrentColorTemp(0);
            SmartBulbColorDetailFragment.this.f14409r.setActivated(true);
            SmartBulbColorDetailFragment.this.f14430p1.setDrawColorPicker(true);
            boolean z12 = SmartBulbColorDetailFragment.this.f14433y1;
            boolean z13 = z11 || SmartBulbColorDetailFragment.this.f14433y1;
            SmartBulbColorDetailFragment.this.f14433y1 = false;
            ((dd.d) ((AbstractMvpFragment) SmartBulbColorDetailFragment.this).f22611g).o4(i11, i12, i13, SmartBulbColorDetailFragment.this.f14409r.getNumber(), z13, z12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean If() {
        return this.f14426b1.getDisplayedChild() == 1;
    }

    public static SmartBulbColorDetailFragment Lf(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", str);
        SmartBulbColorDetailFragment smartBulbColorDetailFragment = new SmartBulbColorDetailFragment();
        smartBulbColorDetailFragment.setArguments(bundle);
        return smartBulbColorDetailFragment;
    }

    private void Pf(ae.g gVar) {
        if (gVar.j() && gVar.g() == LightMode.CIRCADIAN) {
            this.Z.setCircadianRelayState(gVar.j());
        } else {
            this.Z.setCircadianRelayState(false);
        }
        this.Z.setCircadianModeState(gVar);
    }

    private void Sf(ae.g gVar) {
        Integer numE = gVar.e();
        Integer numI = gVar.i();
        if (numE == null || numI == null) {
            return;
        }
        this.f14430p1.setCurrentHueSaturation(numE.intValue(), numI.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Vf() {
        if (this.f14430p1.getSelectedColor() != 0 && this.f14430p1.h()) {
            this.f14428i1.setSelectedColorWhenNotInTempMode(this.f14430p1.getSelectedColor());
        } else {
            if (this.f14428i1.getSelectedColor() == 0 || !this.f14428i1.h()) {
                return;
            }
            this.f14430p1.setSelectedColorWhenNotInRGBMode(this.f14428i1.getSelectedColor());
        }
    }

    private void Wf(ae.g gVar) {
        Integer numD = gVar.d();
        if (numD != null) {
            this.f14428i1.setCurrentColorTemp(numD.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Xf(boolean z11) {
        this.Y.setVisibility(z11 ? 0 : 8);
        this.Z.setVisibility(z11 ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ag() {
        if (this.f14431v1 == null) {
            this.f14431v1 = SyncLocationDialogFragment.cd(getString(p.location_required_title), getString(p.location_required_text_circadian));
        }
        this.f14431v1.jd(getActivity(), "SmartBulbColorDetailFragment.TAG_INFO_DIALOG_FRAGMENT");
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ff, reason: merged with bridge method [inline-methods] */
    public dd.d i1() {
        return new f(this.f14413x, new dd.g(getActivity()));
    }

    @Override // com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment, dd.c
    public void Ya(ae.g gVar) {
        super.Ya(gVar);
        if (gVar.g() == LightMode.CIRCADIAN) {
            this.f14429p0.e(this.X);
        } else {
            this.f14429p0.e(gVar.k() ? this.Q : this.W);
        }
        zb(gVar);
        Vf();
    }

    @Override // com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment
    protected int je() {
        return j.fragment_lb_color_detail_old;
    }

    @Override // com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment
    protected void me(boolean z11) {
        super.me(z11);
        this.f14428i1.setDrawColorPicker(z11);
        this.f14428i1.setColorPanelOn(z11);
        this.f14428i1.setActivated(z11);
        this.f14430p1.setDrawColorPicker(z11);
        this.f14430p1.setColorPanelOn(z11);
        this.f14430p1.setActivated(z11);
    }

    @Override // com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        int i11 = i.whiteTab;
        this.Q = (RadioButtonPlus) viewOnCreateView.findViewById(i11);
        int i12 = i.colorTab;
        this.W = (RadioButtonPlus) viewOnCreateView.findViewById(i12);
        int i13 = i.circadianTab;
        this.X = (RadioButtonPlus) viewOnCreateView.findViewById(i13);
        this.Y = viewOnCreateView.findViewById(i.normalModePanel);
        this.Z = (SmartBulbDetailCircadianView) viewOnCreateView.findViewById(i.circadianModePanel);
        this.f14426b1 = (ViewSwitcher) viewOnCreateView.findViewById(i.whiteColorSwitcher);
        WhiteGradientView whiteGradientView = (WhiteGradientView) viewOnCreateView.findViewById(i.whiteLightPanel);
        this.f14428i1 = whiteGradientView;
        whiteGradientView.g(com.tplink.hellotp.ui.d.a(true));
        this.f14430p1 = (ColorGradientView) viewOnCreateView.findViewById(i.colorPanel);
        g gVar = new g(viewOnCreateView, i11, i12, i13);
        this.f14429p0 = gVar;
        gVar.d(this.f14432x1);
        this.f14429p0.e(this.W);
        this.f14428i1.setOnClickListener(this.M1);
        this.f14428i1.setOnColorChangedListener(this.V1);
        this.f14430p1.setOnClickListener(this.M1);
        this.f14430p1.setOnColorChangedListener(this.f14427b2);
        return viewOnCreateView;
    }

    @Override // com.tplink.hellotp.features.device.detail.light_old.AbstractSmartBulbDetailFragment, dd.c
    public void zb(ae.g gVar) {
        super.zb(gVar);
        if (gVar.g() == LightMode.CIRCADIAN) {
            this.f14430p1.setDrawColorPicker(false);
            this.f14428i1.setDrawColorPicker(false);
            this.f14409r.setActivated(false);
        } else if (gVar.j()) {
            boolean zK = gVar.k();
            this.f14428i1.setDrawColorPicker(zK);
            this.f14430p1.setDrawColorPicker(!zK);
            this.f14409r.setActivated(true);
        }
        Wf(gVar);
        Sf(gVar);
        Pf(gVar);
    }
}
