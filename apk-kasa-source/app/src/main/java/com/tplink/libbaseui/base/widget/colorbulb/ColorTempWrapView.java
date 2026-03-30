package com.tplink.libbaseui.base.widget.colorbulb;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.libbaseui.base.widget.colorbulb.ColorTemperatureView;
import n00.a;
import rz.f;
import rz.g;
import t00.b;
import t00.c;

/* JADX INFO: loaded from: classes6.dex */
public class ColorTempWrapView extends LinearLayout implements ColorTemperatureView.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f64984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ColorTemperatureView f64985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f64986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f64987e;

    public ColorTempWrapView(Context context) {
        this(context, null);
    }

    private void setColorTempValueText(int i11) {
        if (!this.f64985c.h()) {
            this.f64984b.setText("");
        } else if (a.d(getContext())) {
            this.f64984b.setText(String.format("%s%d", "K", Integer.valueOf(i11)));
        } else {
            this.f64984b.setText(String.format("%dK", Integer.valueOf(i11)));
        }
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorTemperatureView.b
    public void L9() {
        b bVar = this.f64987e;
        if (bVar != null) {
            bVar.ra(0, true);
        }
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorTemperatureView.b
    public void f8(int i11) {
        c cVar = this.f64986d;
        if (cVar != null) {
            cVar.a(i11, 0, 0);
        }
    }

    public int getColorTemp() {
        return this.f64985c.getColorTemp();
    }

    @Override // com.tplink.libbaseui.base.widget.colorbulb.ColorTemperatureView.b
    public void h1(int i11) {
        setColorTempValueText(i11);
    }

    public void setColorTemp(int i11) {
        this.f64985c.setColorTemp(i11);
        setColorTempValueText(i11);
    }

    public void setColorTempRange(int i11, int i12) {
        this.f64985c.setColorTempRange(i11, i12);
    }

    public void setOnLightTypeSelectListener(b bVar) {
        this.f64987e = bVar;
    }

    public void setOnSampleLightStateCallback(c cVar) {
        this.f64986d = cVar;
    }

    public void setSelectedStatus(boolean z11) {
        this.f64985c.setSelectedStatus(z11);
        if (z11) {
            return;
        }
        setColorTempValueText(0);
    }

    public ColorTempWrapView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorTempWrapView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64983a = "%dK";
        LayoutInflater.from(context).inflate(g.view_color_temperature_wrap, (ViewGroup) this, true);
        this.f64984b = (TextView) findViewById(f.tv_color_temp);
        ColorTemperatureView colorTemperatureView = (ColorTemperatureView) findViewById(f.color_temperature_view);
        this.f64985c = colorTemperatureView;
        colorTemperatureView.setOnColorTemperatureListener(this);
        setColorTempValueText(this.f64985c.getColorTemp());
    }
}
