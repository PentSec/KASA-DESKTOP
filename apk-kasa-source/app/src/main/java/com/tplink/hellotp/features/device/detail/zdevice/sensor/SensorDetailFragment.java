package com.tplink.hellotp.features.device.detail.zdevice.sensor;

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
import com.tplink.hellotp.features.device.detail.zdevice.view.ZDeviceBatteryView;
import com.tplink.hellotp.features.device.detail.zdevice.view.ZDeviceLastEventView;
import com.tplink.hellotp.features.device.detail.zdevice.view.ZDeviceStatusView;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.sensor.impl.SensorDeviceState;
import com.tplinkra.iot.devices.sensor.impl.SensorStatus;
import jd.c;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SensorDetailFragment extends AbstractZDeviceDetailFragment<Object, kd.a> implements c {
    private ZDeviceBatteryView A;
    private Handler H;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ZDeviceStatusView f14661y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ZDeviceLastEventView f14662z;
    private Long B = Long.valueOf(WorkRequest.MIN_BACKOFF_MILLIS);
    private Runnable I = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SensorDetailFragment.this.getPresenter() != 0) {
                ((kd.a) SensorDetailFragment.this.getPresenter()).a7();
                if (SensorDetailFragment.this.H != null) {
                    SensorDetailFragment.this.H.postDelayed(this, SensorDetailFragment.this.B.longValue());
                }
            }
        }
    }

    public static SensorDetailFragment je(String str) {
        SensorDetailFragment sensorDetailFragment = new SensorDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString(AbstractZDeviceDetailFragment.f14636x, str);
        sensorDetailFragment.setArguments(bundle);
        return sensorDetailFragment;
    }

    private void le() {
        this.f14637i = Ed();
        this.f14661y = (ZDeviceStatusView) this.f21518b.findViewById(i.sensor_state_view);
        this.f14662z = (ZDeviceLastEventView) this.f21518b.findViewById(i.last_event_view);
        this.A = (ZDeviceBatteryView) this.f21518b.findViewById(i.sensor_battery_view);
    }

    private void me() {
        if (TextUtils.isEmpty(this.f14637i)) {
            return;
        }
        DeviceContext deviceContextZ = this.f21517a.c().z(this.f14637i);
        this.f14661y.h(deviceContextZ);
        this.f14662z.g(deviceContextZ);
        this.A.b(deviceContextZ);
        Wd(deviceContextZ);
    }

    private void ne() {
        if (this.H == null) {
            this.H = new Handler();
        }
        this.H.removeCallbacks(this.I);
        this.H.postDelayed(this.I, this.B.longValue());
    }

    private void pe() {
        Handler handler = this.H;
        if (handler != null) {
            handler.removeCallbacks(this.I);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.zdevice.AbstractZDeviceDetailFragment
    protected int Gd() {
        return j.fragment_sensor_detail;
    }

    @Override // jd.c
    public void U2(DeviceContext deviceContext) {
        this.f14661y.h(deviceContext);
        this.A.b(deviceContext);
        this.f14662z.g(deviceContext);
        Wd(deviceContext);
    }

    @Override // com.tplink.hellotp.features.device.detail.zdevice.AbstractZDeviceDetailFragment
    protected void Wd(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return;
        }
        boolean zA = new d(deviceContext).a();
        if (deviceContext.getDeviceState() == null || !(deviceContext.getDeviceState() instanceof SensorDeviceState)) {
            return;
        }
        SensorDeviceState sensorDeviceState = (SensorDeviceState) deviceContext.getDeviceState();
        if (sensorDeviceState.getSensorStatus() == null || sensorDeviceState.getSensorStatus() != SensorStatus.TRIGGERED) {
            this.f14641q.setTriggered(false);
        } else {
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
    /* JADX INFO: renamed from: fe, reason: merged with bridge method [inline-methods] */
    public kd.a i1() {
        return new jd.d(this.f21517a.c(), this.f14637i, zd0.a.t(this.f21517a));
    }

    @Override // com.tplink.hellotp.features.device.detail.zdevice.AbstractZDeviceDetailFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = super.onCreateView(layoutInflater, viewGroup, bundle);
        le();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ve0.c.b().s(getPresenter());
        pe();
    }

    @Override // com.tplink.hellotp.features.device.detail.zdevice.AbstractZDeviceDetailFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        me();
        ne();
        ve0.c.b().n(getPresenter());
    }
}
