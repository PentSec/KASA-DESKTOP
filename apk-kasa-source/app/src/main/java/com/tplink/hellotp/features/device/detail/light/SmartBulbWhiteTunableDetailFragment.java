package com.tplink.hellotp.features.device.detail.light;

import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ViewSwitcher;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.d;
import com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy;
import com.tplink.hellotp.features.device.detail.light.picker.LightPickerActivity;
import com.tplink.hellotp.features.device.detail.light.picker.components.autowhite.AutoWhiteDetailView;
import com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry;
import com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerView;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SmartBulbWhiteTunableDetailFragment extends AbstractLightCommonDetailFragmentLegacy {
    private View Q;
    private ColorGridPickerView W;
    private ColorGridPickerRegistry.b X;
    private AutoWhiteDetailView Y;
    private ViewSwitcher Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private View.OnClickListener f13887p0 = new b();

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private ColorGridPickerView.a f13886b1 = new c();

    class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ColorGridPickerRegistry.Type f13888a;

        a(ColorGridPickerRegistry.Type type) {
            this.f13888a = type;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            int iA = ColorGridPickerRegistry.a(this.f13888a);
            int iB = ColorGridPickerRegistry.b(this.f13888a);
            SmartBulbWhiteTunableDetailFragment.this.W.getViewTreeObserver().removeOnPreDrawListener(this);
            SmartBulbWhiteTunableDetailFragment.this.W.setNumColumns(iA);
            SmartBulbWhiteTunableDetailFragment.this.W.setNumRows(iB);
            SmartBulbWhiteTunableDetailFragment smartBulbWhiteTunableDetailFragment = SmartBulbWhiteTunableDetailFragment.this;
            smartBulbWhiteTunableDetailFragment.X = ColorGridPickerRegistry.d(this.f13888a, smartBulbWhiteTunableDetailFragment.W.getNumRows());
            SmartBulbWhiteTunableDetailFragment.this.W.setCellColors(SmartBulbWhiteTunableDetailFragment.this.X.g());
            SmartBulbWhiteTunableDetailFragment.this.X();
            return true;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LightPickerActivity.Ch(SmartBulbWhiteTunableDetailFragment.this.getActivity(), ((AbstractLightCommonDetailFragmentLegacy) SmartBulbWhiteTunableDetailFragment.this).f13909y.getDeviceId());
        }
    }

    class c implements ColorGridPickerView.a {
        c() {
        }

        @Override // com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerView.a
        public void a(Point point, boolean z11) {
            if (((AbstractLightCommonDetailFragmentLegacy) SmartBulbWhiteTunableDetailFragment.this).f13907w.a()) {
                int iIntValue = ((Integer) SmartBulbWhiteTunableDetailFragment.this.X.d(point)).intValue();
                LightState lightState = new LightState();
                lightState.setColorTemperature(Integer.valueOf(iIntValue));
                if (z11) {
                    SmartBulbWhiteTunableDetailFragment.this.getPresenter().f(((AbstractLightCommonDetailFragmentLegacy) SmartBulbWhiteTunableDetailFragment.this).f13909y, lightState, true);
                    lightState.setBrightness(Integer.valueOf(((AbstractLightCommonDetailFragmentLegacy) SmartBulbWhiteTunableDetailFragment.this).f13906v.getBrightnessValue()));
                    ((AbstractLightCommonDetailFragmentLegacy) SmartBulbWhiteTunableDetailFragment.this).f13910z.d(((AbstractLightCommonDetailFragmentLegacy) SmartBulbWhiteTunableDetailFragment.this).f13909y, lightState);
                } else {
                    if (((AbstractLightCommonDetailFragmentLegacy) SmartBulbWhiteTunableDetailFragment.this).f13908x.c()) {
                        return;
                    }
                    SmartBulbWhiteTunableDetailFragment.this.getPresenter().f(((AbstractLightCommonDetailFragmentLegacy) SmartBulbWhiteTunableDetailFragment.this).f13909y, lightState, false);
                }
            }
        }
    }

    private void nf(LightState lightState) {
        if (lightState == null) {
            return;
        }
        if (lightState.getMode() == LightMode.CIRCADIAN) {
            if (this.Z.getDisplayedChild() != 1) {
                this.Z.showNext();
            }
        } else if (this.Z.getDisplayedChild() == 1) {
            this.Z.showNext();
        }
    }

    private ColorGridPickerRegistry.Type qf(DeviceContext deviceContext) {
        return nb.b.a(deviceContext).a(deviceContext, "SUPPORTS_EFFICIENT_WHITE_LIGHT_ONLY") ? ColorGridPickerRegistry.Type.WHITE_LIGHT_EFFICIENT : ColorGridPickerRegistry.Type.WHITE_LIGHT;
    }

    private void tf(boolean z11) {
        this.Y.setEnabled(this.f13907w.a() && z11);
    }

    private void wf(LightState lightState, boolean z11) {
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
        wf(lightState, z11);
        tf(z11);
        nf(lightState);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy
    protected int Od() {
        return j.fragment_lb_white_tunable_detail;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, on.b
    public void X() {
        super.X();
        LightState lightStateDe = de(this.f13909y);
        d dVar = new d(this.f13909y);
        tf(dVar.a());
        wf(lightStateDe, dVar.a());
        nf(lightStateDe);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ColorGridPickerRegistry.Type typeQf = qf(this.f13909y);
        ne(typeQf == ColorGridPickerRegistry.Type.WHITE_LIGHT ? h.preset_white : h.preset_white_efficient);
        View viewFindViewById = view.findViewById(i.colorPickerButton);
        this.Q = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f13887p0);
        this.Y = (AutoWhiteDetailView) view.findViewById(i.auto_white_view_container).findViewById(i.auto_white_detail_view);
        this.W = (ColorGridPickerView) view.findViewById(i.whiteLightPickerView);
        this.Z = (ViewSwitcher) view.findViewById(i.mode_switcher_view);
        this.W.getViewTreeObserver().addOnPreDrawListener(new a(typeQf));
        this.W.setGridSelectionListener(this.f13886b1);
    }
}
