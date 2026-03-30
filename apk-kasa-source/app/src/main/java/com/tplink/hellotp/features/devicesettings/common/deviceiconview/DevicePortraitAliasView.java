package com.tplink.hellotp.features.devicesettings.common.deviceiconview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.device.deviceportrait.DevicePortraitRepository;
import com.tplink.hellotp.features.device.deviceportrait.a;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import u7.h;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DevicePortraitAliasView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f16838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f16839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f16840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f16841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceImageResolver f16842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f16843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DevicePortraitRepository f16844g;

    public DevicePortraitAliasView(Context context) {
        super(context);
    }

    private void c() {
        a aVarE = this.f16844g.e(this.f16843f);
        if (aVarE == null || !aVarE.e()) {
            b(true);
        } else {
            b(false);
        }
    }

    public void a() {
        TextView textView = this.f16838a;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public void b(boolean z11) {
        if (z11) {
            findViewById(i.frame_root).setBackgroundResource(h.device_portrait_border);
        } else {
            findViewById(i.frame_root).setBackground(null);
        }
    }

    public DeviceContext getDeviceContext() {
        return this.f16843f;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        this.f16838a = (TextView) findViewById(i.tv_device_alias);
        this.f16839b = (ImageView) findViewById(i.iv_device_icon);
        this.f16840c = (ImageView) findViewById(i.iv_default_image);
        this.f16841d = (ImageView) findViewById(i.iv_edit);
        this.f16844g = new DevicePortraitRepository(getContext().getApplicationContext());
        this.f16842e = new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext());
    }

    public void setDeviceIconAlias(DeviceContext deviceContext, boolean z11) {
        ImageView imageView;
        DeviceImageResolver deviceImageResolver = this.f16842e;
        if (deviceImageResolver == null || deviceContext == null) {
            return;
        }
        this.f16843f = deviceContext;
        StateListDrawable stateListDrawableA = deviceImageResolver.a(deviceContext);
        if (this.f16842e != null && (imageView = this.f16839b) != null && stateListDrawableA != null) {
            imageView.setActivated(true);
            this.f16839b.setImageDrawable(stateListDrawableA);
            this.f16839b.setVisibility(0);
        }
        ImageView imageView2 = this.f16840c;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        String deviceAlias = deviceContext.getDeviceAlias();
        if (this.f16838a != null && !TextUtils.isEmpty(deviceAlias)) {
            this.f16838a.setText(deviceAlias);
        }
        ImageView imageView3 = this.f16841d;
        if (imageView3 != null) {
            imageView3.setVisibility(z11 ? 0 : 4);
        }
        c();
    }

    public DevicePortraitAliasView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DevicePortraitAliasView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    public void setDeviceIconAlias(Drawable drawable, String str) {
        ImageView imageView = this.f16840c;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
            this.f16840c.setVisibility(0);
        }
        ImageView imageView2 = this.f16839b;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        TextView textView = this.f16838a;
        if (textView != null) {
            textView.setText(str);
        }
        ImageView imageView3 = this.f16841d;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
    }

    public void setDeviceIconAlias(int i11) {
        ImageView imageView = this.f16840c;
        if (imageView != null) {
            imageView.setImageResource(i11);
            this.f16840c.setActivated(true);
            this.f16840c.setVisibility(0);
        }
        ImageView imageView2 = this.f16839b;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        TextView textView = this.f16838a;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView3 = this.f16841d;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
    }
}
