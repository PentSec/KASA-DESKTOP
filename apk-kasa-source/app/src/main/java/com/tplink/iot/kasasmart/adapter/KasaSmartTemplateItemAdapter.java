package com.tplink.iot.kasasmart.adapter;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.iot.kasasmart.adapter.KasaSmartTemplateItemAdapter;
import com.tplink.iot.kasasmart.model.KasaSceneTemplateBean;
import com.tplink.iot.kasasmart.model.KasaSmartActionTemplateBean;
import com.tplink.iot.model.smart.SmartTemplateBaseBean;
import com.tplink.iot.model.smart.SmartTemplateTitleBean;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaSmartTemplateItemAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0016J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/kasasmart/adapter/KasaSmartTemplateItemAdapter;", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter;", "Lcom/tplink/iot/model/smart/SmartTemplateBaseBean;", "", "position", "getItemViewType", "viewType", "p", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "holder", "data", "pos", "Lpf0/j;", "D", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "Lcom/tplink/iot/kasasmart/adapter/KasaSmartTemplateItemAdapter$a;", "itemListener", "G", "d", "Lcom/tplink/iot/kasasmart/adapter/KasaSmartTemplateItemAdapter$a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSmartTemplateItemAdapter extends GeneralAdapter<SmartTemplateBaseBean> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a itemListener;

    /* JADX INFO: compiled from: KasaSmartTemplateItemAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/kasasmart/adapter/KasaSmartTemplateItemAdapter$a;", "", "", "templateIndex", "Lpf0/j;", "i0", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void i0(int i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KasaSmartTemplateItemAdapter(Context context) {
        super(context, null, 2, null);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(int i11, KasaSmartTemplateItemAdapter this$0, View view) {
        j.h(this$0, "this$0");
        int i12 = i11 - 1;
        a aVar = this$0.itemListener;
        if (aVar != null) {
            aVar.i0(i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(int i11, KasaSmartTemplateItemAdapter this$0, View view) {
        j.h(this$0, "this$0");
        int i12 = i11 - 2;
        a aVar = this$0.itemListener;
        if (aVar != null) {
            aVar.i0(i12);
        }
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void m(GeneralAdapter.GeneralVH holder, SmartTemplateBaseBean data, final int i11) {
        j.h(holder, "holder");
        j.h(data, "data");
        if (data instanceof SmartTemplateTitleBean) {
            holder.m(R.id.tv_smart_template_type_name, ((SmartTemplateTitleBean) data).getTitle());
            holder.itemView.setBackground(null);
            return;
        }
        boolean z11 = true;
        if (data instanceof KasaSceneTemplateBean) {
            KasaSceneTemplateBean kasaSceneTemplateBean = (KasaSceneTemplateBean) data;
            holder.l(R.id.tv_smart_action_name, kasaSceneTemplateBean.getTitleId());
            holder.k(R.id.iv_smart_action_image, kasaSceneTemplateBean.getIconId());
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: dt.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaSmartTemplateItemAdapter.E(i11, this, view);
                }
            });
            View view = holder.getView(R.id.divider);
            if (view == null) {
                return;
            }
            SmartTemplateBaseBean smartTemplateBaseBean = (SmartTemplateBaseBean) CollectionsKt___CollectionsKt.O(s(), i11 + 1);
            if (!(smartTemplateBaseBean != null && smartTemplateBaseBean.isTitle()) && i11 != s().size() - 1) {
                z11 = false;
            }
            view.setVisibility(z11 ? 8 : 0);
            return;
        }
        if (data instanceof KasaSmartActionTemplateBean) {
            KasaSmartActionTemplateBean kasaSmartActionTemplateBean = (KasaSmartActionTemplateBean) data;
            holder.l(R.id.tv_smart_action_name, kasaSmartActionTemplateBean.getTitleId());
            holder.k(R.id.iv_smart_action_image, kasaSmartActionTemplateBean.getIconId());
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: dt.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    KasaSmartTemplateItemAdapter.F(i11, this, view2);
                }
            });
            View view2 = holder.getView(R.id.divider);
            if (view2 == null) {
                return;
            }
            SmartTemplateBaseBean smartTemplateBaseBean2 = (SmartTemplateBaseBean) CollectionsKt___CollectionsKt.O(s(), i11 + 1);
            if (!(smartTemplateBaseBean2 != null && smartTemplateBaseBean2.isTitle()) && i11 != s().size() - 1) {
                z11 = false;
            }
            view2.setVisibility(z11 ? 8 : 0);
        }
    }

    public final void G(a itemListener) {
        j.h(itemListener, "itemListener");
        this.itemListener = itemListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return s().get(position).getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        j.h(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.tplink.iot.kasasmart.adapter.KasaSmartTemplateItemAdapter.onAttachedToRecyclerView.1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int position) {
                    return ((SmartTemplateBaseBean) KasaSmartTemplateItemAdapter.this.s().get(position)).isTitle() ? 2 : 1;
                }
            });
        }
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    public int p(int viewType) {
        return viewType == 0 ? R.layout.layout_kasa_smart_template_title : R.layout.item_kasa_smart_template_item_card;
    }
}
