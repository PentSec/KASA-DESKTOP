package com.tplink.hellotp.features.onboarding.dimmercalibration.configminmaxthreshold;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.dimmerslidingbar.DimmerSlidingBar;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SetMaxThresholdFragment extends AbstractMvpFragment<vi.b, vi.a> implements vi.b {
    public static final String A = "SetMaxThresholdFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ui.a f18746i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f18747k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f18748o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DimmerSlidingBar f18749p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f18750q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Integer f18751r = 23;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Integer f18752s = 100;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DimmerSlidingBar.d f18753v = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnClickListener f18754w = new b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View.OnClickListener f18755x = new c();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View.OnClickListener f18756y = new d();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View.OnClickListener f18757z = new e();

    class a implements DimmerSlidingBar.d {
        a() {
        }

        @Override // com.tplink.hellotp.ui.dimmerslidingbar.DimmerSlidingBar.d
        public void b(int i11) {
            r.a("calibrate_brightness: ", System.currentTimeMillis() + "");
            SetMaxThresholdFragment.this.f18752s = Integer.valueOf(i11);
            SetMaxThresholdFragment.this.getPresenter().J6(SetMaxThresholdFragment.this.f18747k, SetMaxThresholdFragment.this.f18751r.intValue(), Integer.valueOf(i11));
        }

        @Override // com.tplink.hellotp.ui.dimmerslidingbar.DimmerSlidingBar.d
        public void c(int i11) {
            SetMaxThresholdFragment.this.f18752s = Integer.valueOf(i11);
            SetMaxThresholdFragment.this.getPresenter().J6(SetMaxThresholdFragment.this.f18747k, SetMaxThresholdFragment.this.f18751r.intValue(), Integer.valueOf(i11));
            DimmerSlidingBar dimmerSlidingBar = SetMaxThresholdFragment.this.f18749p;
            SetMaxThresholdFragment setMaxThresholdFragment = SetMaxThresholdFragment.this;
            dimmerSlidingBar.announceForAccessibility(setMaxThresholdFragment.getString(p.talkback_dimmer_light_level, Integer.valueOf(setMaxThresholdFragment.f18749p.getLevel())));
            SetMaxThresholdFragment.this.f18749p.setContentDescription(SetMaxThresholdFragment.this.fe());
        }

        @Override // com.tplink.hellotp.ui.dimmerslidingbar.DimmerSlidingBar.d
        public void d(int i11) {
            SetMaxThresholdFragment.this.f18750q.setY((SetMaxThresholdFragment.this.f18749p.getBottom() - i11) - (SetMaxThresholdFragment.this.f18750q.getHeight() / 2));
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SetMaxThresholdFragment.this.f18746i != null) {
                SetMaxThresholdFragment.this.getPresenter().J6(SetMaxThresholdFragment.this.f18747k, SetMaxThresholdFragment.this.f18751r.intValue(), SetMaxThresholdFragment.this.f18752s);
                SetMaxThresholdFragment.this.f18746i.E6();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SetMaxThresholdFragment.this.f18746i != null) {
                SetMaxThresholdFragment.this.f18746i.o9();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SetMaxThresholdFragment.this.getActivity() == null) {
                return;
            }
            SetMaxThresholdFragment.this.getActivity().onBackPressed();
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SetMaxThresholdFragment.this.f18746i != null) {
                SetMaxThresholdFragment.this.f18746i.V9();
            }
        }
    }

    private void de() {
        if (getArguments() == null) {
            return;
        }
        this.f18747k = (DeviceContext) getArguments().getSerializable("ARGS_DEVICE_CONTEXT");
        this.f18748o = getArguments().getBoolean("ARGS_IS_ONBOARDING_FLOW");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String fe() {
        return String.format("%s %s", String.format("%s, %s", getString(p.talkback_dimmer_light_level, Integer.valueOf(this.f18749p.getLevel())), getString(p.talkback_dimmer_max_light_level_slide_bar)), getString(p.talkback_double_tap_drag_tip));
    }

    public static SetMaxThresholdFragment je(@NonNull DeviceContext deviceContext, @NonNull boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("ARGS_DEVICE_CONTEXT", (DeviceContextImpl) deviceContext);
        bundle.putBoolean("ARGS_IS_ONBOARDING_FLOW", z11);
        SetMaxThresholdFragment setMaxThresholdFragment = new SetMaxThresholdFragment();
        setMaxThresholdFragment.setArguments(bundle);
        return setMaxThresholdFragment;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: ce, reason: merged with bridge method [inline-methods] */
    public vi.a i1() {
        return new vi.c(td0.c.o(zd0.a.s(getActivity())));
    }

    @Override // vi.b
    public void h8(int i11, boolean z11) {
        if (this.f18748o) {
            return;
        }
        this.f18751r = Integer.valueOf(i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof ui.a) {
            this.f18746i = (ui.a) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_set_max_threshold, viewGroup, false);
        de();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        DimmerSlidingBar dimmerSlidingBar = (DimmerSlidingBar) view.findViewById(i.dimmer_sliding_bar);
        this.f18749p = dimmerSlidingBar;
        dimmerSlidingBar.setDimmerSlidingBarListener(this.f18753v);
        this.f18749p.setForMaxThreshold();
        this.f18750q = (TextView) view.findViewById(i.current_max_bright_text);
        getPresenter().J5(this.f18747k);
        view.findViewById(i.button_next).setOnClickListener(this.f18754w);
        view.findViewById(i.button_help).setOnClickListener(this.f18755x);
        view.findViewById(i.image_nav_back).setOnClickListener(this.f18756y);
        int i11 = i.text_nav_action;
        view.findViewById(i11).setOnClickListener(this.f18757z);
        if (DeviceRegistry.SmartPlug.KP405.equals(this.f18747k.getModel()) && this.f18748o) {
            return;
        }
        view.findViewById(i11).setVisibility(8);
    }

    @Override // vi.b
    public void v7(Integer num, boolean z11) {
        if (this.f18748o || num == null) {
            this.f18749p.setUIWithValue(100, z11);
        } else {
            this.f18752s = num;
            this.f18749p.setUIWithValue(num.intValue(), z11);
        }
        this.f18749p.setContentDescription(fe());
    }
}
