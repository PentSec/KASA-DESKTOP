package com.tplink.hellotp.features.device.devicelist.item.groups;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import g80.e;
import java.util.Iterator;
import u7.h;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class MixGroupListItemView extends AbstractDeviceListItemView<com.tplink.hellotp.features.device.devicelist.item.groups.b, com.tplink.hellotp.features.device.devicelist.item.groups.a, MixGroupsListItemViewModel> implements com.tplink.hellotp.features.device.devicelist.item.groups.b {
    private View A;
    private View B;
    private View H;
    private ImageView I;
    private TextView L;
    private View M;
    private View.OnClickListener P;
    private View.OnClickListener Q;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((com.tplink.hellotp.features.device.devicelist.item.groups.a) MixGroupListItemView.this.getPresenter()).z8(((MixGroupsListItemViewModel) ((AbstractDeviceListItemView) MixGroupListItemView.this).f14986e).getId());
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((com.tplink.hellotp.features.device.devicelist.item.groups.a) MixGroupListItemView.this.getPresenter()).r4(((MixGroupsListItemViewModel) ((AbstractDeviceListItemView) MixGroupListItemView.this).f14986e).getId());
        }
    }

    public MixGroupListItemView(Context context) {
        super(context);
        this.P = new a();
        this.Q = new b();
    }

    private boolean Y(String str) {
        IoTSubDevice ioTSubDevice;
        zp.a aVarG = u10.a.g();
        GroupInfo groupInfoH = ((GroupRepository) s7.b.a(aVarG, GroupRepository.class)).H(str);
        if (groupInfoH == null) {
            return false;
        }
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class);
        Iterator<String> it = groupInfoH.getThingNames().iterator();
        float targetTemp = -200.0f;
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(ac0.a.h(it.next()));
            if (baseALIoTDeviceS1 == null || !baseALIoTDeviceS1.isEnergy() || baseALIoTDeviceS1.getLocalIoTDevice() == null || (ioTSubDevice = (IoTSubDevice) baseALIoTDeviceS1.getLocalIoTDevice()) == null || !com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.a.k(ioTSubDevice)) {
                return false;
            }
            if (targetTemp == -200.0f) {
                targetTemp = ioTSubDevice.getTargetTemp();
            } else if (targetTemp != ioTSubDevice.getTargetTemp()) {
                return false;
            }
        }
        return true;
    }

    private void Z() {
        this.A.setActivated(false);
        this.B.setActivated(false);
    }

    private void a0(String str) {
        BaseALIoTDevice baseALIoTDeviceS1;
        zp.a aVarG = u10.a.g();
        GroupInfo groupInfoH = ((GroupRepository) s7.b.a(aVarG, GroupRepository.class)).H(str);
        if (groupInfoH == null || groupInfoH.getThingNames() == null || groupInfoH.getThingNames().size() == 0 || (baseALIoTDeviceS1 = ((TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class)).s1(ac0.a.h(groupInfoH.getThingNames().get(0)))) == null || baseALIoTDeviceS1.getLocalIoTDevice() == null || !(baseALIoTDeviceS1.getLocalIoTDevice() instanceof IoTSubDevice)) {
            return;
        }
        this.H.setVisibility(0);
        this.I.setImageResource(h.ic_trv_heating);
        IoTSubDevice ioTSubDevice = (IoTSubDevice) baseALIoTDeviceS1.getLocalIoTDevice();
        this.L.setText(getContext().getString(p.trv_heating_to_v2, com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.a.c(ioTSubDevice.getTargetTemp(), ioTSubDevice.getEnumTempUnit())));
    }

    private void e0() {
        this.H.setVisibility(0);
        this.I.setImageResource(h.ic_overheat_warning);
        this.L.setText(p.trv_device_error);
    }

    private void i0() {
        this.H.setVisibility(0);
        this.I.setImageResource(h.ic_trv_sleep_mode);
        this.L.setText(p.group_trv_device_all_in_summer_mode);
    }

    private void n0(boolean z11) {
        if (z11) {
            this.H.setVisibility(0);
        } else {
            this.H.setVisibility(8);
        }
    }

    private void r0(String str) {
        if (e.z(str)) {
            m2();
            return;
        }
        if (e.u(str)) {
            og(true);
            return;
        }
        if (e.C(str)) {
            og(false);
            return;
        }
        if (e.E(str)) {
            if (Y(str)) {
                a0(str);
            } else if (e.w(str)) {
                i0();
            } else if (e.s(str)) {
                e0();
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void O(xa.a aVar) {
        super.O(aVar);
        this.M.setVisibility(this.f15000z ? 4 : 0);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public void f(MixGroupsListItemViewModel mixGroupsListItemViewModel) {
        n0(false);
        super.f(mixGroupsListItemViewModel);
        if (mixGroupsListItemViewModel != null) {
            r0(mixGroupsListItemViewModel.getId());
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.devicelist.item.groups.a i1() {
        return new c(i.u());
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.groups.b
    public void X8() {
        Z();
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.groups.b
    public void m2() {
        n0(true);
        Z();
        this.I.setImageResource(h.ic_overheat_warning);
        this.L.setText(p.device_list_group_no_devices_in_group);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.groups.b
    public void og(boolean z11) {
        n0(true);
        Z();
        this.I.setImageResource(h.ic_overheat_warning);
        if (z11) {
            this.L.setText(p.device_list_group_warning_all);
        } else {
            this.L.setText(p.device_list_group_warning_some);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(u7.i.power_button_on);
        this.A = viewFindViewById;
        viewFindViewById.setOnClickListener(this.P);
        View viewFindViewById2 = findViewById(u7.i.power_button_off);
        this.B = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.Q);
        this.H = findViewById(u7.i.device_unresponsive_view);
        this.I = (ImageView) findViewById(u7.i.iv_current_state);
        this.L = (TextView) findViewById(u7.i.device_unresponsive_text);
        this.M = findViewById(u7.i.button_control);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void setDeviceImage(xa.a aVar) {
        super.B(aVar, true);
    }

    public MixGroupListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.P = new a();
        this.Q = new b();
    }

    public MixGroupListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.P = new a();
        this.Q = new b();
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    public void A(Activity activity, int i11) {
    }
}
