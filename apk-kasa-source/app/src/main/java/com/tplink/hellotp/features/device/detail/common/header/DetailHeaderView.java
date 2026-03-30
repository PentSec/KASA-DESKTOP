package com.tplink.hellotp.features.device.detail.common.header;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DetailHeaderView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Toolbar f13444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f13445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f13446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DevicePowerButtonView f13447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f13448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceImageResolver f13449f;

    public DetailHeaderView(Context context) {
        super(context);
    }

    public void a(DeviceContext deviceContext) {
        if (this.f13449f == null) {
            this.f13449f = new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext());
        }
        setDetailIconView(this.f13449f.a(deviceContext));
        setDetailTitleView(deviceContext.getDeviceAlias());
    }

    @Nullable
    public DevicePowerButtonView getPowerButtonView() {
        if (this.f13447d == null) {
            this.f13447d = (DevicePowerButtonView) findViewById(i.detail_header_power_button);
        }
        return this.f13447d;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f13444a = (Toolbar) findViewById(i.toolbar);
        this.f13446c = (ImageView) findViewById(i.detail_header_icon);
        this.f13445b = (TextView) findViewById(i.detail_header_title);
        this.f13447d = (DevicePowerButtonView) findViewById(i.detail_header_power_button);
        this.f13448e = findViewById(i.device_setting);
    }

    public void setDetailIconView(Drawable drawable) {
        ImageView imageView = this.f13446c;
        if (imageView != null) {
            imageView.setActivated(true);
            this.f13446c.setImageDrawable(drawable);
        }
    }

    public void setDetailTitleView(String str) {
        TextView textView = this.f13445b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setDeviceSettingButtonClickListener(View.OnClickListener onClickListener) {
        View view = this.f13448e;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public void setPowerButtonClickListener(View.OnClickListener onClickListener) {
        DevicePowerButtonView devicePowerButtonView = this.f13447d;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.setOnClickListener(onClickListener);
        }
    }

    public void setToolbarNavigationClickListener(View.OnClickListener onClickListener) {
        Toolbar toolbar = this.f13444a;
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(onClickListener);
        }
    }

    public DetailHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DetailHeaderView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
