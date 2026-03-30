package com.tplink.hellotp.features.device.notification.camera.persondetection;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.device.notification.DeviceNotificationSettingType;
import com.tplink.hellotp.features.device.notification.camera.CameraNotificationSettingFragment;
import com.tplink.hellotp.features.device.notification.camera.persondetection.PersonDetectionNotificationSettingFragment;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.notifications.model.NotificationSetting;
import fe.a;
import fe.b;
import fe.c;
import gh.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: PersonDetectionNotificationSettingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001%B\u0007¢\u0006\u0004\b\"\u0010#J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0014J\b\u0010\f\u001a\u00020\u0003H\u0016J\u001a\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0014J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0014R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006&"}, d2 = {"Lcom/tplink/hellotp/features/device/notification/camera/persondetection/PersonDetectionNotificationSettingFragment;", "Lcom/tplink/hellotp/features/device/notification/camera/CameraNotificationSettingFragment;", "Lfe/b;", "Lfe/a;", "Lpf0/j;", "Ig", "Lcom/tplinkra/notifications/model/NotificationSetting;", "notificationSetting", "zg", "Hg", "", "xe", "tg", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Zd", "", "Ye", "isEnabled", "k1", "ff", "M1", "Lcom/tplinkra/notifications/model/NotificationSetting;", "personDetectionSetting", "Lgh/a;", "V1", "Lgh/a;", "personDetectionViewDelegate", "b2", "Z", "isPersonDetectionFeatureEnabled", "<init>", "()V", "p2", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PersonDetectionNotificationSettingFragment extends CameraNotificationSettingFragment<b, a> implements b {

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private NotificationSetting personDetectionSetting;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private gh.a personDetectionViewDelegate;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public Map<Integer, View> f15399i2 = new LinkedHashMap();

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private boolean isPersonDetectionFeatureEnabled = true;

    private final void Hg() {
        be.a aVarNe = ne();
        if (aVarNe != null) {
            gh.a aVar = this.personDetectionViewDelegate;
            if (aVar == null) {
                j.y("personDetectionViewDelegate");
                aVar = null;
            }
            be.a aVarW = aVarNe.u(Boolean.valueOf(aVar.f())).t(this.B).w(this.personDetectionSetting);
            DeviceNotificationSettingType deviceNotificationSettingType = DeviceNotificationSettingType.INTELLIGENCE_DETECTION;
            NotificationSetting notificationSettingJ = aVarW.j(deviceNotificationSettingType);
            this.f15381p0.add(ag(deviceNotificationSettingType, null));
            ((a) getPresenter()).p0(notificationSettingJ);
        }
    }

    private final void Ig() {
        gh.a aVar = this.personDetectionViewDelegate;
        if (aVar == null) {
            j.y("personDetectionViewDelegate");
            aVar = null;
        }
        if ((aVar.f() || this.f15360q.f()) ? false : true) {
            ((LinearLayout) _$_findCachedViewById(i.notification_settings_section_view)).setVisibility(8);
        } else {
            ((LinearLayout) _$_findCachedViewById(i.notification_settings_section_view)).setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vg(PersonDetectionNotificationSettingFragment this$0, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        this$0.Ig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yg(PersonDetectionNotificationSettingFragment this$0, View view, CompoundButton compoundButton, boolean z11) {
        j.h(this$0, "this$0");
        if (this$0.isPersonDetectionFeatureEnabled || !z11) {
            this$0.Ig();
            return;
        }
        Snackbar.make(view, this$0.getString(p.turn_on_detect_person_msg), 0).show();
        gh.a aVar = this$0.personDetectionViewDelegate;
        if (aVar == null) {
            j.y("personDetectionViewDelegate");
            aVar = null;
        }
        aVar.t(false, true);
    }

    private final void zg(NotificationSetting notificationSetting) {
        if (notificationSetting != null) {
            gh.a aVar = this.personDetectionViewDelegate;
            if (aVar == null) {
                j.y("personDetectionViewDelegate");
                aVar = null;
            }
            Boolean enabled = notificationSetting.getEnabled();
            j.g(enabled, "setting.enabled");
            aVar.t(enabled.booleanValue(), true);
        }
        Ig();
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
            this.personDetectionSetting = notificationSetting;
            zg(notificationSetting);
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f15399i2.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f15399i2;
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
        Hg();
        return true;
    }

    @Override // fe.b
    public void k1(boolean z11) {
        this.isPersonDetectionFeatureEnabled = z11;
        if (z11) {
            return;
        }
        gh.a aVar = this.personDetectionViewDelegate;
        if (aVar == null) {
            j.y("personDetectionViewDelegate");
            aVar = null;
        }
        aVar.t(false, true);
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
        this.f15360q.a(new b.C0502b().o(getString(p.app_wide_notification_setting_all_other_motion_sound)).u(new CompoundButton.OnCheckedChangeListener() { // from class: fe.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                PersonDetectionNotificationSettingFragment.vg(this.f76001a, compoundButton, z11);
            }
        }).n());
        final View view_$_findCachedViewById = _$_findCachedViewById(i.view_notify_people);
        gh.a aVar = new gh.a(view_$_findCachedViewById);
        this.personDetectionViewDelegate = aVar;
        aVar.a(new b.C0502b().o(getString(p.app_wide_notification_setting_person_detected)).u(new CompoundButton.OnCheckedChangeListener() { // from class: fe.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                PersonDetectionNotificationSettingFragment.yg(this.f76002a, view_$_findCachedViewById, compoundButton, z11);
            }
        }).n());
        a aVar2 = (a) getPresenter();
        DeviceContext deviceContext = this.B;
        j.g(deviceContext, "deviceContext");
        aVar2.L(deviceContext);
    }

    @Override // com.tplink.hellotp.features.device.notification.camera.CameraNotificationSettingFragment, com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: tg, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a i1() {
        com.tplink.hellotp.features.notification.a notificationSettingRepository = (com.tplink.hellotp.features.notification.a) this.f21517a.h().get(com.tplink.hellotp.features.notification.a.class);
        zd0.a aVarS = zd0.a.s(getActivity());
        j.g(aVarS, "getAppConfig(activity)");
        j.g(notificationSettingRepository, "notificationSettingRepository");
        return new c(aVarS, notificationSettingRepository);
    }

    @Override // com.tplink.hellotp.features.device.notification.camera.CameraNotificationSettingFragment, com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment
    protected int xe() {
        return u7.j.fragment_camera_person_detection_notification_settings;
    }
}
