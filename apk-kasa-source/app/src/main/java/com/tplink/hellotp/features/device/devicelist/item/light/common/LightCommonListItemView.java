package com.tplink.hellotp.features.device.devicelist.item.light.common;

import ae.g;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.annotation.Nullable;
import cn.f;
import com.tplink.common.l;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView;
import com.tplink.hellotp.features.device.devicelist.item.light.common.a;
import com.tplink.hellotp.features.device.devicelist.item.light.common.b;
import com.tplink.hellotp.ui.BulbPreferredStateView;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.LightState;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class LightCommonListItemView<V extends com.tplink.hellotp.features.device.devicelist.item.light.common.b, P extends com.tplink.hellotp.features.device.devicelist.item.light.common.a<V>> extends AbstractDeviceListItemView<V, P, DeviceListItemViewModel> implements com.tplink.hellotp.features.device.devicelist.item.light.common.b, View.OnClickListener {

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private static final String f15070p2 = "LightCommonListItemView";
    private final Set<String> A;
    protected DevicePowerButtonView B;
    private ViewFlipper H;
    protected ImageView I;
    protected View L;
    private TextView M;
    private View.OnClickListener M1;
    private ImageView P;
    private BulbPreferredStateView Q;
    private View.OnClickListener V1;
    private BulbPreferredStateView W;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private BulbPreferredStateView f15071b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private View.OnClickListener f15072b2;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private BulbPreferredStateView f15073i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private View.OnClickListener f15074i2;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private BulbPreferredStateView f15075p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private ImageView f15076p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    protected View f15077v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private View f15078x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private com.tplink.hellotp.features.device.detail.light.preset.a f15079y1;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((AbstractDeviceListItemView) LightCommonListItemView.this).f14986e == null) {
                return;
            }
            LightCommonListItemView lightCommonListItemView = LightCommonListItemView.this;
            if (lightCommonListItemView.p(((AbstractDeviceListItemView) lightCommonListItemView).f14986e)) {
                LightCommonListItemView.this.e1();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((AbstractDeviceListItemView) LightCommonListItemView.this).f14986e == null) {
                return;
            }
            LightCommonListItemView lightCommonListItemView = LightCommonListItemView.this;
            if (lightCommonListItemView.p(((AbstractDeviceListItemView) lightCommonListItemView).f14986e)) {
                LightCommonListItemView.this.e1();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LightCommonListItemView.this.D0();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LightCommonListItemView lightCommonListItemView = LightCommonListItemView.this;
            if (!lightCommonListItemView.p(((AbstractDeviceListItemView) lightCommonListItemView).f14986e)) {
                LightCommonListItemView.this.setPowerButtonView(false, false, false);
                return;
            }
            boolean zA = LightCommonListItemView.this.B.a();
            if (LightCommonListItemView.this.getPresenter() != 0) {
                if (((AbstractDeviceListItemView) LightCommonListItemView.this).f14987f != null) {
                    ((AbstractDeviceListItemView) LightCommonListItemView.this).f14987f.Z(f.f2106q.intValue());
                }
                LightCommonListItemView.this.B.c(true);
                ((com.tplink.hellotp.features.device.devicelist.item.light.common.a) LightCommonListItemView.this.getPresenter()).c((DeviceListItemViewModel) ((AbstractDeviceListItemView) LightCommonListItemView.this).f14986e, zA);
            }
        }
    }

    public LightCommonListItemView(Context context) {
        super(context);
        this.A = new HashSet<String>() { // from class: com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView.1
            {
                add("KL110(JP)");
                add("KL130(JP)");
            }
        };
        this.f15079y1 = new com.tplink.hellotp.features.device.detail.light.preset.a();
        this.M1 = new a();
        this.V1 = new b();
        this.f15072b2 = new c();
        this.f15074i2 = new d();
    }

    private boolean G0(DeviceListItemViewModel deviceListItemViewModel) {
        if (deviceListItemViewModel == null || this.f14986e == 0 || deviceListItemViewModel.c() == null || ((DeviceListItemViewModel) this.f14986e).c() == null) {
            return false;
        }
        org.apache.commons.lang.builder.a aVar = new org.apache.commons.lang.builder.a();
        aVar.g(((DeviceListItemViewModel) this.f14986e).c().getDeviceId(), deviceListItemViewModel.c().getDeviceId());
        return aVar.t() == 0;
    }

    private void J0(DeviceListItemViewModel deviceListItemViewModel) {
        if (getPresenter() != null) {
            getPresenter().f3(deviceListItemViewModel);
        }
    }

    private void L0(DeviceListItemViewModel deviceListItemViewModel) {
        setLightStatusView(deviceListItemViewModel, ae.f.s(deviceListItemViewModel.c()));
        J0(deviceListItemViewModel);
        setBulbPreferredStateView(deviceListItemViewModel);
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        if (deviceContextC == null) {
            return;
        }
        g1(deviceContextC.getDeviceState());
        U0();
    }

    private void U0() {
        if (this.A.contains(((DeviceListItemViewModel) this.f14986e).c().getDeviceModel())) {
            this.B.setImageDrawable(getResources().getDrawable(h.icon_power_button_jp));
        } else {
            this.B.setImageDrawable(getResources().getDrawable(h.selector_button_device_power_small));
        }
    }

    private void Y0(DeviceContext deviceContext, LightState lightState) {
        this.I.setImageDrawable(null);
        this.I.setBackgroundResource(h.view_device_lb_item_status_color);
        Drawable background = this.I.getBackground();
        if (background instanceof ShapeDrawable) {
            ((ShapeDrawable) background).getPaint().setColor(ae.a.g(deviceContext, lightState));
        } else if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(ae.a.g(deviceContext, lightState));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e1() {
        if (F0((DeviceListItemViewModel) this.f14986e)) {
            r.a(f15070p2, "show next");
            this.H.setInAnimation(getContext(), u7.d.enter_from_left);
            this.H.setOutAnimation(getContext(), u7.d.exit_to_right);
            this.H.showNext();
            this.f15076p1.setFocusable(true);
            this.f15076p1.setFocusableInTouchMode(true);
            this.f15076p1.requestFocus();
        }
    }

    private boolean s0(DeviceContext deviceContext) {
        return !("KL130(JP)".equals(deviceContext.getDeviceModel()) || "KL110(JP)".equals(deviceContext.getDeviceModel())) || TextUtils.isEmpty(deviceContext.getTerminalId()) || deviceContext.getTerminalId().equals(zd0.a.s(getContext()).I());
    }

    protected void D0() {
        r.a(f15070p2, "show previous");
        this.H.setInAnimation(getContext(), u7.d.enter_from_right);
        this.H.setOutAnimation(getContext(), u7.d.exit_to_left);
        this.H.showPrevious();
    }

    @Nullable
    protected abstract LightState E0(int i11);

    public abstract boolean F0(DeviceListItemViewModel deviceListItemViewModel);

    protected abstract boolean I0();

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.b
    public void K4(DeviceListItemViewModel deviceListItemViewModel, LightState lightState) {
        setLightStatusView(deviceListItemViewModel, lightState);
        setBulbPreferredStateView(deviceListItemViewModel);
        setPowerButtonView(lightState.getRelayState() != null && lightState.getRelayState().intValue() > 0, td0.b.q(deviceListItemViewModel.c()), p(deviceListItemViewModel));
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void M() {
        super.M();
        View view = this.L;
        if (view != null) {
            view.setImportantForAccessibility(2);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void N() {
        super.N();
        View view = this.L;
        if (view != null) {
            view.setImportantForAccessibility(1);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void O(xa.a aVar) {
        super.O(aVar);
        View view = this.f15077v1;
        if (view != null) {
            view.setVisibility(this.f15000z ? 8 : 0);
        }
    }

    protected abstract void g1(DeviceState deviceState);

    protected boolean h1(List<LightState> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<LightState> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                return false;
            }
        }
        return true;
    }

    protected void n0(int i11) {
        LightState lightStateE0 = E0(i11);
        if (lightStateE0 == null) {
            return;
        }
        if (getPresenter() != null) {
            com.tplink.hellotp.features.device.devicelist.a aVar = this.f14987f;
            if (aVar != null) {
                aVar.Z(f.f2106q.intValue());
            }
            getPresenter().G7((DeviceListItemViewModel) this.f14986e, lightStateE0);
        }
        D0();
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        VM vm2 = this.f14986e;
        if (vm2 != 0) {
            J0((DeviceListItemViewModel) vm2);
            setBulbPreferredStateView((DeviceListItemViewModel) this.f14986e);
        }
    }

    public void onClick(View view) {
        View childAt = ((ViewGroup) view).getChildAt(0);
        if (!view.isEnabled() || childAt == null) {
            return;
        }
        int id2 = childAt.getId();
        if (id2 == i.view_device_lb_item_preferered_0) {
            n0(0);
            return;
        }
        if (id2 == i.view_device_lb_item_preferered_1) {
            n0(1);
        } else if (id2 == i.view_device_lb_item_preferered_2) {
            n0(2);
        } else if (id2 == i.view_device_lb_item_preferered_3) {
            n0(3);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f14989i.setOnClickListener(this.M1);
        DevicePowerButtonView devicePowerButtonView = (DevicePowerButtonView) findViewById(i.power_button_view);
        this.B = devicePowerButtonView;
        devicePowerButtonView.setOnClickListener(this.f15074i2);
        this.H = (ViewFlipper) findViewById(i.content);
        this.f15077v1 = findViewById(i.status_layout);
        ImageView imageView = (ImageView) findViewById(i.view_device_lb_status_color);
        this.I = imageView;
        imageView.setOnClickListener(this.V1);
        this.f15077v1.setOnClickListener(this.V1);
        this.I.setImportantForAccessibility(2);
        View viewFindViewById = findViewById(i.view_device_set_preset);
        this.L = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setImportantForAccessibility(1);
            this.L.setContentDescription(getContext().getString(p.talkback_set_preset));
            this.L.setOnClickListener(this.V1);
        }
        this.M = (TextView) findViewById(i.view_device_lb_status_brightness);
        this.P = (ImageView) findViewById(i.view_device_lb_status_circadian);
        BulbPreferredStateView bulbPreferredStateView = (BulbPreferredStateView) findViewById(i.view_device_lb_item_preferered_0);
        this.Q = bulbPreferredStateView;
        ((View) bulbPreferredStateView.getParent()).setOnClickListener(this);
        BulbPreferredStateView bulbPreferredStateView2 = (BulbPreferredStateView) findViewById(i.view_device_lb_item_preferered_1);
        this.W = bulbPreferredStateView2;
        ((View) bulbPreferredStateView2.getParent()).setOnClickListener(this);
        BulbPreferredStateView bulbPreferredStateView3 = (BulbPreferredStateView) findViewById(i.view_device_lb_item_preferered_2);
        this.f15075p0 = bulbPreferredStateView3;
        ((View) bulbPreferredStateView3.getParent()).setOnClickListener(this);
        BulbPreferredStateView bulbPreferredStateView4 = (BulbPreferredStateView) findViewById(i.view_device_lb_item_preferered_3);
        this.f15071b1 = bulbPreferredStateView4;
        ((View) bulbPreferredStateView4.getParent()).setOnClickListener(this);
        BulbPreferredStateView bulbPreferredStateView5 = (BulbPreferredStateView) findViewById(i.view_device_lb_item_preferered_circadian);
        this.f15073i1 = bulbPreferredStateView5;
        ((View) bulbPreferredStateView5.getParent()).setOnClickListener(this);
        ImageView imageView2 = (ImageView) findViewById(i.close_preset);
        this.f15076p1 = imageView2;
        imageView2.setOnClickListener(this.f15072b2);
        View viewFindViewById2 = findViewById(i.preset_view);
        this.f15078x1 = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f15072b2);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected boolean p(xa.a aVar) {
        return aVar.a() && s0(((DeviceListItemViewModel) aVar).c());
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.b
    public void q(IOTResponse iOTResponse) {
        if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
            l.b(getContext(), getResources().getString(p.error_fail_to_control) + ((DeviceListItemViewModel) this.f14986e).getName());
            return;
        }
        String msg = iOTResponse.getMsg();
        l.b(getContext(), getResources().getString(p.error_fail_to_control) + ((DeviceListItemViewModel) this.f14986e).getName() + ", error: " + msg);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public void f(DeviceListItemViewModel deviceListItemViewModel) {
        super.f(deviceListItemViewModel);
        if (deviceListItemViewModel != null) {
            L0(deviceListItemViewModel);
        }
    }

    protected void setBulbPreferredStateView(DeviceListItemViewModel deviceListItemViewModel) {
        boolean zF0 = F0(deviceListItemViewModel);
        this.f15077v1.setVisibility((this.f15000z || !zF0) ? 4 : 0);
        if (zF0 && getPresenter() != null) {
            getPresenter().r6(deviceListItemViewModel);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.b
    public void setLightStatusView(DeviceListItemViewModel deviceListItemViewModel, LightState lightState) {
        if (G0(deviceListItemViewModel)) {
            DeviceContext deviceContextC = deviceListItemViewModel.c();
            if (!p(deviceListItemViewModel)) {
                this.I.setVisibility(8);
                this.M.setVisibility(8);
                this.P.setVisibility(8);
                return;
            }
            if (lightState == null || !I0()) {
                this.I.setVisibility(8);
                this.M.setVisibility(8);
                this.P.setVisibility(8);
                return;
            }
            this.I.setVisibility(0);
            this.M.setVisibility(0);
            this.P.setVisibility(ae.f.h(lightState) ? 0 : 8);
            if (ae.d.e(lightState)) {
                this.I.setBackgroundResource(0);
                this.f15079y1.c(this.I, deviceContextC, lightState, com.bumptech.glide.c.u(getContext()));
            } else {
                Y0(deviceContextC, lightState);
            }
            this.M.setText(lightState.getBrightness() + "%");
            if (lightState.getBrightness() != null) {
                this.M.setContentDescription(getContext().getString(p.talkback_brightness, lightState.getBrightness().toString()));
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.b
    public void setPowerButtonView(boolean z11, boolean z12, boolean z13) {
        super.setPowerButtonView(z11, z13);
        this.B.setVisibility((this.f15000z || !z13) ? 4 : 0);
        this.B.setPowerState(z11);
        this.B.setEnabled(z13);
        this.B.c(z12);
        VM vm2 = this.f14986e;
        if (vm2 != 0) {
            this.B.setButtonDescription(z11, ((DeviceListItemViewModel) vm2).getName());
        }
    }

    public void setPreferredStateView(DeviceListItemViewModel deviceListItemViewModel, List<LightState> list) {
        if (G0(deviceListItemViewModel)) {
            DeviceContext deviceContextC = deviceListItemViewModel.c();
            if (h1(list)) {
                BulbPreferredStateView[] bulbPreferredStateViewArr = {this.Q, this.W, this.f15075p0, this.f15071b1};
                for (int i11 = 0; i11 < list.size(); i11++) {
                    g gVarB = g.b(list.get(i11));
                    BulbPreferredStateView bulbPreferredStateView = bulbPreferredStateViewArr[i11];
                    bulbPreferredStateView.setColor(ae.a.e(deviceContextC, gVarB));
                    bulbPreferredStateView.setCurrentBrightness(Utils.J(gVarB.c(), 1));
                    bulbPreferredStateView.setContentDescription(getContext().getString(p.talkback_brightness, String.valueOf(Utils.J(gVarB.c(), 1))));
                }
                setupPreferredActionView(this.f15073i1);
            }
        }
    }

    @Nullable
    protected abstract void setupPreferredActionView(BulbPreferredStateView bulbPreferredStateView);

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.b
    public void za() {
        if (this.f14987f != null) {
            this.f14987f.g0(getResources().getString(p.location_required_title), getResources().getString(p.location_required_text_circadian));
        }
    }

    public LightCommonListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A = new HashSet<String>() { // from class: com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView.1
            {
                add("KL110(JP)");
                add("KL130(JP)");
            }
        };
        this.f15079y1 = new com.tplink.hellotp.features.device.detail.light.preset.a();
        this.M1 = new a();
        this.V1 = new b();
        this.f15072b2 = new c();
        this.f15074i2 = new d();
    }

    public LightCommonListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.A = new HashSet<String>() { // from class: com.tplink.hellotp.features.device.devicelist.item.light.common.LightCommonListItemView.1
            {
                add("KL110(JP)");
                add("KL130(JP)");
            }
        };
        this.f15079y1 = new com.tplink.hellotp.features.device.detail.light.preset.a();
        this.M1 = new a();
        this.V1 = new b();
        this.f15072b2 = new c();
        this.f15074i2 = new d();
    }

    public void setTimerDisplayText(String str, long j11) {
    }
}
