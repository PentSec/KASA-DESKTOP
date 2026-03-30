package com.tplink.iot.robot.mapmanage.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.robot.mapmanage.adapter.RobotRoomColorAdapter;
import com.tplink.iot.robot.mapmanage.widget.RobotPartitionColorSelectorView;
import com.tplink.kasa_android.R;
import com.tplink.libtprobotmapcommon.enumclass.RobotRoomColor;
import fu.RobotRoomColorItem;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotRoomColorAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0018(B\u000f\u0012\u0006\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0014\u0010\b\u001a\u00020\u00052\n\u0010\u0007\u001a\u00060\u0002R\u00020\u0000H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u001c\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\u001c\u0010\u0012\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\u0010\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR$\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006)"}, d2 = {"Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomColorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomColorAdapter$RobotRoomColorItemViewHolder;", "", FirebaseAnalytics.Param.INDEX, "Lpf0/j;", "r", "viewHolder", "n", "Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomColorAdapter$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "s", "Landroid/view/ViewGroup;", "parent", "viewType", "q", "holder", "position", "p", "getItemCount", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotRoomColor;", "roomColor", "t", "Landroid/content/Context;", "a", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "mContext", "Ljava/util/ArrayList;", "Lfu/b;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mRoomColorList", "c", "Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomColorAdapter$a;", "mEditRoomColorListener", "<init>", "(Landroid/content/Context;)V", "RobotRoomColorItemViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotRoomColorAdapter extends RecyclerView.Adapter<RobotRoomColorItemViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<RobotRoomColorItem> mRoomColorList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a mEditRoomColorListener;

    /* JADX INFO: compiled from: RobotRoomColorAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomColorAdapter$RobotRoomColorItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "a", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Lcom/tplink/iot/robot/mapmanage/widget/RobotPartitionColorSelectorView;", "b", "Lcom/tplink/iot/robot/mapmanage/widget/RobotPartitionColorSelectorView;", "k", "()Lcom/tplink/iot/robot/mapmanage/widget/RobotPartitionColorSelectorView;", "colorSelectorView", "<init>", "(Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomColorAdapter;Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class RobotRoomColorItemViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final View view;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final RobotPartitionColorSelectorView colorSelectorView;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ RobotRoomColorAdapter f47432c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RobotRoomColorItemViewHolder(RobotRoomColorAdapter robotRoomColorAdapter, View view) {
            super(view);
            j.h(view, "view");
            this.f47432c = robotRoomColorAdapter;
            this.view = view;
            View viewFindViewById = view.findViewById(R.id.view_partition_color_selector);
            j.g(viewFindViewById, "view.findViewById(\n     …_color_selector\n        )");
            this.colorSelectorView = (RobotPartitionColorSelectorView) viewFindViewById;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final RobotPartitionColorSelectorView getColorSelectorView() {
            return this.colorSelectorView;
        }
    }

    /* JADX INFO: compiled from: RobotRoomColorAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/robot/mapmanage/adapter/RobotRoomColorAdapter$a;", "", "Lcom/tplink/libtprobotmapcommon/enumclass/RobotRoomColor;", "roomColor", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(RobotRoomColor robotRoomColor);
    }

    public RobotRoomColorAdapter(Context mContext) {
        j.h(mContext, "mContext");
        this.mContext = mContext;
        ArrayList<RobotRoomColorItem> arrayList = new ArrayList<>();
        arrayList.add(new RobotRoomColorItem(RobotRoomColor.ROOM_COLOR_1, false, 2, null));
        arrayList.add(new RobotRoomColorItem(RobotRoomColor.ROOM_COLOR_2, false, 2, null));
        arrayList.add(new RobotRoomColorItem(RobotRoomColor.ROOM_COLOR_3, false, 2, null));
        arrayList.add(new RobotRoomColorItem(RobotRoomColor.ROOM_COLOR_4, false, 2, null));
        arrayList.add(new RobotRoomColorItem(RobotRoomColor.ROOM_COLOR_5, false, 2, null));
        this.mRoomColorList = arrayList;
    }

    private final void n(final RobotRoomColorItemViewHolder robotRoomColorItemViewHolder) {
        robotRoomColorItemViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: eu.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotRoomColorAdapter.o(this.f75426a, robotRoomColorItemViewHolder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(RobotRoomColorAdapter this$0, RobotRoomColorItemViewHolder viewHolder, View view) {
        j.h(this$0, "this$0");
        j.h(viewHolder, "$viewHolder");
        this$0.r(viewHolder.getBindingAdapterPosition());
    }

    private final void r(int i11) {
        Iterator<T> it = this.mRoomColorList.iterator();
        while (it.hasNext()) {
            ((RobotRoomColorItem) it.next()).c(false);
        }
        RobotRoomColorItem robotRoomColorItem = (RobotRoomColorItem) CollectionsKt___CollectionsKt.O(this.mRoomColorList, i11);
        if (robotRoomColorItem == null) {
            robotRoomColorItem = (RobotRoomColorItem) CollectionsKt___CollectionsKt.N(this.mRoomColorList);
        }
        if (robotRoomColorItem != null) {
            robotRoomColorItem.c(true);
            a aVar = this.mEditRoomColorListener;
            if (aVar != null) {
                aVar.a(robotRoomColorItem.getColor());
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mRoomColorList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(RobotRoomColorItemViewHolder holder, int i11) {
        j.h(holder, "holder");
        RobotPartitionColorSelectorView colorSelectorView = holder.getColorSelectorView();
        RobotRoomColorItem robotRoomColorItem = this.mRoomColorList.get(i11);
        j.g(robotRoomColorItem, "mRoomColorList[position]");
        RobotRoomColorItem robotRoomColorItem2 = robotRoomColorItem;
        int color = ContextCompat.getColor(this.mContext, robotRoomColorItem2.getColor().getColorId());
        colorSelectorView.setColorSelected(robotRoomColorItem2.getSelected());
        colorSelectorView.setInnerColor(color);
        colorSelectorView.setOutlineColor(color);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public RobotRoomColorItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View view = LayoutInflater.from(this.mContext).inflate(R.layout.item_robot_partition_color, parent, false);
        j.g(view, "view");
        RobotRoomColorItemViewHolder robotRoomColorItemViewHolder = new RobotRoomColorItemViewHolder(this, view);
        n(robotRoomColorItemViewHolder);
        return robotRoomColorItemViewHolder;
    }

    public final void s(a aVar) {
        this.mEditRoomColorListener = aVar;
    }

    public final void t(RobotRoomColor robotRoomColor) {
        Iterator<RobotRoomColorItem> it = this.mRoomColorList.iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else {
                if (robotRoomColor != null && it.next().getColor().getColorId() == robotRoomColor.getColorId()) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        r(i11);
    }
}
