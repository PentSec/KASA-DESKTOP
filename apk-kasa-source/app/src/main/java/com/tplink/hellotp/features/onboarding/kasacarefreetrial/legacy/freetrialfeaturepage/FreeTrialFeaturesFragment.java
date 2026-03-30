package com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.freetrialfeaturepage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import com.tplink.hellotp.features.kasacare.h;
import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import com.tplink.hellotp.features.kasacare.planview.featurelistview.KasaCareFeatureListView;
import com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.freetrialfeaturepage.FreeTrialFeaturesFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplinkra.common.utils.Utils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: FreeTrialFeaturesFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 )2\u00020\u0001:\u0003*+,B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002J&\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006-"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/freetrialfeaturepage/FreeTrialFeaturesFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Lpf0/j;", "Ed", "Ad", "Ld", "", "Lcom/tplink/hellotp/data/kasacare/model/KasaCareFeature;", "Gd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/freetrialfeaturepage/FreeTrialFeaturesFragment$c;", "f", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/freetrialfeaturepage/FreeTrialFeaturesFragment$c;", "viewModel", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/freetrialfeaturepage/FreeTrialFeaturesFragment$b;", "g", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/freetrialfeaturepage/FreeTrialFeaturesFragment$b;", "getListener", "()Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/freetrialfeaturepage/FreeTrialFeaturesFragment$b;", "Od", "(Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/freetrialfeaturepage/FreeTrialFeaturesFragment$b;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/tplink/hellotp/features/kasacare/planview/featurelistview/KasaCareFeatureListView;", "i", "Lcom/tplink/hellotp/features/kasacare/planview/featurelistview/KasaCareFeatureListView;", "kasacareFeatureListView", "Lcom/tplink/hellotp/features/kasacare/h;", "k", "Lcom/tplink/hellotp/features/kasacare/h;", "kasaCareRepository", "<init>", "()V", "p", "a", "b", "c", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FreeTrialFeaturesFragment extends TPFragment {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f19106q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f19107r;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ViewModel viewModel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private b listener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private KasaCareFeatureListView kasacareFeatureListView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private h kasaCareRepository;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f19112o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.freetrialfeaturepage.FreeTrialFeaturesFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FreeTrialFeaturesFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/freetrialfeaturepage/FreeTrialFeaturesFragment$a;", "", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/freetrialfeaturepage/FreeTrialFeaturesFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/freetrialfeaturepage/FreeTrialFeaturesFragment$c;", "viewModel", "Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/freetrialfeaturepage/FreeTrialFeaturesFragment;", "a", "", "EXTRA_VIEW_MODEL", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final FreeTrialFeaturesFragment a(b listener, ViewModel viewModel) {
            j.h(listener, "listener");
            j.h(viewModel, "viewModel");
            FreeTrialFeaturesFragment freeTrialFeaturesFragment = new FreeTrialFeaturesFragment();
            freeTrialFeaturesFragment.Od(listener);
            Bundle bundle = new Bundle();
            bundle.putString(FreeTrialFeaturesFragment.f19107r, Utils.A0(viewModel));
            freeTrialFeaturesFragment.setArguments(bundle);
            return freeTrialFeaturesFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FreeTrialFeaturesFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/freetrialfeaturepage/FreeTrialFeaturesFragment$b;", "", "Lpf0/j;", "b", "O", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void O();

        void b();
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.kasacarefreetrial.legacy.freetrialfeaturepage.FreeTrialFeaturesFragment$c, reason: from toString */
    /* JADX INFO: compiled from: FreeTrialFeaturesFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/kasacarefreetrial/legacy/freetrialfeaturepage/FreeTrialFeaturesFragment$c;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "b", "primaryButtonText", "linkedButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class ViewModel {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String title;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String primaryButtonText;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final String linkedButtonText;

        public ViewModel(String title, String primaryButtonText, String linkedButtonText) {
            j.h(title, "title");
            j.h(primaryButtonText, "primaryButtonText");
            j.h(linkedButtonText, "linkedButtonText");
            this.title = title;
            this.primaryButtonText = primaryButtonText;
            this.linkedButtonText = linkedButtonText;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLinkedButtonText() {
            return this.linkedButtonText;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getPrimaryButtonText() {
            return this.primaryButtonText;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewModel)) {
                return false;
            }
            ViewModel viewModel = (ViewModel) other;
            return j.c(this.title, viewModel.title) && j.c(this.primaryButtonText, viewModel.primaryButtonText) && j.c(this.linkedButtonText, viewModel.linkedButtonText);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.primaryButtonText.hashCode()) * 31) + this.linkedButtonText.hashCode();
        }

        public String toString() {
            return "ViewModel(title=" + this.title + ", primaryButtonText=" + this.primaryButtonText + ", linkedButtonText=" + this.linkedButtonText + ')';
        }
    }

    static {
        String simpleName = FreeTrialFeaturesFragment.class.getSimpleName();
        f19106q = simpleName;
        f19107r = simpleName + "_EXTRA_VIEW_MODEL";
    }

    private final void Ad() {
        ViewModel viewModel = this.viewModel;
        if (viewModel != null) {
            ((TextViewPlus) _$_findCachedViewById(i.text_title)).setText(viewModel.getTitle());
            int i11 = i.button_primary;
            ((TextViewPlus) _$_findCachedViewById(i11)).setText(viewModel.getPrimaryButtonText());
            int i12 = i.button_link_text;
            ((TextViewPlus) _$_findCachedViewById(i12)).setText(viewModel.getLinkedButtonText());
            ((TextViewPlus) _$_findCachedViewById(i11)).setOnClickListener(new View.OnClickListener() { // from class: tj.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FreeTrialFeaturesFragment.Cd(this.f90142a, view);
                }
            });
            ((TextViewPlus) _$_findCachedViewById(i12)).setOnClickListener(new View.OnClickListener() { // from class: tj.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FreeTrialFeaturesFragment.Dd(this.f90143a, view);
                }
            });
        }
        Ld();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(FreeTrialFeaturesFragment this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(FreeTrialFeaturesFragment this$0, View view) {
        j.h(this$0, "this$0");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.O();
        }
    }

    private final void Ed() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(f19107r) : null;
        if (string != null) {
            this.viewModel = (ViewModel) Utils.C(string, ViewModel.class);
        }
    }

    private final List<KasaCareFeature> Gd() {
        h hVar = this.kasaCareRepository;
        String strI = hVar != null ? hVar.i() : null;
        h hVar2 = this.kasaCareRepository;
        KasaCareSubscriptionPlan kasaCareSubscriptionPlanL = hVar2 != null ? hVar2.l(strI) : null;
        if (kasaCareSubscriptionPlanL != null) {
            return kasaCareSubscriptionPlanL.getFeatureSets().get("default");
        }
        return null;
    }

    private final void Ld() {
        List<KasaCareFeature> listGd;
        KasaCareFeatureListView kasaCareFeatureListView = (KasaCareFeatureListView) _$_findCachedViewById(i.kasa_care_feature_list_view);
        this.kasacareFeatureListView = kasaCareFeatureListView;
        if (kasaCareFeatureListView == null || (listGd = Gd()) == null) {
            return;
        }
        kasaCareFeatureListView.G(listGd, Boolean.TRUE);
    }

    public final void Od(b bVar) {
        this.listener = bVar;
    }

    public void _$_clearFindViewByIdCache() {
        this.f19112o.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f19112o;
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
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return getLayoutInflater().inflate(u7.j.fragment_free_trial_feature, container, false);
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
        Ed();
        this.kasaCareRepository = (h) this.f21517a.h().get(h.class);
        Ad();
    }
}
