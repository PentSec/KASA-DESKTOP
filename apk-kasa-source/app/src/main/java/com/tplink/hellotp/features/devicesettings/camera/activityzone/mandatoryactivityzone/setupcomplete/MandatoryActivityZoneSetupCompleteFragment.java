package com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.setupcomplete;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.setupcomplete.MandatoryActivityZoneSetupCompleteFragment;
import com.tplink.hellotp.fragment.TPFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.p;
import xk.a;
import xk.b;

/* JADX INFO: compiled from: MandatoryActivityZoneSetupCompleteFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J&\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/setupcomplete/MandatoryActivityZoneSetupCompleteFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "", "Ad", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "Lpf0/j;", "onViewCreated", "<init>", "()V", "g", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MandatoryActivityZoneSetupCompleteFragment extends TPFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f16036i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f16037k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f16038f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.setupcomplete.MandatoryActivityZoneSetupCompleteFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MandatoryActivityZoneSetupCompleteFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001f\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/setupcomplete/MandatoryActivityZoneSetupCompleteFragment$a;", "", "", "deviceId", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/setupcomplete/MandatoryActivityZoneSetupCompleteFragment;", "c", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "EXTRA_DEVICE_ID", "a", "ACTIVITY_ZONE_SETUP_COMPLETE", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return MandatoryActivityZoneSetupCompleteFragment.f16037k;
        }

        public final String b() {
            return MandatoryActivityZoneSetupCompleteFragment.f16036i;
        }

        public final MandatoryActivityZoneSetupCompleteFragment c(String deviceId) {
            j.h(deviceId, "deviceId");
            Bundle bundle = new Bundle();
            bundle.putString(a(), deviceId);
            MandatoryActivityZoneSetupCompleteFragment mandatoryActivityZoneSetupCompleteFragment = new MandatoryActivityZoneSetupCompleteFragment();
            mandatoryActivityZoneSetupCompleteFragment.setArguments(bundle);
            return mandatoryActivityZoneSetupCompleteFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = MandatoryActivityZoneSetupCompleteFragment.class.getSimpleName();
        f16036i = simpleName;
        f16037k = simpleName + "_EXTRA_DEVICE_ID";
    }

    private final String Ad() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString(f16037k);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(MandatoryActivityZoneSetupCompleteFragment this$0, View view) {
        j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f16038f.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_common_page_with_svg_full_bleed_button_template, container, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        new a(view).d(new b.C0802b().f0(getString(p.mandatory_activity_zone_all_set)).c0(getString(p.mandatory_activity_zone_all_set_desc)).W("svg/onboarding/mandatoryactivityzone/activity_zone_setup_complete.svg").V(getString(p.button_done)).T(new View.OnClickListener() { // from class: cf.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MandatoryActivityZoneSetupCompleteFragment.Cd(this.f1956a, view2);
            }
        }).E());
        com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f fVar = (com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f) this.f21517a.h().get(com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f.class);
        String strAd = Ad();
        if (strAd != null) {
            fVar.d(strAd, false);
        }
    }
}
