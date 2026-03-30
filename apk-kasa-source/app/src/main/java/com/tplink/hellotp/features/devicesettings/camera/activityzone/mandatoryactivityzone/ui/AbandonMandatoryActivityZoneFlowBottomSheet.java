package com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.KeyEventDispatcher;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.b;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.ui.AbandonMandatoryActivityZoneFlowBottomSheet;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.tpanalytics.a;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.p;
import x7.i;
import xk.b;

/* JADX INFO: compiled from: AbandonMandatoryActivityZoneFlowBottomSheet.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J&\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u001a\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/ui/AbandonMandatoryActivityZoneFlowBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lcom/tplinkra/iot/devices/DeviceContext;", "Tc", "Landroid/content/Context;", "context", "Lpf0/j;", "onAttach", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/b;", "a", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/b;", "activityDelegate", "", "b", "Z", "isSetupAbandoned", "<init>", "()V", "d", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AbandonMandatoryActivityZoneFlowBottomSheet extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f16040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f16041f;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b activityDelegate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isSetupAbandoned;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f16044c = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.ui.AbandonMandatoryActivityZoneFlowBottomSheet$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AbandonMandatoryActivityZoneFlowBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001f\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/ui/AbandonMandatoryActivityZoneFlowBottomSheet$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/ui/AbandonMandatoryActivityZoneFlowBottomSheet;", "c", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "EXTRA_DEVICE_ID", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return AbandonMandatoryActivityZoneFlowBottomSheet.f16041f;
        }

        public final String b() {
            return AbandonMandatoryActivityZoneFlowBottomSheet.f16040e;
        }

        public final AbandonMandatoryActivityZoneFlowBottomSheet c(DeviceContext deviceContext) {
            j.h(deviceContext, "deviceContext");
            Bundle bundle = new Bundle();
            bundle.putString(a(), deviceContext.getDeviceId());
            AbandonMandatoryActivityZoneFlowBottomSheet abandonMandatoryActivityZoneFlowBottomSheet = new AbandonMandatoryActivityZoneFlowBottomSheet();
            abandonMandatoryActivityZoneFlowBottomSheet.setArguments(bundle);
            return abandonMandatoryActivityZoneFlowBottomSheet;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = AbandonMandatoryActivityZoneFlowBottomSheet.class.getSimpleName();
        f16040e = simpleName;
        f16041f = simpleName + "_EXTRA_DEVICE_ID";
    }

    private final DeviceContext Tc() {
        i iVarU;
        AppManager appManagerC;
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(f16041f) : null;
        if (TextUtils.isEmpty(string) || (iVarU = i.u()) == null || (appManagerC = iVarU.c()) == null) {
            return null;
        }
        return appManagerC.z(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uc(AbandonMandatoryActivityZoneFlowBottomSheet this$0, View view) {
        j.h(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vc(AbandonMandatoryActivityZoneFlowBottomSheet this$0, View view) {
        j.h(this$0, "this$0");
        this$0.isSetupAbandoned = true;
        this$0.dismiss();
        b bVar = this$0.activityDelegate;
        if (bVar != null) {
            bVar.L7();
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f16044c.clear();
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

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        j.h(dialog, "dialog");
        super.onDismiss(dialog);
        a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_abandon_mandatory_activity_zone_setup").f("is_abandoned", this.isSetupAbandoned).g(AnalyticsUtil.a(Tc())).h());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        new xk.a(view).d(new b.C0802b().f0(getString(p.mandatory_activity_zone_abandon_title)).c0(getString(p.mandatory_activity_zone_abandon_desc)).V(getString(p.button_continue)).T(new View.OnClickListener() { // from class: df.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbandonMandatoryActivityZoneFlowBottomSheet.Uc(this.f74696a, view2);
            }
        }).b0(getString(p.button_setup_later)).Z(new View.OnClickListener() { // from class: df.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbandonMandatoryActivityZoneFlowBottomSheet.Vc(this.f74697a, view2);
            }
        }).E());
    }
}
