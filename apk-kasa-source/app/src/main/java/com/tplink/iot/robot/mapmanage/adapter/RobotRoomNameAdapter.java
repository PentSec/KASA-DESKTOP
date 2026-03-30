package com.tplink.iot.robot.mapmanage.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.databinding.ItemRobotPartitionIconBinding;
import com.tplink.iot.robot.mapmanage.adapter.RobotRoomNameAdapter;
import com.tplink.kasa_android.R;
import fu.RobotPartitionIconBean;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotRoomNameAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0012 B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\u001c\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\n\u0010\u0005\u001a\u00060\u0002R\u00020\u0000H\u0002J\u001c\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u001c\u0010\u000f\u001a\u00020\u00062\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomNameAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomNameAdapter$RobotPartitionIconItemViewHolder;", "Lcom/tplink/iot/databinding/ItemRobotPartitionIconBinding;", "binding", "viewHolder", "Lpf0/j;", "n", "Landroid/view/ViewGroup;", "parent", "", "viewType", "q", "holder", "position", "p", "getItemCount", "Landroid/content/Context;", "a", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "mContext", "Ljava/util/ArrayList;", "Lfu/a;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mPartitionIconList", "<init>", "(Landroid/content/Context;)V", "c", "RobotPartitionIconItemViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotRoomNameAdapter extends RecyclerView.Adapter<RobotPartitionIconItemViewHolder> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<RobotPartitionIconBean> mPartitionIconList;

    /* JADX INFO: compiled from: RobotRoomNameAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomNameAdapter$RobotPartitionIconItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lfu/a;", "data", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemRobotPartitionIconBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotPartitionIconBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomNameAdapter;Lcom/tplink/iot/databinding/ItemRobotPartitionIconBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class RobotPartitionIconItemViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotPartitionIconBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotRoomNameAdapter f47437b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RobotPartitionIconItemViewHolder(RobotRoomNameAdapter robotRoomNameAdapter, ItemRobotPartitionIconBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f47437b = robotRoomNameAdapter;
            this.mBinding = mBinding;
        }

        public final void k(RobotPartitionIconBean data) {
            j.h(data, "data");
            ItemRobotPartitionIconBinding itemRobotPartitionIconBinding = this.mBinding;
            itemRobotPartitionIconBinding.d(data);
            itemRobotPartitionIconBinding.executePendingBindings();
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.robot.mapmanage.adapter.RobotRoomNameAdapter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotRoomNameAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomNameAdapter$a;", "", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final int a(String name) {
            j.h(name, "name");
            return R.mipmap.iot_fan_36;
        }

        private Companion() {
        }
    }

    public RobotRoomNameAdapter(Context mContext) {
        j.h(mContext, "mContext");
        this.mContext = mContext;
        ArrayList<RobotPartitionIconBean> arrayList = new ArrayList<>();
        String[] stringArray = mContext.getResources().getStringArray(R.array.robot_room_name_array);
        j.g(stringArray, "mContext.resources.getSt…ay.robot_room_name_array)");
        for (String name : stringArray) {
            j.g(name, "name");
            arrayList.add(new RobotPartitionIconBean(name, INSTANCE.a(name), false, 4, null));
        }
        this.mPartitionIconList = arrayList;
    }

    private final void n(ItemRobotPartitionIconBinding itemRobotPartitionIconBinding, final RobotPartitionIconItemViewHolder robotPartitionIconItemViewHolder) {
        itemRobotPartitionIconBinding.f36630b.setOnClickListener(new View.OnClickListener() { // from class: eu.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotRoomNameAdapter.o(this.f75428a, robotPartitionIconItemViewHolder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(RobotRoomNameAdapter this$0, RobotPartitionIconItemViewHolder viewHolder, View view) {
        j.h(this$0, "this$0");
        j.h(viewHolder, "$viewHolder");
        Iterator<RobotPartitionIconBean> it = this$0.mPartitionIconList.iterator();
        while (it.hasNext()) {
            it.next().d(false);
        }
        this$0.mPartitionIconList.get(viewHolder.getBindingAdapterPosition()).d(true);
        this$0.notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mPartitionIconList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(RobotPartitionIconItemViewHolder holder, int i11) {
        j.h(holder, "holder");
        RobotPartitionIconBean robotPartitionIconBean = this.mPartitionIconList.get(i11);
        j.g(robotPartitionIconBean, "mPartitionIconList[position]");
        holder.k(robotPartitionIconBean);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public RobotPartitionIconItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemRobotPartitionIconBinding binding = (ItemRobotPartitionIconBinding) DataBindingUtil.inflate(LayoutInflater.from(this.mContext), R.layout.item_robot_partition_icon, parent, false);
        j.g(binding, "binding");
        RobotPartitionIconItemViewHolder robotPartitionIconItemViewHolder = new RobotPartitionIconItemViewHolder(this, binding);
        n(binding, robotPartitionIconItemViewHolder);
        return robotPartitionIconItemViewHolder;
    }
}
