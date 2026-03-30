package com.tplink.iot.robot.setting.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemRadioListWithExplainBinding;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: RobotSingleChoiceWithExplainAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\t\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0013%B/\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017¢\u0006\u0004\b#\u0010$J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\n\u001a\u00020\u00032\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007J\u001c\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005H\u0016J\u001c\u0010\u0011\u001a\u00020\u00032\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R%\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0014R\u0016\u0010\"\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter$ViewHolder;", "Lpf0/j;", "u", "", "q", "", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter$a;", "items", "t", "Landroid/view/ViewGroup;", "parent", "viewType", "s", "holder", "position", "r", "getItemCount", "a", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "Lkotlin/Function1;", "b", "Lyf0/l;", "p", "()Lyf0/l;", "onItemClickLister", "", "c", "itemList", "d", "I", "selectedPosition", "<init>", "(Ljava/util/List;Lyf0/l;)V", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotSingleChoiceWithExplainAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<Item> items;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l<Integer, j> onItemClickLister;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<Item> itemList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int selectedPosition;

    /* JADX INFO: compiled from: RobotSingleChoiceWithExplainAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View$OnClickListener;", "", "position", "Lpf0/j;", "k", "Landroid/view/View;", "view", "onClick", "Lcom/tplink/iot/databinding/ItemRadioListWithExplainBinding;", "a", "Lcom/tplink/iot/databinding/ItemRadioListWithExplainBinding;", "getBinding", "()Lcom/tplink/iot/databinding/ItemRadioListWithExplainBinding;", "binding", "<init>", "(Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter;Lcom/tplink/iot/databinding/ItemRadioListWithExplainBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRadioListWithExplainBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotSingleChoiceWithExplainAdapter f47938b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RobotSingleChoiceWithExplainAdapter robotSingleChoiceWithExplainAdapter, ItemRadioListWithExplainBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.f47938b = robotSingleChoiceWithExplainAdapter;
            this.binding = binding;
        }

        public final void k(int i11) {
            ItemRadioListWithExplainBinding itemRadioListWithExplainBinding = this.binding;
            Item item = (Item) this.f47938b.itemList.get(i11);
            itemRadioListWithExplainBinding.f36496e.setText(item.getItemName());
            AppCompatImageView ivCheck = itemRadioListWithExplainBinding.f36492a;
            kotlin.jvm.internal.j.g(ivCheck, "ivCheck");
            ivCheck.setVisibility(item.getIsCheck() ^ true ? 4 : 0);
            itemRadioListWithExplainBinding.f36495d.setText(item.getItemExplain());
            AppCompatTextView tvItemExplain = itemRadioListWithExplainBinding.f36495d;
            kotlin.jvm.internal.j.g(tvItemExplain, "tvItemExplain");
            tvItemExplain.setVisibility(item.getItemExplainVisible() ? 0 : 8);
            itemRadioListWithExplainBinding.e(this);
            itemRadioListWithExplainBinding.executePendingBindings();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int layoutPosition = getLayoutPosition();
            if (this.f47938b.selectedPosition != layoutPosition) {
                ((Item) this.f47938b.itemList.get(layoutPosition)).f(true);
                if (this.f47938b.selectedPosition != -1) {
                    ((Item) this.f47938b.itemList.get(this.f47938b.selectedPosition)).f(false);
                }
                this.f47938b.selectedPosition = layoutPosition;
                l<Integer, j> lVarP = this.f47938b.p();
                if (lVarP != null) {
                    lVarP.invoke(Integer.valueOf(layoutPosition));
                }
                this.f47938b.notifyDataSetChanged();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RobotSingleChoiceWithExplainAdapter(List<Item> list, l<? super Integer, j> lVar) {
        this.items = list;
        this.onItemClickLister = lVar;
        ArrayList arrayList = new ArrayList();
        this.itemList = arrayList;
        this.selectedPosition = -1;
        if (list != null) {
            arrayList.addAll(list);
        }
        u();
    }

    private final void u() {
        int i11 = 0;
        for (Object obj : this.itemList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            if (((Item) obj).getIsCheck()) {
                this.selectedPosition = i11;
            }
            i11 = i12;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.itemList.size();
    }

    public final l<Integer, j> p() {
        return this.onItemClickLister;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.k(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemRadioListWithExplainBinding binding = (ItemRadioListWithExplainBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_radio_list_with_explain, parent, false);
        kotlin.jvm.internal.j.g(binding, "binding");
        return new ViewHolder(this, binding);
    }

    public final void t(List<Item> list) {
        if (list != null) {
            this.itemList.clear();
            this.itemList.addAll(list);
            u();
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.adapter.RobotSingleChoiceWithExplainAdapter$a, reason: from toString */
    /* JADX INFO: compiled from: RobotSingleChoiceWithExplainAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000e\u0010\fR\"\u0010\u0016\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\t\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "itemName", "b", "itemExplain", "c", "Z", "e", "()Z", "f", "(Z)V", "isCheck", "itemExplainVisible", "I", "()I", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZI)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class Item {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String itemName;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String itemExplain;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private boolean isCheck;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean itemExplainVisible;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final int id;

        public Item(String itemName, String itemExplain, boolean z11, boolean z12, int i11) {
            kotlin.jvm.internal.j.h(itemName, "itemName");
            kotlin.jvm.internal.j.h(itemExplain, "itemExplain");
            this.itemName = itemName;
            this.itemExplain = itemExplain;
            this.isCheck = z11;
            this.itemExplainVisible = z12;
            this.id = i11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getItemExplain() {
            return this.itemExplain;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getItemExplainVisible() {
            return this.itemExplainVisible;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getItemName() {
            return this.itemName;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsCheck() {
            return this.isCheck;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return kotlin.jvm.internal.j.c(this.itemName, item.itemName) && kotlin.jvm.internal.j.c(this.itemExplain, item.itemExplain) && this.isCheck == item.isCheck && this.itemExplainVisible == item.itemExplainVisible && this.id == item.id;
        }

        public final void f(boolean z11) {
            this.isCheck = z11;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        public int hashCode() {
            int iHashCode = ((this.itemName.hashCode() * 31) + this.itemExplain.hashCode()) * 31;
            boolean z11 = this.isCheck;
            ?? r12 = z11;
            if (z11) {
                r12 = 1;
            }
            int i11 = (iHashCode + r12) * 31;
            boolean z12 = this.itemExplainVisible;
            return ((i11 + (z12 ? 1 : z12)) * 31) + Integer.hashCode(this.id);
        }

        public String toString() {
            return "Item(itemName=" + this.itemName + ", itemExplain=" + this.itemExplain + ", isCheck=" + this.isCheck + ", itemExplainVisible=" + this.itemExplainVisible + ", id=" + this.id + ')';
        }

        public /* synthetic */ Item(String str, String str2, boolean z11, boolean z12, int i11, int i12, f fVar) {
            this(str, str2, (i12 & 4) != 0 ? false : z11, (i12 & 8) != 0 ? true : z12, (i12 & 16) != 0 ? -1 : i11);
        }
    }
}
