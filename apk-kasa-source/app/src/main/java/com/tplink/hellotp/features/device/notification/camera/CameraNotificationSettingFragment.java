package com.tplink.hellotp.features.device.notification.camera;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import be.b;
import com.tplink.hellotp.features.device.notification.DeviceNotificationSettingType;
import com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment;
import com.tplink.hellotp.ui.SilentSwitch;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.notifications.model.NotificationSetting;
import de.a;
import gh.b;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CameraNotificationSettingFragment<V, P extends a<V>> extends AbstractDeviceNotificationSettingFragment<V, P> {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private NotificationSetting f15379b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private gh.a f15380i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected Set<String> f15381p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private View f15382p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private SilentSwitch f15383v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private com.tplink.hellotp.features.kasacare.featurechecker.a f15384x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    jh.a f15385y1;

    private boolean Xf() {
        com.tplink.hellotp.features.kasacare.featurechecker.a aVar = this.f15384x1;
        if (aVar == null) {
            return false;
        }
        return aVar.c(this.B, "kasacare.v3.features.video-summary.v1");
    }

    private void bg() {
        this.f15384x1 = (com.tplink.hellotp.features.kasacare.featurechecker.a) this.f21517a.h().get(com.tplink.hellotp.features.kasacare.featurechecker.a.class);
    }

    public static CameraNotificationSettingFragment cg(Bundle bundle) {
        CameraNotificationSettingFragment cameraNotificationSettingFragment = new CameraNotificationSettingFragment();
        cameraNotificationSettingFragment.setArguments(bundle);
        return cameraNotificationSettingFragment;
    }

    private void dg() {
        be.a aVarW = be.a.a().u(Boolean.valueOf(this.f15380i1.f())).t(this.B).w(this.f15379b1);
        DeviceNotificationSettingType deviceNotificationSettingType = DeviceNotificationSettingType.VIDEO_SUMMARY;
        NotificationSetting notificationSettingJ = aVarW.j(deviceNotificationSettingType);
        this.f15381p0.add(ag(deviceNotificationSettingType, null));
        getPresenter().p0(notificationSettingJ);
    }

    private void lg(NotificationSetting notificationSetting) {
        if (this.f15382p1.getParent() instanceof View) {
            ((View) this.f15382p1.getParent()).setVisibility(Xf() ? 0 : 8);
        }
        this.f15380i1.t(b.r(notificationSetting) ? Utils.O(notificationSetting.getEnabled(), true) : true, true);
    }

    @Override // com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment, ge.b
    public void Pe(NotificationSetting notificationSetting) {
        DeviceNotificationSettingType deviceNotificationSettingTypeD = b.d(notificationSetting);
        if (deviceNotificationSettingTypeD != null) {
            this.f15381p0.remove(ag(deviceNotificationSettingTypeD, notificationSetting.getEvent().getNames()));
        }
        if (this.f15381p0.size() == 0) {
            g(false);
            re();
        }
    }

    @Override // com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Wf, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public P i1() {
        return new de.b(zd0.a.s(getActivity()), (com.tplink.hellotp.features.notification.a) this.f21517a.h().get(com.tplink.hellotp.features.notification.a.class));
    }

    @Override // com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment, on.b
    public void X() {
        super.X();
        lg(this.f15379b1);
    }

    @Override // com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment, ge.b
    public void Zd(NotificationSetting notificationSetting) {
        if (b.r(notificationSetting)) {
            this.f15379b1 = notificationSetting;
            lg(notificationSetting);
        } else if (b.o(notificationSetting)) {
            super.Zd(notificationSetting);
        }
    }

    protected String ag(DeviceNotificationSettingType deviceNotificationSettingType, @Nullable List<String> list) {
        if (!DeviceNotificationSettingType.INTELLIGENCE_DETECTION.equals(deviceNotificationSettingType) || list == null || list.isEmpty()) {
            return deviceNotificationSettingType.getValue();
        }
        return deviceNotificationSettingType.getValue() + "_" + TextUtils.join("_", list);
    }

    @Override // com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment
    protected boolean ff() {
        if (!super.ff()) {
            return false;
        }
        this.f15381p0.add(ag(DeviceNotificationSettingType.MAIN, null));
        if (!Xf()) {
            return true;
        }
        dg();
        return true;
    }

    @Override // com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment, ge.b
    public void kf(boolean z11) {
        super.kf(z11);
        this.f15380i1.t(z11, true);
        this.f15383v1.setEnabled(z11);
    }

    @Override // com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment
    protected be.a ne() {
        be.a aVarNe = super.ne();
        if (aVarNe == null) {
            return null;
        }
        aVarNe.u(Boolean.valueOf(this.f15360q.f()));
        return aVarNe;
    }

    @Override // com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f15381p0 = Collections.newSetFromMap(new ConcurrentHashMap());
    }

    @Override // com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        View viewFindViewById = view.findViewById(i.view_enable_video_summary_notifications);
        this.f15382p1 = viewFindViewById;
        this.f15383v1 = (SilentSwitch) viewFindViewById.findViewById(i.switch_view);
        gh.a aVar = new gh.a(this.f15382p1);
        this.f15380i1 = aVar;
        aVar.a(new b.C0502b().o(getString(p.app_wide_notification_settings_video_summary)).n());
        bg();
        this.f15385y1 = (jh.a) this.f21517a.h().get(jh.a.class);
        super.onViewCreated(view, bundle);
        this.f15360q.h(getString(p.kc_obd_activity_notifications_title));
    }

    @Override // com.tplink.hellotp.features.device.notification.base.AbstractDeviceNotificationSettingFragment
    protected int xe() {
        return j.fragment_camera_notification_settings;
    }
}
