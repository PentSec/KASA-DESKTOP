package com.tplink.hellotp.features.device.detail.light.picker.components.whitelight;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ViewSwitcher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.d;
import com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry;
import com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerView;
import com.tplink.hellotp.features.device.detail.light.picker.grid.WhiteLightGridCellTextDisplayView;
import com.tplink.hellotp.features.device.detail.light.picker.spectrum.ColorSpectrumPickerRegistry;
import com.tplink.hellotp.features.device.detail.light.picker.spectrum.WhiteLightSpectrumPickerView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import u7.r;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class WhiteLightComponentView extends AbstractMvpFrameLayout<ad.b, ad.a> implements ad.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ViewSwitcher f14054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WhiteLightGridCellTextDisplayView f14055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorGridPickerRegistry.b f14056g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ColorGridPickerView f14057i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorSpectrumPickerRegistry.b f14058k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private WhiteLightSpectrumPickerView f14059o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceContext f14060p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f14061q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ColorGridPickerRegistry.Type f14062r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorSpectrumPickerRegistry.Type f14063s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private wc.a f14064v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f14065w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ColorGridPickerView.a f14066x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private WhiteLightSpectrumPickerView.a f14067y;

    class a implements View.OnLayoutChangeListener {
        a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            WhiteLightComponentView.this.f14059o.removeOnLayoutChangeListener(this);
            if (WhiteLightComponentView.this.f14065w) {
                WhiteLightComponentView whiteLightComponentView = WhiteLightComponentView.this;
                WhiteLightComponentView.this.W(whiteLightComponentView.P(whiteLightComponentView.f14060p));
            }
        }
    }

    class b implements ColorGridPickerView.a {
        b() {
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerView.a
        public void a(Point point, boolean z11) {
            int iIntValue = ((Integer) WhiteLightComponentView.this.f14056g.d(point)).intValue();
            LightState lightState = new LightState();
            lightState.setColorTemperature(Integer.valueOf(iIntValue));
            if (WhiteLightComponentView.this.f14065w) {
                WhiteLightComponentView.this.getPresenter().f(WhiteLightComponentView.this.f14060p, lightState, z11);
            }
            if (WhiteLightComponentView.this.f14064v != null) {
                WhiteLightComponentView.this.f14064v.b(lightState, z11);
            }
        }
    }

    class c implements WhiteLightSpectrumPickerView.a {
        c() {
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.spectrum.WhiteLightSpectrumPickerView.a
        public void a(int i11, boolean z11) {
            LightState lightState = new LightState();
            lightState.setColorTemperature(Integer.valueOf(i11));
            if (WhiteLightComponentView.this.f14065w) {
                WhiteLightComponentView.this.getPresenter().f(WhiteLightComponentView.this.f14060p, lightState, z11);
            }
            if (WhiteLightComponentView.this.f14064v != null) {
                WhiteLightComponentView.this.f14064v.b(lightState, z11);
            }
        }
    }

    public WhiteLightComponentView(Context context) {
        super(context);
        this.f14065w = true;
        this.f14066x = new b();
        this.f14067y = new c();
        K(null);
    }

    private void K(AttributeSet attributeSet) {
        M(attributeSet);
    }

    private void M(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.ColorPickerComponentView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == r.ColorPickerComponentView_gpv_numRows) {
                    int i12 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    if (i12 > -1) {
                        setGridNumRows(i12);
                    }
                } else if (index == r.ColorPickerComponentView_gpv_type) {
                    setGridType(typedArrayObtainStyledAttributes.getString(index));
                } else if (index == r.ColorPickerComponentView_spv_type) {
                    setSpectrumTypeType(typedArrayObtainStyledAttributes.getString(index));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public LightState P(DeviceContext deviceContext) {
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
        if (lightDeviceState != null) {
            return lightDeviceState.getLightState();
        }
        return null;
    }

    private void V(LightState lightState) {
        int iJ = Utils.J(lightState.getColorTemperature(), 0);
        Point pointB = this.f14056g.b(Integer.valueOf(iJ));
        if (iJ != 0) {
            this.f14057i.setSelectedCell(pointB);
        }
        this.f14057i.setGridEnabled(true);
        this.f14057i.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(LightState lightState) {
        if (lightState != null) {
            int iJ = Utils.J(lightState.getColorTemperature(), 0);
            if (this.f14058k != null) {
                this.f14059o.setSelectedRect(iJ);
                this.f14059o.invalidate();
            }
        }
    }

    private void setGridNumRows(int i11) {
        this.f14061q = i11;
    }

    private void setGridType(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f14062r = ColorGridPickerRegistry.Type.fromValue(str);
    }

    private void setSpectrumTypeType(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f14063s = ColorSpectrumPickerRegistry.Type.fromValue(str);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public ad.a i1() {
        return new com.tplink.hellotp.features.device.detail.light.picker.components.whitelight.a(zd0.a.s(getContext()), i.u().c());
    }

    public void E() {
        G(P(this.f14060p));
    }

    public void G(LightState lightState) {
        if (lightState != null) {
            int iJ = Utils.J(lightState.getColorTemperature(), 0);
            ColorGridPickerRegistry.b bVar = this.f14056g;
            if (bVar != null) {
                S(bVar.f(Integer.valueOf(iJ)) == null);
            }
        }
    }

    @Override // ad.b
    public void I(LightState lightState, boolean z11) {
        if (lightState != null) {
            V(lightState);
            W(lightState);
        }
    }

    public boolean N() {
        return WhiteLightSpectrumPickerView.class.isInstance(this.f14054e.getCurrentView());
    }

    public void O(DeviceContext deviceContext) {
        this.f14060p = deviceContext;
        I(P(deviceContext), new d(deviceContext).a());
    }

    public void S(boolean z11) {
        if (!N() && z11) {
            this.f14054e.showNext();
            this.f14055f.c(true);
        } else {
            if (!N() || z11) {
                return;
            }
            this.f14054e.showNext();
            this.f14055f.c(false);
        }
    }

    @Override // ad.b
    public void T(IOTResponse iOTResponse) {
        wc.a aVar = this.f14064v;
        if (aVar != null) {
            aVar.a(iOTResponse);
        }
    }

    @NonNull
    public LightState getSelectedValue() {
        LightState lightState = new LightState();
        if (N()) {
            lightState.setColorTemperature(Integer.valueOf(this.f14059o.getSelectedValue()));
        } else {
            Point selectedCell = this.f14057i.getSelectedCell();
            lightState.setColorTemperature(Integer.valueOf(selectedCell != null ? ((Integer) this.f14056g.d(selectedCell)).intValue() : 0));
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
        this.f14054e = (ViewSwitcher) findViewById(u7.i.pickerSwitcherView);
        ColorGridPickerView colorGridPickerView = (ColorGridPickerView) findViewById(u7.i.whiteLightLinearPickerView);
        this.f14057i = colorGridPickerView;
        colorGridPickerView.setNumColumns(1);
        this.f14057i.setNumRows(this.f14061q);
        this.f14057i.setIsWhite(true);
        if (this.f14062r == null) {
            this.f14062r = ColorGridPickerRegistry.Type.WHITE_LIGHT_LINEAR;
        }
        WhiteLightGridCellTextDisplayView whiteLightGridCellTextDisplayView = (WhiteLightGridCellTextDisplayView) findViewById(u7.i.cellTextDisplayView);
        this.f14055f = whiteLightGridCellTextDisplayView;
        whiteLightGridCellTextDisplayView.f(this.f14062r, this.f14061q);
        ColorGridPickerRegistry.b bVarD = ColorGridPickerRegistry.d(this.f14062r, this.f14057i.getNumRows());
        this.f14056g = bVarD;
        this.f14057i.setCellColors(bVarD.g());
        this.f14057i.setGridSelectionListener(this.f14066x);
        if (this.f14063s == null) {
            this.f14063s = ColorSpectrumPickerRegistry.Type.WHITE_LIGHT;
        }
        this.f14058k = ColorSpectrumPickerRegistry.a(this.f14063s);
        this.f14059o = (WhiteLightSpectrumPickerView) findViewById(u7.i.whiteLightSpectrumPickerView);
        int[] iArrA = this.f14058k.a();
        this.f14059o.setWhiteLightRange(iArrA[0], iArrA[1]);
        this.f14059o.setCursorHeightTimes(this.f14061q);
        this.f14059o.setGradientWhiteColors(this.f14058k.getGradientColors());
        this.f14059o.addOnLayoutChangeListener(new a());
        this.f14059o.setSpectrumSelectionListener(this.f14067y);
    }

    public void setSelectionListener(wc.a aVar) {
        this.f14064v = aVar;
    }

    public void setSelectionLive(boolean z11) {
        this.f14065w = z11;
    }

    public WhiteLightComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14065w = true;
        this.f14066x = new b();
        this.f14067y = new c();
        K(attributeSet);
    }

    public WhiteLightComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14065w = true;
        this.f14066x = new b();
        this.f14067y = new c();
        K(attributeSet);
    }
}
