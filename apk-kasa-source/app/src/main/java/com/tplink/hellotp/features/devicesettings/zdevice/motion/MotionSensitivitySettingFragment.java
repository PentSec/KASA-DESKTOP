package com.tplink.hellotp.features.devicesettings.zdevice.motion;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.sensor.impl.SensorDeviceState;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class MotionSensitivitySettingFragment extends AbstractMvpFragment<hh.b, hh.a> implements hh.b {
    public static final String A = "MotionSensitivitySettingFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f17668i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f17669k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f17670o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f17671p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f17672q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f17673r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f17674s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f17675v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private DeviceContext f17676w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View.OnClickListener f17677x = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View.OnClickListener f17678y = new b();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View.OnClickListener f17679z = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MotionSensitivitySettingFragment.this.ce(i.panel_more_sensitive);
            MotionSensitivitySettingFragment.this.Ed(MotionSensitivity.HIGH);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MotionSensitivitySettingFragment.this.ce(i.panel_normal_sensitive);
            MotionSensitivitySettingFragment.this.Ed(MotionSensitivity.NORMAL);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MotionSensitivitySettingFragment.this.ce(i.panel_less_sensitive);
            MotionSensitivitySettingFragment.this.Ed(MotionSensitivity.LOW);
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17683a;

        static {
            int[] iArr = new int[MotionSensitivity.values().length];
            f17683a = iArr;
            try {
                iArr[MotionSensitivity.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17683a[MotionSensitivity.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17683a[MotionSensitivity.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ed(MotionSensitivity motionSensitivity) {
        if (getPresenter() != null) {
            L(true);
            getPresenter().t4(this.f17676w, motionSensitivity);
        }
    }

    private void Ld(DeviceContext deviceContext) {
        SensorDeviceState sensorDeviceState = (SensorDeviceState) td0.b.e(deviceContext, SensorDeviceState.class);
        if (sensorDeviceState == null) {
            return;
        }
        l3(MotionSensitivity.fromValue(sensorDeviceState.getSensitivity()));
    }

    private void Od() {
        if (getArguments() != null) {
            String string = getArguments().getString("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(string)) {
                this.f17676w = x7.i.u().c().z(string);
            }
        }
        if (this.f17676w == null) {
            this.f17676w = new DeviceContextImpl();
        }
    }

    public static MotionSensitivitySettingFragment Sd(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        MotionSensitivitySettingFragment motionSensitivitySettingFragment = new MotionSensitivitySettingFragment();
        motionSensitivitySettingFragment.setArguments(bundle);
        return motionSensitivitySettingFragment;
    }

    private void Wd(DeviceContext deviceContext) {
        Ld(deviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ce(int i11) {
        if (i11 == i.panel_more_sensitive) {
            this.f17673r.setVisibility(0);
            this.f17674s.setVisibility(4);
            this.f17675v.setVisibility(4);
        } else if (i11 == i.panel_normal_sensitive) {
            this.f17673r.setVisibility(4);
            this.f17674s.setVisibility(0);
            this.f17675v.setVisibility(4);
        } else if (i11 == i.panel_less_sensitive) {
            this.f17673r.setVisibility(4);
            this.f17674s.setVisibility(4);
            this.f17675v.setVisibility(0);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public hh.a td() {
        return new com.tplink.hellotp.features.devicesettings.zdevice.motion.a(zd0.a.s(getContext()), this.f21517a.c());
    }

    @Override // hh.b
    public void L(boolean z11) {
        if (z11) {
            this.f17669k.setVisibility(0);
            this.f17668i.setVisibility(4);
        } else {
            this.f17669k.setVisibility(4);
            this.f17668i.setVisibility(0);
        }
    }

    @Override // hh.b
    public void l3(MotionSensitivity motionSensitivity) {
        int i11 = d.f17683a[motionSensitivity.ordinal()];
        if (i11 == 1) {
            ce(i.panel_more_sensitive);
            return;
        }
        if (i11 == 2) {
            ce(i.panel_normal_sensitive);
        } else if (i11 != 3) {
            ce(i.panel_normal_sensitive);
        } else {
            ce(i.panel_less_sensitive);
        }
    }

    @Override // hh.b
    public void n(IOTResponse iOTResponse) {
        Toast.makeText(getContext(), getResources().getString(p.error_try_again_later), 0).show();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_motion_sensitivity_setting, viewGroup, false);
        Od();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f17669k = view.findViewById(i.progress_indicator);
        View viewFindViewById = view.findViewById(i.sensitivity_chooser_view);
        this.f17668i = viewFindViewById;
        View viewFindViewById2 = viewFindViewById.findViewById(i.panel_more_sensitive);
        this.f17670o = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f17677x);
        this.f17673r = this.f17670o.findViewById(i.more_sensitive_check_view);
        View viewFindViewById3 = this.f17668i.findViewById(i.panel_normal_sensitive);
        this.f17671p = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this.f17678y);
        this.f17674s = this.f17671p.findViewById(i.normal_sensitive_check_view);
        View viewFindViewById4 = this.f17668i.findViewById(i.panel_less_sensitive);
        this.f17672q = viewFindViewById4;
        viewFindViewById4.setOnClickListener(this.f17679z);
        this.f17675v = this.f17672q.findViewById(i.less_sensitive_check_view);
        Wd(this.f17676w);
    }
}
