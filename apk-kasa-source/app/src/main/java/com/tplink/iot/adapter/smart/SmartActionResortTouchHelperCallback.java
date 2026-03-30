package com.tplink.iot.adapter.smart;

import android.graphics.Color;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.home.ItemTouchHelperCallback2;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import lp.s;

/* JADX INFO: compiled from: SmartActionResortTouchHelperCallback.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\f"}, d2 = {"Lcom/tplink/iot/adapter/smart/SmartActionResortTouchHelperCallback;", "Lcom/tplink/iot/adapter/home/ItemTouchHelperCallback2;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "", "actionState", "Lpf0/j;", "onSelectedChanged", "Llp/s;", "itemCallbackListener", "<init>", "(Llp/s;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartActionResortTouchHelperCallback extends ItemTouchHelperCallback2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartActionResortTouchHelperCallback(s itemCallbackListener) {
        super(itemCallbackListener);
        j.h(itemCallbackListener, "itemCallbackListener");
    }

    @Override // com.tplink.iot.adapter.home.ItemTouchHelperCallback2, androidx.recyclerview.widget.ItemTouchHelper.Callback
    public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i11) {
        View view;
        super.onSelectedChanged(viewHolder, i11);
        if (viewHolder == null || (view = viewHolder.itemView) == null || i11 != 2) {
            return;
        }
        view.setBackgroundColor(Color.parseColor("#FFFFFF"));
        view.setTranslationZ(30.0f);
    }
}
