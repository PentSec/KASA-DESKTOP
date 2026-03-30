package com.tplink.iot.devices.lightstrip.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.iot.devices.lightstrip.adapter.HorizontalPredefinedEffectsAdapter;
import com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter;
import com.tplink.iot.devices.lightstrip.widget.CircleEffectImageView;
import com.tplink.kasa_android.R;
import gr.a;
import hr.PredefinedEffectsItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: HorizontalPredefinedEffectsAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0014J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\u0002H\u0014R\u0016\u0010\u0014\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/adapter/HorizontalPredefinedEffectsAdapter;", "Lcom/tplink/iot/devices/lightstrip/adapter/base/LightStripEffectsBaseAdapter;", "Lhr/e;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "w", "holder", "data", "pos", "Lpf0/j;", "Z", "", "selected", "b0", "", "c0", "i", "mItemEnabled", "Landroid/content/Context;", "context", "", "items", "initSelectIdx", "<init>", "(Landroid/content/Context;Ljava/util/List;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HorizontalPredefinedEffectsAdapter extends LightStripEffectsBaseAdapter<PredefinedEffectsItem> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mItemEnabled;

    public /* synthetic */ HorizontalPredefinedEffectsAdapter(Context context, List list, int i11, int i12, f fVar) {
        this(context, list, (i12 & 4) != 0 ? -1 : i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(HorizontalPredefinedEffectsAdapter this$0, PredefinedEffectsItem data, int i11, View view) {
        j.h(this$0, "this$0");
        j.h(data, "$data");
        a<PredefinedEffectsItem> aVarE = this$0.E();
        if (aVarE != null) {
            aVarE.b(data, i11);
        }
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void m(GeneralAdapter.GeneralVH holder, final PredefinedEffectsItem data, final int i11) {
        j.h(holder, "holder");
        j.h(data, "data");
        CircleEffectImageView circleEffectImageViewJ = J(holder);
        if (circleEffectImageViewJ != null) {
            circleEffectImageViewJ.setEnabled(this.mItemEnabled);
            circleEffectImageViewJ.setImageResource(data.getImgId());
            if (data.getIsSelected() != circleEffectImageViewJ.isSelected()) {
                circleEffectImageViewJ.setSelected(data.getIsSelected(), P());
            }
            circleEffectImageViewJ.setOnClickListener(new View.OnClickListener() { // from class: br.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HorizontalPredefinedEffectsAdapter.a0(this.f1485a, data, i11, view);
                }
            });
        }
        TextView textViewO = O(holder);
        if (textViewO == null) {
            return;
        }
        textViewO.setText(data.getTitle());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public void A(PredefinedEffectsItem data, boolean z11) {
        j.h(data, "data");
        data.b(z11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public String K(PredefinedEffectsItem data) {
        j.h(data, "data");
        return data.f();
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: w */
    public GeneralAdapter.GeneralVH onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View viewInflate = getLayoutInflater().inflate(R.layout.item_predefined_effects_holder, parent, false);
        j.g(viewInflate, "layoutInflater.inflate(R…ts_holder, parent, false)");
        return new GeneralAdapter.GeneralVH(viewInflate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalPredefinedEffectsAdapter(Context context, List<PredefinedEffectsItem> items, int i11) {
        super(context, CollectionsKt___CollectionsKt.q0(items), i11);
        j.h(context, "context");
        j.h(items, "items");
        this.mItemEnabled = true;
    }
}
