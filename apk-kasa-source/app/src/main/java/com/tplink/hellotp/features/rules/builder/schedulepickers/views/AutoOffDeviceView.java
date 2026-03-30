package com.tplink.hellotp.features.rules.builder.schedulepickers.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.DeviceSections;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class AutoOffDeviceView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f20396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f20397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f20398c;

    public AutoOffDeviceView(Context context) {
        super(context);
    }

    public void a(DeviceContext deviceContext) {
        int iD;
        Context context;
        if (this.f20396a == null || (iD = new DeviceSections(getContext().getResources()).d(deviceContext)) == 0 || (context = getContext()) == null) {
            return;
        }
        this.f20398c.setText(iD);
        this.f20396a.setText(deviceContext.getDeviceAlias());
        this.f20397b.setImageDrawable(new DeviceImageResolver(PortraitManager.D(context), getResources(), context).a(deviceContext));
        this.f20397b.setActivated(true);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20396a = (TextView) findViewById(i.device_alias);
        this.f20397b = (ImageView) findViewById(i.device_image);
        this.f20398c = (TextView) findViewById(i.device_type);
    }

    public AutoOffDeviceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AutoOffDeviceView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
