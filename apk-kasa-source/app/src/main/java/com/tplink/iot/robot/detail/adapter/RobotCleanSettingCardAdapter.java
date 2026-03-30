package com.tplink.iot.robot.detail.adapter;

import android.app.Activity;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemRobotCleanSettingCardBinding;
import com.tplink.iot.robot.detail.adapter.RobotCleanSettingCardAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import cu.b;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotCleanSettingCardAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0003\u0013\u001d\u001eJ\u001c\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\n\u0010\u0005\u001a\u00060\u0002R\u00020\u0000H\u0002J\u001c\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u001c\u0010\u000f\u001a\u00020\u00062\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\u000e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\nR\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R*\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016j\n\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotCleanSettingCardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/detail/adapter/RobotCleanSettingCardAdapter$RobotCleanSettingCardViewHolder;", "Lcom/tplink/iot/databinding/ItemRobotCleanSettingCardBinding;", "binding", "viewHolder", "Lpf0/j;", "n", "Landroid/view/ViewGroup;", "parent", "", "viewType", "q", "holder", "position", "p", "getItemCount", "r", "Landroid/app/Activity;", "a", "Landroid/app/Activity;", "mContext", "Ljava/util/ArrayList;", "Lcu/b;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mSettingCardList", "c", "RobotCleanSettingCardItemDecoration", "RobotCleanSettingCardViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCleanSettingCardAdapter extends RecyclerView.Adapter<RobotCleanSettingCardViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Activity mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ArrayList<b> mSettingCardList;

    /* JADX INFO: compiled from: RobotCleanSettingCardAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotCleanSettingCardAdapter$RobotCleanSettingCardItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", DefaultStatesBean.KEY_STATE, "Lpf0/j;", "getItemOffsets", "", "a", "I", "mMarginSize", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class RobotCleanSettingCardItemDecoration extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int mMarginSize;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            j.h(outRect, "outRect");
            j.h(view, "view");
            j.h(parent, "parent");
            j.h(state, "state");
            if (parent.getChildAdapterPosition(view) == 0) {
                outRect.left = this.mMarginSize;
            }
            outRect.right = this.mMarginSize;
        }
    }

    /* JADX INFO: compiled from: RobotCleanSettingCardAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotCleanSettingCardAdapter$RobotCleanSettingCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcu/b;", "data", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemRobotCleanSettingCardBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotCleanSettingCardBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/robot/detail/adapter/RobotCleanSettingCardAdapter;Lcom/tplink/iot/databinding/ItemRobotCleanSettingCardBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class RobotCleanSettingCardViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotCleanSettingCardBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotCleanSettingCardAdapter f46949b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RobotCleanSettingCardViewHolder(RobotCleanSettingCardAdapter robotCleanSettingCardAdapter, ItemRobotCleanSettingCardBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f46949b = robotCleanSettingCardAdapter;
            this.mBinding = mBinding;
        }

        public final void k(b data) {
            j.h(data, "data");
            ItemRobotCleanSettingCardBinding itemRobotCleanSettingCardBinding = this.mBinding;
            itemRobotCleanSettingCardBinding.d(data);
            itemRobotCleanSettingCardBinding.executePendingBindings();
        }
    }

    private final void n(ItemRobotCleanSettingCardBinding itemRobotCleanSettingCardBinding, final RobotCleanSettingCardViewHolder robotCleanSettingCardViewHolder) {
        itemRobotCleanSettingCardBinding.f36533c.setOnClickListener(new View.OnClickListener() { // from class: bu.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotCleanSettingCardAdapter.o(this.f1502a, robotCleanSettingCardViewHolder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(RobotCleanSettingCardAdapter this$0, RobotCleanSettingCardViewHolder viewHolder, View view) {
        j.h(this$0, "this$0");
        j.h(viewHolder, "$viewHolder");
        this$0.r(viewHolder.getBindingAdapterPosition());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<b> arrayList = this.mSettingCardList;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(RobotCleanSettingCardViewHolder holder, int i11) {
        j.h(holder, "holder");
        ArrayList<b> arrayList = this.mSettingCardList;
        if (arrayList != null) {
            b bVar = arrayList.get(i11);
            j.g(bVar, "it[position]");
            holder.k(bVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public RobotCleanSettingCardViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemRobotCleanSettingCardBinding binding = (ItemRobotCleanSettingCardBinding) DataBindingUtil.inflate(LayoutInflater.from(this.mContext), R.layout.item_robot_clean_setting_card, parent, false);
        j.g(binding, "binding");
        RobotCleanSettingCardViewHolder robotCleanSettingCardViewHolder = new RobotCleanSettingCardViewHolder(this, binding);
        n(binding, robotCleanSettingCardViewHolder);
        return robotCleanSettingCardViewHolder;
    }

    public final void r(int i11) {
        ArrayList<b> arrayList = this.mSettingCardList;
        if (arrayList != null) {
            int size = arrayList.size();
            int i12 = 0;
            while (i12 < size) {
                arrayList.get(i12).e(i12 == i11);
                i12++;
            }
            notifyDataSetChanged();
        }
    }
}
