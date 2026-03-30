package com.tplink.hellotp.features.rules.rulelist.item;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.TextView;
import cm.a;
import cm.c;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.router.iotrouter.xml.DeviceProperties;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SensorRuleItemView extends AbstractRuleItemView<c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f20492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f20493g;

    public SensorRuleItemView(Context context) {
        super(context);
    }

    private String getActionDeviceName() {
        DeviceContext deviceContextZ;
        DeviceProperties devicePropertiesA = a.a(((c) this.f20481a).h());
        return (devicePropertiesA == null || (deviceContextZ = i.u().c().z(devicePropertiesA.getDeviceUid())) == null) ? "" : deviceContextZ.getDeviceAlias();
    }

    private String getDeviceAutoOffTime() {
        if (getContext() == null) {
            return "";
        }
        Resources resources = getResources();
        DeviceProperties devicePropertiesA = a.a(((c) this.f20481a).h());
        if (devicePropertiesA == null || devicePropertiesA.getDeviceControl() == null) {
            return "";
        }
        if (Utils.J(devicePropertiesA.getDeviceControl().getActionLifetime(), 0) <= 0) {
            return resources.getString(p.smart_action_none);
        }
        return resources.getString(p.smart_action_mins, String.valueOf(devicePropertiesA.getDeviceControl().getActionLifetime()));
    }

    @Override // com.tplink.hellotp.features.rules.rulelist.item.AbstractRuleItemView
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void b(c cVar) {
        super.b(cVar);
        if (cVar != null) {
            this.f20492f.setText(getActionDeviceName());
            this.f20493g.setText(getDeviceAutoOffTime());
        }
    }

    @Override // com.tplink.hellotp.features.rules.rulelist.item.AbstractRuleItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20492f = (TextView) findViewById(u7.i.device_name);
        this.f20493g = (TextView) findViewById(u7.i.timer_remaining_time);
    }

    public SensorRuleItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SensorRuleItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
