package com.tplink.iot.kasadevices.kasaswitch.preset;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionAdapter;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetItemViewModelDiffCallback;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionItemViewModel;
import com.tplink.kasa_android.R;
import en.a;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightPresetAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/preset/LightPresetAdapter;", "Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "Lcom/tplink/iot/kasadevices/kasaswitch/preset/LightPresetViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "x", "position", "getItemViewType", "", "getItemId", "holder", "Lpf0/j;", "y", "Landroid/content/Context;", "g", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Len/a$d;", "i", "Len/a$d;", "getPresetStateIndicatorClickListener", "()Len/a$d;", "z", "(Len/a$d;)V", "presetStateIndicatorClickListener", "<init>", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightPresetAdapter extends AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetViewHolder> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private a.d presetStateIndicatorClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightPresetAdapter(Context context) {
        super(context, false, new LightPresetItemViewModelDiffCallback(), 2, null);
        j.h(context, "context");
        this.context = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModel = (LightPresetSelectionItemViewModel) o().get(position);
        if (lightPresetSelectionItemViewModel == null) {
            return -1L;
        }
        return Long.parseLong(lightPresetSelectionItemViewModel.getId());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return R.layout.view_common_preset_selection_item;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public LightPresetViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(viewType, parent, false);
        wn.a multiSelector = this.f22663b;
        j.g(multiSelector, "multiSelector");
        LightPresetViewHolder lightPresetViewHolder = new LightPresetViewHolder(viewInflate, multiSelector);
        lightPresetViewHolder.y(this.presetStateIndicatorClickListener);
        return lightPresetViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(LightPresetViewHolder holder) {
        j.h(holder, "holder");
        super.onViewRecycled(holder);
    }

    public final void z(a.d dVar) {
        this.presetStateIndicatorClickListener = dVar;
    }
}
