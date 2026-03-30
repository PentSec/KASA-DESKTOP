package com.tplink.hellotp.features.lightingeffects.createedit.custompredefined;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.FragmentKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.NavGraphCreateCustomPredefinedEffectDirections;
import com.tplink.hellotp.features.lightingeffects.listpicker.AbstractPredefinedEffectsPickerFragment;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.h;
import u7.i;
import u7.p;
import xk.b;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: CreateCustomPredefinedEffectPickerFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0005\u001a\u00020\u0004H\u0002J&\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\fH\u0016J\u0018\u0010\u0013\u001a\u00020\u00042\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0011H\u0016J\u0012\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/custompredefined/CreateCustomPredefinedEffectPickerFragment;", "Lcom/tplink/hellotp/features/lightingeffects/listpicker/AbstractPredefinedEffectsPickerFragment;", "Lun/a;", "Lyh/a;", "Lpf0/j;", "ne", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onClick", "", "viewModels", "Q6", "viewModel", "pe", "", "y", "Z", "hasInitializedRootView", "z", "Landroid/view/View;", "rootView", "Lxk/a;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lxk/a;", "viewDelegate", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CreateCustomPredefinedEffectPickerFragment extends AbstractPredefinedEffectsPickerFragment implements un.a<LightingEffectItemViewModel> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private xk.a viewDelegate;
    public Map<Integer, View> B = new LinkedHashMap();

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean hasInitializedRootView;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private View rootView;

    private final void ne() {
        com.tplink.hellotp.features.lightingeffects.listpicker.a aVar;
        List<LightingEffectItemViewModel> listO = this.f22658p.o();
        if (!(listO instanceof List)) {
            listO = null;
        }
        if (listO == null || (aVar = (com.tplink.hellotp.features.lightingeffects.listpicker.a) this.f22611g) == null) {
            return;
        }
        aVar.X5(listO);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.listpicker.AbstractPredefinedEffectsPickerFragment
    public void _$_clearFindViewByIdCache() {
        this.B.clear();
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        j.h(view, "view");
        if (view.getId() != i.image_nav_back) {
            super.onClick(view);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        if (this.rootView == null) {
            this.rootView = super.onCreateView(inflater, container, savedInstanceState);
        }
        return this.rootView;
    }

    @Override // com.tplink.hellotp.features.lightingeffects.listpicker.AbstractPredefinedEffectsPickerFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        if (this.hasInitializedRootView) {
            return;
        }
        this.hasInitializedRootView = true;
        super.onViewCreated(view, bundle);
        this.viewDelegate = new xk.a(view);
        b bVarE = new b.C0802b().f0(getString(p.customized_effects_create_a_new_effect_title)).c0(getString(p.customized_effects_create_a_new_effect_select_effect_text)).V(getString(p.button_next)).T(this).S(h.ic_close_cross).R(this).E();
        xk.a aVar = this.viewDelegate;
        if (aVar == null) {
            j.y("viewDelegate");
            aVar = null;
        }
        aVar.d(bVarE);
        Wd(this);
        ne();
    }

    @Override // un.a
    /* JADX INFO: renamed from: pe, reason: merged with bridge method [inline-methods] */
    public void v8(LightingEffectItemViewModel lightingEffectItemViewModel) {
        Intent intent;
        Bundle extras;
        Intent intent2;
        Bundle extras2;
        FragmentActivity activity = getActivity();
        String string = null;
        String string2 = (activity == null || (intent2 = activity.getIntent()) == null || (extras2 = intent2.getExtras()) == null) ? null : extras2.getString("device_id");
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (intent = activity2.getIntent()) != null && (extras = intent.getExtras()) != null) {
            string = extras.getString(FirebaseAnalytics.Param.GROUP_ID);
        }
        if (lightingEffectItemViewModel == null || string2 == null) {
            return;
        }
        NavGraphCreateCustomPredefinedEffectDirections.ActionGlobalCreateEditEffect actionGlobalCreateEditEffectA = a.a(lightingEffectItemViewModel.id, string2, string, false);
        j.g(actionGlobalCreateEditEffectA, "actionGlobalCreateEditEf…, device, groupId, false)");
        FragmentKt.findNavController(this).navigate(actionGlobalCreateEditEffectA);
    }

    @Override // un.a
    public void Q6(List<LightingEffectItemViewModel> list) {
    }
}
