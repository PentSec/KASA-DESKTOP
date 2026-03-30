package com.tplink.hellotp.features.devicesettings.camera.nightvision.nightvisionmode;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.SpotlightTime;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SpotlightSettingItemView extends AbstractMvpLinearLayout<of.b, of.a> implements of.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f16425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SpotlightTime f16426f;

    public SpotlightSettingItemView(Context context) {
        super(context);
    }

    @Override // of.b
    public void Df(SpotlightTime spotlightTime) {
        qb.a.b().c(spotlightTime);
        if (spotlightTime == null) {
            return;
        }
        this.f16426f = spotlightTime;
        this.f16425e.setVisibility(0);
        if (spotlightTime == SpotlightTime.FIVE) {
            this.f16425e.setText(getContext().getString(p.dimmer_settings_min, "5"));
            return;
        }
        if (spotlightTime == SpotlightTime.TEN) {
            this.f16425e.setText(getContext().getString(p.dimmer_settings_min, "10"));
        } else if (spotlightTime == SpotlightTime.FIF) {
            this.f16425e.setText(getContext().getString(p.dimmer_settings_min, "15"));
        } else if (spotlightTime == SpotlightTime.SIXTY) {
            this.f16425e.setText(getContext().getString(p.dimmer_settings_min, "30"));
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public of.a td() {
        return new of.c(zd0.a.s(getContext()));
    }

    public SpotlightTime getSpotlightTime() {
        return this.f16426f;
    }

    public void k(DeviceContext deviceContext) {
        if (getPresenter() != null) {
            getPresenter().w0(deviceContext);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setPresenter(td());
        this.f16425e = (TextView) findViewById(i.text_control_value);
    }

    public SpotlightSettingItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SpotlightSettingItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
