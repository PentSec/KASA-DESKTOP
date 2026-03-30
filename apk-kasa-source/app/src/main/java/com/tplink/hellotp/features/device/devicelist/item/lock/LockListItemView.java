package com.tplink.hellotp.features.device.devicelist.item.lock;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import cn.f;
import com.tplink.common.l;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.hellotp.features.device.detail.zdevice.ZDeviceDetailActivity;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView;
import com.tplink.hellotp.features.device.devicelist.item.sensor.SensorListItemView;
import com.tplink.hellotp.ui.TriggeredStateContainerView;
import com.tplink.hellotp.util.q;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.lock.impl.LockDeviceState;
import com.tplinkra.iot.devices.lock.impl.LockState;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class LockListItemView extends AbstractDeviceListItemView<b, com.tplink.hellotp.features.device.devicelist.item.lock.a, DeviceListItemViewModel> implements b {
    private static final String P = SensorListItemView.class.getSimpleName();
    private ImageView A;
    private View B;
    private TextView H;
    private DevicePowerButtonView I;
    private TriggeredStateContainerView L;
    private View.OnClickListener M;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!((DeviceListItemViewModel) ((AbstractDeviceListItemView) LockListItemView.this).f14986e).a()) {
                LockListItemView.this.setLockButtonView(true, false, false);
                return;
            }
            boolean zA = LockListItemView.this.I.a();
            if (LockListItemView.this.getPresenter() != 0) {
                if (((AbstractDeviceListItemView) LockListItemView.this).f14987f != null) {
                    ((AbstractDeviceListItemView) LockListItemView.this).f14987f.Z(f.f2106q.intValue());
                }
                LockListItemView.this.I.c(true);
                ((com.tplink.hellotp.features.device.devicelist.item.lock.a) LockListItemView.this.getPresenter()).L2((DeviceListItemViewModel) ((AbstractDeviceListItemView) LockListItemView.this).f14986e, zA);
            }
        }
    }

    public LockListItemView(Context context) {
        super(context);
        this.M = new a();
    }

    private boolean i0(DeviceContext deviceContext) {
        try {
            LockDeviceState lockDeviceState = (LockDeviceState) deviceContext.getDeviceState();
            if (lockDeviceState == null || lockDeviceState.getLockState() == null) {
                return false;
            }
            return lockDeviceState.getLockState() == LockState.DOOR_LOCK_OFF;
        } catch (ClassCastException e11) {
            r.b(P, Log.getStackTraceString(e11));
            return false;
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    public void A(Activity activity, int i11) {
        VM vm2 = this.f14986e;
        if (vm2 != 0) {
            ZDeviceDetailActivity.sh(activity, ((DeviceListItemViewModel) vm2).c().getDeviceId());
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void f(DeviceListItemViewModel deviceListItemViewModel) {
        super.f(deviceListItemViewModel);
        if (deviceListItemViewModel != null) {
            td.a aVarA = td.c.a(deviceListItemViewModel.c(), getResources(), new q(getContext()));
            if (deviceListItemViewModel.a()) {
                LockDeviceState lockDeviceState = (LockDeviceState) td0.b.e(deviceListItemViewModel.c(), LockDeviceState.class);
                if (lockDeviceState != null) {
                    boolean z11 = lockDeviceState.getLockState() != null && lockDeviceState.getLockState() == LockState.DOOR_LOCK_ON;
                    boolean zQ = td0.b.q(deviceListItemViewModel.c());
                    this.I.setVisibility(0);
                    setLockButtonView(z11, deviceListItemViewModel.a(), zQ);
                }
                e0(aVarA);
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.devicelist.item.lock.a i1() {
        return new c(zd0.a.s(getContext()), i.u().c().getDiscoveryManager());
    }

    public void e0(td.a aVar) {
        this.B.setVisibility(0);
        String strC = aVar.c();
        this.H.setText(strC);
        this.A.setImageResource(aVar.a());
        this.B.setVisibility(TextUtils.isEmpty(strC) ^ true ? 0 : 8);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.L = (TriggeredStateContainerView) findViewById(u7.i.triggered_container_view);
        DevicePowerButtonView devicePowerButtonView = (DevicePowerButtonView) findViewById(u7.i.power_button_view);
        this.I = devicePowerButtonView;
        devicePowerButtonView.setOnClickListener(this.M);
        View viewFindViewById = findViewById(u7.i.lock_status_info);
        this.B = viewFindViewById;
        this.A = (ImageView) viewFindViewById.findViewById(u7.i.lock_status_icon);
        this.H = (TextView) this.B.findViewById(u7.i.lock_status_text);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.lock.b
    public void q(IOTResponse iOTResponse) {
        String msg = iOTResponse.getMsg();
        if (com.tplink.common.i.j(msg)) {
            l.b(getContext(), getResources().getString(p.error_not_connect_to_device));
            return;
        }
        l.b(getContext(), getResources().getString(p.error_fail_to_control) + ((DeviceListItemViewModel) this.f14986e).getName() + ", error: " + msg);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void setDeviceImage(xa.a aVar) {
        DeviceListItemViewModel deviceListItemViewModel = (DeviceListItemViewModel) aVar;
        boolean zI0 = i0(deviceListItemViewModel.c());
        boolean zA = deviceListItemViewModel.a();
        this.L.setActivated(zA);
        this.L.setTriggered(zI0);
        this.f14989i.setActivated(zA);
        y(this.f14989i, deviceListItemViewModel, zA);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.lock.b
    public void setLockButtonView(boolean z11, boolean z12, boolean z13) {
        setPowerButtonView(z11, z12);
        this.I.setVisibility(z12 ? 0 : 4);
        this.I.setPowerState(z11);
        this.I.setEnabled(z12);
        this.I.c(z13);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void setOnlineStateView(xa.a aVar) {
        super.setOnlineStateView(aVar);
        if (aVar.a()) {
            return;
        }
        this.I.setVisibility(8);
        this.B.setVisibility(8);
    }

    public LockListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.M = new a();
    }

    public LockListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.M = new a();
    }
}
