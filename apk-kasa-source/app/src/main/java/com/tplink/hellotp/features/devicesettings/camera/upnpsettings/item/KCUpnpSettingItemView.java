package com.tplink.hellotp.features.devicesettings.camera.upnpsettings.item;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.devices.DeviceContext;
import fg.a;
import fg.b;
import fg.g;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCUpnpSettingItemView extends AbstractMvpLinearLayout<b, a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f16796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f16797f;

    public KCUpnpSettingItemView(Context context) {
        super(context);
    }

    @Override // fg.b
    public void Nc(boolean z11) {
        this.f16797f = Boolean.valueOf(z11);
        this.f16796e.setVisibility(0);
        this.f16796e.setText(getContext().getString(this.f16797f.booleanValue() ? p.device_on : p.device_off));
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a i1() {
        return new g();
    }

    public Boolean getUpnpConfig() {
        return this.f16797f;
    }

    public void k(DeviceContext deviceContext) {
        if (getPresenter() != null) {
            getPresenter().j6(deviceContext);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        setPresenter(i1());
        TextView textView = (TextView) findViewById(i.text_control_value);
        this.f16796e = textView;
        textView.setVisibility(0);
    }

    public KCUpnpSettingItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KCUpnpSettingItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    @Override // fg.b
    public void X2() {
    }

    @Override // fg.b
    public void Xg() {
    }
}
