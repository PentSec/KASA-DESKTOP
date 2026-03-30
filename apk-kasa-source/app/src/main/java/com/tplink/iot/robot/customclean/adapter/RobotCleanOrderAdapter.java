package com.tplink.iot.robot.customclean.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.home.ItemTouchHelperCallback2;
import com.tplink.iot.databinding.ItemRobotCleanOrderBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanItemParams;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import lp.s;

/* JADX INFO: compiled from: RobotCleanOrderAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\u00020\u0003:\u0002$%B\u000f\u0012\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\"\u0010#J\u001c\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001c\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0012\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0016\u0010\u001a\u001a\u00020\u000b2\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006&"}, d2 = {"Lcom/tplink/iot/robot/customclean/adapter/RobotCleanOrderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/customclean/adapter/RobotCleanOrderAdapter$CleanOrderViewHolder;", "Llp/s;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "n", "holder", "position", "Lpf0/j;", "m", "getItemCount", "fromPosition", "toPosition", ExifInterface.LATITUDE_SOUTH, "", "i", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "e", "d", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", "list", "o", "Landroid/content/Context;", "a", "Landroid/content/Context;", "mContext", "b", "Ljava/util/List;", "mCleanItemList", "<init>", "(Landroid/content/Context;)V", "CleanOrderTouchHelperCallback", "CleanOrderViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCleanOrderAdapter extends RecyclerView.Adapter<CleanOrderViewHolder> implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<RobotCleanItemParams> mCleanItemList;

    /* JADX INFO: compiled from: RobotCleanOrderAdapter.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0016J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/robot/customclean/adapter/RobotCleanOrderAdapter$CleanOrderTouchHelperCallback;", "Lcom/tplink/iot/adapter/home/ItemTouchHelperCallback2;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "", "getMovementFlags", "actionState", "Lpf0/j;", "onSelectedChanged", "clearView", "Landroid/content/Context;", "b", "Landroid/content/Context;", "mContext", "Llp/s;", "itemCallbackListener", "<init>", "(Landroid/content/Context;Llp/s;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class CleanOrderTouchHelperCallback extends ItemTouchHelperCallback2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Context mContext;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CleanOrderTouchHelperCallback(Context mContext, s itemCallbackListener) {
            super(itemCallbackListener);
            j.h(mContext, "mContext");
            j.h(itemCallbackListener, "itemCallbackListener");
            this.mContext = mContext;
        }

        @Override // com.tplink.iot.adapter.home.ItemTouchHelperCallback2, androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            ItemRobotCleanOrderBinding binding;
            j.h(recyclerView, "recyclerView");
            j.h(viewHolder, "viewHolder");
            super.clearView(recyclerView, viewHolder);
            CleanOrderViewHolder cleanOrderViewHolder = viewHolder instanceof CleanOrderViewHolder ? (CleanOrderViewHolder) viewHolder : null;
            if (cleanOrderViewHolder == null || (binding = cleanOrderViewHolder.getBinding()) == null) {
                return;
            }
            binding.getRoot().setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.transparent));
            binding.f36524a.setTranslationZ(0.0f);
            binding.f36525b.setTextColor(ContextCompat.getColor(this.mContext, R.color.text_black));
        }

        @Override // com.tplink.iot.adapter.home.ItemTouchHelperCallback2, androidx.recyclerview.widget.ItemTouchHelper.Callback
        public int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            j.h(recyclerView, "recyclerView");
            j.h(viewHolder, "viewHolder");
            return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
        }

        @Override // com.tplink.iot.adapter.home.ItemTouchHelperCallback2, androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i11) {
            ItemRobotCleanOrderBinding binding;
            super.onSelectedChanged(viewHolder, i11);
            if (i11 == 2) {
                CleanOrderViewHolder cleanOrderViewHolder = viewHolder instanceof CleanOrderViewHolder ? (CleanOrderViewHolder) viewHolder : null;
                if (cleanOrderViewHolder == null || (binding = cleanOrderViewHolder.getBinding()) == null) {
                    return;
                }
                binding.getRoot().setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.transparent));
                binding.f36524a.setTranslationZ(10.0f);
                binding.f36525b.setTextColor(ContextCompat.getColor(this.mContext, R.color.common_iot_main_blue));
            }
        }
    }

    /* JADX INFO: compiled from: RobotCleanOrderAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/robot/customclean/adapter/RobotCleanOrderAdapter$CleanOrderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", "data", "Lpf0/j;", "l", "Lcom/tplink/iot/databinding/ItemRobotCleanOrderBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotCleanOrderBinding;", "k", "()Lcom/tplink/iot/databinding/ItemRobotCleanOrderBinding;", "binding", "<init>", "(Lcom/tplink/iot/robot/customclean/adapter/RobotCleanOrderAdapter;Lcom/tplink/iot/databinding/ItemRobotCleanOrderBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class CleanOrderViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotCleanOrderBinding binding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotCleanOrderAdapter f46856b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CleanOrderViewHolder(RobotCleanOrderAdapter robotCleanOrderAdapter, ItemRobotCleanOrderBinding binding) {
            super(binding.getRoot());
            j.h(binding, "binding");
            this.f46856b = robotCleanOrderAdapter;
            this.binding = binding;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ItemRobotCleanOrderBinding getBinding() {
            return this.binding;
        }

        public final void l(RobotCleanItemParams data) {
            j.h(data, "data");
            ItemRobotCleanOrderBinding itemRobotCleanOrderBinding = this.binding;
            itemRobotCleanOrderBinding.d(data);
            itemRobotCleanOrderBinding.executePendingBindings();
        }
    }

    public RobotCleanOrderAdapter(Context mContext) {
        j.h(mContext, "mContext");
        this.mContext = mContext;
    }

    @Override // lp.s
    public void S(int i11, int i12) {
        List<RobotCleanItemParams> list = this.mCleanItemList;
        if (list != null) {
            if (!(list.size() > i11 && list.size() > i12 && i11 != i12)) {
                list = null;
            }
            if (list != null) {
                Collections.swap(list, i11, i12);
                notifyItemMoved(i11, i12);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RobotCleanItemParams> list = this.mCleanItemList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // lp.s
    /* JADX INFO: renamed from: i */
    public boolean getMSortable() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(CleanOrderViewHolder holder, int i11) {
        j.h(holder, "holder");
        List<RobotCleanItemParams> list = this.mCleanItemList;
        if (list != null) {
            holder.l(list.get(i11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public CleanOrderViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemRobotCleanOrderBinding binding = (ItemRobotCleanOrderBinding) DataBindingUtil.inflate(LayoutInflater.from(this.mContext), R.layout.item_robot_clean_order, parent, false);
        j.g(binding, "binding");
        return new CleanOrderViewHolder(this, binding);
    }

    public final void o(List<RobotCleanItemParams> list) {
        this.mCleanItemList = list;
    }

    @Override // lp.s
    public void d(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // lp.s
    public void e(RecyclerView.ViewHolder viewHolder) {
    }
}
