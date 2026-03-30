package com.tplink.hellotp.features.devicesettings.camera;

import android.os.Bundle;
import android.view.View;
import com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v2.LegacyCameraKasaCareDetailFragment;
import com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.CameraKasaCareDetailFragment;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.KCSensitivitySettingActivity;
import com.tplink.hellotp.features.onboarding.kasacarefreetrial.freeoffering.KasaCareFreeOfferingFragment;
import com.tplinkra.iot.devices.DeviceContext;
import gh.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraDeviceSettingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\t*\u0001\u000b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\n\u001a\u00020\bH\u0016R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/CameraDeviceSettingFragment;", "Lcom/tplink/hellotp/features/devicesettings/camera/AbstractCameraDeviceSettingFragment;", "", "Ed", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onViewCreated", "X", "com/tplink/hellotp/features/devicesettings/camera/CameraDeviceSettingFragment$b", "C4", "Lcom/tplink/hellotp/features/devicesettings/camera/CameraDeviceSettingFragment$b;", "freeOfferingClickListener", "<init>", "()V", "E4", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraDeviceSettingFragment extends AbstractCameraDeviceSettingFragment {

    /* JADX INFO: renamed from: E4, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> D4 = new LinkedHashMap();

    /* JADX INFO: renamed from: C4, reason: from kotlin metadata */
    private final b freeOfferingClickListener = new b();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.CameraDeviceSettingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraDeviceSettingFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/CameraDeviceSettingFragment$a;", "", "Landroid/os/Bundle;", "bundle", "Lcom/tplink/hellotp/features/devicesettings/camera/CameraDeviceSettingFragment;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final CameraDeviceSettingFragment a(Bundle bundle) {
            kotlin.jvm.internal.j.h(bundle, "bundle");
            CameraDeviceSettingFragment cameraDeviceSettingFragment = new CameraDeviceSettingFragment();
            cameraDeviceSettingFragment.setArguments(bundle);
            return cameraDeviceSettingFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CameraDeviceSettingFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/CameraDeviceSettingFragment$b", "Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/CameraKasaCareDetailFragment$b;", "Lpf0/j;", "d", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements CameraKasaCareDetailFragment.b {
        b() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.CameraKasaCareDetailFragment.b
        public void d() {
            KasaCareFreeOfferingFragment.Companion companion = KasaCareFreeOfferingFragment.INSTANCE;
            DeviceContext deviceContext = ((AbstractDeviceSettingFragment) CameraDeviceSettingFragment.this).f15814i;
            kotlin.jvm.internal.j.g(deviceContext, "deviceContext");
            ((AbstractDeviceSettingFragment) CameraDeviceSettingFragment.this).f15819r.jf(companion.d(deviceContext, null, false), companion.c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(CameraDeviceSettingFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.f15819r != null) {
            CameraKasaCareDetailFragment.Companion companion = CameraKasaCareDetailFragment.INSTANCE;
            DeviceContext deviceContext = this$0.f15814i;
            kotlin.jvm.internal.j.g(deviceContext, "deviceContext");
            this$0.f15819r.jf(companion.d(deviceContext, this$0.freeOfferingClickListener), LegacyCameraKasaCareDetailFragment.f16366r);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh(CameraDeviceSettingFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KCSensitivitySettingActivity.Hh(this$0.getActivity(), this$0.f15814i);
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment
    protected int Ed() {
        return u7.j.fragment_camera_device_settings;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.AbstractCameraDeviceSettingFragment, com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, on.b
    public void X() {
        zh();
        super.X();
    }

    public void _$_clearFindViewByIdCache() {
        this.D4.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.D4;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.AbstractCameraDeviceSettingFragment, com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        if (CameraSettingOptionsAvailabilityHelper.g(this.f21517a, this.f15814i)) {
            View view_$_findCachedViewById = _$_findCachedViewById(u7.i.view_kasa_care);
            view_$_findCachedViewById.setVisibility(0);
            view.findViewById(u7.i.kasa_care_divider).setVisibility(0);
            new gh.a(view_$_findCachedViewById).a(new b.C0502b().o(getString(u7.p.text_kasa_care)).p(new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CameraDeviceSettingFragment.Qh(this.f16336a, view2);
                }
            }).n());
        }
        gh.a aVar = new gh.a(view.findViewById(u7.i.view_privacy_sensitivity));
        this.W = aVar;
        aVar.a(new b.C0502b().o(getString(u7.p.kc_camera_privacy_setting_title)).p(new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CameraDeviceSettingFragment.Rh(this.f16351a, view2);
            }
        }).n());
    }
}
