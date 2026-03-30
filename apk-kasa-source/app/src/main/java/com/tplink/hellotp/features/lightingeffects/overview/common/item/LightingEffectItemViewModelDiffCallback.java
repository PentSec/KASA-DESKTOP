package com.tplink.hellotp.features.lightingeffects.overview.common.item;

import androidx.recyclerview.widget.DiffUtil;
import com.tplink.hellotp.domain.lightingeffects.c;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: LightingEffectItemViewModelDiffCallback.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/common/item/LightingEffectItemViewModelDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lyh/a;", "oldItem", "newItem", "", "b", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectItemViewModelDiffCallback extends DiffUtil.ItemCallback<LightingEffectItemViewModel> {
    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(LightingEffectItemViewModel oldItem, LightingEffectItemViewModel newItem) {
        j.h(oldItem, "oldItem");
        j.h(newItem, "newItem");
        return oldItem.selected == newItem.selected && oldItem.selectable == newItem.selectable && j.c(oldItem.getImageUrl(), newItem.getImageUrl()) && oldItem.getIndicatorImageRes() == newItem.getIndicatorImageRes() && j.c(oldItem.name, newItem.name) && ((!(oldItem.getLightingEffect() instanceof CustomizedEffect) || !(newItem.getLightingEffect() instanceof CustomizedEffect)) ? true : j.c(c.i((CustomizedEffect) oldItem.getLightingEffect()), c.i((CustomizedEffect) newItem.getLightingEffect()))) && j.c(oldItem.id, newItem.id);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(LightingEffectItemViewModel oldItem, LightingEffectItemViewModel newItem) {
        j.h(oldItem, "oldItem");
        j.h(newItem, "newItem");
        return j.c(oldItem.id, newItem.id);
    }
}
