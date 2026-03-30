package com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import com.tplink.common.d;
import com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.SDCardKCSensitivitySettingFragment;
import com.tplink.hellotp.ui.SilentSwitch;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import gh.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import t8.a;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: SDCardKCSensitivitySettingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 /2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b-\u0010.J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\u001a\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\u0012\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\u0012\u0010\u0014\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0015\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0014R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010'\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010,\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u00061"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/SDCardKCSensitivitySettingFragment;", "Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/MultiLevelMotionSensitivitySettingFragment;", "Lpf0/j;", "Fe", "Ke", "", "isChecked", "ff", "Le", "Ve", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "", "Dd", "Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/a;", "sensitivitySettings", "Sd", "de", "Ad", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Ed", "Lcom/tplink/hellotp/ui/SilentSwitch;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/hellotp/ui/SilentSwitch;", "motionDetectionSwitch", "B", "Landroid/view/View;", "motionSensitivityPanel", "Lgh/a;", "H", "Lgh/a;", "detectPeopleDelegate", "I", "detectBabyCryDelegate", "L", "Z", "personDetectionSupported", "M", "babyCryDetectionSupported", "P", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "motionDetectionCheckChangeListener", "<init>", "()V", ExifInterface.LONGITUDE_WEST, "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SDCardKCSensitivitySettingFragment extends MultiLevelMotionSensitivitySettingFragment {

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String X;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private SilentSwitch motionDetectionSwitch;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private View motionSensitivityPanel;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private gh.a detectPeopleDelegate;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private gh.a detectBabyCryDelegate;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private boolean personDetectionSupported;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private boolean babyCryDetectionSupported;
    public Map<Integer, View> Q = new LinkedHashMap();

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final CompoundButton.OnCheckedChangeListener motionDetectionCheckChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: ag.i
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            SDCardKCSensitivitySettingFragment.Ye(this.f424a, compoundButton, z11);
        }
    };

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.SDCardKCSensitivitySettingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SDCardKCSensitivitySettingFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/SDCardKCSensitivitySettingFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/a;", "kcCameraSensitivitySettings", "Lcom/tplink/hellotp/features/devicesettings/camera/sensitivitysettings/SDCardKCSensitivitySettingFragment;", "a", "", "SMART_VISION_DEACTIVATED_DIALOG", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SDCardKCSensitivitySettingFragment a(DeviceContext deviceContext, a kcCameraSensitivitySettings) {
            j.h(deviceContext, "deviceContext");
            j.h(kcCameraSensitivitySettings, "kcCameraSensitivitySettings");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
            bundle.putString("EXTRA_KEY_SENSITIVITY_SETTINGS", Utils.A0(kcCameraSensitivitySettings));
            SDCardKCSensitivitySettingFragment sDCardKCSensitivitySettingFragment = new SDCardKCSensitivitySettingFragment();
            sDCardKCSensitivitySettingFragment.setArguments(bundle);
            return sDCardKCSensitivitySettingFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = SDCardKCSensitivitySettingFragment.class.getSimpleName();
        j.g(simpleName, "SDCardKCSensitivitySetti…nt::class.java.simpleName");
        X = simpleName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(SDCardKCSensitivitySettingFragment this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        ((LinearLayout) this$0._$_findCachedViewById(i.container_sound_detection)).setVisibility((this$0.getBabyCryDetectionSupported() && z11) ? 0 : 8);
        ((LinearLayout) this$0._$_findCachedViewById(i.sound_sensitivity_panel)).setVisibility(z11 ? 0 : 8);
    }

    private final void Fe() {
        if (this.personDetectionSupported) {
            int i11 = i.view_detect_people;
            gh.a aVar = new gh.a(_$_findCachedViewById(i11));
            this.detectPeopleDelegate = aVar;
            aVar.a(new b.C0502b().o(getString(p.detect_person)).n());
            _$_findCachedViewById(i11).setVisibility(0);
        }
    }

    private final void Ke() {
        if (this.babyCryDetectionSupported) {
            int i11 = i.view_detect_baby_cry;
            gh.a aVar = new gh.a(_$_findCachedViewById(i11));
            this.detectBabyCryDelegate = aVar;
            aVar.a(new b.C0502b().o(getString(p.baby_cry_detection_setting_title)).n());
            _$_findCachedViewById(i11).setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: Le, reason: from getter */
    private final boolean getPersonDetectionSupported() {
        return this.personDetectionSupported;
    }

    /* JADX INFO: renamed from: Ve, reason: from getter */
    private final boolean getBabyCryDetectionSupported() {
        return this.babyCryDetectionSupported;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ye(final SDCardKCSensitivitySettingFragment this$0, CompoundButton compoundButton, final boolean z11) {
        j.h(this$0, "this$0");
        if (z11 || !this$0.f16613s.o()) {
            this$0.ff(z11);
            return;
        }
        d.b bVar = new d.b();
        String string = this$0.getString(p.smart_night_vision_deactivated);
        j.g(string, "getString(R.string.smart_night_vision_deactivated)");
        d.b bVarJ = bVar.l(string).g(this$0.getString(p.smart_night_vision_deactivated_msg)).k(this$0.getString(p.button_ok)).j(new DialogInterface.OnClickListener() { // from class: ag.k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                SDCardKCSensitivitySettingFragment.Ze(this.f426a, z11, dialogInterface, i11);
            }
        });
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            d.INSTANCE.a(activity, bVarJ, "SMART_VISION_DEACTIVATED_DIALOG");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ze(SDCardKCSensitivitySettingFragment this$0, boolean z11, DialogInterface dialogInterface, int i11) {
        j.h(this$0, "this$0");
        this$0.ff(z11);
    }

    private final void ff(boolean z11) {
        ((LinearLayout) _$_findCachedViewById(i.container_person_detection)).setVisibility((getPersonDetectionSupported() && z11) ? 0 : 8);
        View view = this.motionSensitivityPanel;
        if (view == null) {
            j.y("motionSensitivityPanel");
            view = null;
        }
        view.setVisibility(z11 ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a Ad() {
        /*
            r6 = this;
            com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a$a r0 = new com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a$a
            r0.<init>()
            com.tplink.hellotp.ui.SilentSwitch r1 = r6.motionDetectionSwitch
            r2 = 0
            java.lang.String r3 = "motionDetectionSwitch"
            if (r1 != 0) goto L10
            kotlin.jvm.internal.j.y(r3)
            r1 = r2
        L10:
            boolean r1 = r1.isChecked()
            r0.h(r1)
            com.tplink.hellotp.ui.SilentSwitch r1 = r6.f16609o
            boolean r1 = r1.isChecked()
            r0.n(r1)
            r6.je(r0)
            com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.views.CameraSensitivityChoiceView r1 = r6.f16606g
            com.tplinkra.iot.devices.camera.Sensitivity r1 = r1.getSensitivityMode()
            r0.o(r1)
            r1 = 0
            r0.m(r1)
            boolean r4 = r6.personDetectionSupported
            r5 = 1
            if (r4 == 0) goto L59
            gh.a r4 = r6.detectPeopleDelegate
            if (r4 == 0) goto L41
            boolean r4 = r4.f()
            if (r4 != r5) goto L41
            r4 = r5
            goto L42
        L41:
            r4 = r1
        L42:
            if (r4 == 0) goto L55
            com.tplink.hellotp.ui.SilentSwitch r4 = r6.motionDetectionSwitch
            if (r4 != 0) goto L4c
            kotlin.jvm.internal.j.y(r3)
            goto L4d
        L4c:
            r2 = r4
        L4d:
            boolean r2 = r2.isChecked()
            if (r2 == 0) goto L55
            r2 = r5
            goto L56
        L55:
            r2 = r1
        L56:
            r0.e(r2)
        L59:
            boolean r2 = r6.babyCryDetectionSupported
            if (r2 == 0) goto L78
            gh.a r2 = r6.detectBabyCryDelegate
            if (r2 == 0) goto L69
            boolean r2 = r2.f()
            if (r2 != r5) goto L69
            r2 = r5
            goto L6a
        L69:
            r2 = r1
        L6a:
            if (r2 == 0) goto L75
            com.tplink.hellotp.ui.SilentSwitch r2 = r6.f16609o
            boolean r2 = r2.isChecked()
            if (r2 == 0) goto L75
            r1 = r5
        L75:
            r0.d(r1)
        L78:
            com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a r0 = r0.a()
            java.lang.String r1 = "builder.build()"
            kotlin.jvm.internal.j.g(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.SDCardKCSensitivitySettingFragment.Ad():com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.a");
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.MultiLevelMotionSensitivitySettingFragment, com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected int Dd() {
        return u7.j.fragment_sdcard_kc_sensitivity_setting;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected CompoundButton.OnCheckedChangeListener Ed() {
        return new CompoundButton.OnCheckedChangeListener() { // from class: ag.j
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                SDCardKCSensitivitySettingFragment.De(this.f425a, compoundButton, z11);
            }
        };
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment
    protected void Sd(a aVar) {
        SilentSwitch silentSwitch = this.motionDetectionSwitch;
        if (silentSwitch == null) {
            j.y("motionDetectionSwitch");
            silentSwitch = null;
        }
        Boolean boolF = aVar != null ? aVar.f() : null;
        silentSwitch.setChecked(boolF == null ? false : boolF.booleanValue(), false);
        gh.a aVar2 = this.detectPeopleDelegate;
        if (aVar2 != null) {
            Boolean boolJ = aVar != null ? aVar.j() : null;
            aVar2.t(boolJ == null ? false : boolJ.booleanValue(), false);
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.Q.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.Q;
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
    protected void de(a aVar) {
        super.de(aVar);
        gh.a aVar2 = this.detectBabyCryDelegate;
        if (aVar2 != null) {
            Boolean boolA = aVar != null ? aVar.a() : null;
            aVar2.t(boolA == null ? false : boolA.booleanValue(), false);
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.MultiLevelMotionSensitivitySettingFragment, com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.AbstractKCSensitivitySettingFragment, androidx.fragment.app.Fragment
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
        Fe();
        Ke();
    }
}
