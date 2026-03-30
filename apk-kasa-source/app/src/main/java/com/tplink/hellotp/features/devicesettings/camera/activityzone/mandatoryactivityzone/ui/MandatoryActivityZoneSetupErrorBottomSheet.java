package com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.KeyEventDispatcher;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.ui.MandatoryActivityZoneSetupErrorBottomSheet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.p;
import xk.a;
import xk.b;

/* JADX INFO: compiled from: MandatoryActivityZoneSetupErrorBottomSheet.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J&\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/ui/MandatoryActivityZoneSetupErrorBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/content/Context;", "context", "Lpf0/j;", "onAttach", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/b;", "a", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/b;", "activityDelegate", "<init>", "()V", "c", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MandatoryActivityZoneSetupErrorBottomSheet extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f16046d = MandatoryActivityZoneSetupErrorBottomSheet.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b activityDelegate;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f16048b = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.ui.MandatoryActivityZoneSetupErrorBottomSheet$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MandatoryActivityZoneSetupErrorBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0003\u001a\u00020\u0002R\u001f\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/ui/MandatoryActivityZoneSetupErrorBottomSheet$a;", "", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/ui/MandatoryActivityZoneSetupErrorBottomSheet;", "b", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return MandatoryActivityZoneSetupErrorBottomSheet.f16046d;
        }

        public final MandatoryActivityZoneSetupErrorBottomSheet b() {
            return new MandatoryActivityZoneSetupErrorBottomSheet();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rc(MandatoryActivityZoneSetupErrorBottomSheet this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Tc(MandatoryActivityZoneSetupErrorBottomSheet this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
        b bVar = this$0.activityDelegate;
        if (bVar != null) {
            bVar.L7();
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f16048b.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        if (getActivity() instanceof b) {
            KeyEventDispatcher.Component activity = getActivity();
            j.f(activity, "null cannot be cast to non-null type com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneActivityDelegate");
            this.activityDelegate = (b) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.dialog_common_bottom_sheet_template, container, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        new a(view).d(new b.C0802b().f0(getString(p.alert_lost_connection_title)).c0(getString(p.mandatory_activity_zone_lost_connection_desc)).V(getString(p.button_try_again)).T(new View.OnClickListener() { // from class: df.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MandatoryActivityZoneSetupErrorBottomSheet.Rc(this.f74698a, view2);
            }
        }).b0(getString(p.button_setup_later)).Z(new View.OnClickListener() { // from class: df.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MandatoryActivityZoneSetupErrorBottomSheet.Tc(this.f74699a, view2);
            }
        }).E());
    }
}
