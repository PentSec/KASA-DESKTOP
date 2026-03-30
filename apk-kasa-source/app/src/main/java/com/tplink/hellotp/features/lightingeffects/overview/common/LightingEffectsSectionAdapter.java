package com.tplink.hellotp.features.lightingeffects.overview.common;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import com.tplink.hellotp.features.lightingeffects.overview.common.item.LightingEffectItemViewModelDiffCallback;
import com.tplink.hellotp.ui.picker.list.AbstractPickerListAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: LightingEffectsSectionAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B)\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000b¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/common/LightingEffectsSectionAdapter;", "Lcom/tplink/hellotp/ui/picker/list/AbstractPickerListAdapter;", "Lyh/a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/common/LightingEffectSectionViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "y", "position", "getItemViewType", "", "isEditMode", "Lpf0/j;", "z", "x", "Landroid/content/Context;", "context", "isSingleSelectionMode", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "diffItemCallback", "<init>", "(Landroid/content/Context;ZLandroidx/recyclerview/widget/DiffUtil$ItemCallback;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectsSectionAdapter extends AbstractPickerListAdapter<LightingEffectItemViewModel, LightingEffectSectionViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightingEffectsSectionAdapter(Context context, boolean z11, DiffUtil.ItemCallback<LightingEffectItemViewModel> diffItemCallback) {
        super(context, z11, diffItemCallback);
        j.h(context, "context");
        j.h(diffItemCallback, "diffItemCallback");
        this.f22663b.h(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return u7.j.view_lighting_effects_item;
    }

    public final boolean x() {
        return this.f22663b.e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public LightingEffectSectionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        return new LightingEffectSectionViewHolder(LayoutInflater.from(parent.getContext()).inflate(viewType, parent, false), this.f22663b);
    }

    public final void z(boolean z11) {
        this.f22663b.h(z11);
    }

    public /* synthetic */ LightingEffectsSectionAdapter(Context context, boolean z11, DiffUtil.ItemCallback itemCallback, int i11, f fVar) {
        this(context, (i11 & 2) != 0 ? true : z11, (i11 & 4) != 0 ? new LightingEffectItemViewModelDiffCallback() : itemCallback);
    }
}
