package com.tplink.iot.robot.setting.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemRadioListBinding;
import com.tplink.iot.robot.setting.adapter.RobotMultipleChoiceAdapter;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: RobotMultipleChoiceAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B=\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014\u0012\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010\u001a¢\u0006\u0004\b\"\u0010#J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016R\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R%\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0010¨\u0006%"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotMultipleChoiceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/setting/adapter/RobotMultipleChoiceAdapter$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "holder", "position", "Lpf0/j;", "n", "getItemCount", "", "", "a", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "items", "", "b", "Ljava/util/Set;", "getSelectedItemPositionSet", "()Ljava/util/Set;", "selectedItemPositionSet", "Lkotlin/Function1;", "c", "Lyf0/l;", "getOnItemClickLister", "()Lyf0/l;", "onItemClickLister", "d", "itemList", "<init>", "(Ljava/util/List;Ljava/util/Set;Lyf0/l;)V", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMultipleChoiceAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<String> items;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Set<Integer> selectedItemPositionSet;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l<Integer, j> onItemClickLister;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<String> itemList;

    /* JADX INFO: compiled from: RobotMultipleChoiceAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotMultipleChoiceAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/databinding/ItemRadioListBinding;", "a", "Lcom/tplink/iot/databinding/ItemRadioListBinding;", "k", "()Lcom/tplink/iot/databinding/ItemRadioListBinding;", "binding", "<init>", "(Lcom/tplink/iot/databinding/ItemRadioListBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRadioListBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ItemRadioListBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.binding = binding;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ItemRadioListBinding getBinding() {
            return this.binding;
        }
    }

    public /* synthetic */ RobotMultipleChoiceAdapter(List list, Set set, l lVar, int i11, f fVar) {
        this(list, set, (i11 & 4) != 0 ? null : lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(RobotMultipleChoiceAdapter this$0, int i11, ViewHolder holder, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(holder, "$holder");
        l<Integer, j> lVar = this$0.onItemClickLister;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i11));
        }
        if (this$0.selectedItemPositionSet.contains(Integer.valueOf(i11))) {
            this$0.selectedItemPositionSet.remove(Integer.valueOf(i11));
            holder.getBinding().f36486a.setVisibility(8);
        } else {
            this$0.selectedItemPositionSet.add(Integer.valueOf(i11));
            holder.getBinding().f36486a.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.itemList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final ViewHolder holder, final int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.getBinding().f36487b.setText(this.itemList.get(i11));
        holder.getBinding().f36486a.setVisibility(this.selectedItemPositionSet.contains(Integer.valueOf(i11)) ? 0 : 8);
        holder.getBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: ju.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotMultipleChoiceAdapter.o(this.f80282a, i11, holder, view);
            }
        });
        holder.getBinding().executePendingBindings();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemRadioListBinding binding = (ItemRadioListBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_radio_list, parent, false);
        kotlin.jvm.internal.j.g(binding, "binding");
        return new ViewHolder(binding);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RobotMultipleChoiceAdapter(List<String> list, Set<Integer> selectedItemPositionSet, l<? super Integer, j> lVar) {
        kotlin.jvm.internal.j.h(selectedItemPositionSet, "selectedItemPositionSet");
        this.items = list;
        this.selectedItemPositionSet = selectedItemPositionSet;
        this.onItemClickLister = lVar;
        ArrayList arrayList = new ArrayList();
        this.itemList = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
    }
}
