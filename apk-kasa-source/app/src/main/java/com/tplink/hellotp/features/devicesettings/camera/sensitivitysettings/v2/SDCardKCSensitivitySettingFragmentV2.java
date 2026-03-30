package com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.v2;

import ag.b;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.R;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.common.d;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewFragmentV2;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overviewsinglearea.ActivityZoneOverViewSingleAreaFragmentV2;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.v2.SDCardKCSensitivitySettingFragmentV2;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.views.CameraSensitivityChoiceView;
import com.tplink.hellotp.ui.SilentSwitch;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import gh.a;
import gh.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import t8.a;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: SDCardKCSensitivitySettingFragmentV2.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 L2\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\bJ\u0010KJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001a\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0014J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u0012\u001a\u00020\u0011H\u0014J\u0012\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0012\u0010\u0016\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0014J\b\u0010\u001a\u001a\u00020\u000eH\u0002J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010\u001e\u001a\u00020\u0004H\u0002J\b\u0010\u001f\u001a\u00020\u001bH\u0002J\u0010\u0010\"\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020 H\u0002J\b\u0010#\u001a\u00020\u0004H\u0002J\u0010\u0010$\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010&\u001a\u00020\u0004H\u0002J\b\u0010'\u001a\u00020\u0004H\u0002J\u0010\u0010(\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\b\u0010)\u001a\u00020\u001bH\u0002R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00103R\u0016\u0010;\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00106R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006N"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/v2/SDCardKCSensitivitySettingFragmentV2;", "Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/v2/MultiLevelMotionSensitivitySettingFragmentV2;", "Landroid/content/Context;", "context", "Lpf0/j;", "onAttach", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Cd", "Landroidx/fragment/app/Fragment;", "fragment", "", "tag", "Pf", "", "Dd", "Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/a;", "sensitivitySettings", "Sd", "de", "Ad", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Ed", "Ve", "", "isChecked", "Wf", "Lf", "wf", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "tf", "jf", "qf", "Ze", "Ye", "Vf", "Sf", "Bf", "Lcom/tplink/hellotp/ui/SilentSwitch;", "B", "Lcom/tplink/hellotp/ui/SilentSwitch;", "motionDetectionSwitch", "H", "Landroid/view/View;", "motionSensitivityPanel", "Lgh/a;", "I", "Lgh/a;", "detectPeopleDelegate", "L", "Z", "personDetectionSupported", "M", "detectBabyCryDelegate", "P", "babyCryDetectionSupported", "Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/views/CameraSensitivityChoiceView;", "Q", "Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/views/CameraSensitivityChoiceView;", "babyCrySensitivityChoiceView", ExifInterface.LONGITUDE_WEST, "Ljava/lang/Integer;", "detectionType", "Lag/b;", "X", "Lag/b;", "detectionInterface", "Y", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "motionDetectionCheckChangeListener", "<init>", "()V", "p0", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SDCardKCSensitivitySettingFragmentV2 extends MultiLevelMotionSensitivitySettingFragmentV2 {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private static final String f16687b1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private SilentSwitch motionDetectionSwitch;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private View motionSensitivityPanel;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private a detectPeopleDelegate;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private boolean personDetectionSupported;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private a detectBabyCryDelegate;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private boolean babyCryDetectionSupported;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private CameraSensitivityChoiceView babyCrySensitivityChoiceView;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private Integer detectionType;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private b detectionInterface;
    public Map<Integer, View> Z = new LinkedHashMap();

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final CompoundButton.OnCheckedChangeListener motionDetectionCheckChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: bg.a
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            SDCardKCSensitivitySettingFragmentV2.Ff(this.f1266a, compoundButton, z11);
        }
    };

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.v2.SDCardKCSensitivitySettingFragmentV2$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SDCardKCSensitivitySettingFragmentV2.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/v2/SDCardKCSensitivitySettingFragmentV2$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/a;", "kcCameraSensitivitySettings", "", "detectionType", "Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/v2/SDCardKCSensitivitySettingFragmentV2;", "a", "", "EXTRA_DETECTION_TYPE", "Ljava/lang/String;", "SMART_VISION_DEACTIVATED_DIALOG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SDCardKCSensitivitySettingFragmentV2 a(DeviceContext deviceContext, com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a kcCameraSensitivitySettings, int detectionType) {
            j.h(deviceContext, "deviceContext");
            j.h(kcCameraSensitivitySettings, "kcCameraSensitivitySettings");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
            bundle.putString("EXTRA_KEY_SENSITIVITY_SETTINGS", Utils.A0(kcCameraSensitivitySettings));
            bundle.putInt("DETECTION_TYPE", detectionType);
            SDCardKCSensitivitySettingFragmentV2 sDCardKCSensitivitySettingFragmentV2 = new SDCardKCSensitivitySettingFragmentV2();
            sDCardKCSensitivitySettingFragmentV2.setArguments(bundle);
            return sDCardKCSensitivitySettingFragmentV2;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = SDCardKCSensitivitySettingFragmentV2.class.getSimpleName();
        j.g(simpleName, "SDCardKCSensitivitySetti…V2::class.java.simpleName");
        f16687b1 = simpleName;
    }

    /* JADX INFO: renamed from: Bf, reason: from getter */
    private final boolean getPersonDetectionSupported() {
        return this.personDetectionSupported;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ff(final SDCardKCSensitivitySettingFragmentV2 this$0, CompoundButton compoundButton, final boolean z11) {
        j.h(this$0, "this$0");
        if (z11 || !this$0.f16613s.o()) {
            Integer num = this$0.detectionType;
            if (num != null && num.intValue() == -1) {
                this$0.Sf(z11);
                return;
            } else {
                this$0.Wf(z11);
                return;
            }
        }
        d.b bVar = new d.b();
        String string = this$0.getString(p.smart_night_vision_deactivated);
        j.g(string, "getString(R.string.smart_night_vision_deactivated)");
        d.b bVarJ = bVar.l(string).g(this$0.getString(p.smart_night_vision_deactivated_msg)).k(this$0.getString(p.button_ok)).j(new DialogInterface.OnClickListener() { // from class: bg.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                SDCardKCSensitivitySettingFragmentV2.If(this.f1270a, z11, dialogInterface, i11);
            }
        });
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            d.INSTANCE.a(activity, bVarJ, "SMART_VISION_DEACTIVATED_DIALOG");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void If(SDCardKCSensitivitySettingFragmentV2 this$0, boolean z11, DialogInterface dialogInterface, int i11) {
        j.h(this$0, "this$0");
        Integer num = this$0.detectionType;
        if (num != null && num.intValue() == -1) {
            this$0.Sf(z11);
        } else {
            this$0.Wf(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Le(SDCardKCSensitivitySettingFragmentV2 this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        ((LinearLayout) this$0._$_findCachedViewById(i.container_sound_detection)).setVisibility(8);
        ((LinearLayout) this$0._$_findCachedViewById(i.sound_sensitivity_panel)).setVisibility(z11 ? 0 : 8);
    }

    private final void Lf() {
        DeviceContext deviceContext = this.f16612r;
        j.g(deviceContext, "deviceContext");
        if (tf(deviceContext)) {
            TextViewPlus textViewPlus = (TextViewPlus) _$_findCachedViewById(i.activity_zone_msg);
            if (textViewPlus != null) {
                textViewPlus.setText(p.activity_zone_overview_text);
                return;
            }
            return;
        }
        if (wf()) {
            TextViewPlus textViewPlus2 = (TextViewPlus) _$_findCachedViewById(i.activity_zone_msg);
            if (textViewPlus2 == null) {
                return;
            }
            textViewPlus2.setText(getString(p.spot_activity_zone_description, getString(p.person_detection_ftt_person_detection_title)));
            return;
        }
        TextViewPlus textViewPlus3 = (TextViewPlus) _$_findCachedViewById(i.activity_zone_msg);
        if (textViewPlus3 == null) {
            return;
        }
        textViewPlus3.setText(getString(p.spot_activity_zone_description, getString(p.activity_center_filter_motion_detection)));
    }

    private final void Sf(boolean z11) {
        ((LinearLayout) _$_findCachedViewById(i.container_person_detection)).setVisibility((getPersonDetectionSupported() && z11) ? 0 : 8);
        View view = this.motionSensitivityPanel;
        if (view == null) {
            j.y("motionSensitivityPanel");
            view = null;
        }
        view.setVisibility(z11 ? 0 : 8);
    }

    private final String Ve() {
        Integer num;
        Integer num2 = this.detectionType;
        if ((num2 != null && num2.intValue() == -1) || (num = this.detectionType) == null) {
            return "";
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            String string = getString(p.mode_motion_detection);
            j.g(string, "getString(R.string.mode_motion_detection)");
            return string;
        }
        if (iIntValue == 1) {
            String string2 = getString(p.person_detection_ftt_person_detection_title);
            j.g(string2, "getString(R.string.perso…t_person_detection_title)");
            return string2;
        }
        if (iIntValue == 2) {
            String string3 = getString(p.kc_camera_listen_for_sound);
            j.g(string3, "getString(R.string.kc_camera_listen_for_sound)");
            return string3;
        }
        if (iIntValue != 3) {
            return "";
        }
        String string4 = getString(p.baby_cry_detection_setting_title);
        j.g(string4, "getString(R.string.baby_…_detection_setting_title)");
        return string4;
    }

    private final void Vf() {
        View view = getView();
        if (view != null) {
            Snackbar snackbarMake = Snackbar.make(view, getString(p.firmware_update_required), 0);
            j.g(snackbarMake, "make(\n                it…LENGTH_LONG\n            )");
            View view2 = snackbarMake.getView();
            j.g(view2, "snackbar.view");
            TextView textView = (TextView) view2.findViewById(R.id.snackbar_text);
            if (textView == null) {
                return;
            }
            textView.setMaxLines(4);
            snackbarMake.show();
        }
    }

    private final void Wf(boolean z11) {
        Integer num;
        Integer num2 = this.detectionType;
        if ((num2 != null && num2.intValue() == -1) || (num = this.detectionType) == null) {
            return;
        }
        num.intValue();
        Integer num3 = this.detectionType;
        if (num3 != null && num3.intValue() == 0) {
            ((LinearLayout) _$_findCachedViewById(i.detection_motion_item)).setVisibility(0);
            ((LinearLayout) _$_findCachedViewById(i.motion_sensitivity_panel)).setVisibility(z11 ? 0 : 8);
            ((LinearLayout) _$_findCachedViewById(i.view_activity_zone_container)).setVisibility(z11 ? 0 : 4);
            Lf();
            ((LinearLayout) _$_findCachedViewById(i.container_person_detection)).setVisibility(8);
            _$_findCachedViewById(i.person_sensitivity_panel).setVisibility(8);
            ((LinearLayout) _$_findCachedViewById(i.container_all_sound_detection)).setVisibility(8);
            return;
        }
        if (num3 != null && num3.intValue() == 1) {
            ((LinearLayout) _$_findCachedViewById(i.container_person_detection)).setVisibility(0);
            _$_findCachedViewById(i.person_sensitivity_panel).setVisibility(z11 ? 0 : 8);
            ((LinearLayout) _$_findCachedViewById(i.view_activity_zone_container)).setVisibility(z11 ? 0 : 4);
            Lf();
            ((LinearLayout) _$_findCachedViewById(i.detection_motion_item)).setVisibility(8);
            ((LinearLayout) _$_findCachedViewById(i.motion_sensitivity_panel)).setVisibility(8);
            ((LinearLayout) _$_findCachedViewById(i.container_all_sound_detection)).setVisibility(8);
            return;
        }
        if (num3 != null && num3.intValue() == 2) {
            ((LinearLayout) _$_findCachedViewById(i.container_all_sound_detection)).setVisibility(0);
            ((LinearLayout) _$_findCachedViewById(i.container_sound_detection)).setVisibility(8);
            ((LinearLayout) _$_findCachedViewById(i.detection_motion_item)).setVisibility(8);
            ((LinearLayout) _$_findCachedViewById(i.motion_sensitivity_panel)).setVisibility(8);
            _$_findCachedViewById(i.person_sensitivity_panel).setVisibility(8);
            ((LinearLayout) _$_findCachedViewById(i.container_person_detection)).setVisibility(8);
            _$_findCachedViewById(i.baby_cry_sensitivity_panel).setVisibility(8);
            return;
        }
        if (num3 != null && num3.intValue() == 3) {
            ((LinearLayout) _$_findCachedViewById(i.container_all_sound_detection)).setVisibility(0);
            ((LinearLayout) _$_findCachedViewById(i.container_sound_detection)).setVisibility(0);
            _$_findCachedViewById(i.baby_cry_sensitivity_panel).setVisibility(z11 ? 0 : 8);
            ((LinearLayout) _$_findCachedViewById(i.sound_detection_view)).setVisibility(8);
            ((LinearLayout) _$_findCachedViewById(i.sound_sensitivity_panel)).setVisibility(8);
            ((LinearLayout) _$_findCachedViewById(i.detection_motion_item)).setVisibility(8);
            ((LinearLayout) _$_findCachedViewById(i.motion_sensitivity_panel)).setVisibility(8);
            _$_findCachedViewById(i.person_sensitivity_panel).setVisibility(8);
            ((LinearLayout) _$_findCachedViewById(i.container_person_detection)).setVisibility(8);
        }
    }

    private final void Ye() {
        Integer num = this.detectionType;
        if (num != null) {
            num.intValue();
            Integer num2 = this.detectionType;
            if (num2 != null && num2.intValue() == 2) {
                return;
            }
            Integer num3 = this.detectionType;
            if (num3 != null && num3.intValue() == 3) {
                return;
            }
            DeviceContext deviceContext = this.f16612r;
            j.g(deviceContext, "deviceContext");
            if (!tf(deviceContext)) {
                ActivityZoneOverViewSingleAreaFragmentV2.Companion companion = ActivityZoneOverViewSingleAreaFragmentV2.INSTANCE;
                DeviceContext deviceContext2 = this.f16612r;
                j.g(deviceContext2, "deviceContext");
                Pf(companion.a(deviceContext2, this.detectionType), "ActivityZoneOverViewSingleAreaFragmentV2");
                return;
            }
            if (!td0.b.k0(this.f16612r)) {
                Vf();
                return;
            }
            ActivityZoneOverviewFragmentV2.Companion companion2 = ActivityZoneOverviewFragmentV2.INSTANCE;
            DeviceContext deviceContext3 = this.f16612r;
            j.g(deviceContext3, "deviceContext");
            Pf(companion2.c(deviceContext3, this.detectionType), companion2.b());
        }
    }

    private final void Ze(View view) {
        CameraSensitivityChoiceView cameraSensitivityChoiceView = (CameraSensitivityChoiceView) view.findViewById(i.baby_cry_sensitivity_choice_box);
        this.babyCrySensitivityChoiceView = cameraSensitivityChoiceView;
        if (cameraSensitivityChoiceView != null) {
            cameraSensitivityChoiceView.setToSeekBarMode(true);
        }
        SilentSwitch silentSwitch = (SilentSwitch) _$_findCachedViewById(i.view_detect_baby_cry).findViewById(i.switch_view);
        if (silentSwitch != null) {
            silentSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: bg.c
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    SDCardKCSensitivitySettingFragmentV2.ff(this.f1268a, compoundButton, z11);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ff(SDCardKCSensitivitySettingFragmentV2 this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        this$0.Wf(z11);
    }

    private final void jf() {
        if (this.personDetectionSupported) {
            int i11 = i.view_detect_people;
            a aVar = new a(_$_findCachedViewById(i11));
            this.detectPeopleDelegate = aVar;
            aVar.a(new b.C0502b().o(getString(p.person_detection_ftt_person_detection_title)).n());
            _$_findCachedViewById(i11).setVisibility(0);
            Integer num = this.detectionType;
            if (num != null && num.intValue() == -1) {
                return;
            }
            ((SilentSwitch) _$_findCachedViewById(i11).findViewById(i.switch_view)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: bg.b
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    SDCardKCSensitivitySettingFragmentV2.nf(this.f1267a, compoundButton, z11);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nf(SDCardKCSensitivitySettingFragmentV2 this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        this$0.Wf(z11);
    }

    private final void qf(View view) {
        if (this.babyCryDetectionSupported) {
            int i11 = i.view_detect_baby_cry;
            a aVar = new a(_$_findCachedViewById(i11));
            this.detectBabyCryDelegate = aVar;
            aVar.a(new b.C0502b().o(getString(p.baby_cry_detection_setting_title)).n());
            _$_findCachedViewById(i11).setVisibility(0);
            Ze(view);
        }
    }

    private final boolean tf(DeviceContext deviceContext) {
        return td0.b.m(deviceContext, "traits.devices.PatrolMode");
    }

    private final boolean wf() {
        Integer num = this.detectionType;
        return num != null && num.intValue() == 1;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    public com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a Ad() {
        a.C0289a c0289a = new a.C0289a();
        SilentSwitch silentSwitch = this.motionDetectionSwitch;
        if (silentSwitch == null) {
            j.y("motionDetectionSwitch");
            silentSwitch = null;
        }
        c0289a.h(silentSwitch.isChecked());
        c0289a.n(this.f16609o.isChecked());
        je(c0289a);
        c0289a.o(this.f16606g.getSensitivityMode());
        CameraSensitivityChoiceView cameraSensitivityChoiceView = this.babyCrySensitivityChoiceView;
        c0289a.b(cameraSensitivityChoiceView != null ? cameraSensitivityChoiceView.getSensitivityMode() : null);
        boolean z11 = false;
        c0289a.m(false);
        if (this.personDetectionSupported) {
            gh.a aVar = this.detectPeopleDelegate;
            c0289a.e(aVar != null && aVar.f());
        }
        if (this.babyCryDetectionSupported) {
            gh.a aVar2 = this.detectBabyCryDelegate;
            if (aVar2 != null && aVar2.f()) {
                z11 = true;
            }
            c0289a.d(z11);
        }
        com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVarA = c0289a.a();
        j.g(aVarA, "builder.build()");
        return aVarA;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected void Cd() {
        super.Cd();
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            this.detectionType = arguments != null ? Integer.valueOf(arguments.getInt("DETECTION_TYPE", -1)) : null;
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.v2.MultiLevelMotionSensitivitySettingFragmentV2, com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected int Dd() {
        return u7.j.fragment_sdcard_kc_sensitivity_setting_v2;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected CompoundButton.OnCheckedChangeListener Ed() {
        return new CompoundButton.OnCheckedChangeListener() { // from class: bg.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                SDCardKCSensitivitySettingFragmentV2.Le(this.f1269a, compoundButton, z11);
            }
        };
    }

    public final void Pf(Fragment fragment, String str) {
        j.h(fragment, "fragment");
        FragmentActivity activity = getActivity();
        FragmentManager supportFragmentManager = activity != null ? activity.getSupportFragmentManager() : null;
        if (supportFragmentManager != null) {
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().add(i.activity_zone_content, fragment, str).addToBackStack(str).commit();
            }
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected void Sd(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
        gh.a aVar2;
        SilentSwitch silentSwitch = this.motionDetectionSwitch;
        SilentSwitch silentSwitch2 = null;
        if (silentSwitch == null) {
            j.y("motionDetectionSwitch");
            silentSwitch = null;
        }
        Boolean boolF = aVar != null ? aVar.f() : null;
        silentSwitch.setChecked(boolF == null ? false : boolF.booleanValue(), false);
        gh.a aVar3 = this.detectPeopleDelegate;
        if (aVar3 != null) {
            Boolean boolJ = aVar != null ? aVar.j() : null;
            aVar3.t(boolJ == null ? false : boolJ.booleanValue(), false);
        }
        Integer num = this.detectionType;
        if (num != null && num.intValue() == -1) {
            return;
        }
        Integer num2 = this.detectionType;
        if (num2 != null && num2.intValue() == 0) {
            SilentSwitch silentSwitch3 = this.motionDetectionSwitch;
            if (silentSwitch3 == null) {
                j.y("motionDetectionSwitch");
            } else {
                silentSwitch2 = silentSwitch3;
            }
            Wf(silentSwitch2.isChecked());
            return;
        }
        if (num2 != null && num2.intValue() == 1) {
            gh.a aVar4 = this.detectPeopleDelegate;
            if (aVar4 != null) {
                Wf(aVar4.f());
                return;
            }
            return;
        }
        if (num2 != null && num2.intValue() == 2) {
            SilentSwitch silentSwitch4 = this.f16609o;
            if (silentSwitch4 != null) {
                Wf(silentSwitch4.isChecked());
                return;
            }
            return;
        }
        if (num2 == null || num2.intValue() != 3 || (aVar2 = this.detectBabyCryDelegate) == null) {
            return;
        }
        Wf(aVar2.f());
    }

    public void _$_clearFindViewByIdCache() {
        this.Z.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.Z;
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

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected void de(com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar) {
        super.de(aVar);
        gh.a aVar2 = this.detectBabyCryDelegate;
        if (aVar2 != null) {
            Boolean boolA = aVar != null ? aVar.a() : null;
            aVar2.t(boolA == null ? false : boolA.booleanValue(), false);
        }
        CameraSensitivityChoiceView cameraSensitivityChoiceView = this.babyCrySensitivityChoiceView;
        if (cameraSensitivityChoiceView == null) {
            return;
        }
        cameraSensitivityChoiceView.setSensitivityMode(aVar != null ? aVar.b() : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        if (context instanceof ag.b) {
            this.detectionInterface = (ag.b) context;
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.v2.MultiLevelMotionSensitivitySettingFragmentV2, com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(i.motion_sensitivity_panel);
        j.g(viewFindViewById, "view.findViewById(R.id.motion_sensitivity_panel)");
        this.motionSensitivityPanel = viewFindViewById;
        View viewFindViewById2 = view.findViewById(i.kc_motion_detection_switch);
        j.g(viewFindViewById2, "view.findViewById(R.id.kc_motion_detection_switch)");
        SilentSwitch silentSwitch = (SilentSwitch) viewFindViewById2;
        this.motionDetectionSwitch = silentSwitch;
        if (silentSwitch == null) {
            j.y("motionDetectionSwitch");
            silentSwitch = null;
        }
        silentSwitch.setOnCheckedChangeListener(this.motionDetectionCheckChangeListener);
        a.Companion companion = t8.a.INSTANCE;
        this.personDetectionSupported = companion.c(this.f16612r);
        this.babyCryDetectionSupported = companion.a(this.f16612r);
        jf();
        qf(view);
        Ye();
        ag.b bVar = this.detectionInterface;
        if (bVar != null) {
            bVar.g8(Ve());
        }
        com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a aVar = this.f16613s;
        if (aVar != null) {
            G3(aVar);
        }
    }
}
