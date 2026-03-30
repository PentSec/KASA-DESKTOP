package com.tplink.hellotp.features.device.detail.light.picker.components.rgblight;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ViewSwitcher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.d;
import com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry;
import com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerView;
import com.tplink.hellotp.features.device.detail.light.picker.spectrum.RgbLightSpectrumPickerView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.common.color.HSB;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class RgbLightComponentView extends AbstractMvpFrameLayout<zc.b, zc.a> implements zc.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ViewSwitcher f14032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorGridPickerRegistry.b f14033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorGridPickerView f14034g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RgbLightSpectrumPickerView f14035i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f14036k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private wc.a f14037o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f14038p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ColorGridPickerView.a f14039q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RgbLightSpectrumPickerView.a f14040r;

    class a implements View.OnLayoutChangeListener {
        a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            RgbLightComponentView.this.f14035i.removeOnLayoutChangeListener(this);
            if (RgbLightComponentView.this.f14038p) {
                RgbLightComponentView rgbLightComponentView = RgbLightComponentView.this;
                RgbLightComponentView.this.V(rgbLightComponentView.O(rgbLightComponentView.f14036k));
            }
        }
    }

    class b implements ColorGridPickerView.a {
        b() {
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerView.a
        public void a(Point point, boolean z11) {
            HSB hsb = (HSB) RgbLightComponentView.this.f14033f.d(point);
            LightState lightState = new LightState();
            if (hsb.getHue() != null) {
                lightState.setHue(Integer.valueOf(hsb.getHue().intValue()));
            }
            if (hsb.getSaturation() != null) {
                lightState.setSaturation(Integer.valueOf(hsb.getSaturation().intValue()));
            }
            if (RgbLightComponentView.this.f14038p) {
                RgbLightComponentView.this.getPresenter().f(RgbLightComponentView.this.f14036k, lightState, z11);
            }
            if (RgbLightComponentView.this.f14037o != null) {
                RgbLightComponentView.this.f14037o.b(lightState, z11);
            }
        }
    }

    class c implements RgbLightSpectrumPickerView.a {
        c() {
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.spectrum.RgbLightSpectrumPickerView.a
        public void a(float[] fArr, boolean z11) {
            Double dValueOf = Double.valueOf(Float.valueOf(fArr[0] * 360.0f).doubleValue());
            Double dValueOf2 = Double.valueOf(Float.valueOf(fArr[1] * 100.0f).doubleValue());
            LightState lightState = new LightState();
            lightState.setHue(Integer.valueOf(dValueOf.intValue()));
            lightState.setSaturation(Integer.valueOf(dValueOf2.intValue()));
            if (RgbLightComponentView.this.f14038p) {
                RgbLightComponentView.this.getPresenter().f(RgbLightComponentView.this.f14036k, lightState, z11);
            }
            if (RgbLightComponentView.this.f14037o != null) {
                RgbLightComponentView.this.f14037o.b(lightState, z11);
            }
        }
    }

    public RgbLightComponentView(Context context) {
        super(context);
        this.f14038p = true;
        this.f14039q = new b();
        this.f14040r = new c();
    }

    @Nullable
    private HSB N(LightState lightState) {
        if (lightState != null) {
            return new HSB(lightState.getHue() != null ? Double.valueOf(lightState.getHue().doubleValue()) : null, lightState.getSaturation() != null ? Double.valueOf(lightState.getSaturation().doubleValue()) : null, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public LightState O(DeviceContext deviceContext) {
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
        if (lightDeviceState != null) {
            return lightDeviceState.getLightState();
        }
        return null;
    }

    private void S(LightState lightState) {
        HSB hsbN = N(lightState);
        if (hsbN != null && hsbN.getHue() != null && hsbN.getSaturation() != null && (hsbN.getHue().doubleValue() != 0.0d || hsbN.getSaturation().doubleValue() != 0.0d)) {
            this.f14034g.setSelectedCell(this.f14033f.b(hsbN));
        }
        this.f14034g.setGridEnabled(true);
        this.f14034g.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(LightState lightState) {
        HSB hsbN = N(lightState);
        if (hsbN == null || hsbN.getHue() == null || hsbN.getSaturation() == null) {
            return;
        }
        if (hsbN.getHue().doubleValue() == 0.0d && hsbN.getSaturation().doubleValue() == 0.0d) {
            return;
        }
        this.f14035i.setSelectedRect(new float[]{Double.valueOf(Utils.I(hsbN.getHue(), 0.0d)).floatValue() / 360.0f, Double.valueOf(Utils.I(hsbN.getSaturation(), 1.0d)).floatValue() / 100.0f, 1.0f});
        this.f14035i.invalidate();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public zc.a i1() {
        return new com.tplink.hellotp.features.device.detail.light.picker.components.rgblight.a(zd0.a.s(getContext()), i.u().c());
    }

    public void E() {
        G(O(this.f14036k));
    }

    public void G(LightState lightState) {
        if (lightState != null) {
            HSB hsbN = N(lightState);
            ColorGridPickerRegistry.b bVar = this.f14033f;
            if (bVar != null) {
                P(bVar.f(hsbN) == null);
            }
        }
    }

    @Override // zc.b
    public void I(LightState lightState, boolean z11) {
        if (lightState != null) {
            S(lightState);
            V(lightState);
        }
    }

    public boolean K() {
        return RgbLightSpectrumPickerView.class.isInstance(this.f14032e.getCurrentView());
    }

    public void M(DeviceContext deviceContext) {
        this.f14036k = deviceContext;
        I(O(deviceContext), new d(deviceContext).a());
    }

    public void P(boolean z11) {
        if (!K() && z11) {
            this.f14032e.showNext();
        } else {
            if (!K() || z11) {
                return;
            }
            this.f14032e.showNext();
        }
    }

    @Override // zc.b
    public void T(IOTResponse iOTResponse) {
        wc.a aVar = this.f14037o;
        if (aVar != null) {
            aVar.a(iOTResponse);
        }
    }

    @NonNull
    public LightState getSelectedValue() {
        LightState lightState = new LightState();
        if (K()) {
            float[] selectedValue = this.f14035i.getSelectedValue();
            Double dValueOf = Double.valueOf(Float.valueOf(selectedValue[0] * 360.0f).doubleValue());
            Double dValueOf2 = Double.valueOf(Float.valueOf(selectedValue[1] * 100.0f).doubleValue());
            lightState.setHue(Integer.valueOf(dValueOf.intValue()));
            lightState.setSaturation(Integer.valueOf(dValueOf2.intValue()));
        } else {
            Point selectedCell = this.f14034g.getSelectedCell();
            if (selectedCell == null) {
                selectedCell = new Point(0, 0);
            }
            HSB hsb = (HSB) this.f14033f.d(selectedCell);
            if (hsb.getHue() != null) {
                lightState.setHue(Integer.valueOf(hsb.getHue().intValue()));
            }
            if (hsb.getSaturation() != null) {
                lightState.setSaturation(Integer.valueOf(hsb.getSaturation().intValue()));
            }
        }
        return lightState;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f14032e = (ViewSwitcher) findViewById(u7.i.pickerSwitcherView);
        ColorGridPickerView colorGridPickerView = (ColorGridPickerView) findViewById(u7.i.rgbLightPickerView);
        this.f14034g = colorGridPickerView;
        colorGridPickerView.setNumColumns(8);
        this.f14034g.setNumRows(11);
        ColorGridPickerRegistry.b bVarD = ColorGridPickerRegistry.d(ColorGridPickerRegistry.Type.RGB_LIGHT, this.f14034g.getNumRows());
        this.f14033f = bVarD;
        this.f14034g.setCellColors(bVarD.g());
        this.f14034g.setGridSelectionListener(this.f14039q);
        RgbLightSpectrumPickerView rgbLightSpectrumPickerView = (RgbLightSpectrumPickerView) findViewById(u7.i.rgbSpectrumPickerView);
        this.f14035i = rgbLightSpectrumPickerView;
        rgbLightSpectrumPickerView.addOnLayoutChangeListener(new a());
        this.f14035i.setSpectrumSelectionListener(this.f14040r);
    }

    public void setSelectionListener(wc.a aVar) {
        this.f14037o = aVar;
    }

    public void setSelectionLive(boolean z11) {
        this.f14038p = z11;
    }

    public RgbLightComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14038p = true;
        this.f14039q = new b();
        this.f14040r = new c();
    }

    public RgbLightComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14038p = true;
        this.f14039q = new b();
        this.f14040r = new c();
    }
}
