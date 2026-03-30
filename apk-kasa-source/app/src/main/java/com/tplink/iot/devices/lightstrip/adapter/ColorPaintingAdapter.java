package com.tplink.iot.devices.lightstrip.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.iot.devices.lightstrip.adapter.ColorPaintingAdapter;
import com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter;
import com.tplink.iot.devices.lightstrip.widget.ColorPaintingRingView;
import com.tplink.iot.devices.lightstrip.widget.DashCircleAddView;
import com.tplink.kasa_android.R;
import gr.a;
import hr.ColorPaintingItem;
import hr.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ColorPaintingAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J \u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0016J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0016J\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u0002H\u0014J\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\fR\u0016\u0010\u0015\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/adapter/ColorPaintingAdapter;", "Lcom/tplink/iot/devices/lightstrip/adapter/base/LightStripEffectsBaseAdapter;", "Lhr/a;", "", "getItemCount", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "holder", "data", "pos", "Lpf0/j;", "a0", "n", "", "selected", "d0", "", "e0", "edit", "f0", "i", "Z", "mInEdit", "Landroid/content/Context;", "context", "", "items", "initSelectIdx", "<init>", "(Landroid/content/Context;Ljava/util/List;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorPaintingAdapter extends LightStripEffectsBaseAdapter<ColorPaintingItem> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mInEdit;

    public /* synthetic */ ColorPaintingAdapter(Context context, List list, int i11, int i12, f fVar) {
        this(context, list, (i12 & 4) != 0 ? -1 : i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(ColorPaintingAdapter this$0, ColorPaintingItem data, int i11, View view) {
        j.h(this$0, "this$0");
        j.h(data, "$data");
        a<ColorPaintingItem> aVarE = this$0.E();
        if (aVarE != null) {
            aVarE.b(data, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(ColorPaintingAdapter this$0, View view) {
        j.h(this$0, "this$0");
        a<ColorPaintingItem> aVarE = this$0.E();
        if (aVarE != null) {
            aVarE.a();
        }
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public void m(GeneralAdapter.GeneralVH holder, final ColorPaintingItem data, final int i11) {
        j.h(holder, "holder");
        j.h(data, "data");
        DashCircleAddView dashCircleAddViewF = F(holder);
        if (dashCircleAddViewF != null) {
            dashCircleAddViewF.setVisibility(8);
        }
        ColorPaintingRingView colorPaintingRingViewI = I(holder);
        if (colorPaintingRingViewI != null) {
            colorPaintingRingViewI.setVisibility(0);
            colorPaintingRingViewI.setInEdit(this.mInEdit, false);
            colorPaintingRingViewI.k(data.c(), data.f());
            if (data.getIsSelected() != colorPaintingRingViewI.isSelected()) {
                colorPaintingRingViewI.setSelected(data.getIsSelected(), P());
            }
            colorPaintingRingViewI.setOnClickListener(new View.OnClickListener() { // from class: br.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ColorPaintingAdapter.b0(this.f1478a, data, i11, view);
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
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public void A(ColorPaintingItem data, boolean z11) {
        j.h(data, "data");
        data.b(z11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public String K(ColorPaintingItem data) {
        j.h(data, "data");
        return data.e();
    }

    public final void f0(boolean z11) {
        if (this.mInEdit != z11) {
            D();
            this.mInEdit = z11;
            notifyDataSetChanged();
        }
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return s().size() >= c.a() ? s().size() : s().size() + 1;
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    public void n(GeneralAdapter.GeneralVH holder, int i11) {
        j.h(holder, "holder");
        ColorPaintingRingView colorPaintingRingViewI = I(holder);
        if (colorPaintingRingViewI != null) {
            colorPaintingRingViewI.setVisibility(8);
        }
        DashCircleAddView dashCircleAddViewF = F(holder);
        if (dashCircleAddViewF != null) {
            dashCircleAddViewF.setVisibility(0);
            dashCircleAddViewF.setOnClickListener(new View.OnClickListener() { // from class: br.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ColorPaintingAdapter.c0(this.f1477a, view);
                }
            });
        }
        TextView textViewO = O(holder);
        if (textViewO != null) {
            textViewO.setText(R.string.create_new);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPaintingAdapter(Context context, List<ColorPaintingItem> items, int i11) {
        super(context, CollectionsKt___CollectionsKt.q0(items), i11);
        j.h(context, "context");
        j.h(items, "items");
    }
}
