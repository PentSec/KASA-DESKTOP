package com.tplink.hellotp.features.device.detail.common.preset;

import android.content.Context;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.tplink.hellotp.features.device.detail.common.preset.c;
import com.tplink.hellotp.features.device.detail.common.preset.d;
import com.tplink.hellotp.ui.picker.list.AbstractPickerListAdapter;
import com.tplink.hellotp.ui.picker.list.DefaultPickerListDiffItemCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AbstractPresetSelectionAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u0001*\u0012\b\u0001\u0010\u0005*\u00020\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00042\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006B+\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;", "Lcom/tplink/hellotp/features/device/detail/common/preset/c;", "VM", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/hellotp/features/device/detail/common/preset/d;", "VH", "Lcom/tplink/hellotp/ui/picker/list/AbstractPickerListAdapter;", "Landroid/content/Context;", "context", "", "isSingleSelectionMode", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "diffItemCallback", "<init>", "(Landroid/content/Context;ZLandroidx/recyclerview/widget/DiffUtil$ItemCallback;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractPresetSelectionAdapter<VM extends c<?>, VH extends RecyclerView.ViewHolder & d<VM>> extends AbstractPickerListAdapter<VM, VH> {
    public /* synthetic */ AbstractPresetSelectionAdapter(Context context, boolean z11, DiffUtil.ItemCallback itemCallback, int i11, f fVar) {
        this(context, (i11 & 2) != 0 ? true : z11, (i11 & 4) != 0 ? new DefaultPickerListDiffItemCallback() : itemCallback);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractPresetSelectionAdapter(Context context, boolean z11, DiffUtil.ItemCallback<VM> diffItemCallback) {
        super(context, z11, diffItemCallback);
        j.h(diffItemCallback, "diffItemCallback");
    }
}
