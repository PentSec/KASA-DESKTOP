package com.tplink.hellotp.features.device.detail.light.zdevice;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.Nullable;
import cn.g;
import cn.n;
import com.tplink.hellotp.discovery.DeviceListType;
import com.tplink.hellotp.features.device.d;
import com.tplink.hellotp.features.device.detail.common.header.DetailHeaderView;
import com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy;
import com.tplink.hellotp.features.device.detail.light.common.e;
import com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness.BrightnessView;
import com.tplink.hellotp.features.devicesettings.base.DeviceSettingActivity;
import com.tplink.hellotp.shared.DeviceListEvent;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import rb.f;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class IOTRouterSmartBulbDetailFragment extends AbstractLightCommonDetailFragmentLegacy {
    private DetailHeaderView Q;
    private BrightnessView W;
    private int X;
    private View.OnClickListener Y = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceSettingActivity.zh(IOTRouterSmartBulbDetailFragment.this.getActivity(), ((AbstractLightCommonDetailFragmentLegacy) IOTRouterSmartBulbDetailFragment.this).f13909y);
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14395a;

        static {
            int[] iArr = new int[DeviceListEvent.values().length];
            f14395a = iArr;
            try {
                iArr[DeviceListEvent.DEVICE_ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14395a[DeviceListEvent.DEVICE_UPDATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private boolean Ke() {
        Ve();
        if (this.f13909y.getDeviceState() != null) {
            return td0.b.q(this.f13909y);
        }
        return false;
    }

    public static IOTRouterSmartBulbDetailFragment Le(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        IOTRouterSmartBulbDetailFragment iOTRouterSmartBulbDetailFragment = new IOTRouterSmartBulbDetailFragment();
        iOTRouterSmartBulbDetailFragment.setArguments(bundle);
        return iOTRouterSmartBulbDetailFragment;
    }

    private void Ve() {
        DeviceContext deviceContextZ = this.f21517a.c().z(this.f13909y.getDeviceId());
        if (deviceContextZ != null) {
            this.f13909y = deviceContextZ;
        }
    }

    private void Ye(LightState lightState, boolean z11) {
        if (lightState != null) {
            int iJ = Utils.J(lightState.getBrightness(), 1);
            this.W.setEnabled((Utils.J(lightState.getRelayState(), 0) > 0) && z11);
            this.W.setBrightness(iJ);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] */
    public e i1() {
        return new com.tplink.hellotp.features.device.detail.light.zdevice.a(zd0.a.s(getContext()), this.f21517a.c(), (com.tplink.hellotp.domain.device.light.b) this.f21517a.h().get(com.tplink.hellotp.domain.device.light.b.class), (com.tplink.hellotp.domain.device.light.a) this.f21517a.h().get(com.tplink.hellotp.domain.device.light.a.class), (com.tplink.hellotp.domain.device.common.c) this.f21517a.h().get(com.tplink.hellotp.domain.device.common.c.class));
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.features.device.detail.light.common.f
    public void I(LightState lightState, boolean z11) {
        if (this.f13907w.b() || Ke()) {
            return;
        }
        this.f13906v.A(lightState, z11);
        Ye(lightState, z11);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy
    protected int Od() {
        return j.fragment_lb_basic_detail;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.features.device.detail.light.picker.components.brightness.BrightnessBarComponentView.b
    public void U0() {
        super.U0();
        if (this.f13907w.a()) {
            this.W.setBrightness(this.f13906v.getBrightnessValue());
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, on.b
    public void X() {
        super.X();
        Ye(de(this.f13909y), new d(this.f13909y).a());
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.features.device.detail.light.picker.components.brightness.BrightnessBarComponentView.b
    public void a0() {
        super.a0();
        this.X = this.f13906v.getBrightnessValue();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy
    protected void je(int i11, boolean z11) {
        if (this.f13907w.a()) {
            if (!this.f13908x.c() || z11) {
                this.f13906v.E(this.f13909y, i11, new b());
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.features.device.detail.light.common.f
    public void l(IOTResponse iOTResponse) {
        if (IOTResponseStatus.TIMEOUT.equals(iOTResponse.getStatus()) && this.f13907w.b()) {
            super.l(iOTResponse);
        } else {
            Toast.makeText(getContext(), getResources().getString(p.error_device_busy), 0).show();
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f13908x = new n(0.0d, 1.0d);
    }

    public void onEventMainThread(g gVar) {
        r.e(f.f87881k4, "deviceListChangedEvent: " + gVar.b() + ", " + gVar.a().getDeviceAddress());
        DeviceContext deviceContextA = gVar.a();
        DeviceListEvent deviceListEventB = gVar.b();
        if (gVar.c() == DeviceListType.SAVED) {
            int i11 = c.f14395a[deviceListEventB.ordinal()];
            if ((i11 == 1 || i11 == 2) && this.f13909y.equals(deviceContextA)) {
                this.f13909y = deviceContextA;
                X();
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ve0.c.b().s(this);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ve0.c.b().n(this);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        DetailHeaderView detailHeaderView = (DetailHeaderView) view.findViewById(i.detail_header_View);
        this.Q = detailHeaderView;
        detailHeaderView.setDeviceSettingButtonClickListener(this.Y);
        this.W = (BrightnessView) view.findViewById(i.brightness_view);
        View viewFindViewById = view.findViewById(i.footerSectionView);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(4);
        }
    }

    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (IOTRouterSmartBulbDetailFragment.this.isAdded()) {
                Toast.makeText(IOTRouterSmartBulbDetailFragment.this.getContext(), IOTRouterSmartBulbDetailFragment.this.getResources().getString(p.error_device_busy), 0).show();
            }
            IOTRouterSmartBulbDetailFragment.this.W.setBrightness(IOTRouterSmartBulbDetailFragment.this.X);
            ((AbstractLightCommonDetailFragmentLegacy) IOTRouterSmartBulbDetailFragment.this).f13906v.setBrightnessBar(IOTRouterSmartBulbDetailFragment.this.X);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.features.device.detail.light.picker.components.brightness.BrightnessBarComponentView.b
    public void p(int i11, boolean z11) {
    }
}
