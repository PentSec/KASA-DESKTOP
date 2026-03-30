package com.tplink.hellotp.features.devicesettings.camera;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.legacy.widget.Space;
import androidx.lifecycle.Observer;
import com.google.android.material.R;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.devicedeleter.BoundDeviceRemovePromptActivity;
import com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.base.NoMvpAbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overviewsinglearea.ActivityZoneOverViewSingleAreaFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overviewsinglearea.setting.ActivityZoneOverViewSingleAreaSettingFragment;
import com.tplink.hellotp.features.devicesettings.camera.advanced.CameraAdvancedSettingsFragment;
import com.tplink.hellotp.features.devicesettings.camera.deviceinfo.CameraDeviceInfoFragment;
import com.tplink.hellotp.features.devicesettings.camera.deviceinfo.CameraHubChildDeviceInfoFragment;
import com.tplink.hellotp.features.devicesettings.camera.extensioncord.ExtensionCordInstallGuideActivity;
import com.tplink.hellotp.features.devicesettings.camera.motiontracking.SpotPanTiltMotionTrackingComponentView;
import com.tplink.hellotp.features.devicesettings.camera.nightvision.KCNightVisionActivity;
import com.tplink.hellotp.features.devicesettings.camera.nightvision.KCNightVisionSettingItemView;
import com.tplink.hellotp.features.devicesettings.camera.nightvision.nightvisionmode.SpotlightSettingItemView;
import com.tplink.hellotp.features.devicesettings.camera.osd.CameraOSDActivity;
import com.tplink.hellotp.features.devicesettings.camera.patrolsettings.KCPatrolModeSettingFragment;
import com.tplink.hellotp.features.devicesettings.camera.patrolsettings.SetPresetNameAndDurationFragment;
import com.tplink.hellotp.features.devicesettings.camera.power.KCPowerSettingComponentView;
import com.tplink.hellotp.features.devicesettings.camera.powersavemode.PowerSaveModeFragment;
import com.tplink.hellotp.features.devicesettings.camera.powersavemode.settingsitem.KCPowerSaveModeSettingItemView;
import com.tplink.hellotp.features.devicesettings.camera.resolution.KCSetResolutionActivity;
import com.tplink.hellotp.features.devicesettings.camera.rotation.KCRotationSettingItemView;
import com.tplink.hellotp.features.devicesettings.camera.rotation.KCSetRotationActivity;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.AlertSoundVolume;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.CameraSirenConfig;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.KCSirenConfigFragment;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.SirenDuration;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.view.itemview.KCSirenSettingItemView;
import com.tplink.hellotp.features.devicesettings.camera.soptlight.SpotlightSettingFragment;
import com.tplink.hellotp.features.devicesettings.camera.upnpsettings.KCUPnPSettingFragment;
import com.tplink.hellotp.features.devicesettings.camera.upnpsettings.item.KCUpnpSettingItemView;
import com.tplink.hellotp.features.devicesettings.common.deletedevice.DeleteDeviceButton;
import com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment;
import com.tplink.hellotp.features.devicesettings.common.led.LEDSettingComponentView;
import com.tplink.hellotp.features.onboarding.installguide.InstallGuideActivity;
import com.tplink.hellotp.features.onboarding.physicalinstallation.PhysicalInstallationActivity;
import com.tplink.hellotp.features.onboarding.physicalinstallation.camera.legacy.LegacyPhysicalInstallationActivity;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.camera.impl.CameraCloudState;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.camera.impl.GetDoorbellCameraSettingsResponse;
import com.tplinkra.iot.devices.camera.impl.GetOutdoorCameraSettingsResponse;
import com.tplinkra.iot.devices.camera.impl.VideoResolution;
import gh.b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractCameraDeviceSettingFragment extends NoMvpAbstractDeviceSettingFragment {
    private static final String A4 = "AbstractCameraDeviceSettingFragment";
    private static final String B4 = AbstractCameraDeviceSettingFragment.class.getSimpleName() + "_UNAUTHORIZED_ERROR_DIALOG";
    private View A;
    private View B;
    private View H;
    private Space I;
    protected gh.a L;
    private KCPowerSettingComponentView M;
    private gh.a M1;
    protected gh.a P;
    private gh.a Q;
    private gh.a V1;
    private TPMaterialDialogV2 V2;
    protected gh.a W;
    private gh.a X;
    private KCRotationSettingItemView Y;
    private gh.a Z;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private gh.a f15845b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private View f15846b2;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private KCSirenSettingItemView f15847i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private gh.a f15848i2;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private KCPowerSaveModeSettingItemView f15849m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private AlertStyleDialogFragment f15850n4;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private View f15851o4;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private KCNightVisionSettingItemView f15852p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private gh.a f15853p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private View f15854p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private gh.a f15855p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private gh.a f15856p4;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private SpotPanTiltMotionTrackingComponentView f15857q4;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private gh.a f15858r4;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private SpotlightSettingItemView f15859s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    protected zb0.a f15860t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    protected CameraCloudState f15861u4;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private KCUpnpSettingItemView f15862v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private gh.a f15863v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private View f15864v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    protected CameraCloudState f15865v4;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    protected String f15866w4;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private gh.a f15867x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private gh.a f15868x2;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private LEDSettingComponentView f15870y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private gh.a f15871y2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private KCPowerSettingComponentView.b f15869x4 = new l();

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private KCPowerSettingComponentView.c f15872y4 = new m();

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private KCPatrolModeSettingFragment.c f15873z4 = new o();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeviceRegistry.IPCamera.KD110.equalsIgnoreCase(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i.getModel())) {
                InstallGuideActivity.wh(AbstractCameraDeviceSettingFragment.this.getActivity(), AddDeviceViewType.DEVICE_CAMERA_DOORBELL.getValue());
            } else if (CameraSettingOptionsAvailabilityHelper.c(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i.getModel())) {
                LegacyPhysicalInstallationActivity.Ah(AbstractCameraDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i.getDeviceId(), false);
            } else {
                PhysicalInstallationActivity.uh(AbstractCameraDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i.getDeviceId(), false);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ExtensionCordInstallGuideActivity.sh(AbstractCameraDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i.getDeviceId());
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractCameraDeviceSettingFragment abstractCameraDeviceSettingFragment = AbstractCameraDeviceSettingFragment.this;
            if (abstractCameraDeviceSettingFragment.th(((AbstractDeviceSettingFragment) abstractCameraDeviceSettingFragment).f15814i)) {
                ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r.jf(CameraHubChildDeviceInfoFragment.Ld(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i), DeviceInfoSettingFragment.A);
            } else {
                ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r.jf(CameraDeviceInfoFragment.Gd(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i), DeviceInfoSettingFragment.A);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r != null) {
                ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r.jf(CameraAdvancedSettingsFragment.ud(), CameraAdvancedSettingsFragment.f16245o);
            }
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractCameraDeviceSettingFragment abstractCameraDeviceSettingFragment = AbstractCameraDeviceSettingFragment.this;
            if (abstractCameraDeviceSettingFragment.sh(((AbstractDeviceSettingFragment) abstractCameraDeviceSettingFragment).f15814i)) {
                AbstractCameraDeviceSettingFragment.this.Dh();
            } else if (AbstractCameraDeviceSettingFragment.this.getActivity() != null) {
                fc.a.b().d(true);
                AbstractCameraDeviceSettingFragment.this.getActivity().finish();
            }
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BoundDeviceRemovePromptActivity.th(AbstractCameraDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i, u7.q.AppTheme2);
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r != null) {
                ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r.jf(PowerSaveModeFragment.Ed(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i), PowerSaveModeFragment.f16548o);
            }
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CameraOSDActivity.INSTANCE.a(AbstractCameraDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i);
        }
    }

    class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AbstractCameraDeviceSettingFragment.this.V2 != null) {
                AbstractCameraDeviceSettingFragment.this.V2.dismiss();
            }
        }
    }

    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AbstractCameraDeviceSettingFragment.this.V2 != null) {
                AbstractCameraDeviceSettingFragment.this.V2.dismiss();
            }
            if (AbstractCameraDeviceSettingFragment.this.getActivity() != null) {
                fc.a.b().d(true);
                AbstractCameraDeviceSettingFragment.this.getActivity().finish();
            }
        }
    }

    class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r.jf(ce.a.c(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i), ce.b.I2);
        }
    }

    class l implements KCPowerSettingComponentView.b {
        l() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.power.KCPowerSettingComponentView.b
        public void a(IOTResponse iOTResponse) {
            if (AbstractCameraDeviceSettingFragment.this.vh(iOTResponse)) {
                AbstractCameraDeviceSettingFragment.this.Eh();
            }
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.power.KCPowerSettingComponentView.b
        public void b(CameraSwitchState cameraSwitchState) {
            AbstractCameraDeviceSettingFragment.this.qh(cameraSwitchState);
        }
    }

    class m implements KCPowerSettingComponentView.c {
        m() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.power.KCPowerSettingComponentView.c
        public void A1() {
            AbstractCameraDeviceSettingFragment.this.Kh(false);
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.power.KCPowerSettingComponentView.c
        public void B1(IOTResponse iOTResponse) {
            AbstractCameraDeviceSettingFragment.this.Kh(false);
            AbstractCameraDeviceSettingFragment.this.Lh(iOTResponse);
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.power.KCPowerSettingComponentView.c
        public void C1(IOTResponse iOTResponse) {
            AbstractCameraDeviceSettingFragment.this.Kh(false);
            AbstractCameraDeviceSettingFragment.this.Ih(iOTResponse);
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.power.KCPowerSettingComponentView.c
        public void x1() {
            AbstractCameraDeviceSettingFragment.this.Kh(false);
        }
    }

    class n implements DialogInterface.OnClickListener {
        n() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AbstractCameraDeviceSettingFragment.this.yh();
            ((com.tplink.hellotp.features.device.devicedeleter.b) ((TPFragment) AbstractCameraDeviceSettingFragment.this).f21517a.h().get(com.tplink.hellotp.features.device.devicedeleter.b.class)).delete(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i);
            dialogInterface.dismiss();
            AbstractCameraDeviceSettingFragment.this.f15850n4 = null;
        }
    }

    class o implements KCPatrolModeSettingFragment.c {
        o() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.camera.patrolsettings.KCPatrolModeSettingFragment.c
        public void a(Fragment fragment) {
            ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r.jf(fragment, SetPresetNameAndDurationFragment.f16486x);
        }
    }

    static /* synthetic */ class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15889a;

        static {
            int[] iArr = new int[VideoResolution.values().length];
            f15889a = iArr;
            try {
                iArr[VideoResolution.RESOLUTION_2560x1440.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15889a[VideoResolution.RESOLUTION_2304x1296.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15889a[VideoResolution.RESOLUTION_1080P.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15889a[VideoResolution.RESOLUTION_720P.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15889a[VideoResolution.RESOLUTION_360P.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    class q implements View.OnClickListener {
        q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (td0.b.W(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i)) {
                if (!td0.b.m(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i, "traits.devices.PatrolMode")) {
                    ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r.jf(ActivityZoneOverViewSingleAreaSettingFragment.INSTANCE.a(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i), "ActivityZoneOverViewSingleAreaSettingFragment");
                    return;
                } else {
                    if (!td0.b.k0(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i)) {
                        AbstractCameraDeviceSettingFragment.this.Fh();
                        return;
                    }
                    ActivityZoneOverviewSettingFragment.Companion companion = ActivityZoneOverviewSettingFragment.INSTANCE;
                    ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r.jf(companion.c(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i), companion.b());
                    return;
                }
            }
            if (!td0.b.m(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i, "traits.devices.PatrolMode")) {
                ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r.jf(ActivityZoneOverViewSingleAreaFragment.INSTANCE.a(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i, -1), "ActivityZoneOverViewSingleAreaFragment");
            } else {
                if (!td0.b.k0(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i)) {
                    AbstractCameraDeviceSettingFragment.this.Fh();
                    return;
                }
                ActivityZoneOverviewFragment.Companion companion2 = ActivityZoneOverviewFragment.INSTANCE;
                ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r.jf(companion2.c(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i, -1), companion2.b());
            }
        }
    }

    class r implements View.OnClickListener {
        r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r.jf(KCPatrolModeSettingFragment.de(AbstractCameraDeviceSettingFragment.this.f15873z4, ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i.getDeviceId()), KCPatrolModeSettingFragment.A);
        }
    }

    class s implements View.OnClickListener {
        s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KCSetResolutionActivity.Gh(AbstractCameraDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i.getDeviceId());
        }
    }

    class t implements View.OnClickListener {
        t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KCSetRotationActivity.vh(AbstractCameraDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i, AbstractCameraDeviceSettingFragment.this.Y.getRotationDegree());
        }
    }

    class u implements View.OnClickListener {
        u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            KCNightVisionActivity.Gh(AbstractCameraDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i, AbstractCameraDeviceSettingFragment.this.f15852p0.getMode());
        }
    }

    class v implements View.OnClickListener {
        v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r.jf(SpotlightSettingFragment.INSTANCE.a(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i.getDeviceId(), AbstractCameraDeviceSettingFragment.this.f15859s4.getSpotlightTime()), "SpotlightSettingFragment");
        }
    }

    class w implements View.OnClickListener {
        w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r.jf(KCSirenConfigFragment.Sd(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i.getDeviceId(), AbstractCameraDeviceSettingFragment.this.f15847i1.getCameraSirenConfig()), KCSirenConfigFragment.Z);
        }
    }

    class x implements View.OnClickListener {
        x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15819r.jf(KCUPnPSettingFragment.Od(((AbstractDeviceSettingFragment) AbstractCameraDeviceSettingFragment.this).f15814i, AbstractCameraDeviceSettingFragment.this.f15862v1.getUpnpConfig()), "KCUPnPSettingFragment");
        }
    }

    private void Ah() {
        VideoResolution videoResolution;
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.f15814i, CameraDeviceState.class);
        if (cameraDeviceState == null || (videoResolution = cameraDeviceState.getVideoResolution()) == null) {
            return;
        }
        int i11 = p.f15889a[videoResolution.ordinal()];
        this.X.x(i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "" : VideoResolution.RESOLUTION_360P.getValue() : VideoResolution.RESOLUTION_720P.getValue() : VideoResolution.RESOLUTION_1080P.getValue() : getString(u7.p.kc_resolution_2k) : getString(u7.p.kc_resolution_2k_qhd));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bh(boolean z11) {
        if (getView() == null || getContext() == null) {
            return;
        }
        if (z11) {
            this.f15871y2.h(getString(u7.p.cloud_terrace_correcting_hint));
        } else {
            this.f15871y2.h(getString(u7.p.cloud_terrace_correct));
        }
        this.f15871y2.y(!z11);
    }

    private void Ch(int i11) {
        try {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.I.getLayoutParams();
            layoutParams.weight = i11;
            this.I.setLayoutParams(layoutParams);
        } catch (ClassCastException e11) {
            com.tplink.hellotp.util.r.g(A4, com.tplink.hellotp.util.r.d(e11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dh() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.V2;
        if (tPMaterialDialogV2 == null || !tPMaterialDialogV2.isShowing()) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(u7.j.layout_motor_rectify_dialog, (ViewGroup) null, false);
            viewInflate.findViewById(u7.i.btn_cancel).setOnClickListener(new i());
            viewInflate.findViewById(u7.i.btn_exit_correct).setOnClickListener(new j());
            TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(getContext()).e(viewInflate).g(8, 8).c(false).setCancelable(false).create();
            this.V2 = tPMaterialDialogV2Create;
            tPMaterialDialogV2Create.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Eh() {
        if (this.f15850n4 != null) {
            return;
        }
        String string = getString(u7.p.alert_no_associated_account_title);
        AlertDialog.Builder builderTc = AlertStyleDialogFragment.Tc(getContext());
        builderTc.setPositiveButton(u7.p.button_ok_uppercase, new n());
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", string, builderTc);
        this.f15850n4 = alertStyleDialogFragmentGd;
        alertStyleDialogFragmentGd.setCancelable(false);
        this.f15850n4.sd(getActivity(), B4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh() {
        Snackbar snackbarMake = Snackbar.make(this.f15851o4, getString(u7.p.firmware_update_required), 0);
        TextView textView = (TextView) snackbarMake.getView().findViewById(R.id.snackbar_text);
        if (textView == null) {
            return;
        }
        textView.setMaxLines(4);
        snackbarMake.show();
    }

    private void Gh(DeviceContext deviceContext) {
        Kh(false);
        Jh();
        this.M.y(deviceContext);
    }

    private void Hh(DeviceContext deviceContext) {
        Kh(false);
        Jh();
        this.M.A(deviceContext);
    }

    private void ph(DeviceContext deviceContext) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        if (cameraDeviceState != null) {
            qh(cameraDeviceState.getSwitchState());
        }
    }

    private String rh(String str) {
        return DeviceRegistry.IPCamera.KD110.equalsIgnoreCase(str) ? getString(u7.p.kd_setting_wire_in_guide) : getString(u7.p.kc200_wall_mount_guide);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sh(DeviceContext deviceContext) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        return cameraDeviceState != null && (cameraDeviceState.getSwitchState() == null || CameraSwitchState.OFF.equals(cameraDeviceState.getSwitchState()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean th(DeviceContext deviceContext) {
        return td0.b.z(deviceContext) && td0.b.x(deviceContext);
    }

    private boolean uh(DeviceContext deviceContext) {
        return (deviceContext == null || deviceContext.getDeviceNewFeature() == null || !deviceContext.getDeviceNewFeature().getSupportOSD().booleanValue()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean vh(IOTResponse iOTResponse) {
        if (iOTResponse == null) {
            return false;
        }
        return wa.a.e(iOTResponse.getErrorCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wh(boolean z11) {
        this.f15861u4.setMotionTrackEnable(z11);
        this.f15860t4.k(this.f15814i.getDeviceId(), xc0.b.g(this.f15861u4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xh(boolean z11) {
        this.f15861u4.setStatusLEDEnable(z11);
        this.f15860t4.k(this.f15814i.getDeviceId(), xc0.b.g(this.f15861u4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yh() {
        w00.a.i(getActivity());
    }

    protected void Ih(IOTResponse iOTResponse) {
        if (iOTResponse != null && (iOTResponse.getData() instanceof GetDoorbellCameraSettingsResponse)) {
            GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse = (GetDoorbellCameraSettingsResponse) iOTResponse.getData();
            if (gg.a.n(getDoorbellCameraSettingsResponse)) {
                this.M.y8(gg.a.e(getDoorbellCameraSettingsResponse));
            }
            if (gg.a.p(getDoorbellCameraSettingsResponse)) {
                this.f15857q4.d4(gg.a.g(getDoorbellCameraSettingsResponse));
            }
            if (gg.a.o(getDoorbellCameraSettingsResponse)) {
                this.f15870y1.d6(gg.a.f(getDoorbellCameraSettingsResponse));
            }
            if (gg.a.s(getDoorbellCameraSettingsResponse)) {
                this.Y.c0(gg.a.j(getDoorbellCameraSettingsResponse));
            }
            if (gg.a.q(getDoorbellCameraSettingsResponse)) {
                this.f15852p0.j0(gg.a.h(getDoorbellCameraSettingsResponse));
            }
        }
    }

    public void Jh() {
        this.M.E(this.f15814i);
        this.f15870y1.w(this.f15814i);
    }

    protected void Kh(boolean z11) {
        this.f15857q4.l0(z11);
        this.f15870y1.e(z11);
    }

    protected void Lh(IOTResponse iOTResponse) {
        if (iOTResponse != null && (iOTResponse.getData() instanceof GetOutdoorCameraSettingsResponse)) {
            GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse = (GetOutdoorCameraSettingsResponse) iOTResponse.getData();
            if (gg.b.o(getOutdoorCameraSettingsResponse)) {
                this.M.y8(gg.b.d(getOutdoorCameraSettingsResponse));
            }
            if (gg.b.q(getOutdoorCameraSettingsResponse)) {
                this.f15857q4.d4(gg.b.f(getOutdoorCameraSettingsResponse));
            }
            if (gg.b.p(getOutdoorCameraSettingsResponse)) {
                this.f15870y1.d6(gg.b.e(getOutdoorCameraSettingsResponse));
            }
            if (gg.b.u(getOutdoorCameraSettingsResponse)) {
                this.Y.c0(gg.b.l(getOutdoorCameraSettingsResponse));
            }
            if (gg.b.r(getOutdoorCameraSettingsResponse)) {
                this.f15852p0.j0(gg.b.g(getOutdoorCameraSettingsResponse));
            }
            if (gg.b.t(getOutdoorCameraSettingsResponse)) {
                this.f15847i1.U4(new CameraSirenConfig(Utils.O(Boolean.valueOf(gg.b.j(getOutdoorCameraSettingsResponse)), true), AlertSoundVolume.g(this.f15814i, Utils.J(gg.b.k(getOutdoorCameraSettingsResponse), 80)), Utils.J(gg.b.i(getOutdoorCameraSettingsResponse), SirenDuration.SHORT.getValue())));
            }
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, on.b
    public void X() {
        super.X();
        Ah();
        ph(this.f15814i);
        this.M.x(this.f15814i);
        if (DeviceRegistry.IPCamera.KD110.equalsIgnoreCase(this.f15814i.getModel())) {
            Gh(this.f15814i);
        } else if (DeviceRegistry.IPCamera.KC420WS.equalsIgnoreCase(this.f15814i.getModel())) {
            Hh(this.f15814i);
        } else {
            this.M.B(this.f15814i);
            this.f15857q4.p(this.f15814i);
            this.f15870y1.p(this.f15814i);
            this.Y.k(this.f15814i);
            this.f15852p0.k(this.f15814i);
            if (CameraSettingOptionsAvailabilityHelper.e(this.f15814i)) {
                this.f15847i1.p(this.f15814i);
            }
        }
        if (xf.b.e(this.f15814i)) {
            this.f15849m4.p(this.f15814i);
        }
        if (td0.b.Z(this.f15814i)) {
            this.f15859s4.setVisibility(0);
            this.f15859s4.k(this.f15814i);
            this.f15852p0.k(this.f15814i);
        }
        if (td0.b.b0(this.f15814i)) {
            this.f15862v1.k(this.f15814i);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f15860t4 = new zb0.a(requireActivity().getApplicationContext(), "CAMERA_CLOUD_STATE");
        this.f15861u4 = new CameraCloudState();
        View viewFindViewById = view.findViewById(u7.i.view_notifications);
        if (viewFindViewById != null) {
            gh.a aVar = new gh.a(viewFindViewById);
            this.L = aVar;
            aVar.a(new b.C0502b().o(getString(u7.p.enable_notification_titile)).p(new k()).n());
        }
        this.I = (Space) view.findViewById(u7.i.top_spacer_for_delete);
        this.A = view.findViewById(u7.i.camera_settings_section_view);
        this.H = view.findViewById(u7.i.advance_settings_sub_section_two_view);
        this.B = view.findViewById(u7.i.advance_settings_sub_section_one_view);
        gh.a aVar2 = new gh.a(view.findViewById(u7.i.view_camera_power));
        this.P = aVar2;
        aVar2.a(new b.C0502b().o(getString(u7.p.kc_camera_power)).n());
        KCPowerSettingComponentView kCPowerSettingComponentView = (KCPowerSettingComponentView) view.findViewById(u7.i.component_view_power_setting);
        this.M = kCPowerSettingComponentView;
        kCPowerSettingComponentView.setStateChangeListener(this.f15869x4);
        this.M.setGetMultiSettingListener(this.f15872y4);
        View viewFindViewById2 = view.findViewById(u7.i.view_activity_zone);
        this.f15851o4 = viewFindViewById2;
        gh.a aVar3 = new gh.a(viewFindViewById2);
        this.Q = aVar3;
        aVar3.a(new b.C0502b().o(getString(u7.p.kc_activity_zone_setting)).p(new q()).n());
        view.findViewById(u7.i.patrol_mode_view_container).setVisibility(CameraSettingOptionsAvailabilityHelper.d(this.f15814i) ? 0 : 8);
        gh.a aVar4 = new gh.a(view.findViewById(u7.i.view_patrol_mode));
        this.f15856p4 = aVar4;
        aVar4.a(new b.C0502b().o(getString(u7.p.patrol_mode_text)).p(new r()).n());
        gh.a aVar5 = new gh.a(view.findViewById(u7.i.view_motion_tracking));
        this.f15858r4 = aVar5;
        aVar5.a(new b.C0502b().o(getString(u7.p.motion_tracking_text)).n());
        SpotPanTiltMotionTrackingComponentView spotPanTiltMotionTrackingComponentView = (SpotPanTiltMotionTrackingComponentView) view.findViewById(u7.i.component_view_motion_tracking);
        this.f15857q4 = spotPanTiltMotionTrackingComponentView;
        spotPanTiltMotionTrackingComponentView.setStateChangeListener(new AbstractMvpLinearLayout.a() { // from class: com.tplink.hellotp.features.devicesettings.camera.a
            @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout.a
            public final void a(boolean z11) {
                this.f15904a.wh(z11);
            }
        });
        this.f15857q4.setVisibility(CameraSettingOptionsAvailabilityHelper.a(this.f15814i) ? 0 : 8);
        gh.a aVar6 = new gh.a(view.findViewById(u7.i.view_video_quality));
        this.X = aVar6;
        aVar6.a(new b.C0502b().o(getString(u7.p.kc_video_quality_setting)).p(new s()).n());
        gh.a aVar7 = new gh.a(view.findViewById(u7.i.view_video_rotation));
        this.Z = aVar7;
        aVar7.a(new b.C0502b().o(getString(u7.p.kc_video_rotation_setting)).p(new t()).n());
        KCRotationSettingItemView kCRotationSettingItemView = (KCRotationSettingItemView) view.findViewById(u7.i.component_view_rotation);
        this.Y = kCRotationSettingItemView;
        kCRotationSettingItemView.setVisibility(CameraSettingOptionsAvailabilityHelper.f(this.f15814i.getModel()) ? 0 : 8);
        gh.a aVar8 = new gh.a(view.findViewById(u7.i.view_night_vision));
        this.f15845b1 = aVar8;
        aVar8.a(new b.C0502b().o(getString(u7.p.kc_night_vision_setting)).p(new u()).n());
        this.f15852p0 = (KCNightVisionSettingItemView) view.findViewById(u7.i.component_view_night_vision);
        KCSirenSettingItemView kCSirenSettingItemView = (KCSirenSettingItemView) view.findViewById(u7.i.component_view_siren);
        this.f15847i1 = kCSirenSettingItemView;
        kCSirenSettingItemView.setVisibility(CameraSettingOptionsAvailabilityHelper.e(this.f15814i) ? 0 : 8);
        KCUpnpSettingItemView kCUpnpSettingItemView = (KCUpnpSettingItemView) view.findViewById(u7.i.component_view_upnp);
        this.f15862v1 = kCUpnpSettingItemView;
        kCUpnpSettingItemView.setVisibility(td0.b.b0(this.f15814i) ? 0 : 8);
        this.f15859s4 = (SpotlightSettingItemView) view.findViewById(u7.i.layout_spotlight_setting);
        new gh.a(view.findViewById(u7.i.view_spotlight_setting)).a(new b.C0502b().o(getString(u7.p.kc420ws_spotlight_setting)).p(new v()).n());
        gh.a aVar9 = new gh.a(view.findViewById(u7.i.view_siren));
        this.f15853p1 = aVar9;
        aVar9.a(new b.C0502b().o(getString(u7.p.camera_kc200_setting_siren)).p(new w()).n());
        gh.a aVar10 = new gh.a(view.findViewById(u7.i.layout_upnp));
        this.f15867x1 = aVar10;
        aVar10.a(new b.C0502b().o(getString(u7.p.text_upnp)).p(new x()).n());
        gh.a aVar11 = new gh.a(view.findViewById(u7.i.view_status_led));
        this.M1 = aVar11;
        aVar11.a(new b.C0502b().o(getString(u7.p.kc_LED_setting)).n());
        LEDSettingComponentView lEDSettingComponentView = (LEDSettingComponentView) view.findViewById(u7.i.component_view_led);
        this.f15870y1 = lEDSettingComponentView;
        lEDSettingComponentView.setStateChangeListener(new AbstractMvpLinearLayout.a() { // from class: com.tplink.hellotp.features.devicesettings.camera.b
            @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout.a
            public final void a(boolean z11) {
                this.f16251a.xh(z11);
            }
        });
        View viewFindViewById3 = view.findViewById(u7.i.view_wall_mount_guide);
        this.f15846b2 = viewFindViewById3;
        gh.a aVar12 = new gh.a(viewFindViewById3);
        this.V1 = aVar12;
        aVar12.a(new b.C0502b().o(rh(this.f15814i.getModel())).p(new a()).n());
        View viewFindViewById4 = view.findViewById(u7.i.view_extension_cable_install_guide);
        this.f15854p2 = viewFindViewById4;
        gh.a aVar13 = new gh.a(viewFindViewById4);
        this.f15848i2 = aVar13;
        aVar13.a(new b.C0502b().o(getString(u7.p.kc200_extension_cable_installation_guide)).n());
        this.f15854p2.setOnClickListener(new b());
        view.findViewById(u7.i.extension_cable_install_guide_view_container).setVisibility(CameraSettingOptionsAvailabilityHelper.b(this.f15814i.getModel()) ? 0 : 8);
        gh.a aVar14 = new gh.a(view.findViewById(u7.i.view_device_info));
        this.f15863v2 = aVar14;
        aVar14.a(new b.C0502b().o(getString(u7.p.device_settings_device_info)).p(new c()).n());
        gh.a aVar15 = new gh.a(view.findViewById(u7.i.view_advanced_settings));
        this.f15868x2 = aVar15;
        aVar15.a(new b.C0502b().o(getString(u7.p.device_settings_advanced)).p(new d()).n());
        view.findViewById(u7.i.ll_motor_rectify).setVisibility(td0.b.Y(this.f15814i) ? 0 : 8);
        gh.a aVar16 = new gh.a(view.findViewById(u7.i.view_motor_rectify));
        this.f15871y2 = aVar16;
        aVar16.a(new b.C0502b().o(getString(u7.p.cloud_terrace_correct)).p(new e()).n());
        this.f15871y2.i(false);
        fc.a.b().c().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.hellotp.features.devicesettings.camera.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f16252a.Bh(((Boolean) obj).booleanValue());
            }
        });
        DeleteDeviceButton deleteDeviceButton = (DeleteDeviceButton) view.findViewById(u7.i.button_delete_device);
        this.f15818q = deleteDeviceButton;
        if (deleteDeviceButton != null) {
            deleteDeviceButton.setOnClickListener(new f());
        }
        this.f15864v3 = view.findViewById(u7.i.camera_power_save_mode_setting);
        this.f15849m4 = (KCPowerSaveModeSettingItemView) view.findViewById(u7.i.component_view_power_save_mode);
        if (xf.b.e(this.f15814i)) {
            this.f15864v3.setVisibility(0);
            gh.a aVar17 = new gh.a(view.findViewById(u7.i.view_power_save_mode));
            this.f15855p3 = aVar17;
            aVar17.a(new b.C0502b().o(getString(u7.p.power_save_mode_setting_title)).p(new g()).n());
        } else {
            this.f15864v3.setVisibility(8);
        }
        View viewFindViewById5 = view.findViewById(u7.i.view_on_screen_display_info);
        if (viewFindViewById5 != null) {
            View viewFindViewById6 = view.findViewById(u7.i.layout_osd);
            if (!uh(this.f15814i)) {
                viewFindViewById6.setVisibility(8);
            }
            new gh.a(viewFindViewById5).a(new b.C0502b().o(getString(u7.p.camera_osd)).p(new h()).n());
        }
    }

    protected void qh(CameraSwitchState cameraSwitchState) {
        if (cameraSwitchState == null) {
            cameraSwitchState = CameraSwitchState.ON;
        }
        if (CameraSwitchState.ON.equals(cameraSwitchState)) {
            this.A.setVisibility(0);
            this.B.setVisibility(0);
            this.H.setVisibility(0);
            Ch(0);
            return;
        }
        this.A.setVisibility(8);
        this.B.setVisibility(8);
        this.H.setVisibility(8);
        Ch(1);
    }

    protected void zh() {
        String strF = this.f15860t4.f(this.f15814i.getDeviceId(), null);
        this.f15866w4 = strF;
        qb0.a.d(A4, strF);
        String str = this.f15866w4;
        if (str != null) {
            CameraCloudState cameraCloudState = (CameraCloudState) xc0.b.b(str, CameraCloudState.class);
            this.f15865v4 = cameraCloudState;
            if (cameraCloudState != null) {
                this.f15870y1.d6(cameraCloudState.isStatusLEDEnable());
                if (CameraSettingOptionsAvailabilityHelper.a(this.f15814i)) {
                    this.f15857q4.d4(this.f15865v4.isMotionTrackEnable());
                }
            }
        }
    }
}
