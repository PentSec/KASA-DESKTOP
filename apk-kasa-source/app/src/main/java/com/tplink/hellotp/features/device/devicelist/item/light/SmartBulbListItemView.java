package com.tplink.hellotp.features.device.devicelist.item.light;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import cn.f;
import com.tplink.hellotp.features.device.detail.base.DeviceDetailActivity;
import com.tplink.hellotp.features.device.detail.light_old.SmartBulbDetailActivity;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.BulbPreferredStateView;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import java.util.List;
import u7.q;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SmartBulbListItemView extends LightCommonListItemView<b, a> implements b {
    public SmartBulbListItemView(Context context) {
        super(context);
    }

    @Nullable
    private LightDeviceState getLightDeviceState() {
        DeviceContext deviceContextC = ((DeviceListItemViewModel) this.f14986e).c();
        if (deviceContextC == null) {
            return null;
        }
        return (LightDeviceState) td0.b.e(deviceContextC, LightDeviceState.class);
    }

    private boolean n1(DeviceContext deviceContext) {
        return nb.b.b(deviceContext, getContext()).a(deviceContext, "SUPPORTS_AUTO_WHITE_MODE");
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    public void A(Activity activity, int i11) {
        VM vm2 = this.f14986e;
        if (vm2 != 0) {
            DeviceContext deviceContextC = ((DeviceListItemViewModel) vm2).c();
            if (nb.b.b(deviceContextC, getContext()).a(deviceContextC, "SUPPORTS_NEW_UI")) {
                DeviceDetailActivity.Ch(activity, deviceContextC, q.AppTheme2);
            } else {
                SmartBulbDetailActivity.wh(activity, deviceContextC.getDeviceId());
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView
    @Nullable
    protected LightState E0(int i11) {
        List<LightState> preferredState;
        LightDeviceState lightDeviceState = getLightDeviceState();
        LightState lightState = null;
        if (lightDeviceState != null && (preferredState = lightDeviceState.getPreferredState()) != null && !preferredState.isEmpty()) {
            for (LightState lightState2 : preferredState) {
                if (Utils.J(lightState2.getIndex(), -1) == i11) {
                    lightState = lightState2;
                }
            }
        }
        return lightState;
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView
    public boolean F0(DeviceListItemViewModel deviceListItemViewModel) {
        return true;
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView
    protected boolean I0() {
        DeviceState deviceState = ((DeviceListItemViewModel) this.f14986e).c().getDeviceState();
        if (!(deviceState instanceof LightDeviceState)) {
            return false;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) deviceState;
        return lightDeviceState.getLightState() != null && lightDeviceState.isPoweredOn();
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView
    protected void g1(DeviceState deviceState) {
        DeviceContext deviceContextC = ((DeviceListItemViewModel) this.f14986e).c();
        if (deviceContextC == null) {
            return;
        }
        if (!p(this.f14986e)) {
            setPowerButtonView(false, false, false);
        } else {
            if (deviceState == null || !(deviceState instanceof LightDeviceState)) {
                return;
            }
            setPowerButtonView(((LightDeviceState) deviceState).isPoweredOn(), td0.b.q(deviceContextC), p(this.f14986e));
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public a i1() {
        zd0.a aVarS = zd0.a.s(getContext());
        i iVarU = i.u();
        AppManager appManagerC = iVarU.c();
        return new d(aVarS, appManagerC.getDiscoveryManager(), iVarU.i().a(), (com.tplink.hellotp.domain.device.light.preset.b) iVarU.h().get(com.tplink.hellotp.domain.device.light.preset.b.class), (com.tplink.hellotp.domain.device.light.b) iVarU.h().get(com.tplink.hellotp.domain.device.light.b.class), (com.tplink.hellotp.domain.device.light.preset.a) iVarU.h().get(com.tplink.hellotp.domain.device.light.preset.a.class));
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView, android.view.View.OnClickListener
    public void onClick(View view) {
        View childAt = ((ViewGroup) view).getChildAt(0);
        if (view.isEnabled() && childAt != null && childAt.getId() == u7.i.view_device_lb_item_preferered_circadian) {
            D0();
            if (getPresenter() != 0) {
                com.tplink.hellotp.features.device.devicelist.a aVar = this.f14987f;
                if (aVar != null) {
                    aVar.Z(f.f2106q.intValue());
                }
                ((a) getPresenter()).S7((DeviceListItemViewModel) this.f14986e, LightMode.CIRCADIAN);
                return;
            }
        }
        super.onClick(view);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView
    @Nullable
    protected void setupPreferredActionView(BulbPreferredStateView bulbPreferredStateView) {
        DeviceContext deviceContextC = ((DeviceListItemViewModel) this.f14986e).c();
        if (deviceContextC == null) {
            return;
        }
        bulbPreferredStateView.setIsCircadianMode(true);
        ((View) bulbPreferredStateView.getParent()).setVisibility(n1(deviceContextC) ? 0 : 4);
    }

    public SmartBulbListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SmartBulbListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
