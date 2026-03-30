package com.tplink.hellotp.features.activitycenterold.list.items.devicewiringabnormal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.features.activitycenterold.list.ActivityNoMvpItemView;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import u7.f;
import u7.h;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceWiringAbnormalView extends ActivityNoMvpItemView<a> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f11930o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f11931p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f11932q;

    public DeviceWiringAbnormalView(Context context) {
        super(context);
    }

    private void A() {
        x();
    }

    private void setDeviceIcon(ImageView imageView) {
        if (((a) this.f11847k).a() == null) {
            return;
        }
        DeviceContext deviceContextZ = i.u().c().z(((a) this.f11847k).a().getDeviceId());
        imageView.setActivated(true);
        if (deviceContextZ != null) {
            imageView.setImageDrawable(new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext()).a(deviceContextZ));
        } else {
            imageView.setActivated(true);
            imageView.setImageResource(h.icon_sp);
        }
    }

    private void w() {
        this.f11931p.setVisibility(0);
    }

    private void x() {
        this.f11932q.setTextColor(ContextCompat.getColor(getContext(), f.text_device_overheat_event_activity_center));
        this.f11932q.setText(getContext().getString(p.lk_iot_device_device_abnormal_desc, ((a) this.f11847k).a().getDeviceAlias()));
    }

    private void y() {
        if (getResources() == null) {
            return;
        }
        int paddingLeft = this.f11930o.getPaddingLeft();
        int paddingTop = this.f11930o.getPaddingTop();
        int paddingRight = this.f11930o.getPaddingRight();
        int paddingBottom = this.f11930o.getPaddingBottom();
        this.f11930o.setBackgroundResource(h.nine_patch_yellow);
        this.f11930o.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f11930o = findViewById(u7.i.message_background);
        this.f11931p = findViewById(u7.i.overheat_warning_icon);
        this.f11932q = (TextView) findViewById(u7.i.message_text);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView, com.tplink.hellotp.features.activitycenterold.list.items.base.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void c(a aVar) {
        super.c(aVar);
        A();
        y();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView
    protected void setupIcon(ImageView imageView) {
        w();
        setDeviceIcon(imageView);
    }

    public DeviceWiringAbnormalView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DeviceWiringAbnormalView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
