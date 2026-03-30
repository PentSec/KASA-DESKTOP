package wd;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;
import com.tplink.hellotp.features.scene.SceneImageResolver;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.devicegroups.model.DeviceGroup;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.scenes.impl.IOTScene;
import u7.h;
import u7.p;

/* JADX INFO: compiled from: DevicePickerListViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f92065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Drawable f92066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f92067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f92068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceContext f92069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Long f92070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f92071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f92072h;

    /* JADX INFO: renamed from: wd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DevicePickerListViewModel.java */
    static /* synthetic */ class C0784a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f92073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f92074b;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f92074b = iArr;
            try {
                iArr[DeviceType.IP_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92074b[DeviceType.MOTION_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92074b[DeviceType.DOOR_LOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f92074b[DeviceType.CONTACT_SENSOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[RuleBuildingType.values().length];
            f92073a = iArr2;
            try {
                iArr2[RuleBuildingType.RULE_BUILDING_STEP_SWITCH_DEVICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f92073a[RuleBuildingType.RULE_BUILDING_STEP_DEVICE_OR_GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static a a(DeviceContext deviceContext, DeviceImageResolver deviceImageResolver) {
        a aVar = new a();
        aVar.p(deviceContext.getDeviceAlias());
        aVar.r(deviceImageResolver.a(deviceContext));
        aVar.w(j(deviceContext));
        aVar.q(deviceContext);
        return aVar;
    }

    public static a b(DeviceGroup deviceGroup, Context context) {
        a aVar = new a();
        aVar.p(deviceGroup.getAlias());
        aVar.r(ContextCompat.getDrawable(context, h.ic_groups_icon));
        aVar.w(p.text_turns_on_off);
        aVar.t(deviceGroup.getId());
        return aVar;
    }

    public static a c(DeviceContext deviceContext, DeviceImageResolver deviceImageResolver) {
        a aVar = new a();
        aVar.p(deviceContext.getDeviceAlias());
        aVar.r(deviceImageResolver.a(deviceContext));
        aVar.w(l(deviceContext));
        aVar.q(deviceContext);
        return aVar;
    }

    public static a d(IOTScene iOTScene, Context context) {
        a aVar = new a();
        aVar.p(iOTScene.getAlias());
        aVar.r(ContextCompat.getDrawable(context, SceneImageResolver.a(iOTScene.getImageUrl())));
        aVar.s(iOTScene.getControls().size());
        aVar.u(iOTScene.getId());
        return aVar;
    }

    private static int j(DeviceContext deviceContext) {
        int i11 = C0784a.f92074b[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? p.device_on : p.notification_contact_states_multi_lines : p.notification_lock_states_multi_lines : p.notification_motion_states : p.notification_camera_states_multi_lines;
    }

    private static int l(DeviceContext deviceContext) {
        int i11 = C0784a.f92074b[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
        return (i11 == 1 || i11 == 2) ? p.sensor_state_motion : (i11 == 3 || i11 == 4) ? p.sensor_state_open : p.device_on;
    }

    public static int m(DeviceContext deviceContext, @Nullable RuleBuildingType ruleBuildingType) {
        int i11;
        return (ruleBuildingType == null || !((i11 = C0784a.f92073a[ruleBuildingType.ordinal()]) == 1 || i11 == 2)) ? l(deviceContext) : p.text_turns_on_off;
    }

    public String e() {
        return this.f92067c;
    }

    public DeviceContext f() {
        return this.f92069e;
    }

    public Drawable g() {
        return this.f92066b;
    }

    public int h() {
        return this.f92071g;
    }

    public String i() {
        return this.f92072h;
    }

    public Long k() {
        return this.f92070f;
    }

    public int n() {
        return this.f92068d;
    }

    public boolean o() {
        return this.f92065a;
    }

    public void p(String str) {
        this.f92067c = str;
    }

    public void q(DeviceContext deviceContext) {
        this.f92069e = deviceContext;
    }

    public void r(Drawable drawable) {
        this.f92066b = drawable;
    }

    public void s(int i11) {
        this.f92071g = i11;
    }

    public void t(String str) {
        this.f92072h = str;
    }

    public void u(Long l11) {
        this.f92070f = l11;
    }

    public void v(boolean z11) {
        this.f92065a = z11;
    }

    public void w(int i11) {
        this.f92068d = i11;
    }
}
