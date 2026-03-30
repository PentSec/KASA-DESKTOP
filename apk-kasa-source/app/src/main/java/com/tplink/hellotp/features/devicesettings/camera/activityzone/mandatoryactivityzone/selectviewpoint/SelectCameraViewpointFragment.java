package com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.selectviewpoint;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.KeyEventDispatcher;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.reviewactivityzone.ReviewActivityZoneFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.selectviewpoint.SelectCameraViewpointFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewFragment;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: SelectCameraViewpointFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/selectviewpoint/SelectCameraViewpointFragment;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/overview/ActivityZoneOverviewFragment;", "Lpf0/j;", "yd", "Landroid/content/Context;", "context", "onAttach", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "view", "onViewCreated", "", "presetIndex", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/b;", "r", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/b;", "activityDelegate", "<init>", "()V", "v", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SelectCameraViewpointFragment extends ActivityZoneOverviewFragment {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f16031w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f16032x;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private b activityDelegate;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f16034s = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.selectviewpoint.SelectCameraViewpointFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SelectCameraViewpointFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001f\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/selectviewpoint/SelectCameraViewpointFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/selectviewpoint/SelectCameraViewpointFragment;", "b", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return SelectCameraViewpointFragment.f16031w;
        }

        public final SelectCameraViewpointFragment b(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            Bundle bundle = new Bundle();
            bundle.putString(ActivityZoneOverviewFragment.INSTANCE.a(), deviceContext.getDeviceId());
            SelectCameraViewpointFragment selectCameraViewpointFragment = new SelectCameraViewpointFragment();
            selectCameraViewpointFragment.setArguments(bundle);
            return selectCameraViewpointFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = SelectCameraViewpointFragment.class.getSimpleName();
        f16031w = simpleName;
        f16032x = simpleName + "_EXTRA_DEVICE_ID";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(SelectCameraViewpointFragment this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.activityDelegate;
        if (bVar != null) {
            bVar.n4();
        }
    }

    private final void yd() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(ActivityZoneOverviewFragment.INSTANCE.a())) == null || TextUtils.isEmpty(string)) {
            return;
        }
        Cd(this.f21517a.c().z(string));
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewFragment, com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewComponentView.a
    public void A(int i11) {
        b bVar;
        DeviceContext deviceContext = getDeviceContext();
        if (deviceContext == null || (bVar = this.activityDelegate) == null) {
            return;
        }
        ReviewActivityZoneFragment.Companion companion = ReviewActivityZoneFragment.INSTANCE;
        bVar.L2(companion.d(deviceContext, Integer.valueOf(i11)), companion.c());
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewFragment
    public void _$_clearFindViewByIdCache() {
        this.f16034s.clear();
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewFragment
    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f16034s;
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

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        if (getActivity() instanceof b) {
            KeyEventDispatcher.Component activity = getActivity();
            this.activityDelegate = activity instanceof b ? (b) activity : null;
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        yd();
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.overview.ActivityZoneOverviewFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        int i11 = i.image_nav_icon;
        ((ImageView) _$_findCachedViewById(i11)).setImageResource(h.ic_close_cross);
        ((TextViewPlus) _$_findCachedViewById(i.text_title)).setText(getString(p.kc_activity_zone_setting));
        ((TextViewPlus) _$_findCachedViewById(i.activity_zone_overview_text)).setText(getString(p.mandatory_activity_zone_select_viewpoint_desc));
        ((ImageView) _$_findCachedViewById(i11)).setOnClickListener(new View.OnClickListener() { // from class: bf.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SelectCameraViewpointFragment.Ld(this.f1255a, view2);
            }
        });
    }
}
