package com.tplink.iot.robot.detail.adapter;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.ItemRobotMapShortcutBinding;
import com.tplink.iot.robot.detail.adapter.RobotMapShortcutAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import cu.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotMapShortcutAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0003\u001a'(B\u000f\u0012\u0006\u0010\u001e\u001a\u00020\u0019¢\u0006\u0004\b%\u0010&J\u001c\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\n\u0010\u0005\u001a\u00060\u0002R\u00020\u0000H\u0002J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bJ\u001c\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u001c\u0010\u0013\u001a\u00020\u00062\n\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u0014\u001a\u00020\bH\u0016J\u0014\u0010\u0018\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015R\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006)"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotMapShortcutAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/detail/adapter/RobotMapShortcutAdapter$RobotMapShortcutViewHolder;", "Lcom/tplink/iot/databinding/ItemRobotMapShortcutBinding;", "binding", "viewHolder", "Lpf0/j;", "n", "", "position", "s", "Lcom/tplink/iot/robot/detail/adapter/RobotMapShortcutAdapter$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "t", "Landroid/view/ViewGroup;", "parent", "viewType", "q", "holder", "p", "getItemCount", "", "Lcu/e;", "mapShortcutList", "r", "Landroid/content/Context;", "a", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "mContext", "b", "Ljava/util/List;", "mMapShortcutList", "c", "Lcom/tplink/iot/robot/detail/adapter/RobotMapShortcutAdapter$a;", "mMapShortcutSelectedListener", "<init>", "(Landroid/content/Context;)V", "RobotMapShortcutItemDecoration", "RobotMapShortcutViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMapShortcutAdapter extends RecyclerView.Adapter<RobotMapShortcutViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<e> mMapShortcutList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a mMapShortcutSelectedListener;

    /* JADX INFO: compiled from: RobotMapShortcutAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotMapShortcutAdapter$RobotMapShortcutItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$State;", DefaultStatesBean.KEY_STATE, "Lpf0/j;", "getItemOffsets", "", "a", "I", "mMarginSize", "<init>", "(I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class RobotMapShortcutItemDecoration extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int mMarginSize;

        public RobotMapShortcutItemDecoration(int i11) {
            this.mMarginSize = i11;
        }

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

    /* JADX INFO: compiled from: RobotMapShortcutAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotMapShortcutAdapter$RobotMapShortcutViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcu/e;", "data", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemRobotMapShortcutBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotMapShortcutBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/robot/detail/adapter/RobotMapShortcutAdapter;Lcom/tplink/iot/databinding/ItemRobotMapShortcutBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class RobotMapShortcutViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotMapShortcutBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotMapShortcutAdapter f46974b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RobotMapShortcutViewHolder(RobotMapShortcutAdapter robotMapShortcutAdapter, ItemRobotMapShortcutBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f46974b = robotMapShortcutAdapter;
            this.mBinding = mBinding;
        }

        public final void k(e data) {
            j.h(data, "data");
            ItemRobotMapShortcutBinding itemRobotMapShortcutBinding = this.mBinding;
            itemRobotMapShortcutBinding.d(data);
            itemRobotMapShortcutBinding.executePendingBindings();
        }
    }

    /* JADX INFO: compiled from: RobotMapShortcutAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotMapShortcutAdapter$a;", "", "", "mapId", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(String str);
    }

    public RobotMapShortcutAdapter(Context mContext) {
        j.h(mContext, "mContext");
        this.mContext = mContext;
    }

    private final void n(ItemRobotMapShortcutBinding itemRobotMapShortcutBinding, final RobotMapShortcutViewHolder robotMapShortcutViewHolder) {
        itemRobotMapShortcutBinding.f36613a.setOnClickListener(new View.OnClickListener() { // from class: bu.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotMapShortcutAdapter.o(this.f1512a, robotMapShortcutViewHolder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(RobotMapShortcutAdapter this$0, RobotMapShortcutViewHolder viewHolder, View view) {
        j.h(this$0, "this$0");
        j.h(viewHolder, "$viewHolder");
        this$0.s(viewHolder.getBindingAdapterPosition());
    }

    private final void s(int i11) {
        a aVar;
        List<e> list = this.mMapShortcutList;
        if (list != null) {
            if (i11 < list.size() && (aVar = this.mMapShortcutSelectedListener) != null) {
                aVar.a(list.get(i11).getMapId());
            }
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                list.get(i12).h(false);
            }
            list.get(Math.max(0, Math.min(list.size() - 1, i11))).h(true);
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<e> list = this.mMapShortcutList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(RobotMapShortcutViewHolder holder, int i11) {
        e eVar;
        j.h(holder, "holder");
        List<e> list = this.mMapShortcutList;
        if (list == null || (eVar = list.get(i11)) == null) {
            return;
        }
        holder.k(eVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public RobotMapShortcutViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemRobotMapShortcutBinding binding = (ItemRobotMapShortcutBinding) DataBindingUtil.inflate(LayoutInflater.from(this.mContext), R.layout.item_robot_map_shortcut, parent, false);
        j.g(binding, "binding");
        RobotMapShortcutViewHolder robotMapShortcutViewHolder = new RobotMapShortcutViewHolder(this, binding);
        n(binding, robotMapShortcutViewHolder);
        return robotMapShortcutViewHolder;
    }

    public final int r(List<e> mapShortcutList) {
        j.h(mapShortcutList, "mapShortcutList");
        this.mMapShortcutList = mapShortcutList;
        notifyDataSetChanged();
        int size = mapShortcutList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (mapShortcutList.get(i11).getMapSelected()) {
                return i11;
            }
        }
        return -1;
    }

    public final void t(a listener) {
        j.h(listener, "listener");
        this.mMapShortcutSelectedListener = listener;
    }
}
