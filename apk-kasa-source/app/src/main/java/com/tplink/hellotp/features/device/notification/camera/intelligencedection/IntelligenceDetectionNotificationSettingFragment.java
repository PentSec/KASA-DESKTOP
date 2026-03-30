package com.tplink.hellotp.features.device.notification.camera.intelligencedection;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.google.android.material.R;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.device.notification.DeviceNotificationSettingType;
import com.tplink.hellotp.features.device.notification.camera.CameraNotificationSettingFragment;
import com.tplink.hellotp.features.device.notification.camera.intelligencedection.IntelligenceDetectionNotificationSettingFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventType;
import com.tplinkra.notifications.model.NotificationSetting;
import ee.a;
import ee.b;
import gh.b;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import t8.a;
import u7.i;
import u7.p;
import zn.c;
import zn.d;

/* JADX INFO: compiled from: IntelligenceDetectionNotificationSettingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 >2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001?B\u0007¢\u0006\u0004\b<\u0010=J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u001a\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0018\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0014J\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0019H\u0016J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0019H\u0016J\b\u0010\u001e\u001a\u00020\u0019H\u0014J\b\u0010\u001f\u001a\u00020\u0019H\u0014R\u0018\u0010\"\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010!R\u0016\u0010)\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010(R\u0016\u00101\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010(R\u0016\u00103\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u0010,R\u0016\u00105\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010(R\u0016\u00107\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010(R\u0016\u00109\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u0010,R\u0016\u0010;\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010(¨\u0006@"}, d2 = {"Lcom/tplink/hellotp/features/device/notification/camera/intelligencedection/IntelligenceDetectionNotificationSettingFragment;", "Lcom/tplink/hellotp/features/device/notification/camera/CameraNotificationSettingFragment;", "Lee/b;", "Lee/a;", "Lpf0/j;", "zg", "fh", "ah", "dh", "hh", "Lcom/tplinkra/notifications/model/NotificationSetting;", "notificationSetting", "Ig", "Pg", "Jg", "Lg", "", "xe", "yg", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Zd", "", "Ye", "isEnabled", "k1", "C3", "ff", "Fe", "M1", "Lcom/tplinkra/notifications/model/NotificationSetting;", "personDetectionSetting", "V1", "babyCryDetectionSetting", "b2", "doorBellPressDetectionSetting", "i2", "Z", "isPersonDetectionSupport", "Lgh/a;", "p2", "Lgh/a;", "personDetectionViewDelegate", "v2", "isPersonDetectionFeatureEnabled", "x2", "isBabyCryDetectionSupport", "y2", "babyCryDetectionViewDelegate", "V2", "isBabyCryDetectionFeatureEnabled", "p3", "isDoorbellPressDetectionSupport", "v3", "doorbellPressDetectionViewDelegate", "m4", "isDoorbellPressDetectionFeatureEnabled", "<init>", "()V", "o4", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class IntelligenceDetectionNotificationSettingFragment extends CameraNotificationSettingFragment<b, a> implements b {

    /* JADX INFO: renamed from: o4, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private NotificationSetting personDetectionSetting;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private NotificationSetting babyCryDetectionSetting;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private NotificationSetting doorBellPressDetectionSetting;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private boolean isPersonDetectionSupport;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private gh.a personDetectionViewDelegate;

    /* JADX INFO: renamed from: p3, reason: collision with root package name and from kotlin metadata */
    private boolean isDoorbellPressDetectionSupport;

    /* JADX INFO: renamed from: v3, reason: collision with root package name and from kotlin metadata */
    private gh.a doorbellPressDetectionViewDelegate;

    /* JADX INFO: renamed from: x2, reason: collision with root package name and from kotlin metadata */
    private boolean isBabyCryDetectionSupport;

    /* JADX INFO: renamed from: y2, reason: collision with root package name and from kotlin metadata */
    private gh.a babyCryDetectionViewDelegate;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    public Map<Integer, View> f15390n4 = new LinkedHashMap();

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private boolean isPersonDetectionFeatureEnabled = true;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    private boolean isBabyCryDetectionFeatureEnabled = true;

    /* JADX INFO: renamed from: m4, reason: collision with root package name and from kotlin metadata */
    private boolean isDoorbellPressDetectionFeatureEnabled = true;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.notification.camera.intelligencedection.IntelligenceDetectionNotificationSettingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: IntelligenceDetectionNotificationSettingFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/device/notification/camera/intelligencedection/IntelligenceDetectionNotificationSettingFragment$a;", "", "Landroid/os/Bundle;", "bundle", "Lcom/tplink/hellotp/features/device/notification/camera/intelligencedection/IntelligenceDetectionNotificationSettingFragment;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final IntelligenceDetectionNotificationSettingFragment a(Bundle bundle) {
            j.h(bundle, "bundle");
            IntelligenceDetectionNotificationSettingFragment intelligenceDetectionNotificationSettingFragment = new IntelligenceDetectionNotificationSettingFragment();
            intelligenceDetectionNotificationSettingFragment.setArguments(bundle);
            return intelligenceDetectionNotificationSettingFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hg(IntelligenceDetectionNotificationSettingFragment this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        this$0.hh();
    }

    private final void Ig(NotificationSetting notificationSetting) {
        if (notificationSetting != null) {
            gh.a aVar = null;
            if (notificationSetting.getEvent().getNames().contains(EventType.DEVICE_PERSON_DETECTED.getName())) {
                gh.a aVar2 = this.personDetectionViewDelegate;
                if (aVar2 == null) {
                    j.y("personDetectionViewDelegate");
                    aVar2 = null;
                }
                Boolean enabled = notificationSetting.getEnabled();
                j.g(enabled, "setting.enabled");
                aVar2.u(enabled.booleanValue(), true);
            }
            if (notificationSetting.getEvent().getNames().contains(EventType.DEVICE_BABY_CRY_DETECTED.getName())) {
                gh.a aVar3 = this.babyCryDetectionViewDelegate;
                if (aVar3 == null) {
                    j.y("babyCryDetectionViewDelegate");
                    aVar3 = null;
                }
                Boolean enabled2 = notificationSetting.getEnabled();
                j.g(enabled2, "setting.enabled");
                aVar3.u(enabled2.booleanValue(), true);
            }
            if (notificationSetting.getEvent().getNames().contains(EventType.DEVICE_RING.getName())) {
                gh.a aVar4 = this.doorbellPressDetectionViewDelegate;
                if (aVar4 == null) {
                    j.y("doorbellPressDetectionViewDelegate");
                } else {
                    aVar = aVar4;
                }
                Boolean enabled3 = notificationSetting.getEnabled();
                j.g(enabled3, "setting.enabled");
                aVar.t(enabled3.booleanValue(), true);
            }
        }
        hh();
    }

    private final void Jg() {
        List<String> listD = q.d(EventType.DEVICE_BABY_CRY_DETECTED.getName());
        be.a aVarNe = ne();
        if (aVarNe != null) {
            gh.a aVar = this.babyCryDetectionViewDelegate;
            if (aVar == null) {
                j.y("babyCryDetectionViewDelegate");
                aVar = null;
            }
            be.a aVarW = aVarNe.u(Boolean.valueOf(aVar.f())).t(this.B).w(this.babyCryDetectionSetting);
            DeviceNotificationSettingType deviceNotificationSettingType = DeviceNotificationSettingType.INTELLIGENCE_DETECTION;
            NotificationSetting notificationSettingK = aVarW.k(deviceNotificationSettingType, listD);
            this.f15381p0.add(ag(deviceNotificationSettingType, listD));
            ((a) getPresenter()).p0(notificationSettingK);
        }
    }

    private final void Lg() {
        List<String> listD = q.d(EventType.DEVICE_RING.getName());
        be.a aVarNe = ne();
        if (aVarNe != null) {
            gh.a aVar = this.doorbellPressDetectionViewDelegate;
            if (aVar == null) {
                j.y("doorbellPressDetectionViewDelegate");
                aVar = null;
            }
            be.a aVarW = aVarNe.u(Boolean.valueOf(aVar.f())).t(this.B).w(this.doorBellPressDetectionSetting);
            DeviceNotificationSettingType deviceNotificationSettingType = DeviceNotificationSettingType.INTELLIGENCE_DETECTION;
            NotificationSetting notificationSettingK = aVarW.k(deviceNotificationSettingType, listD);
            this.f15381p0.add(ag(deviceNotificationSettingType, listD));
            ((a) getPresenter()).p0(notificationSettingK);
        }
    }

    private final void Pg() {
        List<String> listD = q.d(EventType.DEVICE_PERSON_DETECTED.getName());
        be.a aVarNe = ne();
        if (aVarNe != null) {
            gh.a aVar = this.personDetectionViewDelegate;
            if (aVar == null) {
                j.y("personDetectionViewDelegate");
                aVar = null;
            }
            be.a aVarW = aVarNe.u(Boolean.valueOf(aVar.f())).t(this.B).w(this.personDetectionSetting);
            DeviceNotificationSettingType deviceNotificationSettingType = DeviceNotificationSettingType.INTELLIGENCE_DETECTION;
            NotificationSetting notificationSettingK = aVarW.k(deviceNotificationSettingType, listD);
            this.f15381p0.add(ag(deviceNotificationSettingType, listD));
            ((a) getPresenter()).p0(notificationSettingK);
        }
    }

    private final void ah() {
        final View view_$_findCachedViewById = _$_findCachedViewById(i.view_notify_baby_cry);
        gh.a aVar = new gh.a(view_$_findCachedViewById);
        this.babyCryDetectionViewDelegate = aVar;
        aVar.a(new b.C0502b().o(getString(p.app_wide_notification_setting_baby_cry_detected)).u(new CompoundButton.OnCheckedChangeListener() { // from class: ee.f
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                IntelligenceDetectionNotificationSettingFragment.ch(this.f75157a, view_$_findCachedViewById, compoundButton, z11);
            }
        }).n());
        view_$_findCachedViewById.setVisibility(this.isBabyCryDetectionSupport ? 0 : 8);
        _$_findCachedViewById(i.divider_notify_baby_cry).setVisibility(this.isBabyCryDetectionSupport ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ch(IntelligenceDetectionNotificationSettingFragment this$0, View view, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        if (this$0.isBabyCryDetectionFeatureEnabled || !z11) {
            this$0.hh();
            return;
        }
        Snackbar.make(view, this$0.getString(p.baby_cry_detection_feature_off_error_msg), 0).show();
        gh.a aVar = this$0.babyCryDetectionViewDelegate;
        if (aVar == null) {
            j.y("babyCryDetectionViewDelegate");
            aVar = null;
        }
        aVar.u(false, true);
    }

    private final void dh() {
        View view_$_findCachedViewById = _$_findCachedViewById(i.view_notify_doorbell_press);
        gh.a aVar = new gh.a(view_$_findCachedViewById);
        this.doorbellPressDetectionViewDelegate = aVar;
        aVar.a(new b.C0502b().o(getString(p.app_wide_notification_setting_doorbell_press_detected)).u(new CompoundButton.OnCheckedChangeListener() { // from class: ee.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                IntelligenceDetectionNotificationSettingFragment.eh(this.f75156a, compoundButton, z11);
            }
        }).n());
        view_$_findCachedViewById.setVisibility(this.isDoorbellPressDetectionSupport ? 0 : 8);
        _$_findCachedViewById(i.divider_notify_doorbell_press).setVisibility(this.isDoorbellPressDetectionSupport ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void eh(IntelligenceDetectionNotificationSettingFragment this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        this$0.hh();
    }

    private final void fh() {
        final View view_$_findCachedViewById = _$_findCachedViewById(i.view_notify_people);
        gh.a aVar = new gh.a(view_$_findCachedViewById);
        this.personDetectionViewDelegate = aVar;
        aVar.a(new b.C0502b().o(getString(p.app_wide_notification_setting_person_detected)).u(new CompoundButton.OnCheckedChangeListener() { // from class: ee.g
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                IntelligenceDetectionNotificationSettingFragment.gh(this.f75159a, view_$_findCachedViewById, compoundButton, z11);
            }
        }).n());
        view_$_findCachedViewById.setVisibility(this.isPersonDetectionSupport ? 0 : 8);
        _$_findCachedViewById(i.divider_notify_people).setVisibility(this.isPersonDetectionSupport ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gh(IntelligenceDetectionNotificationSettingFragment this$0, View view, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        if (this$0.isPersonDetectionFeatureEnabled || !z11) {
            this$0.hh();
            return;
        }
        Snackbar snackbarMake = Snackbar.make(view, this$0.getString(p.turn_on_detect_person_msg), 4000);
        j.g(snackbarMake, "make(personDetectionRowV…detect_person_msg), 4000)");
        View view2 = snackbarMake.getView();
        j.g(view2, "snackBar.view");
        TextView textView = (TextView) view2.findViewById(R.id.snackbar_text);
        if (textView != null) {
            textView.setMaxLines(3);
        }
        snackbarMake.show();
        gh.a aVar = this$0.personDetectionViewDelegate;
        if (aVar == null) {
            j.y("personDetectionViewDelegate");
            aVar = null;
        }
        aVar.t(false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void hh() {
        /*
            r3 = this;
            gh.a r0 = r3.f15360q
            boolean r0 = r0.f()
            r1 = 0
            if (r0 != 0) goto L49
            boolean r0 = r3.isPersonDetectionSupport
            r2 = 0
            if (r0 == 0) goto L1e
            gh.a r0 = r3.personDetectionViewDelegate
            if (r0 != 0) goto L18
            java.lang.String r0 = "personDetectionViewDelegate"
            kotlin.jvm.internal.j.y(r0)
            r0 = r2
        L18:
            boolean r0 = r0.f()
            if (r0 != 0) goto L49
        L1e:
            boolean r0 = r3.isBabyCryDetectionSupport
            if (r0 == 0) goto L32
            gh.a r0 = r3.babyCryDetectionViewDelegate
            if (r0 != 0) goto L2c
            java.lang.String r0 = "babyCryDetectionViewDelegate"
            kotlin.jvm.internal.j.y(r0)
            r0 = r2
        L2c:
            boolean r0 = r0.f()
            if (r0 != 0) goto L49
        L32:
            boolean r0 = r3.isDoorbellPressDetectionSupport
            if (r0 == 0) goto L47
            gh.a r0 = r3.doorbellPressDetectionViewDelegate
            if (r0 != 0) goto L40
            java.lang.String r0 = "doorbellPressDetectionViewDelegate"
            kotlin.jvm.internal.j.y(r0)
            goto L41
        L40:
            r2 = r0
        L41:
            boolean r0 = r2.f()
            if (r0 != 0) goto L49
        L47:
            r0 = 1
            goto L4a
        L49:
            r0 = r1
        L4a:
            if (r0 == 0) goto L5a
            int r0 = u7.i.notification_settings_section_view
            android.view.View r0 = r3._$_findCachedViewById(r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r1 = 8
            r0.setVisibility(r1)
            goto L65
        L5a:
            int r0 = u7.i.notification_settings_section_view
            android.view.View r0 = r3._$_findCachedViewById(r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r0.setVisibility(r1)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.notification.camera.intelligencedection.IntelligenceDetectionNotificationSettingFragment.hh():void");
    }

    private final void zg() {
        a.Companion companion = t8.a.INSTANCE;
        this.isPersonDetectionSupport = companion.c(this.B);
        this.isBabyCryDetectionSupport = companion.a(this.B);
        this.isDoorbellPressDetectionSupport = companion.b(this.B);
    }

    @Override // ee.b
    public void C3(boolean z11) {
        gh.a aVar = this.babyCryDetectionViewDelegate;
        gh.a aVar2 = null;
        if (aVar == null) {
            j.y("babyCryDetectionViewDelegate");
            aVar = null;
        }
        aVar.A(false);
        this.isBabyCryDetectionFeatureEnabled = z11;
        if (z11) {
            return;
        }
        gh.a aVar3 = this.babyCryDetectionViewDelegate;
        if (aVar3 == null) {
            j.y("babyCryDetectionViewDelegate");
        } else {
            aVar2 = aVar3;
        }
        aVar2.t(false, true);
        hh();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    @Override // com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected boolean Fe() {
        /*
            r2 = this;
            gh.a r0 = r2.f15360q
            boolean r0 = r0.f()
            if (r0 != 0) goto L49
            boolean r0 = r2.isPersonDetectionSupport
            r1 = 0
            if (r0 == 0) goto L1d
            gh.a r0 = r2.personDetectionViewDelegate
            if (r0 != 0) goto L17
            java.lang.String r0 = "personDetectionViewDelegate"
            kotlin.jvm.internal.j.y(r0)
            r0 = r1
        L17:
            boolean r0 = r0.f()
            if (r0 != 0) goto L49
        L1d:
            boolean r0 = r2.isBabyCryDetectionSupport
            if (r0 == 0) goto L31
            gh.a r0 = r2.babyCryDetectionViewDelegate
            if (r0 != 0) goto L2b
            java.lang.String r0 = "babyCryDetectionViewDelegate"
            kotlin.jvm.internal.j.y(r0)
            r0 = r1
        L2b:
            boolean r0 = r0.f()
            if (r0 != 0) goto L49
        L31:
            boolean r0 = r2.isDoorbellPressDetectionSupport
            if (r0 == 0) goto L47
            gh.a r0 = r2.doorbellPressDetectionViewDelegate
            if (r0 != 0) goto L3f
            java.lang.String r0 = "doorbellPressDetectionViewDelegate"
            kotlin.jvm.internal.j.y(r0)
            goto L40
        L3f:
            r1 = r0
        L40:
            boolean r0 = r1.f()
            if (r0 == 0) goto L47
            goto L49
        L47:
            r0 = 0
            goto L4a
        L49:
            r0 = 1
        L4a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.notification.camera.intelligencedection.IntelligenceDetectionNotificationSettingFragment.Fe():boolean");
    }

    @Override // com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment
    protected boolean Ye() {
        gh.a aVar = this.personDetectionViewDelegate;
        if (aVar == null) {
            j.y("personDetectionViewDelegate");
            aVar = null;
        }
        return aVar.f() || this.f15360q.f();
    }

    @Override // com.tplink.hellotp.features.device.notification.camera.CameraNotificationSettingFragment, com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment, ge.b
    public void Zd(NotificationSetting notificationSetting) {
        super.Zd(notificationSetting);
        if (be.b.n(notificationSetting)) {
            if (notificationSetting != null) {
                if (notificationSetting.getEvent().getNames().contains(EventType.DEVICE_PERSON_DETECTED.getName())) {
                    this.personDetectionSetting = notificationSetting;
                }
                if (notificationSetting.getEvent().getNames().contains(EventType.DEVICE_BABY_CRY_DETECTED.getName())) {
                    this.babyCryDetectionSetting = notificationSetting;
                }
                if (notificationSetting.getEvent().getNames().contains(EventType.DEVICE_RING.getName())) {
                    this.doorBellPressDetectionSetting = notificationSetting;
                }
            }
            Ig(notificationSetting);
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f15390n4.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f15390n4;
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

    @Override // com.tplink.hellotp.features.device.notification.camera.CameraNotificationSettingFragment, com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment
    protected boolean ff() {
        if (!super.ff()) {
            return false;
        }
        if (this.isPersonDetectionSupport) {
            Pg();
        }
        if (this.isBabyCryDetectionSupport) {
            Jg();
        }
        if (!this.isDoorbellPressDetectionSupport) {
            return true;
        }
        Lg();
        return true;
    }

    @Override // ee.b
    public void k1(boolean z11) {
        gh.a aVar = this.personDetectionViewDelegate;
        gh.a aVar2 = null;
        if (aVar == null) {
            j.y("personDetectionViewDelegate");
            aVar = null;
        }
        aVar.A(false);
        this.isPersonDetectionFeatureEnabled = z11;
        if (z11) {
            return;
        }
        gh.a aVar3 = this.personDetectionViewDelegate;
        if (aVar3 == null) {
            j.y("personDetectionViewDelegate");
        } else {
            aVar2 = aVar3;
        }
        aVar2.t(false, true);
        hh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.device.notification.camera.CameraNotificationSettingFragment, com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        zg();
        this.f15360q.a(new b.C0502b().o(getString(p.app_wide_notification_setting_all_other_motion_sound)).u(new CompoundButton.OnCheckedChangeListener() { // from class: ee.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                IntelligenceDetectionNotificationSettingFragment.Hg(this.f75155a, compoundButton, z11);
            }
        }).n());
        gh.a aVar = null;
        if (this.isPersonDetectionSupport) {
            fh();
            gh.a aVar2 = this.personDetectionViewDelegate;
            if (aVar2 == null) {
                j.y("personDetectionViewDelegate");
                aVar2 = null;
            }
            aVar2.A(true);
            ee.a aVar3 = (ee.a) getPresenter();
            DeviceContext deviceContext = this.B;
            j.g(deviceContext, "deviceContext");
            aVar3.L(deviceContext);
        }
        if (this.isBabyCryDetectionSupport) {
            ah();
            gh.a aVar4 = this.babyCryDetectionViewDelegate;
            if (aVar4 == null) {
                j.y("babyCryDetectionViewDelegate");
            } else {
                aVar = aVar4;
            }
            aVar.A(true);
            ee.a aVar5 = (ee.a) getPresenter();
            DeviceContext deviceContext2 = this.B;
            j.g(deviceContext2, "deviceContext");
            aVar5.w8(deviceContext2);
        }
        if (this.isDoorbellPressDetectionSupport) {
            dh();
        }
        TextView textView = (TextView) view.findViewById(i.notification_frequency_tv);
        Context context = getContext();
        d dVarC = new d.b().d(Integer.valueOf(u7.f.text_body_danger_highlight)).e("Roboto/Roboto-Medium.ttf").c();
        int i11 = p.app_wide_notification_settings_notification_frequency_details_new;
        int i12 = p.each_notification;
        textView.setText(c.d(context, dVarC, getString(i11, getString(i12)), getString(i12)));
    }

    @Override // com.tplink.hellotp.features.device.notification.camera.CameraNotificationSettingFragment, com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment
    protected int xe() {
        return u7.j.fragment_camera_intelligence_detection_notification_settings;
    }

    @Override // com.tplink.hellotp.features.device.notification.camera.CameraNotificationSettingFragment, com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: yg, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ee.a td() {
        com.tplink.hellotp.features.notification.a notificationSettingRepository = (com.tplink.hellotp.features.notification.a) this.f21517a.h().get(com.tplink.hellotp.features.notification.a.class);
        zd0.a aVarS = zd0.a.s(getActivity());
        j.g(aVarS, "getAppConfig(activity)");
        j.g(notificationSettingRepository, "notificationSettingRepository");
        return new ee.c(aVarS, notificationSettingRepository);
    }
}
