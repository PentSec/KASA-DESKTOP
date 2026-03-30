package com.tplink.hellotp.features.device.detail.light;

import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ViewFlipper;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy;
import com.tplink.hellotp.features.device.detail.light.picker.LightPickerActivity;
import com.tplink.hellotp.features.device.detail.light.picker.components.autowhite.AutoWhiteDetailView;
import com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry;
import com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerView;
import com.tplinkra.common.color.HSB;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.common.LightState;
import u7.g;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SmartBulbColorDetailFragment extends AbstractLightCommonDetailFragmentLegacy {
    private View Q;
    private ColorGridPickerView W;
    private ColorGridPickerRegistry.b X;
    private ColorGridPickerView Y;
    private ColorGridPickerRegistry.b Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private ViewFlipper f13874b1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private AutoWhiteDetailView f13876p0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private View.OnClickListener f13875i1 = new c();

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private ColorGridPickerView.a f13877p1 = new d();

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private ColorGridPickerView.a f13878v1 = new e();

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            SmartBulbColorDetailFragment.this.W.getViewTreeObserver().removeOnPreDrawListener(this);
            SmartBulbColorDetailFragment.this.W.setNumColumns(8);
            SmartBulbColorDetailFragment.this.W.setNumRows(1);
            SmartBulbColorDetailFragment smartBulbColorDetailFragment = SmartBulbColorDetailFragment.this;
            smartBulbColorDetailFragment.X = ColorGridPickerRegistry.d(ColorGridPickerRegistry.Type.WHITE_LIGHT_EXPANDED, smartBulbColorDetailFragment.W.getNumRows());
            SmartBulbColorDetailFragment.this.W.setCellColors(SmartBulbColorDetailFragment.this.X.g());
            SmartBulbColorDetailFragment.this.X();
            return true;
        }
    }

    class b implements ViewTreeObserver.OnPreDrawListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            SmartBulbColorDetailFragment.this.Y.getViewTreeObserver().removeOnPreDrawListener(this);
            int measuredHeight = SmartBulbColorDetailFragment.this.Y.getMeasuredHeight();
            int dimensionPixelSize = SmartBulbColorDetailFragment.this.getResources().getDimensionPixelSize(g.color_grid_picker_cell_height);
            int i11 = dimensionPixelSize * 3;
            int i12 = dimensionPixelSize * 4;
            SmartBulbColorDetailFragment.this.Y.setNumColumns(8);
            if (measuredHeight >= i12) {
                SmartBulbColorDetailFragment.this.Y.setNumRows(4);
            } else if (measuredHeight >= i12 || measuredHeight < i11) {
                SmartBulbColorDetailFragment.this.Y.setNumRows(2);
            } else {
                SmartBulbColorDetailFragment.this.Y.setNumRows(3);
            }
            SmartBulbColorDetailFragment smartBulbColorDetailFragment = SmartBulbColorDetailFragment.this;
            LightState lightStateDe = smartBulbColorDetailFragment.de(((AbstractLightCommonDetailFragmentLegacy) smartBulbColorDetailFragment).f13909y);
            HSB hsbCg = SmartBulbColorDetailFragment.this.Wd(lightStateDe) ? SmartBulbColorDetailFragment.this.cg(lightStateDe) : null;
            SmartBulbColorDetailFragment smartBulbColorDetailFragment2 = SmartBulbColorDetailFragment.this;
            smartBulbColorDetailFragment2.Z = ColorGridPickerRegistry.e(ColorGridPickerRegistry.Type.RGB_LIGHT, smartBulbColorDetailFragment2.Y.getNumRows(), hsbCg);
            SmartBulbColorDetailFragment.this.Y.setCellColors(SmartBulbColorDetailFragment.this.Z.g());
            SmartBulbColorDetailFragment.this.X();
            return true;
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LightPickerActivity.Ch(SmartBulbColorDetailFragment.this.getActivity(), ((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13909y.getDeviceId());
        }
    }

    class d implements ColorGridPickerView.a {
        d() {
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerView.a
        public void a(Point point, boolean z11) {
            if (((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13907w.a()) {
                int iIntValue = ((Integer) SmartBulbColorDetailFragment.this.X.d(point)).intValue();
                LightState lightState = new LightState();
                lightState.setColorTemperature(Integer.valueOf(iIntValue));
                if (z11) {
                    SmartBulbColorDetailFragment.this.getPresenter().f(((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13909y, lightState, true);
                    lightState.setBrightness(Integer.valueOf(((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13906v.getBrightnessValue()));
                    ((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13910z.d(((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13909y, lightState);
                } else {
                    if (((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13908x.c()) {
                        return;
                    }
                    SmartBulbColorDetailFragment.this.getPresenter().f(((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13909y, lightState, false);
                }
            }
        }
    }

    class e implements ColorGridPickerView.a {
        e() {
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerView.a
        public void a(Point point, boolean z11) {
            if (((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13907w.a()) {
                HSB hsb = (HSB) SmartBulbColorDetailFragment.this.Z.d(point);
                LightState lightState = new LightState();
                if (hsb.getHue() != null) {
                    lightState.setHue(Integer.valueOf(hsb.getHue().intValue()));
                }
                if (hsb.getSaturation() != null) {
                    lightState.setSaturation(Integer.valueOf(hsb.getSaturation().intValue()));
                }
                if (z11) {
                    SmartBulbColorDetailFragment.this.getPresenter().f(((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13909y, lightState, true);
                    lightState.setBrightness(Integer.valueOf(((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13906v.getBrightnessValue()));
                    ((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13910z.d(((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13909y, lightState);
                } else {
                    if (((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13908x.c()) {
                        return;
                    }
                    SmartBulbColorDetailFragment.this.getPresenter().f(((AbstractLightCommonDetailFragmentLegacy) SmartBulbColorDetailFragment.this).f13909y, lightState, false);
                }
            }
        }
    }

    private void bg(LightState lightState) {
        if (Sd(lightState)) {
            this.f13874b1.setDisplayedChild(2);
        } else if (Wd(lightState)) {
            this.f13874b1.setDisplayedChild(1);
        } else {
            this.f13874b1.setDisplayedChild(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public HSB cg(LightState lightState) {
        if (lightState != null) {
            return new HSB(lightState.getHue() != null ? Double.valueOf(lightState.getHue().doubleValue()) : null, lightState.getSaturation() != null ? Double.valueOf(lightState.getSaturation().doubleValue()) : null, null);
        }
        return null;
    }

    private void dg(boolean z11) {
        this.f13876p0.setEnabled(this.f13907w.a() && z11);
    }

    private void lg(LightState lightState, boolean z11) {
        if (lightState != null) {
            HSB hsbCg = cg(lightState);
            ColorGridPickerRegistry.b bVar = this.Z;
            if (bVar != null) {
                if (bVar.c(hsbCg)) {
                    this.Y.setCellColors(this.Z.g());
                }
                Point pointF = this.Z.f(hsbCg);
                if (pointF == null) {
                    pointF = this.Z.b(hsbCg);
                    this.Y.setPreciseSelection(this.Z.e(hsbCg, pointF, this.Y.g(pointF)));
                } else {
                    this.Y.setPreciseSelection(null);
                }
                this.Y.setSelectedCell(pointF);
                this.Y.setGridEnabled(this.f13907w.a() && z11);
            }
        }
    }

    private void ng(LightState lightState, boolean z11) {
        if (lightState != null) {
            int iJ = Utils.J(lightState.getColorTemperature(), 2700);
            ColorGridPickerRegistry.b bVar = this.X;
            if (bVar != null) {
                Point pointF = bVar.f(Integer.valueOf(iJ));
                if (pointF == null) {
                    pointF = this.X.b(Integer.valueOf(iJ));
                    this.W.setPreciseSelection(this.X.e(Integer.valueOf(iJ), pointF, this.W.g(pointF)));
                } else {
                    this.W.setPreciseSelection(null);
                }
                this.W.setSelectedCell(pointF);
                this.W.setGridEnabled(this.f13907w.a() && z11);
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.features.device.detail.light.common.f
    public void I(LightState lightState, boolean z11) {
        super.I(lightState, z11);
        dg(z11);
        ng(lightState, z11);
        lg(lightState, z11);
        bg(lightState);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy
    protected int Od() {
        return j.fragment_lb_color_detail;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, on.b
    public void X() {
        super.X();
        LightState lightStateDe = de(this.f13909y);
        com.tplink.hellotp.features.device.d dVar = new com.tplink.hellotp.features.device.d(this.f13909y);
        ng(lightStateDe, dVar.a());
        lg(lightStateDe, dVar.a());
        dg(dVar.a());
        bg(lightStateDe);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ne(h.preset_rgb);
        this.f13874b1 = (ViewFlipper) view.findViewById(i.mode_switcher);
        View viewFindViewById = view.findViewById(i.colorPickerButton);
        this.Q = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f13875i1);
        this.f13876p0 = (AutoWhiteDetailView) view.findViewById(i.auto_white_view_container).findViewById(i.auto_white_detail_view);
        ColorGridPickerView colorGridPickerView = (ColorGridPickerView) view.findViewById(i.whiteLightPickerView);
        this.W = colorGridPickerView;
        colorGridPickerView.getViewTreeObserver().addOnPreDrawListener(new a());
        this.W.setGridSelectionListener(this.f13877p1);
        ColorGridPickerView colorGridPickerView2 = (ColorGridPickerView) view.findViewById(i.rgbLightPickerView);
        this.Y = colorGridPickerView2;
        colorGridPickerView2.getViewTreeObserver().addOnPreDrawListener(new b());
        this.Y.setGridSelectionListener(this.f13878v1);
    }
}
