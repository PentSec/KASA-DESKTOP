package vl;

import android.app.Activity;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.dialog.appstyle.AppStyleDialogFragment;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import u7.h;
import u7.j;
import u7.p;

/* JADX INFO: compiled from: CreateRequirementsPrompt.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AppManager f91627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.tplink.hellotp.features.scene.d f91628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AppStyleDialogFragment f91629c;

    /* JADX INFO: compiled from: CreateRequirementsPrompt.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f91630a;

        static {
            int[] iArr = new int[RouterRuleType.values().length];
            f91630a = iArr;
            try {
                iArr[RouterRuleType.SCENE_RULE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f91630a[RouterRuleType.CONTROL_LIGHTING_RULE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f91630a[RouterRuleType.MOTION_SENSING_WITH_CAMERA_RULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f91630a[RouterRuleType.TIMER_RULE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f91630a[RouterRuleType.NOTIFICATION_RULE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public c(AppManager appManager, com.tplink.hellotp.features.scene.d dVar) {
        this.f91627a = appManager;
        this.f91628b = dVar;
    }

    private boolean a() {
        new ArrayList().add(DeviceRegistry.IOT_CAMERA);
        return !this.f91627a.A(r0).isEmpty();
    }

    private boolean c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK);
        arrayList.add(DeviceRegistry.IOT_CAMERA);
        return !this.f91627a.A(arrayList).isEmpty();
    }

    private boolean d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK);
        return !this.f91627a.A(arrayList).isEmpty();
    }

    private AppStyleDialogFragment e(Resources resources, RouterRuleType routerRuleType) {
        com.tplink.hellotp.ui.dialog.appstyle.a aVarE = new com.tplink.hellotp.ui.dialog.appstyle.a().f(j.dialog_app_style_larger_image).e(h.graphic_robot_wifi);
        int i11 = a.f91630a[routerRuleType.ordinal()];
        if (i11 == 1) {
            aVarE.c(resources.getString(p.smart_action_no_scenes_alert_title)).h(resources.getString(p.smart_action_no_scenes_alert_content));
        } else if (i11 != 2) {
            if (i11 != 3) {
                if (i11 == 4) {
                    aVarE.c(resources.getString(p.smart_action_no_devices_alert_title)).h(resources.getString(p.smart_action_no_devices_alert_content));
                } else if (i11 == 5) {
                }
                aVarE.c(resources.getString(p.smart_action_no_sensors_alert_title)).h(resources.getString(p.notification_no_device_message));
            } else if (!a()) {
                aVarE.c(resources.getString(p.smart_action_no_cameras_alert_title)).h(resources.getString(p.smart_action_no_cameras_alert_content));
            } else if (!b()) {
                aVarE.c(resources.getString(p.smart_action_no_devices_alert_title)).h(resources.getString(p.smart_action_no_devices_alert_content));
            }
        } else if (!d()) {
            aVarE.c(resources.getString(p.smart_action_no_sensors_alert_title)).h(resources.getString(p.smart_action_no_sensors_alert_content));
        } else if (!b()) {
            aVarE.c(resources.getString(p.smart_action_no_devices_alert_title)).h(resources.getString(p.smart_action_no_devices_alert_content));
        }
        return AppStyleDialogFragment.Tc(aVarE.a());
    }

    protected boolean b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("IOT.SMARTPLUGSWITCH");
        arrayList.add("IOT.SMARTBULB");
        arrayList.add("IOT.RANGEEXTENDER.SMARTPLUG");
        return !this.f91627a.A(arrayList).isEmpty();
    }

    public boolean f(RouterRuleType routerRuleType) {
        int i11 = a.f91630a[routerRuleType.ordinal()];
        if (i11 == 1) {
            return this.f91628b.e() == null || this.f91628b.e().isEmpty();
        }
        if (i11 == 2) {
            return (d() && b()) ? false : true;
        }
        if (i11 == 3) {
            return (a() && b()) ? false : true;
        }
        if (i11 == 4) {
            return !b();
        }
        if (i11 != 5) {
            return false;
        }
        return !c();
    }

    public void g(Activity activity, RouterRuleType routerRuleType) {
        AppStyleDialogFragment appStyleDialogFragmentE = e(activity.getResources(), routerRuleType);
        this.f91629c = appStyleDialogFragmentE;
        if (appStyleDialogFragmentE == null || appStyleDialogFragmentE.isVisible()) {
            return;
        }
        this.f91629c.kd((AppCompatActivity) activity);
    }
}
