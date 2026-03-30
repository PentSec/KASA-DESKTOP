package com.tplink.hellotp.features.device.devicelist.item.sensor;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.features.device.detail.zdevice.ZDeviceDetailActivity;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.NoMvpDeviceListItemView;
import com.tplink.hellotp.ui.TriggeredStateContainerView;
import com.tplink.hellotp.util.q;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.sensor.impl.SensorDeviceState;
import com.tplinkra.iot.devices.sensor.impl.SensorStatus;
import td.a;
import td.c;
import u7.f;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SensorListItemView extends NoMvpDeviceListItemView<DeviceListItemViewModel> {
    private static final String M = "SensorListItemView";
    private ImageView A;
    private View B;
    private TextView H;
    private TextView I;
    private TriggeredStateContainerView L;

    public SensorListItemView(Context context) {
        super(context);
    }

    private void S(DeviceListItemViewModel deviceListItemViewModel, a aVar) {
        boolean zW = W(deviceListItemViewModel.c());
        if (!this.f15000z) {
            this.I.setVisibility(0);
        }
        if (zW) {
            this.I.setTextColor(getResources().getColor(f.scarlet));
        } else {
            this.I.setTextColor(getResources().getColor(f.warm_grey_alt));
        }
        this.I.setText(aVar.b());
    }

    private boolean W(DeviceContext deviceContext) {
        try {
            SensorDeviceState sensorDeviceState = (SensorDeviceState) deviceContext.getDeviceState();
            if (sensorDeviceState != null) {
                return sensorDeviceState.getSensorStatus() == SensorStatus.TRIGGERED;
            }
            return false;
        } catch (ClassCastException e11) {
            r.b(M, Log.getStackTraceString(e11));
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

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void O(xa.a aVar) {
        super.O(aVar);
        TextView textView = this.I;
        if (textView != null) {
            textView.setVisibility(this.f15000z ? 8 : 0);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void f(DeviceListItemViewModel deviceListItemViewModel) {
        super.f(deviceListItemViewModel);
        if (deviceListItemViewModel != null) {
            a aVarA = c.a(deviceListItemViewModel.c(), getResources(), new q(getContext()));
            if (deviceListItemViewModel.a()) {
                S(deviceListItemViewModel, aVarA);
                V(aVarA);
            }
        }
    }

    public void V(a aVar) {
        this.B.setVisibility(0);
        String strC = aVar.c();
        this.H.setText(strC);
        this.A.setImageResource(aVar.a());
        this.B.setVisibility(TextUtils.isEmpty(strC) ^ true ? 0 : 8);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.L = (TriggeredStateContainerView) findViewById(i.triggered_container_view);
        this.I = (TextView) findViewById(i.sensor_state);
        View viewFindViewById = findViewById(i.sensor_status_info);
        this.B = viewFindViewById;
        this.A = (ImageView) viewFindViewById.findViewById(i.sensor_status_icon);
        this.H = (TextView) this.B.findViewById(i.sensor_status_text);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void setDeviceImage(xa.a aVar) {
        DeviceListItemViewModel deviceListItemViewModel = (DeviceListItemViewModel) aVar;
        boolean zW = W(deviceListItemViewModel.c());
        boolean zA = deviceListItemViewModel.a();
        this.L.setActivated(zA);
        this.L.setTriggered(zW);
        this.f14989i.setActivated(zA);
        y(this.f14989i, deviceListItemViewModel, zA);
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

    public SensorListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SensorListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
