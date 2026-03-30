package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.KCActivityZoneSettingActivityV2;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingComponentView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.AppManager;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import x7.i;

/* JADX INFO: compiled from: ActivityZoneOverviewSettingFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J&\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001e¨\u0006$"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingComponentView$a;", "Lpf0/j;", "yd", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onResume", "", "presetIndex", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "shouldLoad", "g", "g2", "l5", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingComponentView;", "f", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingComponentView;", "overviewComponentView", "Lcom/tplinkra/iot/devices/DeviceContext;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "()V", "k", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ActivityZoneOverviewSettingFragment extends TPFragment implements ActivityZoneOverviewSettingComponentView.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f16156o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f16157p;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ActivityZoneOverviewSettingComponentView overviewComponentView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f16160i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ActivityZoneOverviewSettingFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/setting/ActivityZoneOverviewSettingFragment;", "c", "", "TAG", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "EXTRA_KEY_DEVICE_ID", "a", "TAG_LOADING_DIALOG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return ActivityZoneOverviewSettingFragment.f16157p;
        }

        public final String b() {
            return ActivityZoneOverviewSettingFragment.f16156o;
        }

        public final ActivityZoneOverviewSettingFragment c(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            ActivityZoneOverviewSettingFragment activityZoneOverviewSettingFragment = new ActivityZoneOverviewSettingFragment();
            Bundle bundle = new Bundle();
            bundle.putString(a(), deviceContext.getDeviceId());
            activityZoneOverviewSettingFragment.setArguments(bundle);
            return activityZoneOverviewSettingFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = ActivityZoneOverviewSettingFragment.class.getSimpleName();
        j.g(simpleName, "ActivityZoneOverviewSett…nt::class.java.simpleName");
        f16156o = simpleName;
        f16157p = simpleName + "+.EXTRA_KEY_DEVICE_ID";
    }

    private final void yd() {
        String string;
        AppManager appManagerC;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(f16157p)) == null || TextUtils.isEmpty(string)) {
            return;
        }
        i iVarU = i.u();
        this.deviceContext = (iVarU == null || (appManagerC = iVarU.c()) == null) ? null : appManagerC.z(string);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingComponentView.a
    public void A(int i11) {
        Boolean boolValueOf;
        FragmentActivity activity = getActivity();
        DeviceContext deviceContext = this.deviceContext;
        ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(u7.i.motion_color_des);
        Boolean boolValueOf2 = null;
        if (constraintLayout != null) {
            boolValueOf = Boolean.valueOf(constraintLayout.getVisibility() == 0);
        } else {
            boolValueOf = null;
        }
        boolean zD = org.apache.commons.lang.b.d(boolValueOf);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) _$_findCachedViewById(u7.i.person_color_des);
        if (constraintLayout2 != null) {
            boolValueOf2 = Boolean.valueOf(constraintLayout2.getVisibility() == 0);
        }
        KCActivityZoneSettingActivityV2.Oh(activity, deviceContext, i11, 0, false, zD, org.apache.commons.lang.b.d(boolValueOf2));
    }

    public void _$_clearFindViewByIdCache() {
        this.f16160i.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f16160i;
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

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingComponentView.a
    public void g(boolean z11) {
        if (z11) {
            ln.b.d((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG", true);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG");
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingComponentView.a
    public void g2() {
        ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(u7.i.motion_color_des);
        if (constraintLayout == null) {
            return;
        }
        constraintLayout.setVisibility(0);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingComponentView.a
    public void l5() {
        ConstraintLayout constraintLayout = (ConstraintLayout) _$_findCachedViewById(u7.i.person_color_des);
        if (constraintLayout == null) {
            return;
        }
        constraintLayout.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        yd();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_activity_zone_setting_overview, container, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            ActivityZoneOverviewSettingComponentView activityZoneOverviewSettingComponentView = this.overviewComponentView;
            if (activityZoneOverviewSettingComponentView == null) {
                j.y("overviewComponentView");
                activityZoneOverviewSettingComponentView = null;
            }
            activityZoneOverviewSettingComponentView.M(deviceContext);
            g(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(u7.i.layout_overview_component);
        j.f(view_$_findCachedViewById, "null cannot be cast to non-null type com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.setting.ActivityZoneOverviewSettingComponentView");
        ActivityZoneOverviewSettingComponentView activityZoneOverviewSettingComponentView = (ActivityZoneOverviewSettingComponentView) view_$_findCachedViewById;
        this.overviewComponentView = activityZoneOverviewSettingComponentView;
        if (activityZoneOverviewSettingComponentView == null) {
            j.y("overviewComponentView");
            activityZoneOverviewSettingComponentView = null;
        }
        activityZoneOverviewSettingComponentView.setActivityZoneOverviewListener(this);
        ActivityZoneOverviewSettingComponentView activityZoneOverviewSettingComponentView2 = this.overviewComponentView;
        if (activityZoneOverviewSettingComponentView2 == null) {
            j.y("overviewComponentView");
            activityZoneOverviewSettingComponentView2 = null;
        }
        FragmentActivity activity = getActivity();
        activityZoneOverviewSettingComponentView2.setFragmentManager(activity != null ? activity.getSupportFragmentManager() : null);
    }
}
