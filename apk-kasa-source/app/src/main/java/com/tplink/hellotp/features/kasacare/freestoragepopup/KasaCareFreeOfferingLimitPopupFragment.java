package com.tplink.hellotp.features.kasacare.freestoragepopup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.kasacare.h;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: KasaCareFreeOfferingLimitPopupFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J&\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\u0016\u0010\u0015\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/hellotp/features/kasacare/freestoragepopup/KasaCareFreeOfferingLimitPopupFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/hellotp/features/kasacare/freestoragepopup/b;", "Lcom/tplink/hellotp/features/kasacare/freestoragepopup/a;", "Lpf0/j;", "Gd", "Ld", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "Ed", "", "Lcom/tplink/hellotp/features/kasacare/freestoragepopup/d;", "viewModels", "O4", "", "show", "e", "Lcom/tplink/hellotp/features/kasacare/freestoragepopup/KasaCareFreeOfferingLimitPopupAdapter;", "i", "Lcom/tplink/hellotp/features/kasacare/freestoragepopup/KasaCareFreeOfferingLimitPopupAdapter;", "adapter", "<init>", "()V", "o", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaCareFreeOfferingLimitPopupFragment extends AbstractMvpFragment<b, a> implements b {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f17860p = KasaCareFreeOfferingLimitPopupFragment.class.getSimpleName();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private KasaCareFreeOfferingLimitPopupAdapter adapter;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f17862k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.kasacare.freestoragepopup.KasaCareFreeOfferingLimitPopupFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaCareFreeOfferingLimitPopupFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0003\u001a\u00020\u0002R\u001f\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/kasacare/freestoragepopup/KasaCareFreeOfferingLimitPopupFragment$a;", "", "Lcom/tplink/hellotp/features/kasacare/freestoragepopup/KasaCareFreeOfferingLimitPopupFragment;", "b", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return KasaCareFreeOfferingLimitPopupFragment.f17860p;
        }

        public final KasaCareFreeOfferingLimitPopupFragment b() {
            return new KasaCareFreeOfferingLimitPopupFragment();
        }

        private Companion() {
        }
    }

    private final void Gd() {
        List<DeviceContext> cameraDevices = this.f21517a.c().getCameraDevices();
        this.adapter = new KasaCareFreeOfferingLimitPopupAdapter();
        int i11 = i.device_feature_list;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(i11);
        KasaCareFreeOfferingLimitPopupAdapter kasaCareFreeOfferingLimitPopupAdapter = this.adapter;
        if (kasaCareFreeOfferingLimitPopupAdapter == null) {
            j.y("adapter");
            kasaCareFreeOfferingLimitPopupAdapter = null;
        }
        recyclerView.setAdapter(kasaCareFreeOfferingLimitPopupAdapter);
        ((RecyclerView) _$_findCachedViewById(i11)).setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        a presenter = getPresenter();
        j.g(cameraDevices, "cameraDevices");
        presenter.N0(cameraDevices);
    }

    private final void Ld() {
        getPresenter().x3(true);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(KasaCareFreeOfferingLimitPopupFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Ld();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Ed, reason: merged with bridge method [inline-methods] */
    public a td() {
        com.tplink.hellotp.data.kasacare.b freeOfferingRepository = (com.tplink.hellotp.data.kasacare.b) this.f21517a.h().get(com.tplink.hellotp.data.kasacare.b.class);
        com.tplink.hellotp.domain.kasacare.a freeOfferingEligibilityInteractor = (com.tplink.hellotp.domain.kasacare.a) this.f21517a.h().get(com.tplink.hellotp.domain.kasacare.a.class);
        h legacyKasaCareRepository = (h) this.f21517a.h().get(h.class);
        com.tplink.hellotp.data.kasacare.a popupSettingRepository = (com.tplink.hellotp.data.kasacare.a) this.f21517a.h().get(com.tplink.hellotp.data.kasacare.a.class);
        j.g(freeOfferingRepository, "freeOfferingRepository");
        j.g(freeOfferingEligibilityInteractor, "freeOfferingEligibilityInteractor");
        j.g(legacyKasaCareRepository, "legacyKasaCareRepository");
        j.g(popupSettingRepository, "popupSettingRepository");
        return new KasaCareFreeOfferingLimitPopupPresenter(freeOfferingRepository, freeOfferingEligibilityInteractor, legacyKasaCareRepository, popupSettingRepository);
    }

    @Override // com.tplink.hellotp.features.kasacare.freestoragepopup.b
    public void O4(List<KasaCareFreeOfferingViewModel> viewModels) {
        j.h(viewModels, "viewModels");
        KasaCareFreeOfferingLimitPopupAdapter kasaCareFreeOfferingLimitPopupAdapter = this.adapter;
        KasaCareFreeOfferingLimitPopupAdapter kasaCareFreeOfferingLimitPopupAdapter2 = null;
        if (kasaCareFreeOfferingLimitPopupAdapter == null) {
            j.y("adapter");
            kasaCareFreeOfferingLimitPopupAdapter = null;
        }
        kasaCareFreeOfferingLimitPopupAdapter.o(viewModels);
        KasaCareFreeOfferingLimitPopupAdapter kasaCareFreeOfferingLimitPopupAdapter3 = this.adapter;
        if (kasaCareFreeOfferingLimitPopupAdapter3 == null) {
            j.y("adapter");
        } else {
            kasaCareFreeOfferingLimitPopupAdapter2 = kasaCareFreeOfferingLimitPopupAdapter3;
        }
        kasaCareFreeOfferingLimitPopupAdapter2.notifyDataSetChanged();
    }

    public void _$_clearFindViewByIdCache() {
        this.f17862k.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f17862k;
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

    @Override // com.tplink.hellotp.features.kasacare.freestoragepopup.b
    public void e(boolean z11) {
        if (this.f21519c) {
            if (z11) {
                FragmentActivity activity = getActivity();
                j.f(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                ln.b.d((AppCompatActivity) activity, ln.b.f82009a, true);
            } else {
                FragmentActivity activity2 = getActivity();
                j.f(activity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                ln.b.g((AppCompatActivity) activity2, ln.b.f82009a);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_kasa_care_free_offering_popup, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        ((TextViewPlus) _$_findCachedViewById(i.button_primary)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.hellotp.features.kasacare.freestoragepopup.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                KasaCareFreeOfferingLimitPopupFragment.Od(this.f17869a, view2);
            }
        });
        Gd();
    }
}
