package com.tplink.hellotp.features.device.detail.zdevice.lock;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.tplink.hellotp.features.device.d;
import com.tplink.hellotp.features.device.detail.zdevice.AbstractZDeviceDetailFragment;
import com.tplink.hellotp.features.device.detail.zdevice.lock.view.LockSwitchButton;
import com.tplink.hellotp.features.device.detail.zdevice.view.ZDeviceBatteryView;
import com.tplink.hellotp.features.device.detail.zdevice.view.ZDeviceLastEventView;
import com.tplink.hellotp.features.device.detail.zdevice.view.ZDeviceStatusView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.lock.impl.LockDeviceState;
import com.tplinkra.iot.devices.lock.impl.LockState;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class LockDetailFragment extends AbstractZDeviceDetailFragment<com.tplink.hellotp.features.device.detail.zdevice.lock.b, com.tplink.hellotp.features.device.detail.zdevice.lock.a> implements com.tplink.hellotp.features.device.detail.zdevice.lock.b {
    private ZDeviceLastEventView A;
    private ZDeviceBatteryView B;
    private Handler I;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private LockSwitchButton f14650y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ZDeviceStatusView f14651z;
    private Long H = Long.valueOf(WorkRequest.MIN_BACKOFF_MILLIS);
    private Runnable L = new a();
    private View.OnClickListener M = new b();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (LockDetailFragment.this.getPresenter() != 0) {
                ((com.tplink.hellotp.features.device.detail.zdevice.lock.a) LockDetailFragment.this.getPresenter()).a7();
                if (LockDetailFragment.this.I != null) {
                    LockDetailFragment.this.I.postDelayed(this, LockDetailFragment.this.H.longValue());
                }
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LockState lockStateRe;
            DeviceContext deviceContextZ = ((TPFragment) LockDetailFragment.this).f21517a.c().z(((AbstractZDeviceDetailFragment) LockDetailFragment.this).f14637i);
            if (deviceContextZ == null || (lockStateRe = LockDetailFragment.this.re(deviceContextZ)) == null) {
                return;
            }
            if (lockStateRe.equals(LockState.DOOR_LOCK_ON)) {
                ((com.tplink.hellotp.features.device.detail.zdevice.lock.a) LockDetailFragment.this.getPresenter()).g2(false);
            } else {
                ((com.tplink.hellotp.features.device.detail.zdevice.lock.a) LockDetailFragment.this.getPresenter()).g2(true);
            }
            LockDetailFragment.this.f14650y.a(true);
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14654a;

        static {
            int[] iArr = new int[LockState.values().length];
            f14654a = iArr;
            try {
                iArr[LockState.DOOR_LOCK_ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14654a[LockState.DOOR_LOCK_OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void De() {
        Handler handler = this.I;
        if (handler != null) {
            handler.removeCallbacks(this.L);
        }
    }

    private void Fe(DeviceContext deviceContext) {
        if (re(deviceContext) == null) {
            return;
        }
        LockState lockStateRe = re(deviceContext);
        boolean zQ = td0.b.q(deviceContext);
        if (lockStateRe == null) {
            return;
        }
        int i11 = c.f14654a[lockStateRe.ordinal()];
        if (i11 == 1) {
            this.f14650y.a(zQ);
            this.f14650y.setChecked(true);
        } else {
            if (i11 != 2) {
                return;
            }
            this.f14650y.a(zQ);
            this.f14650y.setChecked(false);
        }
    }

    private void Sd() {
        this.f14650y = (LockSwitchButton) this.f21518b.findViewById(i.lock_switch);
        this.f14651z = (ZDeviceStatusView) this.f21518b.findViewById(i.sensor_state_view);
        this.A = (ZDeviceLastEventView) this.f21518b.findViewById(i.last_event_view);
        this.B = (ZDeviceBatteryView) this.f21518b.findViewById(i.sensor_battery_view);
        ve();
        this.f14650y.setOnClickListener(this.M);
    }

    public static LockDetailFragment pe(String str) {
        LockDetailFragment lockDetailFragment = new LockDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString(AbstractZDeviceDetailFragment.f14636x, str);
        lockDetailFragment.setArguments(bundle);
        return lockDetailFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public LockState re(DeviceContext deviceContext) {
        if (td0.b.e(deviceContext, LockDeviceState.class) != null) {
            return ((LockDeviceState) deviceContext.getDeviceState()).getLockState();
        }
        return null;
    }

    private void ve() {
        if (TextUtils.isEmpty(this.f14637i)) {
            return;
        }
        U2(this.f21517a.c().z(this.f14637i));
    }

    private void xe() {
        if (this.I == null) {
            this.I = new Handler();
        }
        this.I.removeCallbacks(this.L);
        this.I.postDelayed(this.L, this.H.longValue());
    }

    @Override // com.tplink.hellotp.features.device.detail.zdevice.AbstractZDeviceDetailFragment
    protected int Gd() {
        return j.fragment_device_detail_lock;
    }

    @Override // jd.c
    public void U2(DeviceContext deviceContext) {
        this.f14651z.h(deviceContext);
        this.A.g(deviceContext);
        this.B.b(deviceContext);
        Fe(deviceContext);
        Wd(deviceContext);
    }

    @Override // com.tplink.hellotp.features.device.detail.zdevice.AbstractZDeviceDetailFragment
    protected void Wd(DeviceContext deviceContext) {
        if (re(deviceContext) == null) {
            return;
        }
        boolean zA = new d(deviceContext).a();
        LockState lockStateRe = re(deviceContext);
        if (lockStateRe == null) {
            return;
        }
        int i11 = c.f14654a[lockStateRe.ordinal()];
        if (i11 == 1) {
            this.f14641q.setTriggered(false);
        } else if (i11 == 2) {
            this.f14641q.setTriggered(true);
        }
        this.f14641q.setActivated(zA);
        this.f14642r.setActivated(zA);
        this.f14642r.setImageDrawable(this.f14643s.a(deviceContext));
    }

    @Override // jd.c
    public void a(String str) {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        Toast.makeText(getActivity(), str, 0).show();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: ne, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.detail.zdevice.lock.a i1() {
        return new com.tplink.hellotp.features.device.detail.zdevice.lock.c(this.f21517a.c(), this.f14637i, zd0.a.t(this.f21517a));
    }

    @Override // com.tplink.hellotp.features.device.detail.zdevice.AbstractZDeviceDetailFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = super.onCreateView(layoutInflater, viewGroup, bundle);
        Sd();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ve0.c.b().s(getPresenter());
        De();
    }

    @Override // com.tplink.hellotp.features.device.detail.zdevice.AbstractZDeviceDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ve();
        xe();
        ve0.c.b().n(getPresenter());
    }
}
