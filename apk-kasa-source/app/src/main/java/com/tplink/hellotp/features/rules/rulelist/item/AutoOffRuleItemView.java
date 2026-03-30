package com.tplink.hellotp.features.rules.rulelist.item;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import cm.a;
import cm.c;
import com.tplinkra.router.iotrouter.xml.DeviceProperties;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class AutoOffRuleItemView extends AbstractRuleItemView<c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f20489f;

    public AutoOffRuleItemView(Context context) {
        super(context);
    }

    private String getDeviceAutoOffTime() {
        DeviceProperties devicePropertiesA = a.a(((c) this.f20481a).h());
        if (devicePropertiesA == null || devicePropertiesA.getDeviceControl() == null || getContext() == null) {
            return "";
        }
        return getContext().getResources().getString(p.smart_action_off_after_minutes, String.valueOf(devicePropertiesA.getDeviceControl().getActionVettingTime()));
    }

    @Override // com.tplink.hellotp.features.rules.rulelist.item.AbstractRuleItemView
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void b(c cVar) {
        super.b(cVar);
        if (cVar != null) {
            this.f20489f.setText(getDeviceAutoOffTime());
        }
    }

    @Override // com.tplink.hellotp.features.rules.rulelist.item.AbstractRuleItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20489f = (TextView) findViewById(i.rule_time);
    }

    public AutoOffRuleItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AutoOffRuleItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
