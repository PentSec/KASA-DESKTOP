package com.tplink.hellotp.features.onboarding.dimmercalibration.configminmaxthreshold;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cn.n;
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
public class SetMinThresholdFragment extends AbstractMvpFragment<vi.b, vi.a> implements vi.b {
    public static final String L = "SetMinThresholdFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ui.a f18763i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f18764k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f18765o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DimmerSlidingBar f18766p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f18767q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private n f18768r = new n(1.0d, 350.0d);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Handler f18769s = new Handler();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f18770v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Integer f18771w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f18772x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private DimmerSlidingBar.d f18773y = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View.OnClickListener f18774z = new b();
    private View.OnClickListener A = new c();
    private View.OnClickListener B = new d();
    private View.OnClickListener H = new e();
    private Runnable I = new f();

    class a implements DimmerSlidingBar.d {
        a() {
        }

        @Override // com.tplink.hellotp.ui.dimmerslidingbar.DimmerSlidingBar.d
        public void b(int i11) {
            r.a("calibrate_brightness: ", System.currentTimeMillis() + "");
            if (SetMinThresholdFragment.this.f18768r.c()) {
                return;
            }
            SetMinThresholdFragment.this.f18770v = -1;
            SetMinThresholdFragment.this.getPresenter().J6(SetMinThresholdFragment.this.f18764k, i11, SetMinThresholdFragment.this.f18771w);
        }

        @Override // com.tplink.hellotp.ui.dimmerslidingbar.DimmerSlidingBar.d
        public void c(int i11) {
            if (SetMinThresholdFragment.this.f18768r.c()) {
                SetMinThresholdFragment.this.f18770v = i11;
            } else {
                SetMinThresholdFragment.this.f18770v = -1;
                SetMinThresholdFragment.this.getPresenter().J6(SetMinThresholdFragment.this.f18764k, i11, SetMinThresholdFragment.this.f18771w);
            }
            DimmerSlidingBar dimmerSlidingBar = SetMinThresholdFragment.this.f18766p;
            SetMinThresholdFragment setMinThresholdFragment = SetMinThresholdFragment.this;
            dimmerSlidingBar.announceForAccessibility(setMinThresholdFragment.getString(p.talkback_dimmer_light_level, Integer.valueOf(setMinThresholdFragment.f18766p.getLevel())));
            SetMinThresholdFragment.this.f18766p.setContentDescription(SetMinThresholdFragment.this.ne());
        }

