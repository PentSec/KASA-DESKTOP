package com.tplink.hellotp.features.device.detail.camera.cvr.eventlist;

import androidx.recyclerview.widget.DiffUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CVREventDiffItemCallback.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/CVREventDiffItemCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/eventlist/a;", "oldItem", "newItem", "", "b", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CVREventDiffItemCallback extends DiffUtil.ItemCallback<CVREventItemViewModel> {
    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(CVREventItemViewModel oldItem, CVREventItemViewModel newItem) {
        j.h(oldItem, "oldItem");
        j.h(newItem, "newItem");
        return oldItem.getStartTime() == newItem.getStartTime() && oldItem.getEndTime() == newItem.getEndTime() && oldItem.getTriggerType() == newItem.getTriggerType() && oldItem.getIsSelected() == newItem.getIsSelected();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(CVREventItemViewModel oldItem, CVREventItemViewModel newItem) {
        j.h(oldItem, "oldItem");
        j.h(newItem, "newItem");
        return oldItem.getStartTime() == newItem.getStartTime() && oldItem.getEndTime() == newItem.getEndTime() && oldItem.getTriggerType() == newItem.getTriggerType();
    }
}
