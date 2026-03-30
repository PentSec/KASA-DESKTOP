package com.tplink.hellotp.features.device.schedule.builder.light.faderate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.hellotp.ui.adapter.SimpleSwappingHolder;
import com.tplink.hellotp.ui.picker.list.AbstractPickerListAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import pe.a;
import u7.i;
import u7.p;
import un.d;

/* JADX INFO: compiled from: FadeRateAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u0013B\u0019\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u001c\u0010\b\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\f\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/light/faderate/FadeRateAdapter;", "Lcom/tplink/hellotp/ui/picker/list/AbstractPickerListAdapter;", "Lpe/a;", "Lcom/tplink/hellotp/features/device/schedule/builder/light/faderate/FadeRateAdapter$FadeRateViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "y", "Landroid/content/Context;", "g", "Landroid/content/Context;", "context", "", "i", "Z", "isSingleSelectionMode", "<init>", "(Landroid/content/Context;Z)V", "FadeRateViewHolder", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FadeRateAdapter extends AbstractPickerListAdapter<a, FadeRateViewHolder> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean isSingleSelectionMode;

    /* JADX INFO: compiled from: FadeRateAdapter.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/light/faderate/FadeRateAdapter$FadeRateViewHolder;", "Lcom/tplink/hellotp/ui/adapter/SimpleSwappingHolder;", "Lun/d;", "Lpe/a;", "", "c", "selected", "Lpf0/j;", "b", "viewModel", "n", "Landroid/widget/TextView;", "f", "Landroid/widget/TextView;", "fadeRateValTextView", "Lcom/tplink/hellotp/ui/CheckableImageView;", "g", "Lcom/tplink/hellotp/ui/CheckableImageView;", "checkableImageView", "Landroid/view/View;", "itemView", "<init>", "(Lcom/tplink/hellotp/features/device/schedule/builder/light/faderate/FadeRateAdapter;Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class FadeRateViewHolder extends SimpleSwappingHolder implements d<a> {

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final TextView fadeRateValTextView;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final CheckableImageView checkableImageView;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ FadeRateAdapter f15535i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FadeRateViewHolder(FadeRateAdapter fadeRateAdapter, View itemView) {
            super(itemView);
            j.h(itemView, "itemView");
            this.f15535i = fadeRateAdapter;
            View viewFindViewById = itemView.findViewById(i.item_title);
            j.g(viewFindViewById, "itemView.findViewById(R.id.item_title)");
            this.fadeRateValTextView = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(i.checkbox);
            j.g(viewFindViewById2, "itemView.findViewById(R.id.checkbox)");
            this.checkableImageView = (CheckableImageView) viewFindViewById2;
        }

        @Override // un.d
        public void b(boolean z11) {
            this.checkableImageView.setChecked(z11);
        }

        @Override // un.d
        public boolean c() {
            return this.checkableImageView.isSelected();
        }

        @Override // un.d
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void g(a aVar) {
            this.fadeRateValTextView.setText(aVar != null ? aVar.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.NAME java.lang.String() : null);
            this.checkableImageView.setChecked(aVar != null ? aVar.getIsSelected() : false);
            if ((aVar != null ? aVar.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.NAME java.lang.String() : null) != null) {
                this.itemView.setContentDescription(this.f15535i.context.getString(aVar.getIsSelected() ? p.talkback_state_selected : p.talkback_state_unselected, aVar.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.NAME java.lang.String()));
            }
        }
    }

    public FadeRateAdapter(Context context, boolean z11) {
        super(context, z11);
        this.context = context;
        this.isSingleSelectionMode = z11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public FadeRateViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(u7.j.view_settings_cell_with_radio_button, parent, false);
        j.g(itemView, "itemView");
        return new FadeRateViewHolder(this, itemView);
    }
}
