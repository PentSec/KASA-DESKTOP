package com.tplink.hellotp.features.device.schedule.builder.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import bd.e;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionItemViewModel;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionPresenter;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionView;
import com.tplink.hellotp.features.device.detail.light.preset.b;
import com.tplink.hellotp.features.device.detail.light.preset.c;
import com.tplink.hellotp.features.device.detail.light.preset.d;
import com.tplink.hellotp.model.AppManager;
import en.a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import x7.i;

/* JADX INFO: compiled from: ScheduleLightPresetSelectionView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017B\u001b\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0016\u0010\u001aB#\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u001cJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u0016\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016R\u0014\u0010\u0013\u001a\u00020\u00108TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/ScheduleLightPresetSelectionView;", "Lcom/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionView;", "", "position", "Landroid/view/View;", "v", "Lpf0/j;", "Y", "Lcom/tplink/hellotp/features/device/detail/light/preset/b;", "Lcom/tplink/hellotp/features/device/detail/light/preset/c;", "U0", "h1", "", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "viewModels", "a0", "Lbd/c;", "getViewModelFactory", "()Lbd/c;", "viewModelFactory", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "attributeSetId", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ScheduleLightPresetSelectionView extends LightPresetSelectionView {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f15551y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScheduleLightPresetSelectionView(Context context) {
        super(context);
        j.h(context, "context");
        this.f15551y = new LinkedHashMap();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionView, com.tplink.hellotp.ui.mvp.AbstractMvpConstraintLayout
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public b<c> td() {
        i iVarU = i.u();
        com.tplink.hellotp.domain.device.light.preset.b getLightPresetsInteractor = (com.tplink.hellotp.domain.device.light.preset.b) iVarU.h().get(com.tplink.hellotp.domain.device.light.preset.b.class);
        com.tplink.hellotp.domain.device.light.preset.a applyPresetInteractor = (com.tplink.hellotp.domain.device.light.preset.a) iVarU.h().get(com.tplink.hellotp.domain.device.light.preset.a.class);
        com.tplink.hellotp.domain.device.light.preset.c savePresetInteractor = (com.tplink.hellotp.domain.device.light.preset.c) iVarU.h().get(com.tplink.hellotp.domain.device.light.preset.c.class);
        com.tplink.hellotp.domain.device.light.b getLightStateInteractor = (com.tplink.hellotp.domain.device.light.b) iVarU.h().get(com.tplink.hellotp.domain.device.light.b.class);
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        AppManager appManagerC = iVarU.c();
        j.g(appManagerC, "tpApplication.appManager");
        j.g(getLightPresetsInteractor, "getLightPresetsInteractor");
        j.g(applyPresetInteractor, "applyPresetInteractor");
        j.g(savePresetInteractor, "savePresetInteractor");
        j.g(getLightStateInteractor, "getLightStateInteractor");
        return new LightPresetSelectionPresenter(aVarS, appManagerC, getLightPresetsInteractor, applyPresetInteractor, savePresetInteractor, getLightStateInteractor, getViewModelFactory());
    }

    @Override // com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView
    public void Y(int i11, View view) {
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelO = O(i11);
        boolean isSelected = lightPresetSelectionItemViewModelO != null ? lightPresetSelectionItemViewModelO.getIsSelected() : false;
        if (isSelected) {
            return;
        }
        E(false);
        setItemSelected(i11, !isSelected);
        a.d externalItemClickListener = getExternalItemClickListener();
        if (externalItemClickListener != null) {
            externalItemClickListener.W9(getPresetListView(), i11, view);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionView, com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView
    public void a0(List<LightPresetSelectionItemViewModel> viewModels) {
        j.h(viewModels, "viewModels");
        super.a0(viewModels);
        p1(new d.RefreshPresets(viewModels));
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionView
    protected bd.c getViewModelFactory() {
        return new e();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionView, com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionView
    public View y(int i11) {
        Map<Integer, View> map = this.f15551y;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScheduleLightPresetSelectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f15551y = new LinkedHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScheduleLightPresetSelectionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f15551y = new LinkedHashMap();
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionView
    protected void h1(int i11) {
    }
}
