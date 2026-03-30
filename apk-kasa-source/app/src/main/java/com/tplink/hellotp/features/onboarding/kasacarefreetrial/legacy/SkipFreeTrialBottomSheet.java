package com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.SkipFreeTrialBottomSheet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: SkipFreeTrialBottomSheet.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\n\rB\u0007¢\u0006\u0004\b\u0013\u0010\u0014J&\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u0016\u0010\f\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/SkipFreeTrialBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "a", "Landroid/view/View;", "getFreeTrialView", "b", "skipFreeTrialView", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/SkipFreeTrialBottomSheet$b;", "c", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/SkipFreeTrialBottomSheet$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "()V", "e", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SkipFreeTrialBottomSheet extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f19100f = SkipFreeTrialBottomSheet.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private View getFreeTrialView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private View skipFreeTrialView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private b listener;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f19104d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.SkipFreeTrialBottomSheet$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SkipFreeTrialBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001f\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/SkipFreeTrialBottomSheet$a;", "", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/SkipFreeTrialBottomSheet$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/SkipFreeTrialBottomSheet;", "b", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return SkipFreeTrialBottomSheet.f19100f;
        }

        public final SkipFreeTrialBottomSheet b(b listener) {
            j.h(listener, "listener");
            SkipFreeTrialBottomSheet skipFreeTrialBottomSheet = new SkipFreeTrialBottomSheet();
            skipFreeTrialBottomSheet.listener = listener;
            return skipFreeTrialBottomSheet;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SkipFreeTrialBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/SkipFreeTrialBottomSheet$b;", "", "Lpf0/j;", "c", "d", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void c();

        void d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Tc(SkipFreeTrialBottomSheet this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.d();
        }
        this$0.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uc(SkipFreeTrialBottomSheet this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.c();
        }
        this$0.dismiss();
    }

    public void _$_clearFindViewByIdCache() {
        this.f19104d.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        View viewInflate = inflater.inflate(u7.j.bottom_sheet_skip_free_trial, container, false);
        View viewFindViewById = viewInflate.findViewById(i.get_free_trial);
        j.g(viewFindViewById, "view.findViewById(R.id.get_free_trial)");
        this.getFreeTrialView = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(i.skip_free_trial);
        j.g(viewFindViewById2, "view.findViewById(R.id.skip_free_trial)");
        this.skipFreeTrialView = viewFindViewById2;
        View view = this.getFreeTrialView;
        View view2 = null;
        if (view == null) {
            j.y("getFreeTrialView");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: sj.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                SkipFreeTrialBottomSheet.Tc(this.f89069a, view3);
            }
        });
        View view3 = this.skipFreeTrialView;
        if (view3 == null) {
            j.y("skipFreeTrialView");
        } else {
            view2 = view3;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: sj.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                SkipFreeTrialBottomSheet.Uc(this.f89070a, view4);
            }
        });
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
