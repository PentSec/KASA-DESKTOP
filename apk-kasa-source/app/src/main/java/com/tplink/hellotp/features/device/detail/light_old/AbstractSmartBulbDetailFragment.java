package com.tplink.hellotp.features.device.detail.light_old;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.hellotp.features.devicesettings.smartbulb_old.SBDeviceSettingActivity;
import com.tplink.hellotp.features.powerstats.light.SBPowerUsageActivity;
import com.tplink.hellotp.ui.NumberSeekBar;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.smarthome.ScheduleActivity;
import com.tplinkra.iot.devices.DeviceContext;
import dd.b;
import dd.c;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractSmartBulbDetailFragment<V extends dd.c, P extends dd.b<V>> extends AbstractMvpFragment<V, P> implements dd.c {
    private static final String P = AbstractSmartBulbDetailFragment.class.getSimpleName() + ".TAG_PROGRESS_DIALOG";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected Toolbar f14404i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected View f14405k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected TextView f14406o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected View f14407p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected DevicePowerButtonView f14408q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected NumberSeekBar f14409r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected AlertStyleDialogFragment f14410s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected View f14411v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected View f14412w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected String f14413x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f14414y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private SeekBar.OnSeekBarChangeListener f14415z = new c();
    private View.OnClickListener A = new d();
    private View.OnClickListener B = new e();
    private View.OnClickListener H = new f();
    private View.OnClickListener I = new g();
    private View.OnClickListener L = new h();
    private Runnable M = new i();

    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractSmartBulbDetailFragment.this.getActivity().finish();
            w00.a.i(AbstractSmartBulbDetailFragment.this.getActivity());
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AbstractSmartBulbDetailFragment.this.f14409r.isActivated()) {
                return;
            }
            AbstractSmartBulbDetailFragment.this.f14409r.setActivated(true);
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean zA = AbstractSmartBulbDetailFragment.this.f14408q.a();
            AbstractSmartBulbDetailFragment.this.f14408q.c(true);
            AbstractSmartBulbDetailFragment.this.le(zA);
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractSmartBulbDetailFragment.this.getActivity().startActivity(new Intent(AbstractSmartBulbDetailFragment.this.getActivity(), (Class<?>) ScheduleActivity.class));
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractSmartBulbDetailFragment.this.getActivity().startActivity(SBPowerUsageActivity.ph(AbstractSmartBulbDetailFragment.this.getActivity(), AbstractSmartBulbDetailFragment.this.f14413x));
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractSmartBulbDetailFragment.this.getActivity().startActivity(SBDeviceSettingActivity.qh(AbstractSmartBulbDetailFragment.this.getActivity(), AbstractSmartBulbDetailFragment.this.f14413x));
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractSmartBulbDetailFragment.this.xe();
            if (((AbstractMvpFragment) AbstractSmartBulbDetailFragment.this).f22611g != null) {
                ((dd.b) ((AbstractMvpFragment) AbstractSmartBulbDetailFragment.this).f22611g).F4(AbstractSmartBulbDetailFragment.this.f14413x);
                ((dd.b) ((AbstractMvpFragment) AbstractSmartBulbDetailFragment.this).f22611g).I4();
            }
        }
    }

    private void Cd(ae.g gVar) {
        if (this.f14408q.a()) {
            re(gVar);
        }
        Integer numH = gVar.h();
        if (numH != null) {
            Re(numH.intValue() == 1);
        }
    }

    private void de() {
        View view = getView();
        if (view != null) {
            view.removeCallbacks(this.M);
        }
    }

    private void fe() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f14413x = arguments.getString("EXTRA_KEY_DEVICE_ID");
        }
    }

    private void ne(DeviceContext deviceContext) {
        this.f14407p.setVisibility(org.apache.commons.lang.b.d(deviceContext.isLocal()) && !org.apache.commons.lang.b.d(deviceContext.isBoundToCloud()) ? 0 : 4);
    }

    private void pe() {
        Toolbar toolbar = this.f14404i;
        if (toolbar != null) {
            toolbar.setNavigationIcon(u7.h.icon_back);
            this.f14404i.setNavigationOnClickListener(new b());
        }
    }

    private void re(ae.g gVar) {
        Integer numC = gVar.c();
        if (numC != null) {
            this.f14409r.setNumber(numC.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xe() {
        View view = getView();
        if (view != null) {
            view.removeCallbacks(this.M);
            view.postDelayed(this.M, AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
        }
    }

    @Override // dd.c
    public void H6() {
        xe();
    }

    @Override // dd.c
    public void Re(boolean z11) {
        this.f14408q.c(false);
        this.f14408q.setPowerState(z11);
        me(z11);
    }

    @Override // dd.c
    public void Ya(ae.g gVar) {
        Cd(gVar);
        re(gVar);
    }

    protected abstract int je();

    protected void le(boolean z11) {
        ((dd.b) this.f22611g).Q5(z11);
        me(z11);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(je(), viewGroup, false);
        this.f14404i = (Toolbar) viewInflate.findViewById(u7.i.toolbar);
        this.f14405k = viewInflate.findViewById(u7.i.device_setting);
        this.f14406o = (TextView) viewInflate.findViewById(u7.i.device_title);
        this.f14407p = viewInflate.findViewById(u7.i.local_only);
        this.f14408q = (DevicePowerButtonView) viewInflate.findViewById(u7.i.device_power_button);
        this.f14409r = (NumberSeekBar) viewInflate.findViewById(u7.i.brightnessBar);
        View viewFindViewById = viewInflate.findViewById(u7.i.scheduleAndUsageContainer);
        this.f14411v = viewFindViewById.findViewById(u7.i.device_schedule);
        this.f14412w = viewFindViewById.findViewById(u7.i.device_usage);
        this.f14409r.setOnClickListener(this.A);
        this.f14409r.setOnSeekBarChangeListener(this.f14415z);
        this.f14409r.setActivated(true);
        this.f14408q.setOnClickListener(this.B);
        this.f14411v.setOnClickListener(this.H);
        this.f14412w.setOnClickListener(this.I);
        this.f14405k.setOnClickListener(this.L);
        pe();
        fe();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        de();
        super.onDestroyView();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        de();
        super.onPause();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((dd.b) this.f22611g).F4(this.f14413x);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        me(false);
        xe();
        ((dd.b) this.f22611g).F4(this.f14413x);
        ((dd.b) this.f22611g).a2();
    }

    @Override // dd.c
    public void tb() {
        this.f14408q.c(false);
        me(false);
        ve();
    }

    protected void ve() {
        if (this.f14410s == null) {
            AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getActivity());
            String string = getResources().getString(p.alert_device_unreachable_title);
            String string2 = getResources().getString(p.alert_device_unreachable_message);
            builderTc.setPositiveButton(p.button_ok_uppercase, new a());
            AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(string, string2, builderTc);
            this.f14410s = alertStyleDialogFragmentGd;
            alertStyleDialogFragmentGd.setCancelable(false);
        }
        if (this.f14410s.isVisible() || this.f14410s.isAdded()) {
            return;
        }
        this.f14410s.sd(getActivity(), AbstractSmartBulbDetailFragment.class.getSimpleName());
    }

    @Override // dd.c
    public void x2(DeviceContext deviceContext) {
        this.f14406o.setText(deviceContext.getDeviceAlias());
        ne(deviceContext);
    }

    @Override // dd.c
    public void zb(ae.g gVar) {
        Cd(gVar);
    }

    class c implements SeekBar.OnSeekBarChangeListener {
        c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            int iA;
            if (z11 && AbstractSmartBulbDetailFragment.this.f14409r.isActivated() && AbstractSmartBulbDetailFragment.this.f14408q.a() && AbstractSmartBulbDetailFragment.this.f14414y != (iA = AbstractSmartBulbDetailFragment.this.f14409r.a(i11))) {
                AbstractSmartBulbDetailFragment.this.f14414y = iA;
                ((dd.b) ((AbstractMvpFragment) AbstractSmartBulbDetailFragment.this).f22611g).M6(iA, false);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (AbstractSmartBulbDetailFragment.this.f14408q.a()) {
                ((dd.b) ((AbstractMvpFragment) AbstractSmartBulbDetailFragment.this).f22611g).M6(AbstractSmartBulbDetailFragment.this.f14409r.getNumber(), false);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }

    protected void me(boolean z11) {
    }
}
