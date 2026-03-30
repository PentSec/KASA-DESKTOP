package com.tplink.hellotp.features.device.detail.light.preset;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.i;
import com.tplink.hellotp.features.device.detail.common.preset.AbstractPresetSelectionAdapter;
import com.tplinkra.iot.devices.common.LightState;
import en.a;
import kotlin.Metadata;
import u7.j;
import u7.p;

/* JADX INFO: compiled from: LightPresetSelectionAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b!\u0010\"J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0003H\u0016R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006#"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionAdapter;", "Lcom/tplink/hellotp/features/device/detail/common/preset/AbstractPresetSelectionAdapter;", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "Lcom/tplink/hellotp/features/device/detail/light/preset/LightPresetSelectionViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "y", "holder", "position", "Lpf0/j;", "x", "getItemViewType", "", "getItemId", "z", "Lcom/bumptech/glide/i;", "g", "Lcom/bumptech/glide/i;", "getGlide", "()Lcom/bumptech/glide/i;", "glide", "Len/a$d;", "i", "Len/a$d;", "getPresetStateIndicatorClickListener", "()Len/a$d;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Len/a$d;)V", "presetStateIndicatorClickListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;Lcom/bumptech/glide/i;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightPresetSelectionAdapter extends AbstractPresetSelectionAdapter<LightPresetSelectionItemViewModel, LightPresetSelectionViewHolder> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i glide;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private a.d presetStateIndicatorClickListener;

    public LightPresetSelectionAdapter(Context context, i iVar) {
        super(context, false, new LightPresetItemViewModelDiffCallback(), 2, null);
        this.glide = iVar;
    }

    public final void A(a.d dVar) {
        this.presetStateIndicatorClickListener = dVar;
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
        return j.view_common_preset_selection_item;
    }

    @Override // com.tplink.hellotp.ui.picker.list.AbstractPickerListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(LightPresetSelectionViewHolder holder, int i11) {
        Integer brightness;
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.t(this.glide);
        View view = holder.itemView;
        StringBuilder sb2 = new StringBuilder();
        Context context = this.f22662a;
        int i12 = p.talkback_brightness;
        Object[] objArr = new Object[1];
        LightState lightState = ((LightPresetSelectionItemViewModel) o().get(i11)).getLightState();
        objArr[0] = (lightState == null || (brightness = lightState.getBrightness()) == null) ? null : String.valueOf(brightness);
        sb2.append(context.getString(i12, objArr));
        sb2.append(", ");
        sb2.append(this.f22662a.getString(p.talkback_brightness_quick_setting));
        view.setContentDescription(sb2.toString());
        super.onBindViewHolder(holder, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public LightPresetSelectionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        LightPresetSelectionViewHolder lightPresetSelectionViewHolder = new LightPresetSelectionViewHolder(LayoutInflater.from(parent.getContext()).inflate(viewType, parent, false), this.f22663b);
        lightPresetSelectionViewHolder.A(this.presetStateIndicatorClickListener);
        return lightPresetSelectionViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void onViewRecycled(LightPresetSelectionViewHolder holder) {
        kotlin.jvm.internal.j.h(holder, "holder");
        super.onViewRecycled(holder);
    }
}