        @Override // com.tplink.hellotp.ui.dimmerslidingbar.DimmerSlidingBar.d
        public void d(int i11) {
            SetMinThresholdFragment.this.f18767q.setY((SetMinThresholdFragment.this.f18766p.getBottom() - i11) - (SetMinThresholdFragment.this.f18767q.getHeight() / 2));
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SetMinThresholdFragment.this.f18763i != null) {
                SetMinThresholdFragment.this.f18769s.removeCallbacks(SetMinThresholdFragment.this.I);
                SetMinThresholdFragment.this.f18763i.v3();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SetMinThresholdFragment.this.f18763i != null) {
                SetMinThresholdFragment.this.f18763i.o9();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SetMinThresholdFragment.this.getActivity() == null) {
                return;
            }
            if (SetMinThresholdFragment.this.f18772x) {
                SetMinThresholdFragment.this.f18763i.Eb();
            } else {
                SetMinThresholdFragment.this.getActivity().onBackPressed();
            }
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SetMinThresholdFragment.this.f18763i != null) {
                SetMinThresholdFragment.this.f18763i.V9();
            }
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SetMinThresholdFragment.this.f18770v != -1) {
                SetMinThresholdFragment.this.getPresenter().J6(SetMinThresholdFragment.this.f18764k, SetMinThresholdFragment.this.f18770v, SetMinThresholdFragment.this.f18771w);
                SetMinThresholdFragment.this.f18770v = -1;
                SetMinThresholdFragment.this.f18768r.a();
            }
            SetMinThresholdFragment.this.f18769s.postDelayed(SetMinThresholdFragment.this.I, 350L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void me() {
        /*
            r2 = this;
            android.os.Bundle r0 = r2.getArguments()
            if (r0 != 0) goto L7
            return
        L7:
            android.os.Bundle r0 = r2.getArguments()
            java.lang.String r1 = "ARGS_DEVICE_CONTEXT"
            java.io.Serializable r0 = r0.getSerializable(r1)
            com.tplinkra.iot.devices.DeviceContext r0 = (com.tplinkra.iot.devices.DeviceContext) r0
            r2.f18764k = r0
            android.os.Bundle r0 = r2.getArguments()
            java.lang.String r1 = "ARGS_IS_ONBOARDING_FLOW"
            boolean r0 = r0.getBoolean(r1)
            r2.f18765o = r0
            com.tplinkra.iot.devices.DeviceContext r0 = r2.f18764k
            java.lang.Integer r0 = r0.getMaxThresholdEnable()
            if (r0 == 0) goto L37
            com.tplinkra.iot.devices.DeviceContext r0 = r2.f18764k
            java.lang.Integer r0 = r0.getMaxThresholdEnable()
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L37
            goto L38
        L37:
            r1 = 0
        L38:
            r2.f18772x = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.onboarding.dimmercalibration.configminmaxthreshold.SetMinThresholdFragment.me():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String ne() {
        return String.format("%s %s", String.format("%s, %s", getString(p.talkback_dimmer_light_level, Integer.valueOf(this.f18766p.getLevel())), getString(p.talkback_dimmer_light_level_slide_bar)), getString(p.talkback_double_tap_drag_tip));
    }

    public static SetMinThresholdFragment pe(@NonNull DeviceContext deviceContext, @NonNull boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("ARGS_DEVICE_CONTEXT", (DeviceContextImpl) deviceContext);
        bundle.putBoolean("ARGS_IS_ONBOARDING_FLOW", z11);
        SetMinThresholdFragment setMinThresholdFragment = new SetMinThresholdFragment();
        setMinThresholdFragment.setArguments(bundle);
        return setMinThresholdFragment;
    }

    private String re() {
        return DeviceRegistry.SmartPlug.KP405.equals(this.f18764k.getModel()) ? getString(p.qig_set_dimmer_range_message, getString(p.device_short_name_kp405)) : getString(p.qig_set_dimmer_range_message, getString(p.smart_dimmer));
    }

    @Override // vi.b
    public void h8(int i11, boolean z11) {
        if (this.f18765o) {
            this.f18766p.setUIWithValue(23, z11);
        } else {
            this.f18766p.setUIWithValue(i11, z11);
        }
        this.f18766p.setContentDescription(ne());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: le, reason: merged with bridge method [inline-methods] */
    public vi.a i1() {
        return new vi.c(td0.c.o(zd0.a.s(getActivity())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof ui.a) {
            this.f18763i = (ui.a) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_set_min_threshold, viewGroup, false);
        me();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f18769s.removeCallbacks(this.I);
        super.onDestroy();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        DimmerSlidingBar dimmerSlidingBar = (DimmerSlidingBar) view.findViewById(i.dimmer_sliding_bar);
        this.f18766p = dimmerSlidingBar;
        dimmerSlidingBar.setDimmerSlidingBarListener(this.f18773y);
        this.f18767q = (TextView) view.findViewById(i.current_min_bright_text);
        ((TextView) view.findViewById(i.text_subtitle)).setText(re());
        getPresenter().J5(this.f18764k);
        view.findViewById(i.button_test).setOnClickListener(this.f18774z);
        view.findViewById(i.button_help).setOnClickListener(this.A);
        view.findViewById(i.image_nav_back).setOnClickListener(this.B);
        int i11 = i.text_nav_action;
        view.findViewById(i11).setOnClickListener(this.H);
        if (!DeviceRegistry.SmartPlug.KP405.equals(this.f18764k.getModel()) || !this.f18765o) {
            view.findViewById(i11).setVisibility(8);
        }
        this.f18769s.postDelayed(this.I, 350L);
    }

    @Override // vi.b
    public void v7(Integer num, boolean z11) {
        this.f18771w = num;
    }
}
