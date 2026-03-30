package com.tplink.iot.view.smart.actionsetup.conditionterminal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.KeyEventDispatcher;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import xk.b;

/* JADX INFO: compiled from: MapLocationPermissionFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0002J&\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/MapLocationPermissionFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Lpf0/j;", "cd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Lxk/a;", "c", "Lxk/a;", "viewDelegate", "Landroid/view/View$OnClickListener;", "d", "Landroid/view/View$OnClickListener;", "enableButtonClickListener", "e", "backButtonClickListener", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MapLocationPermissionFragment extends BaseFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f57303i = MapLocationPermissionFragment.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private xk.a viewDelegate;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f57307f = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener enableButtonClickListener = new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.q
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MapLocationPermissionFragment.Zc(this.f57361a, view);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final View.OnClickListener backButtonClickListener = new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.r
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MapLocationPermissionFragment.Yc(this.f57362a, view);
        }
    };

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.conditionterminal.MapLocationPermissionFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MapLocationPermissionFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0003\u001a\u00020\u0002R\u001f\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/MapLocationPermissionFragment$a;", "", "Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/MapLocationPermissionFragment;", "b", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "ENABLE_LOCATION_SVG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return MapLocationPermissionFragment.f57303i;
        }

        public final MapLocationPermissionFragment b() {
            return new MapLocationPermissionFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yc(MapLocationPermissionFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KeyEventDispatcher.Component activity = this$0.getActivity();
        kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.view.smart.actionsetup.conditionterminal.ChooseLocationActivityDelegate");
        ((d) activity).onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zc(MapLocationPermissionFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.cd();
    }

    private final void cd() {
        KeyEventDispatcher.Component activity = getActivity();
        kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.view.smart.actionsetup.conditionterminal.ChooseLocationActivityDelegate");
        ((d) activity).cd();
    }

    public void _$_clearFindViewByIdCache() {
        this.f57307f.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_common_page_with_svg_template_menu, container, false);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        this.viewDelegate = new xk.a(view);
        xk.a aVar = null;
        xk.b bVarE = new b.C0802b().f0(getString(R.string.wifi_setup_enable_location_title)).c0(getString(R.string.geofencing_location_enable_subtitle)).W("svg/softap/geofencing_location.svg").V(getString(R.string.common_ok)).T(this.enableButtonClickListener).L(null).S(2131232495).R(this.backButtonClickListener).P(null).E();
        kotlin.jvm.internal.j.g(bVarE, "Builder()\n              …\n                .build()");
        xk.a aVar2 = this.viewDelegate;
        if (aVar2 == null) {
            kotlin.jvm.internal.j.y("viewDelegate");
        } else {
            aVar = aVar2;
        }
        aVar.d(bVarE);
    }
}
