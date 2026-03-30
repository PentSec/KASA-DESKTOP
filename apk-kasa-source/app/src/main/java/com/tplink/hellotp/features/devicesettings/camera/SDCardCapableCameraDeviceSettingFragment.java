package com.tplink.hellotp.features.devicesettings.camera;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.camera.clipaudiosetting.CameraClipAudioSettingComponentView;
import com.tplink.hellotp.features.devicesettings.camera.cloudservice.CloudServiceDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.camera.cloudservice.statusview.CloudServiceStatusRowComponentView;
import com.tplink.hellotp.features.devicesettings.camera.cvrsettings.CameraCVRSettingFragment;
import com.tplink.hellotp.features.devicesettings.camera.cvrsettings.statusview.CVRSettingStatusRowComponentView;
import com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.CameraKasaCareDetailFragment;
import com.tplink.hellotp.features.devicesettings.camera.notifications.statusview.CameraNotificationStatusRowComponentView;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.KCSensitivitySettingActivity;
import com.tplink.hellotp.features.devicesettings.common.featuretutorial.DeviceFeatureTutorialActivity;
import com.tplink.hellotp.features.devicesettings.doorbell.buttonled.ButtonLEDComponentView;
import com.tplink.hellotp.features.devicesettings.doorbell.buttonled.ButtonLEDVisibilityHelper;
import com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.DoNotDisturbScheduleListActivity;
import com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.statusview.DoNotDisturbStatusRowComponentView;
import com.tplink.hellotp.features.devicesettings.doorbell.donotdisturb.statusview.DoNotDisturbVisibilityHelper;
import com.tplink.hellotp.features.featuretutorial.appfeature.AppFeatureTutorialActivity;
import com.tplink.hellotp.features.onboarding.chimepair.ChimePairActivity;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.camera.impl.CameraCloudState;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.camera.impl.DoNotDisturbSwitchState;
import com.tplinkra.iot.devices.camera.impl.GetDoorbellCameraSettingsResponse;
import com.tplinkra.iot.devices.camera.impl.GetOutdoorCameraSettingsResponse;
import gh.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SDCardCapableCameraDeviceSettingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 U2\u00020\u0001:\u0001VB\u0007¢\u0006\u0004\bS\u0010TJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u0002H\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\u0002H\u0002J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0014J\u001a\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010\u001d\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001e\u001a\u00020\u0002H\u0014J\b\u0010\u001f\u001a\u00020\u0002H\u0016J\u0010\u0010!\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0012H\u0014J\u0016\u0010$\u001a\u00020\u00022\f\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"H\u0014J\u0016\u0010%\u001a\u00020\u00022\f\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"H\u0014R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010N\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010KR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006W"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/SDCardCapableCameraDeviceSettingFragment;", "Lcom/tplink/hellotp/features/devicesettings/camera/AbstractCameraDeviceSettingFragment;", "Lpf0/j;", "mi", "ui", "qi", "wi", "oi", "ii", "xi", "ki", "si", "gi", "", "ci", "ei", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "di", "", "Ed", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Lcom/tplinkra/iot/devices/camera/impl/CameraSwitchState;", "cameraSwitchState", "qh", "zh", "X", "show", "Kh", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Ih", "Lh", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/statusview/CloudServiceStatusRowComponentView;", "C4", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/statusview/CloudServiceStatusRowComponentView;", "cloudServiceStatusRowComponentView", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/statusview/CVRSettingStatusRowComponentView;", "D4", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/statusview/CVRSettingStatusRowComponentView;", "cvrSettingStatusComponentView", "Lcom/tplink/hellotp/features/devicesettings/camera/notifications/statusview/CameraNotificationStatusRowComponentView;", "E4", "Lcom/tplink/hellotp/features/devicesettings/camera/notifications/statusview/CameraNotificationStatusRowComponentView;", "notificationSettingComponentView", "Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/statusview/DoNotDisturbStatusRowComponentView;", "F4", "Lcom/tplink/hellotp/features/devicesettings/doorbell/donotdisturb/statusview/DoNotDisturbStatusRowComponentView;", "doorbellDoNotDisturbStatusRowComponentView", "Lcom/tplink/hellotp/features/devicesettings/camera/clipaudiosetting/CameraClipAudioSettingComponentView;", "G4", "Lcom/tplink/hellotp/features/devicesettings/camera/clipaudiosetting/CameraClipAudioSettingComponentView;", "cameraClipAudioSettingComponentView", "Lgh/a;", "H4", "Lgh/a;", "cameraClipAudioSettingViewDelegate", "Lcom/tplink/hellotp/features/kasacare/featurechecker/a;", "I4", "Lcom/tplink/hellotp/features/kasacare/featurechecker/a;", "kasaCareFeatureChecker", "J4", "Landroid/view/View;", "sensitivitySection", "Lcom/tplink/hellotp/features/devicesettings/doorbell/buttonled/ButtonLEDComponentView;", "K4", "Lcom/tplink/hellotp/features/devicesettings/doorbell/buttonled/ButtonLEDComponentView;", "buttonLedComponentView", "Landroid/view/View$OnClickListener;", "L4", "Landroid/view/View$OnClickListener;", "cloudServiceOnRowClickListener", "M4", "cvrSettingOnRowClickListener", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingFragment$b;", "N4", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingFragment$b;", "kasaCareViewClickListener", "<init>", "()V", "P4", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SDCardCapableCameraDeviceSettingFragment extends AbstractCameraDeviceSettingFragment {

    /* JADX INFO: renamed from: P4, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: C4, reason: from kotlin metadata */
    private CloudServiceStatusRowComponentView cloudServiceStatusRowComponentView;

    /* JADX INFO: renamed from: D4, reason: from kotlin metadata */
    private CVRSettingStatusRowComponentView cvrSettingStatusComponentView;

    /* JADX INFO: renamed from: E4, reason: from kotlin metadata */
    private CameraNotificationStatusRowComponentView notificationSettingComponentView;

    /* JADX INFO: renamed from: F4, reason: from kotlin metadata */
    private DoNotDisturbStatusRowComponentView doorbellDoNotDisturbStatusRowComponentView;

    /* JADX INFO: renamed from: G4, reason: from kotlin metadata */
    private CameraClipAudioSettingComponentView cameraClipAudioSettingComponentView;

    /* JADX INFO: renamed from: H4, reason: from kotlin metadata */
    private gh.a cameraClipAudioSettingViewDelegate;

    /* JADX INFO: renamed from: I4, reason: from kotlin metadata */
    private com.tplink.hellotp.features.kasacare.featurechecker.a kasaCareFeatureChecker;

    /* JADX INFO: renamed from: J4, reason: from kotlin metadata */
    private View sensitivitySection;

    /* JADX INFO: renamed from: K4, reason: from kotlin metadata */
    private ButtonLEDComponentView buttonLedComponentView;
    public Map<Integer, View> O4 = new LinkedHashMap();

    /* JADX INFO: renamed from: L4, reason: from kotlin metadata */
    private final View.OnClickListener cloudServiceOnRowClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.p
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SDCardCapableCameraDeviceSettingFragment.ai(this.f16471a, view);
        }
    };

    /* JADX INFO: renamed from: M4, reason: from kotlin metadata */
    private final View.OnClickListener cvrSettingOnRowClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.q
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SDCardCapableCameraDeviceSettingFragment.bi(this.f16558a, view);
        }
    };

    /* JADX INFO: renamed from: N4, reason: from kotlin metadata */
    private final CloudServiceDeviceSettingFragment.b kasaCareViewClickListener = new b();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.SDCardCapableCameraDeviceSettingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SDCardCapableCameraDeviceSettingFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/SDCardCapableCameraDeviceSettingFragment$a;", "", "Landroid/os/Bundle;", "bundle", "Lcom/tplink/hellotp/features/devicesettings/camera/SDCardCapableCameraDeviceSettingFragment;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final SDCardCapableCameraDeviceSettingFragment a(Bundle bundle) {
            kotlin.jvm.internal.j.h(bundle, "bundle");
            SDCardCapableCameraDeviceSettingFragment sDCardCapableCameraDeviceSettingFragment = new SDCardCapableCameraDeviceSettingFragment();
            sDCardCapableCameraDeviceSettingFragment.setArguments(bundle);
            return sDCardCapableCameraDeviceSettingFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SDCardCapableCameraDeviceSettingFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/SDCardCapableCameraDeviceSettingFragment$b", "Lcom/tplink/hellotp/features/devicesettings/camera/cloudservice/CloudServiceDeviceSettingFragment$b;", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements CloudServiceDeviceSettingFragment.b {
        b() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.cloudservice.CloudServiceDeviceSettingFragment.b
        public void a() {
            CameraKasaCareDetailFragment.Companion companion = CameraKasaCareDetailFragment.INSTANCE;
            DeviceContext deviceContext = ((AbstractDeviceSettingFragment) SDCardCapableCameraDeviceSettingFragment.this).f15814i;
            kotlin.jvm.internal.j.g(deviceContext, "deviceContext");
            ((AbstractDeviceSettingFragment) SDCardCapableCameraDeviceSettingFragment.this).f15819r.jf(companion.d(deviceContext, null), companion.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ai(SDCardCapableCameraDeviceSettingFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        CloudServiceDeviceSettingFragment.Companion companion = CloudServiceDeviceSettingFragment.INSTANCE;
        DeviceContext deviceContext = this$0.f15814i;
        kotlin.jvm.internal.j.g(deviceContext, "deviceContext");
        this$0.f15819r.jf(companion.b(deviceContext, this$0.kasaCareViewClickListener), companion.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bi(SDCardCapableCameraDeviceSettingFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        CameraCVRSettingFragment.Companion companion = CameraCVRSettingFragment.INSTANCE;
        DeviceContext deviceContext = this$0.f15814i;
        kotlin.jvm.internal.j.g(deviceContext, "deviceContext");
        this$0.f15819r.jf(companion.c(deviceContext), companion.b());
    }

    private final String ci() {
        DeviceContext deviceContext = this.f15814i;
        kotlin.jvm.internal.j.g(deviceContext, "deviceContext");
        if (di(deviceContext)) {
            String string = getString(u7.p.kc_detection_sensitivity_title);
            kotlin.jvm.internal.j.g(string, "{\n            getString(…sitivity_title)\n        }");
            return string;
        }
        String string2 = getString(u7.p.kc_sensitivity_title);
        kotlin.jvm.internal.j.g(string2, "{\n            getString(…sitivity_title)\n        }");
        return string2;
    }

    private final boolean di(DeviceContext deviceContext) {
        return t8.a.INSTANCE.c(deviceContext);
    }

    private final void ei() {
        ButtonLEDComponentView component_view_button_led = (ButtonLEDComponentView) _$_findCachedViewById(u7.i.component_view_button_led);
        kotlin.jvm.internal.j.g(component_view_button_led, "component_view_button_led");
        this.buttonLedComponentView = component_view_button_led;
        ButtonLEDComponentView buttonLEDComponentView = null;
        if (component_view_button_led == null) {
            kotlin.jvm.internal.j.y("buttonLedComponentView");
            component_view_button_led = null;
        }
        new gh.a(component_view_button_led).a(new b.C0502b().o(getString(u7.p.door_bell_led_setting)).n());
        ButtonLEDComponentView buttonLEDComponentView2 = this.buttonLedComponentView;
        if (buttonLEDComponentView2 == null) {
            kotlin.jvm.internal.j.y("buttonLedComponentView");
            buttonLEDComponentView2 = null;
        }
        buttonLEDComponentView2.setVisibility(ButtonLEDVisibilityHelper.f16962a.c(this.f15814i) ? 0 : 8);
        ButtonLEDComponentView buttonLEDComponentView3 = this.buttonLedComponentView;
        if (buttonLEDComponentView3 == null) {
            kotlin.jvm.internal.j.y("buttonLedComponentView");
        } else {
            buttonLEDComponentView = buttonLEDComponentView3;
        }
        buttonLEDComponentView.setStateChangeListener(new AbstractMvpLinearLayout.a() { // from class: com.tplink.hellotp.features.devicesettings.camera.f
            @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout.a
            public final void a(boolean z11) {
                SDCardCapableCameraDeviceSettingFragment.fi(this.f16360a, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fi(SDCardCapableCameraDeviceSettingFragment this$0, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.f15861u4.setButtonLEDEnable(z11);
        this$0.f15860t4.k(this$0.f15814i.getDeviceId(), xc0.b.g(this$0.f15861u4));
    }

    private final void gi() {
        new gh.a(_$_findCachedViewById(u7.i.view_cvr_guide)).a(new b.C0502b().o(getString(u7.p.kc_cvr_guide_title)).p(new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SDCardCapableCameraDeviceSettingFragment.hi(this.f16362a, view);
            }
        }).n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hi(SDCardCapableCameraDeviceSettingFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        AppFeatureTutorialActivity.Hh(this$0.getActivity(), this$0.f15814i, "CONTINUOUS_VIDEO_RECORDING");
    }

    private final void ii() {
        CVRSettingStatusRowComponentView cvr_setting_component_view = (CVRSettingStatusRowComponentView) _$_findCachedViewById(u7.i.cvr_setting_component_view);
        kotlin.jvm.internal.j.g(cvr_setting_component_view, "cvr_setting_component_view");
        this.cvrSettingStatusComponentView = cvr_setting_component_view;
        CVRSettingStatusRowComponentView cVRSettingStatusRowComponentView = null;
        if (cvr_setting_component_view == null) {
            kotlin.jvm.internal.j.y("cvrSettingStatusComponentView");
            cvr_setting_component_view = null;
        }
        cvr_setting_component_view.setOnRowClickListener(this.cvrSettingOnRowClickListener);
        CVRSettingStatusRowComponentView cVRSettingStatusRowComponentView2 = this.cvrSettingStatusComponentView;
        if (cVRSettingStatusRowComponentView2 == null) {
            kotlin.jvm.internal.j.y("cvrSettingStatusComponentView");
        } else {
            cVRSettingStatusRowComponentView = cVRSettingStatusRowComponentView2;
        }
        cVRSettingStatusRowComponentView.setStateChangeListener(new AbstractMvpFrameLayout.a() { // from class: com.tplink.hellotp.features.devicesettings.camera.j
            @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout.a
            public final void a(boolean z11) {
                SDCardCapableCameraDeviceSettingFragment.ji(this.f16364a, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ji(SDCardCapableCameraDeviceSettingFragment this$0, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.f15861u4.setCVREnable(z11);
        this$0.f15860t4.k(this$0.f15814i.getDeviceId(), xc0.b.g(this$0.f15861u4));
    }

    private final void ki() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(u7.i.feature_chime_pair);
        if (!td0.b.V(this.f15814i)) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            new gh.a(linearLayout).a(new b.C0502b().o(getString(u7.p.kd_setting_chime_pair)).p(new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SDCardCapableCameraDeviceSettingFragment.li(this.f16363a, view);
                }
            }).n());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void li(SDCardCapableCameraDeviceSettingFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ChimePairActivity.uh(this$0.getActivity(), false, this$0.f15814i.getDeviceId());
    }

    private final void mi() {
        CameraClipAudioSettingComponentView view_camera_clip_audio_setting_component = (CameraClipAudioSettingComponentView) _$_findCachedViewById(u7.i.view_camera_clip_audio_setting_component);
        kotlin.jvm.internal.j.g(view_camera_clip_audio_setting_component, "view_camera_clip_audio_setting_component");
        this.cameraClipAudioSettingComponentView = view_camera_clip_audio_setting_component;
        gh.a aVar = new gh.a(_$_findCachedViewById(u7.i.view_camera_clip_audio_setting));
        this.cameraClipAudioSettingViewDelegate = aVar;
        aVar.a(new b.C0502b().o(getString(u7.p.kc_record_audio_title)).t(getString(u7.p.kc_record_audio_desc)).n());
        CameraClipAudioSettingComponentView cameraClipAudioSettingComponentView = this.cameraClipAudioSettingComponentView;
        if (cameraClipAudioSettingComponentView == null) {
            kotlin.jvm.internal.j.y("cameraClipAudioSettingComponentView");
            cameraClipAudioSettingComponentView = null;
        }
        cameraClipAudioSettingComponentView.setStateChangeListener(new AbstractMvpLinearLayout.a() { // from class: com.tplink.hellotp.features.devicesettings.camera.o
            @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout.a
            public final void a(boolean z11) {
                SDCardCapableCameraDeviceSettingFragment.ni(this.f16465a, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ni(SDCardCapableCameraDeviceSettingFragment this$0, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.f15861u4.setCameraClipAudioEnable(z11);
        this$0.f15860t4.k(this$0.f15814i.getDeviceId(), xc0.b.g(this$0.f15861u4));
    }

    private final void oi() {
        CloudServiceStatusRowComponentView cloud_service_component_view = (CloudServiceStatusRowComponentView) _$_findCachedViewById(u7.i.cloud_service_component_view);
        kotlin.jvm.internal.j.g(cloud_service_component_view, "cloud_service_component_view");
        this.cloudServiceStatusRowComponentView = cloud_service_component_view;
        CloudServiceStatusRowComponentView cloudServiceStatusRowComponentView = null;
        if (cloud_service_component_view == null) {
            kotlin.jvm.internal.j.y("cloudServiceStatusRowComponentView");
            cloud_service_component_view = null;
        }
        cloud_service_component_view.setOnRowClickListener(this.cloudServiceOnRowClickListener);
        CloudServiceStatusRowComponentView cloudServiceStatusRowComponentView2 = this.cloudServiceStatusRowComponentView;
        if (cloudServiceStatusRowComponentView2 == null) {
            kotlin.jvm.internal.j.y("cloudServiceStatusRowComponentView");
            cloudServiceStatusRowComponentView2 = null;
        }
        cloudServiceStatusRowComponentView2.setStateChangeListener(new AbstractMvpFrameLayout.a() { // from class: com.tplink.hellotp.features.devicesettings.camera.l
            @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout.a
            public final void a(boolean z11) {
                SDCardCapableCameraDeviceSettingFragment.pi(this.f16391a, z11);
            }
        });
        com.tplink.hellotp.features.kasacare.featurechecker.a aVar = this.kasaCareFeatureChecker;
        if (aVar == null) {
            kotlin.jvm.internal.j.y("kasaCareFeatureChecker");
            aVar = null;
        }
        if (aVar.c(this.f15814i, "kasacare.v3.features.cloud-storage.v1")) {
            return;
        }
        CloudServiceStatusRowComponentView cloudServiceStatusRowComponentView3 = this.cloudServiceStatusRowComponentView;
        if (cloudServiceStatusRowComponentView3 == null) {
            kotlin.jvm.internal.j.y("cloudServiceStatusRowComponentView");
        } else {
            cloudServiceStatusRowComponentView = cloudServiceStatusRowComponentView3;
        }
        cloudServiceStatusRowComponentView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pi(SDCardCapableCameraDeviceSettingFragment this$0, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.f15861u4.setCloudServiceEnable(z11);
        this$0.f15860t4.k(this$0.f15814i.getDeviceId(), xc0.b.g(this$0.f15861u4));
    }

    private final void qi() {
        DoNotDisturbStatusRowComponentView doorbell_do_not_disturb_component_view = (DoNotDisturbStatusRowComponentView) _$_findCachedViewById(u7.i.doorbell_do_not_disturb_component_view);
        kotlin.jvm.internal.j.g(doorbell_do_not_disturb_component_view, "doorbell_do_not_disturb_component_view");
        this.doorbellDoNotDisturbStatusRowComponentView = doorbell_do_not_disturb_component_view;
        DoNotDisturbStatusRowComponentView doNotDisturbStatusRowComponentView = null;
        if (doorbell_do_not_disturb_component_view == null) {
            kotlin.jvm.internal.j.y("doorbellDoNotDisturbStatusRowComponentView");
            doorbell_do_not_disturb_component_view = null;
        }
        new gh.a(doorbell_do_not_disturb_component_view).a(new b.C0502b().o(getString(u7.p.kd110_ftt_do_not_disturb_title)).p(new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SDCardCapableCameraDeviceSettingFragment.ri(this.f16365a, view);
            }
        }).n());
        DoNotDisturbStatusRowComponentView doNotDisturbStatusRowComponentView2 = this.doorbellDoNotDisturbStatusRowComponentView;
        if (doNotDisturbStatusRowComponentView2 == null) {
            kotlin.jvm.internal.j.y("doorbellDoNotDisturbStatusRowComponentView");
        } else {
            doNotDisturbStatusRowComponentView = doNotDisturbStatusRowComponentView2;
        }
        doNotDisturbStatusRowComponentView.setVisibility(DoNotDisturbVisibilityHelper.f17012a.c(this.f15814i) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ri(SDCardCapableCameraDeviceSettingFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        DoNotDisturbScheduleListActivity.Companion companion = DoNotDisturbScheduleListActivity.INSTANCE;
        FragmentActivity activity = this$0.getActivity();
        DeviceContext deviceContext = this$0.f15814i;
        kotlin.jvm.internal.j.g(deviceContext, "deviceContext");
        DoNotDisturbStatusRowComponentView doNotDisturbStatusRowComponentView = this$0.doorbellDoNotDisturbStatusRowComponentView;
        if (doNotDisturbStatusRowComponentView == null) {
            kotlin.jvm.internal.j.y("doorbellDoNotDisturbStatusRowComponentView");
            doNotDisturbStatusRowComponentView = null;
        }
        companion.a(activity, deviceContext, doNotDisturbStatusRowComponentView.getCom.tplink.libtpcommonstream.stream.control.common.PreviewAudio.AUDIO_ENABLE java.lang.String());
    }

    private final void si() {
        new gh.a(_$_findCachedViewById(u7.i.view_feature_tutorial)).a(new b.C0502b().o(getString(u7.p.kc_welcome_guide_title)).p(new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SDCardCapableCameraDeviceSettingFragment.ti(this.f16392a, view);
            }
        }).n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ti(SDCardCapableCameraDeviceSettingFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        DeviceFeatureTutorialActivity.Fh(this$0.getActivity(), this$0.f15814i.getDeviceId());
    }

    private final void ui() {
        CameraNotificationStatusRowComponentView camera_notification_component_view = (CameraNotificationStatusRowComponentView) _$_findCachedViewById(u7.i.camera_notification_component_view);
        kotlin.jvm.internal.j.g(camera_notification_component_view, "camera_notification_component_view");
        this.notificationSettingComponentView = camera_notification_component_view;
        if (camera_notification_component_view == null) {
            kotlin.jvm.internal.j.y("notificationSettingComponentView");
            camera_notification_component_view = null;
        }
        camera_notification_component_view.setStateChangeListener(new AbstractMvpLinearLayout.a() { // from class: com.tplink.hellotp.features.devicesettings.camera.n
            @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout.a
            public final void a(boolean z11) {
                SDCardCapableCameraDeviceSettingFragment.vi(this.f16404a, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vi(SDCardCapableCameraDeviceSettingFragment this$0, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.f15861u4.setNotifyEnable(z11);
        this$0.f15860t4.k(this$0.f15814i.getDeviceId(), xc0.b.g(this$0.f15861u4));
    }

    private final void wi() {
        this.P.h(getString(u7.p.kc_camera_power));
    }

    private final void xi() {
        gh.a aVar = new gh.a(_$_findCachedViewById(u7.i.view_privacy_sensitivity));
        this.W = aVar;
        aVar.a(new b.C0502b().o(ci()).p(new View.OnClickListener() { // from class: com.tplink.hellotp.features.devicesettings.camera.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SDCardCapableCameraDeviceSettingFragment.yi(this.f16361a, view);
            }
        }).n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yi(SDCardCapableCameraDeviceSettingFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KCSensitivitySettingActivity.Hh(this$0.getActivity(), this$0.f15814i);
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment
    protected int Ed() {
        return u7.j.fragment_sd_card_capable_camera_device_settings;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.AbstractCameraDeviceSettingFragment
    protected void Ih(IOTResponse<?> iOTResponse) {
        super.Ih(iOTResponse);
        boolean z11 = false;
        Kh(false);
        if (iOTResponse != null) {
            Object data = iOTResponse.getData();
            kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetDoorbellCameraSettingsResponse");
            GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse = (GetDoorbellCameraSettingsResponse) data;
            DoNotDisturbStatusRowComponentView doNotDisturbStatusRowComponentView = null;
            if (gg.a.l(getDoorbellCameraSettingsResponse)) {
                CloudServiceStatusRowComponentView cloudServiceStatusRowComponentView = this.cloudServiceStatusRowComponentView;
                if (cloudServiceStatusRowComponentView == null) {
                    kotlin.jvm.internal.j.y("cloudServiceStatusRowComponentView");
                    cloudServiceStatusRowComponentView = null;
                }
                cloudServiceStatusRowComponentView.X0(gg.a.b(getDoorbellCameraSettingsResponse));
            }
            if (gg.a.k(getDoorbellCameraSettingsResponse)) {
                CameraClipAudioSettingComponentView cameraClipAudioSettingComponentView = this.cameraClipAudioSettingComponentView;
                if (cameraClipAudioSettingComponentView == null) {
                    kotlin.jvm.internal.j.y("cameraClipAudioSettingComponentView");
                    cameraClipAudioSettingComponentView = null;
                }
                cameraClipAudioSettingComponentView.d7(gg.a.a(getDoorbellCameraSettingsResponse));
            }
            if (gg.a.r(getDoorbellCameraSettingsResponse)) {
                Boolean enabled = gg.a.c(getDoorbellCameraSettingsResponse);
                SDCardStatus sDCardStatusI = gg.a.i(getDoorbellCameraSettingsResponse);
                CVRSettingStatusRowComponentView cVRSettingStatusRowComponentView = this.cvrSettingStatusComponentView;
                if (cVRSettingStatusRowComponentView == null) {
                    kotlin.jvm.internal.j.y("cvrSettingStatusComponentView");
                    cVRSettingStatusRowComponentView = null;
                }
                kotlin.jvm.internal.j.g(enabled, "enabled");
                if (enabled.booleanValue() && sDCardStatusI == SDCardStatus.OK) {
                    z11 = true;
                }
                cVRSettingStatusRowComponentView.w6(z11);
            }
            if (gg.a.m(getDoorbellCameraSettingsResponse)) {
                DoNotDisturbStatusRowComponentView doNotDisturbStatusRowComponentView2 = this.doorbellDoNotDisturbStatusRowComponentView;
                if (doNotDisturbStatusRowComponentView2 == null) {
                    kotlin.jvm.internal.j.y("doorbellDoNotDisturbStatusRowComponentView");
                } else {
                    doNotDisturbStatusRowComponentView = doNotDisturbStatusRowComponentView2;
                }
                doNotDisturbStatusRowComponentView.w(gg.a.d(getDoorbellCameraSettingsResponse));
            }
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.AbstractCameraDeviceSettingFragment
    protected void Kh(boolean z11) {
        super.Kh(z11);
        CameraClipAudioSettingComponentView cameraClipAudioSettingComponentView = this.cameraClipAudioSettingComponentView;
        DoNotDisturbStatusRowComponentView doNotDisturbStatusRowComponentView = null;
        if (cameraClipAudioSettingComponentView == null) {
            kotlin.jvm.internal.j.y("cameraClipAudioSettingComponentView");
            cameraClipAudioSettingComponentView = null;
        }
        cameraClipAudioSettingComponentView.v(z11);
        CameraClipAudioSettingComponentView cameraClipAudioSettingComponentView2 = this.cameraClipAudioSettingComponentView;
        if (cameraClipAudioSettingComponentView2 == null) {
            kotlin.jvm.internal.j.y("cameraClipAudioSettingComponentView");
            cameraClipAudioSettingComponentView2 = null;
        }
        DeviceContext deviceContext = this.f15814i;
        kotlin.jvm.internal.j.g(deviceContext, "deviceContext");
        cameraClipAudioSettingComponentView2.y(deviceContext);
        CVRSettingStatusRowComponentView cVRSettingStatusRowComponentView = this.cvrSettingStatusComponentView;
        if (cVRSettingStatusRowComponentView == null) {
            kotlin.jvm.internal.j.y("cvrSettingStatusComponentView");
            cVRSettingStatusRowComponentView = null;
        }
        cVRSettingStatusRowComponentView.v(z11);
        DoNotDisturbStatusRowComponentView doNotDisturbStatusRowComponentView2 = this.doorbellDoNotDisturbStatusRowComponentView;
        if (doNotDisturbStatusRowComponentView2 == null) {
            kotlin.jvm.internal.j.y("doorbellDoNotDisturbStatusRowComponentView");
        } else {
            doNotDisturbStatusRowComponentView = doNotDisturbStatusRowComponentView2;
        }
        doNotDisturbStatusRowComponentView.v(z11);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.AbstractCameraDeviceSettingFragment
    protected void Lh(IOTResponse<?> iOTResponse) {
        super.Lh(iOTResponse);
        boolean z11 = false;
        Kh(false);
        if (iOTResponse != null) {
            Object data = iOTResponse.getData();
            kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetOutdoorCameraSettingsResponse");
            GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse = (GetOutdoorCameraSettingsResponse) data;
            CVRSettingStatusRowComponentView cVRSettingStatusRowComponentView = null;
            if (gg.b.n(getOutdoorCameraSettingsResponse)) {
                CloudServiceStatusRowComponentView cloudServiceStatusRowComponentView = this.cloudServiceStatusRowComponentView;
                if (cloudServiceStatusRowComponentView == null) {
                    kotlin.jvm.internal.j.y("cloudServiceStatusRowComponentView");
                    cloudServiceStatusRowComponentView = null;
                }
                cloudServiceStatusRowComponentView.X0(gg.b.b(getOutdoorCameraSettingsResponse));
            }
            if (gg.b.m(getOutdoorCameraSettingsResponse)) {
                CameraClipAudioSettingComponentView cameraClipAudioSettingComponentView = this.cameraClipAudioSettingComponentView;
                if (cameraClipAudioSettingComponentView == null) {
                    kotlin.jvm.internal.j.y("cameraClipAudioSettingComponentView");
                    cameraClipAudioSettingComponentView = null;
                }
                cameraClipAudioSettingComponentView.d7(gg.b.a(getOutdoorCameraSettingsResponse));
            }
            if (gg.b.s(getOutdoorCameraSettingsResponse)) {
                Boolean enabled = gg.b.c(getOutdoorCameraSettingsResponse);
                SDCardStatus sDCardStatusH = gg.b.h(getOutdoorCameraSettingsResponse);
                CVRSettingStatusRowComponentView cVRSettingStatusRowComponentView2 = this.cvrSettingStatusComponentView;
                if (cVRSettingStatusRowComponentView2 == null) {
                    kotlin.jvm.internal.j.y("cvrSettingStatusComponentView");
                } else {
                    cVRSettingStatusRowComponentView = cVRSettingStatusRowComponentView2;
                }
                kotlin.jvm.internal.j.g(enabled, "enabled");
                if (enabled.booleanValue() && sDCardStatusH == SDCardStatus.OK) {
                    z11 = true;
                }
                cVRSettingStatusRowComponentView.w6(z11);
            }
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.AbstractCameraDeviceSettingFragment, com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, on.b
    public void X() {
        zh();
        super.X();
        qb0.a.d(AbstractDeviceSettingFragment.f15812y, "start Refresh page");
        CameraNotificationStatusRowComponentView cameraNotificationStatusRowComponentView = this.notificationSettingComponentView;
        ButtonLEDComponentView buttonLEDComponentView = null;
        if (cameraNotificationStatusRowComponentView == null) {
            kotlin.jvm.internal.j.y("notificationSettingComponentView");
            cameraNotificationStatusRowComponentView = null;
        }
        DeviceContext deviceContext = this.f15814i;
        kotlin.jvm.internal.j.g(deviceContext, "deviceContext");
        cameraNotificationStatusRowComponentView.p(deviceContext);
        CloudServiceStatusRowComponentView cloudServiceStatusRowComponentView = this.cloudServiceStatusRowComponentView;
        if (cloudServiceStatusRowComponentView == null) {
            kotlin.jvm.internal.j.y("cloudServiceStatusRowComponentView");
            cloudServiceStatusRowComponentView = null;
        }
        DeviceContext deviceContext2 = this.f15814i;
        kotlin.jvm.internal.j.g(deviceContext2, "deviceContext");
        cloudServiceStatusRowComponentView.w(deviceContext2);
        if (kotlin.jvm.internal.j.c(DeviceRegistry.IPCamera.KD110, this.f15814i.getModel()) || kotlin.jvm.internal.j.c(DeviceRegistry.IPCamera.KC420WS, this.f15814i.getModel())) {
            Kh(false);
        } else {
            CameraClipAudioSettingComponentView cameraClipAudioSettingComponentView = this.cameraClipAudioSettingComponentView;
            if (cameraClipAudioSettingComponentView == null) {
                kotlin.jvm.internal.j.y("cameraClipAudioSettingComponentView");
                cameraClipAudioSettingComponentView = null;
            }
            DeviceContext deviceContext3 = this.f15814i;
            kotlin.jvm.internal.j.g(deviceContext3, "deviceContext");
            cameraClipAudioSettingComponentView.x(deviceContext3);
            CVRSettingStatusRowComponentView cVRSettingStatusRowComponentView = this.cvrSettingStatusComponentView;
            if (cVRSettingStatusRowComponentView == null) {
                kotlin.jvm.internal.j.y("cvrSettingStatusComponentView");
                cVRSettingStatusRowComponentView = null;
            }
            DeviceContext deviceContext4 = this.f15814i;
            kotlin.jvm.internal.j.g(deviceContext4, "deviceContext");
            cVRSettingStatusRowComponentView.w(deviceContext4);
        }
        if (DoNotDisturbVisibilityHelper.f17012a.c(this.f15814i)) {
            ButtonLEDComponentView buttonLEDComponentView2 = this.buttonLedComponentView;
            if (buttonLEDComponentView2 == null) {
                kotlin.jvm.internal.j.y("buttonLedComponentView");
            } else {
                buttonLEDComponentView = buttonLEDComponentView2;
            }
            buttonLEDComponentView.p(this.f15814i);
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.O4.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.O4;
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
        Object obj = this.f21517a.h().get(com.tplink.hellotp.features.kasacare.featurechecker.a.class);
        kotlin.jvm.internal.j.g(obj, "app.injector.get(KasaCar…atureChecker::class.java)");
        this.kasaCareFeatureChecker = (com.tplink.hellotp.features.kasacare.featurechecker.a) obj;
        View viewFindViewById = view.findViewById(u7.i.view_sensitivity_container);
        kotlin.jvm.internal.j.g(viewFindViewById, "view.findViewById(R.id.view_sensitivity_container)");
        this.sensitivitySection = viewFindViewById;
        wi();
        oi();
        ii();
        xi();
        mi();
        ui();
        qi();
        ki();
        si();
        gi();
        ei();
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.AbstractCameraDeviceSettingFragment
    protected void qh(CameraSwitchState cameraSwitchState) {
        super.qh(cameraSwitchState);
        if (cameraSwitchState == null) {
            cameraSwitchState = CameraSwitchState.ON;
        }
        View view = null;
        if (CameraSwitchState.ON == cameraSwitchState) {
            View view2 = this.sensitivitySection;
            if (view2 == null) {
                kotlin.jvm.internal.j.y("sensitivitySection");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            return;
        }
        View view3 = this.sensitivitySection;
        if (view3 == null) {
            kotlin.jvm.internal.j.y("sensitivitySection");
        } else {
            view = view3;
        }
        view.setVisibility(8);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.AbstractCameraDeviceSettingFragment
    protected void zh() {
        CameraDeviceState cameraDeviceState;
        super.zh();
        CameraCloudState cameraCloudState = this.f15865v4;
        DoNotDisturbStatusRowComponentView doNotDisturbStatusRowComponentView = null;
        if (cameraCloudState != null) {
            CameraNotificationStatusRowComponentView cameraNotificationStatusRowComponentView = this.notificationSettingComponentView;
            if (cameraNotificationStatusRowComponentView == null) {
                kotlin.jvm.internal.j.y("notificationSettingComponentView");
                cameraNotificationStatusRowComponentView = null;
            }
            cameraNotificationStatusRowComponentView.C5(cameraCloudState.isNotifyEnable());
            CloudServiceStatusRowComponentView cloudServiceStatusRowComponentView = this.cloudServiceStatusRowComponentView;
            if (cloudServiceStatusRowComponentView == null) {
                kotlin.jvm.internal.j.y("cloudServiceStatusRowComponentView");
                cloudServiceStatusRowComponentView = null;
            }
            cloudServiceStatusRowComponentView.X0(cameraCloudState.isCloudServiceEnable());
            CameraClipAudioSettingComponentView cameraClipAudioSettingComponentView = this.cameraClipAudioSettingComponentView;
            if (cameraClipAudioSettingComponentView == null) {
                kotlin.jvm.internal.j.y("cameraClipAudioSettingComponentView");
                cameraClipAudioSettingComponentView = null;
            }
            cameraClipAudioSettingComponentView.d7(cameraCloudState.isCameraClipAudioEnable());
            CVRSettingStatusRowComponentView cVRSettingStatusRowComponentView = this.cvrSettingStatusComponentView;
            if (cVRSettingStatusRowComponentView == null) {
                kotlin.jvm.internal.j.y("cvrSettingStatusComponentView");
                cVRSettingStatusRowComponentView = null;
            }
            cVRSettingStatusRowComponentView.w6(cameraCloudState.isCVREnable());
            if (DoNotDisturbVisibilityHelper.f17012a.c(this.f15814i)) {
                ButtonLEDComponentView buttonLEDComponentView = this.buttonLedComponentView;
                if (buttonLEDComponentView == null) {
                    kotlin.jvm.internal.j.y("buttonLedComponentView");
                    buttonLEDComponentView = null;
                }
                buttonLEDComponentView.E3(cameraCloudState.isButtonLEDEnable());
            }
        }
        if (!kotlin.jvm.internal.j.c(DeviceRegistry.IPCamera.KD110, this.f15814i.getModel()) || (cameraDeviceState = (CameraDeviceState) td0.b.e(this.f15814i, CameraDeviceState.class)) == null) {
            return;
        }
        DoNotDisturbStatusRowComponentView doNotDisturbStatusRowComponentView2 = this.doorbellDoNotDisturbStatusRowComponentView;
        if (doNotDisturbStatusRowComponentView2 == null) {
            kotlin.jvm.internal.j.y("doorbellDoNotDisturbStatusRowComponentView");
        } else {
            doNotDisturbStatusRowComponentView = doNotDisturbStatusRowComponentView2;
        }
        doNotDisturbStatusRowComponentView.w(DoNotDisturbSwitchState.ON == cameraDeviceState.getDoNotDisturbSwitchState());
    }
}
