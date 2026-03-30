package com.tplink.iot.robot.detail.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemRobotCustomCleanPanelBinding;
import com.tplink.iot.robot.detail.adapter.RobotCustomCleanPanelAdapter;
import com.tplink.kasa_android.R;
import cu.RobotCustomCleanItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotCustomCleanPanelAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001b2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0013\u001cJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u001c\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\u0010\t\u001a\u00060\u0002R\u00020\u0000H\u0002J\u001c\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0003H\u0016J\u001c\u0010\u0010\u001a\u00020\u00052\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanPanelAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanPanelAdapter$CustomCleanPanelViewHolder;", "", "position", "Lpf0/j;", "r", "Lcom/tplink/iot/databinding/ItemRobotCustomCleanPanelBinding;", "binding", "viewHolder", "n", "Landroid/view/ViewGroup;", "parent", "viewType", "q", "holder", "p", "getItemCount", "Landroid/content/Context;", "a", "Landroid/content/Context;", "mContext", "", "Lcu/c;", "b", "Ljava/util/List;", "mConfigList", "c", "CustomCleanPanelViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCustomCleanPanelAdapter extends RecyclerView.Adapter<CustomCleanPanelViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<RobotCustomCleanItem> mConfigList;

    /* JADX INFO: compiled from: RobotCustomCleanPanelAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanPanelAdapter$CustomCleanPanelViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcu/c;", "data", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemRobotCustomCleanPanelBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotCustomCleanPanelBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/robot/detail/adapter/RobotCustomCleanPanelAdapter;Lcom/tplink/iot/databinding/ItemRobotCustomCleanPanelBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class CustomCleanPanelViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotCustomCleanPanelBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotCustomCleanPanelAdapter f46954b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomCleanPanelViewHolder(RobotCustomCleanPanelAdapter robotCustomCleanPanelAdapter, ItemRobotCustomCleanPanelBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f46954b = robotCustomCleanPanelAdapter;
            this.mBinding = mBinding;
        }

        public final void k(RobotCustomCleanItem data) {
            j.h(data, "data");
            ItemRobotCustomCleanPanelBinding itemRobotCustomCleanPanelBinding = this.mBinding;
            itemRobotCustomCleanPanelBinding.d(data);
            itemRobotCustomCleanPanelBinding.executePendingBindings();
        }
    }

    private final void n(ItemRobotCustomCleanPanelBinding itemRobotCustomCleanPanelBinding, final CustomCleanPanelViewHolder customCleanPanelViewHolder) {
        itemRobotCustomCleanPanelBinding.f36540a.setOnClickListener(new View.OnClickListener() { // from class: bu.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotCustomCleanPanelAdapter.o(this.f1504a, customCleanPanelViewHolder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(RobotCustomCleanPanelAdapter this$0, CustomCleanPanelViewHolder viewHolder, View view) {
        j.h(this$0, "this$0");
        j.h(viewHolder, "$viewHolder");
        this$0.r(viewHolder.getBindingAdapterPosition());
    }

    private final void r(int i11) {
        List<RobotCustomCleanItem> list = this.mConfigList;
        if (list != null) {
            Iterator<RobotCustomCleanItem> it = list.iterator();
            int i12 = 0;
            while (it.hasNext()) {
                int i13 = i12 + 1;
                it.next().g(i12 == i11);
                i12 = i13;
            }
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RobotCustomCleanItem> list = this.mConfigList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(CustomCleanPanelViewHolder holder, int i11) {
        j.h(holder, "holder");
        List<RobotCustomCleanItem> list = this.mConfigList;
        if (list != null) {
            holder.k(list.get(i11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public CustomCleanPanelViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemRobotCustomCleanPanelBinding binding = (ItemRobotCustomCleanPanelBinding) DataBindingUtil.inflate(LayoutInflater.from(this.mContext), R.layout.item_robot_custom_clean_panel, parent, false);
        j.g(binding, "binding");
        CustomCleanPanelViewHolder customCleanPanelViewHolder = new CustomCleanPanelViewHolder(this, binding);
        n(binding, customCleanPanelViewHolder);
        return customCleanPanelViewHolder;
    }
}
