package com.tplink.hellotp.features.lightingeffects.overview.colorpreset;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tplink.hellotp.ui.picker.list.AbstractPickerListAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ColorPresetSectionAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/ColorPresetSectionAdapter;", "Lcom/tplink/hellotp/ui/picker/list/AbstractPickerListAdapter;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/ColorPresetSectionViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "position", "getItemViewType", "Landroid/content/Context;", "context", "", "isSingleSelectionMode", "<init>", "(Landroid/content/Context;Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorPresetSectionAdapter extends AbstractPickerListAdapter<ColorPresetItemViewModel, ColorPresetSectionViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPresetSectionAdapter(Context context, boolean z11) {
        super(context, z11);
        j.h(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return u7.j.view_color_preset_item;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public ColorPresetSectionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        return new ColorPresetSectionViewHolder(LayoutInflater.from(parent.getContext()).inflate(viewType, parent, false), this.f22663b);
    }

    public /* synthetic */ ColorPresetSectionAdapter(Context context, boolean z11, int i11, kotlin.jvm.internal.f fVar) {
        this(context, (i11 & 2) != 0 ? true : z11);
    }
}
