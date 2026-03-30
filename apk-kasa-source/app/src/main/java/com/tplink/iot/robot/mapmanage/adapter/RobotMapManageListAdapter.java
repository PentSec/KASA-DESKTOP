package com.tplink.iot.robot.mapmanage.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.ItemRobotMapInManageBinding;
import com.tplink.iot.robot.mapmanage.adapter.RobotMapManageListAdapter;
import com.tplink.kasa_android.R;
import cu.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotMapManageListAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0019&B\u000f\u0012\u0006\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b$\u0010%J\u001c\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\n\u0010\u0005\u001a\u00060\u0002R\u00020\u0000H\u0002J\u001c\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u001c\u0010\u000f\u001a\u00020\u00062\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011J\u0014\u0010\u0017\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006'"}, d2 = {"Lcom/tplink/iot/robot/mapmanage/adapter/RobotMapManageListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/mapmanage/adapter/RobotMapManageListAdapter$RobotMapManageItemViewHolder;", "Lcom/tplink/iot/databinding/ItemRobotMapInManageBinding;", "binding", "viewHolder", "Lpf0/j;", "p", "Landroid/view/ViewGroup;", "parent", "", "viewType", "u", "holder", "position", "t", "getItemCount", "Lcom/tplink/iot/robot/mapmanage/adapter/RobotMapManageListAdapter$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "w", "", "Lcu/e;", "mapList", "v", "Landroid/content/Context;", "a", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "mContext", "b", "Ljava/util/List;", "mMapList", "c", "Lcom/tplink/iot/robot/mapmanage/adapter/RobotMapManageListAdapter$a;", "mOnRobotMapSelectedListener", "<init>", "(Landroid/content/Context;)V", "RobotMapManageItemViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMapManageListAdapter extends RecyclerView.Adapter<RobotMapManageItemViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<e> mMapList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a mOnRobotMapSelectedListener;

    /* JADX INFO: compiled from: RobotMapManageListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/robot/mapmanage/adapter/RobotMapManageListAdapter$RobotMapManageItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcu/e;", "data", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemRobotMapInManageBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotMapInManageBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/robot/mapmanage/adapter/RobotMapManageListAdapter;Lcom/tplink/iot/databinding/ItemRobotMapInManageBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class RobotMapManageItemViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotMapInManageBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotMapManageListAdapter f47426b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RobotMapManageItemViewHolder(RobotMapManageListAdapter robotMapManageListAdapter, ItemRobotMapInManageBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f47426b = robotMapManageListAdapter;
            this.mBinding = mBinding;
        }

        public final void k(e data) {
            j.h(data, "data");
            ItemRobotMapInManageBinding itemRobotMapInManageBinding = this.mBinding;
            itemRobotMapInManageBinding.d(data);
            itemRobotMapInManageBinding.executePendingBindings();
        }
    }

    /* JADX INFO: compiled from: RobotMapManageListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H&¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/robot/mapmanage/adapter/RobotMapManageListAdapter$a;", "", "", "selectedMapId", "Lpf0/j;", "b", "mapId", "mapName", "a", "deletedMapId", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(String str, String str2);

        void b(String str);

        void c(String str);
    }

    public RobotMapManageListAdapter(Context mContext) {
        j.h(mContext, "mContext");
        this.mContext = mContext;
    }

    private final void p(ItemRobotMapInManageBinding itemRobotMapInManageBinding, final RobotMapManageItemViewHolder robotMapManageItemViewHolder) {
        itemRobotMapInManageBinding.f36603d.setOnClickListener(new View.OnClickListener() { // from class: eu.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotMapManageListAdapter.r(robotMapManageItemViewHolder, this, view);
            }
        });
        itemRobotMapInManageBinding.f36604e.setOnClickListener(new View.OnClickListener() { // from class: eu.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotMapManageListAdapter.s(this.f75422a, robotMapManageItemViewHolder, view);
            }
        });
        itemRobotMapInManageBinding.f36600a.setOnClickListener(new View.OnClickListener() { // from class: eu.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotMapManageListAdapter.q(this.f75424a, robotMapManageItemViewHolder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(RobotMapManageListAdapter this$0, RobotMapManageItemViewHolder viewHolder, View view) {
        e eVar;
        String mapId;
        a aVar;
        j.h(this$0, "this$0");
        j.h(viewHolder, "$viewHolder");
        List<e> list = this$0.mMapList;
        if (list == null || (eVar = (e) CollectionsKt___CollectionsKt.O(list, viewHolder.getBindingAdapterPosition())) == null || (mapId = eVar.getMapId()) == null || (aVar = this$0.mOnRobotMapSelectedListener) == null) {
            return;
        }
        aVar.c(mapId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(RobotMapManageItemViewHolder viewHolder, RobotMapManageListAdapter this$0, View view) {
        e eVar;
        a aVar;
        j.h(viewHolder, "$viewHolder");
        j.h(this$0, "this$0");
        int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
        List<e> list = this$0.mMapList;
        if (list == null || (eVar = (e) CollectionsKt___CollectionsKt.O(list, bindingAdapterPosition)) == null) {
            return;
        }
        String mapId = eVar.getMapId();
        if (!eVar.getMapSelected()) {
            mapId = null;
        }
        if (mapId == null || (aVar = this$0.mOnRobotMapSelectedListener) == null) {
            return;
        }
        aVar.b(mapId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(RobotMapManageListAdapter this$0, RobotMapManageItemViewHolder viewHolder, View view) {
        e eVar;
        a aVar;
        j.h(this$0, "this$0");
        j.h(viewHolder, "$viewHolder");
        List<e> list = this$0.mMapList;
        if (list == null || (eVar = (e) CollectionsKt___CollectionsKt.O(list, viewHolder.getBindingAdapterPosition())) == null || (aVar = this$0.mOnRobotMapSelectedListener) == null) {
            return;
        }
        aVar.a(eVar.getMapId(), eVar.getMapName());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<e> list = this.mMapList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(RobotMapManageItemViewHolder holder, int i11) {
        e eVar;
        j.h(holder, "holder");
        List<e> list = this.mMapList;
        if (list == null || (eVar = list.get(i11)) == null) {
            return;
        }
        holder.k(eVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public RobotMapManageItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemRobotMapInManageBinding binding = (ItemRobotMapInManageBinding) DataBindingUtil.inflate(LayoutInflater.from(this.mContext), R.layout.item_robot_map_in_manage, parent, false);
        j.g(binding, "binding");
        RobotMapManageItemViewHolder robotMapManageItemViewHolder = new RobotMapManageItemViewHolder(this, binding);
        p(binding, robotMapManageItemViewHolder);
        return robotMapManageItemViewHolder;
    }

    public final void v(List<e> mapList) {
        j.h(mapList, "mapList");
        this.mMapList = mapList;
        notifyDataSetChanged();
    }

    public final void w(a listener) {
        j.h(listener, "listener");
        this.mOnRobotMapSelectedListener = listener;
    }
}
