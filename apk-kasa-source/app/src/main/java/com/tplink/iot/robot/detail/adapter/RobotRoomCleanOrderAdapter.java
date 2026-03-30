package com.tplink.iot.robot.detail.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.adapter.home.ItemTouchHelperCallback2;
import com.tplink.iot.databinding.ItemRobotRoomCleanOrderBinding;
import com.tplink.iot.robot.detail.adapter.RobotRoomCleanOrderAdapter;
import com.tplink.kasa_android.R;
import cu.RobotCleanRoomItem;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import lp.s;

/* JADX INFO: compiled from: RobotRoomCleanOrderAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\u00020\u0003:\u0003%23B\u000f\u0012\u0006\u0010'\u001a\u00020$¢\u0006\u0004\b0\u00101J\u001c\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0006\u001a\u00060\u0002R\u00020\u0000H\u0003J\u0010\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u001c\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u001c\u0010\u0013\u001a\u00020\u00072\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\u0012\u0010\u001b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010\u001c\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u001aH\u0016J\u0016\u0010 \u001a\u00020\u00072\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dJ\u000e\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010.¨\u00064"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter$RoomCleanOrderViewHolder;", "Llp/s;", "Lcom/tplink/iot/databinding/ItemRobotRoomCleanOrderBinding;", "binding", "viewHolder", "Lpf0/j;", "n", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "r", "Landroid/view/ViewGroup;", "parent", "", "viewType", "q", "holder", "position", "p", "getItemCount", "fromPosition", "toPosition", ExifInterface.LATITUDE_SOUTH, "", "i", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "e", "d", "", "Lcu/a;", "list", "t", "Landroidx/recyclerview/widget/ItemTouchHelper;", "touchHelper", "s", "Landroid/app/Activity;", "a", "Landroid/app/Activity;", "mContext", "b", "Ljava/util/List;", "mRoomList", "c", "Landroidx/recyclerview/widget/ItemTouchHelper;", "mItemTouchHelper", "Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter$a;", "mRoomCleanOrderListener", "<init>", "(Landroid/app/Activity;)V", "RoomCleanOrderViewHolder", "SortTouchHelperCallback", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotRoomCleanOrderAdapter extends RecyclerView.Adapter<RoomCleanOrderViewHolder> implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Activity mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<RobotCleanRoomItem> mRoomList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ItemTouchHelper mItemTouchHelper;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a mRoomCleanOrderListener;

    /* JADX INFO: compiled from: RobotRoomCleanOrderAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter$RoomCleanOrderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcu/a;", "data", "", "position", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemRobotRoomCleanOrderBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotRoomCleanOrderBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter;Lcom/tplink/iot/databinding/ItemRobotRoomCleanOrderBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class RoomCleanOrderViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotRoomCleanOrderBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotRoomCleanOrderAdapter f46980b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RoomCleanOrderViewHolder(RobotRoomCleanOrderAdapter robotRoomCleanOrderAdapter, ItemRobotRoomCleanOrderBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f46980b = robotRoomCleanOrderAdapter;
            this.mBinding = mBinding;
        }

        public final void k(RobotCleanRoomItem data, int i11) {
            j.h(data, "data");
            ItemRobotRoomCleanOrderBinding itemRobotRoomCleanOrderBinding = this.mBinding;
            itemRobotRoomCleanOrderBinding.d(data);
            itemRobotRoomCleanOrderBinding.e(Integer.valueOf(i11));
            itemRobotRoomCleanOrderBinding.executePendingBindings();
        }
    }

    /* JADX INFO: compiled from: RobotRoomCleanOrderAdapter.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter$SortTouchHelperCallback;", "Lcom/tplink/iot/adapter/home/ItemTouchHelperCallback2;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewHolder", "", "actionState", "Lpf0/j;", "onSelectedChanged", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "clearView", "target", "", "onMove", "Llp/s;", "itemCallbackListener", "<init>", "(Llp/s;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class SortTouchHelperCallback extends ItemTouchHelperCallback2 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SortTouchHelperCallback(s itemCallbackListener) {
            super(itemCallbackListener);
            j.h(itemCallbackListener, "itemCallbackListener");
        }

        @Override // com.tplink.iot.adapter.home.ItemTouchHelperCallback2, androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            j.h(recyclerView, "recyclerView");
            j.h(viewHolder, "viewHolder");
            super.clearView(recyclerView, viewHolder);
            View view = viewHolder.itemView;
            view.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.bg_robot_common_radius_10));
            view.setTranslationZ(0.0f);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }

        @Override // com.tplink.iot.adapter.home.ItemTouchHelperCallback2, androidx.recyclerview.widget.ItemTouchHelper.Callback
        public boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
            j.h(recyclerView, "recyclerView");
            j.h(viewHolder, "viewHolder");
            j.h(target, "target");
            return super.onMove(recyclerView, viewHolder, target);
        }

        @Override // com.tplink.iot.adapter.home.ItemTouchHelperCallback2, androidx.recyclerview.widget.ItemTouchHelper.Callback
        public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i11) {
            View view;
            super.onSelectedChanged(viewHolder, i11);
            if (viewHolder == null || (view = viewHolder.itemView) == null || i11 != 2) {
                return;
            }
            view.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.bg_robot_common_radius_10));
            view.setTranslationZ(30.0f);
        }
    }

    /* JADX INFO: compiled from: RobotRoomCleanOrderAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotRoomCleanOrderAdapter$a;", "", "", "Lcu/a;", "roomList", "Lpf0/j;", "L1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void L1(List<RobotCleanRoomItem> list);
    }

    public RobotRoomCleanOrderAdapter(Activity mContext) {
        j.h(mContext, "mContext");
        this.mContext = mContext;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void n(ItemRobotRoomCleanOrderBinding itemRobotRoomCleanOrderBinding, final RoomCleanOrderViewHolder roomCleanOrderViewHolder) {
        itemRobotRoomCleanOrderBinding.f36659a.setOnTouchListener(new View.OnTouchListener() { // from class: bu.h
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return RobotRoomCleanOrderAdapter.o(this.f1514a, roomCleanOrderViewHolder, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(RobotRoomCleanOrderAdapter this$0, RoomCleanOrderViewHolder viewHolder, View view, MotionEvent motionEvent) {
        j.h(this$0, "this$0");
        j.h(viewHolder, "$viewHolder");
        if (motionEvent.getAction() != 0) {
            return false;
        }
        ItemTouchHelper itemTouchHelper = this$0.mItemTouchHelper;
        if (itemTouchHelper != null) {
            itemTouchHelper.startDrag(viewHolder);
        }
        return true;
    }

    @Override // lp.s
    public void S(int i11, int i12) {
        List<RobotCleanRoomItem> list = this.mRoomList;
        if (list != null) {
            if (!(list.size() > i11 && list.size() > i12 && i11 != i12)) {
                list = null;
            }
            if (list != null) {
                Collections.swap(list, i11, i12);
                notifyItemMoved(i11, i12);
                a aVar = this.mRoomCleanOrderListener;
                if (aVar != null) {
                    aVar.L1(list);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RobotCleanRoomItem> list = this.mRoomList;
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
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(RoomCleanOrderViewHolder holder, int i11) {
        RobotCleanRoomItem robotCleanRoomItem;
        j.h(holder, "holder");
        List<RobotCleanRoomItem> list = this.mRoomList;
        if (list == null || (robotCleanRoomItem = (RobotCleanRoomItem) CollectionsKt___CollectionsKt.O(list, i11)) == null) {
            return;
        }
        holder.k(robotCleanRoomItem, i11 + 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public RoomCleanOrderViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemRobotRoomCleanOrderBinding binding = (ItemRobotRoomCleanOrderBinding) DataBindingUtil.inflate(LayoutInflater.from(this.mContext), R.layout.item_robot_room_clean_order, parent, false);
        j.g(binding, "binding");
        RoomCleanOrderViewHolder roomCleanOrderViewHolder = new RoomCleanOrderViewHolder(this, binding);
        n(binding, roomCleanOrderViewHolder);
        return roomCleanOrderViewHolder;
    }

    public final void r(a aVar) {
        this.mRoomCleanOrderListener = aVar;
    }

    public final void s(ItemTouchHelper touchHelper) {
        j.h(touchHelper, "touchHelper");
        this.mItemTouchHelper = touchHelper;
    }

    public final void t(List<RobotCleanRoomItem> list) {
        this.mRoomList = list;
        notifyDataSetChanged();
    }

    @Override // lp.s
    public void d(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // lp.s
    public void e(RecyclerView.ViewHolder viewHolder) {
    }
}
