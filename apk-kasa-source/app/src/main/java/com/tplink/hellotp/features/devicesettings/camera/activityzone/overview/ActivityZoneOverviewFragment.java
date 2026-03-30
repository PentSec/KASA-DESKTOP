package com.tplink.hellotp.features.devicesettings.camera.activityzone.overview;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.KCActivityZoneSettingActivity;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewComponentView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.p;
import x7.i;

/* JADX INFO: compiled from: ActivityZoneOverviewFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001+B\u0007¢\u0006\u0004\b(\u0010)J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u001a\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017H\u0016R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010$\u001a\u0004\u0018\u00010\u001e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006,"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewComponentView$a;", "Lpf0/j;", "yd", "Ed", "Dd", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "onDestroyView", "view", "onViewCreated", "onResume", "", "presetIndex", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "shouldLoad", "g", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewComponentView;", "f", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewComponentView;", "overviewComponentView", "Lcom/tplinkra/iot/devices/DeviceContext;", "Lcom/tplinkra/iot/devices/DeviceContext;", "Ad", "()Lcom/tplinkra/iot/devices/DeviceContext;", "Cd", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "deviceContext", "i", "Ljava/lang/Integer;", "detectionType", "<init>", "()V", "o", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class ActivityZoneOverviewFragment extends TPFragment implements ActivityZoneOverviewComponentView.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f16078p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f16079q;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ActivityZoneOverviewComponentView overviewComponentView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Integer detectionType;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f16083k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ActivityZoneOverviewFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "detectionType", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewFragment;", "c", "(Lcom/tplinkra/iot/devices/DeviceContext;Ljava/lang/Integer;)Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewFragment;", "", "TAG", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "EXTRA_KEY_DEVICE_ID", "a", "EXTRA_DETECTION_TYPE", "TAG_LOADING_DIALOG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return ActivityZoneOverviewFragment.f16079q;
        }

        public final String b() {
            return ActivityZoneOverviewFragment.f16078p;
        }

        public final ActivityZoneOverviewFragment c(DeviceContext deviceContext, Integer detectionType) {
            j.h(deviceContext, "deviceContext");
            ActivityZoneOverviewFragment activityZoneOverviewFragment = new ActivityZoneOverviewFragment();
            Bundle bundle = new Bundle();
            bundle.putString(a(), deviceContext.getDeviceId());
            if (detectionType != null) {
                bundle.putInt("EXTRA_DETECTION_TYPE", detectionType.intValue());
            }
            activityZoneOverviewFragment.setArguments(bundle);
            return activityZoneOverviewFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = ActivityZoneOverviewFragment.class.getSimpleName();
        j.g(simpleName, "ActivityZoneOverviewFrag…nt::class.java.simpleName");
        f16078p = simpleName;
        f16079q = simpleName + "+.EXTRA_KEY_DEVICE_ID";
    }

    private final void Dd() {
        ActivityZoneOverviewComponentView activityZoneOverviewComponentView = this.overviewComponentView;
        if (activityZoneOverviewComponentView == null) {
            j.y("overviewComponentView");
            activityZoneOverviewComponentView = null;
        }
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_activity_zone_settings_end").c("total_zones", activityZoneOverviewComponentView.getTotalNumberOfZones()).g(AnalyticsUtil.a(this.deviceContext)).h());
    }

    private final void Ed() {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_activity_zone_settings_begin").g(AnalyticsUtil.a(this.deviceContext)).h());
    }

    private final void yd() {
        String string;
        AppManager appManagerC;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString(f16079q)) != null && !TextUtils.isEmpty(string)) {
            i iVarU = i.u();
            this.deviceContext = (iVarU == null || (appManagerC = iVarU.c()) == null) ? null : appManagerC.z(string);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            this.detectionType = Integer.valueOf(arguments2.getInt("EXTRA_DETECTION_TYPE"));
        }
    }

    public void A(int i11) {
        Integer num = this.detectionType;
        if (num == null) {
            KCActivityZoneSettingActivity.Ih(getActivity(), this.deviceContext, i11, -1);
        } else {
            KCActivityZoneSettingActivity.Ih(getActivity(), this.deviceContext, i11, num.intValue());
        }
    }

    /* JADX INFO: renamed from: Ad, reason: from getter */
    protected final DeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    protected final void Cd(DeviceContext deviceContext) {
        this.deviceContext = deviceContext;
    }

    public void _$_clearFindViewByIdCache() {
        this.f16083k.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f16083k;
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

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewComponentView.a
    public void g(boolean z11) {
        if (z11) {
            ln.b.d((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG", true);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), "TAG_LOADING_DIALOG");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        yd();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        Ed();
        return inflater.inflate(u7.j.fragment_activity_zone_overview, container, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Dd();
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            ActivityZoneOverviewComponentView activityZoneOverviewComponentView = this.overviewComponentView;
            if (activityZoneOverviewComponentView == null) {
                j.y("overviewComponentView");
                activityZoneOverviewComponentView = null;
            }
            activityZoneOverviewComponentView.E(deviceContext, this.detectionType);
            g(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        View view_$_findCachedViewById = _$_findCachedViewById(u7.i.layout_overview_component);
        j.f(view_$_findCachedViewById, "null cannot be cast to non-null type com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewComponentView");
        ActivityZoneOverviewComponentView activityZoneOverviewComponentView = (ActivityZoneOverviewComponentView) view_$_findCachedViewById;
        this.overviewComponentView = activityZoneOverviewComponentView;
        if (activityZoneOverviewComponentView == null) {
            j.y("overviewComponentView");
            activityZoneOverviewComponentView = null;
        }
        activityZoneOverviewComponentView.setActivityZoneOverviewListener(this);
        TextViewPlus textViewPlus = (TextViewPlus) view.findViewById(u7.i.activity_zones_note);
        if (textViewPlus != null) {
            if (td0.b.W(this.deviceContext)) {
                textViewPlus.setVisibility(8);
                return;
            }
            textViewPlus.setVisibility(0);
            Integer num = this.detectionType;
            if (num != null && num.intValue() == 1) {
                textViewPlus.setText(getString(p.activity_zone_apply_to_person_detection_title_note));
            } else {
                textViewPlus.setText(getString(p.activity_zone_apply_to_motion_detection_title_note));
            }
        }
    }
}
