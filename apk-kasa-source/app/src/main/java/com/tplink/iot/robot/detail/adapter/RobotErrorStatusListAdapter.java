package com.tplink.iot.robot.detail.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.databinding.ItemRobotErrorStatusBinding;
import com.tplink.iot.robot.detail.adapter.RobotErrorStatusListAdapter;
import com.tplink.iot.robot.detail.model.RobotErrorInfo;
import com.tplink.kasa_android.R;
import cu.RobotErrorStatusItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.s;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotErrorStatusListAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002%\u0019B\u000f\u0012\u0006\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b#\u0010$J\u001c\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\n\u0010\u0005\u001a\u00060\u0002R\u00020\u0000H\u0003J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u001c\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u001c\u0010\u0012\u001a\u00020\u00062\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\u0016\u0010\u0017\u001a\u00020\u00062\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter$ErrorStatusListViewHolder;", "Lcom/tplink/iot/databinding/ItemRobotErrorStatusBinding;", "binding", "viewHolder", "Lpf0/j;", "o", "Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "t", "Landroid/view/ViewGroup;", "parent", "", "viewType", "s", "holder", "position", "r", "getItemCount", "", "Lcom/tplink/iot/robot/detail/model/RobotErrorInfo;", "errorStatusList", "u", "Landroid/content/Context;", "a", "Landroid/content/Context;", "mContext", "Lcu/d;", "b", "Ljava/util/List;", "mErrorStatusItemList", "c", "Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter$a;", "mListener", "<init>", "(Landroid/content/Context;)V", "ErrorStatusListViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotErrorStatusListAdapter extends RecyclerView.Adapter<ErrorStatusListViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<RobotErrorStatusItem> mErrorStatusItemList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a mListener;

    /* JADX INFO: compiled from: RobotErrorStatusListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter$ErrorStatusListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcu/d;", "data", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemRobotErrorStatusBinding;", "a", "Lcom/tplink/iot/databinding/ItemRobotErrorStatusBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter;Lcom/tplink/iot/databinding/ItemRobotErrorStatusBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class ErrorStatusListViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemRobotErrorStatusBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotErrorStatusListAdapter f46968b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorStatusListViewHolder(RobotErrorStatusListAdapter robotErrorStatusListAdapter, ItemRobotErrorStatusBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f46968b = robotErrorStatusListAdapter;
            this.mBinding = mBinding;
        }

        public final void k(RobotErrorStatusItem data) {
            j.h(data, "data");
            ItemRobotErrorStatusBinding itemRobotErrorStatusBinding = this.mBinding;
            itemRobotErrorStatusBinding.d(data);
            itemRobotErrorStatusBinding.executePendingBindings();
        }
    }

    /* JADX INFO: compiled from: RobotErrorStatusListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/robot/detail/adapter/RobotErrorStatusListAdapter$a;", "", "", FirebaseAnalytics.Param.INDEX, "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(int i11);

        void b(int i11);
    }

    public RobotErrorStatusListAdapter(Context mContext) {
        j.h(mContext, "mContext");
        this.mContext = mContext;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void o(ItemRobotErrorStatusBinding itemRobotErrorStatusBinding, final ErrorStatusListViewHolder errorStatusListViewHolder) {
        itemRobotErrorStatusBinding.f36568b.setOnClickListener(new View.OnClickListener() { // from class: bu.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotErrorStatusListAdapter.p(this.f1508a, errorStatusListViewHolder, view);
            }
        });
        itemRobotErrorStatusBinding.f36570d.setOnClickListener(new View.OnClickListener() { // from class: bu.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotErrorStatusListAdapter.q(this.f1510a, errorStatusListViewHolder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(RobotErrorStatusListAdapter this$0, ErrorStatusListViewHolder viewHolder, View view) {
        j.h(this$0, "this$0");
        j.h(viewHolder, "$viewHolder");
        a aVar = this$0.mListener;
        if (aVar != null) {
            aVar.b(viewHolder.getBindingAdapterPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(RobotErrorStatusListAdapter this$0, ErrorStatusListViewHolder viewHolder, View view) {
        j.h(this$0, "this$0");
        j.h(viewHolder, "$viewHolder");
        a aVar = this$0.mListener;
        if (aVar != null) {
            aVar.a(viewHolder.getBindingAdapterPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RobotErrorStatusItem> list = this.mErrorStatusItemList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ErrorStatusListViewHolder holder, int i11) {
        RobotErrorStatusItem robotErrorStatusItem;
        j.h(holder, "holder");
        List<RobotErrorStatusItem> list = this.mErrorStatusItemList;
        if (list == null || (robotErrorStatusItem = (RobotErrorStatusItem) CollectionsKt___CollectionsKt.O(list, i11)) == null) {
            return;
        }
        holder.k(robotErrorStatusItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public ErrorStatusListViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemRobotErrorStatusBinding binding = (ItemRobotErrorStatusBinding) DataBindingUtil.inflate(LayoutInflater.from(this.mContext), R.layout.item_robot_error_status, parent, false);
        j.g(binding, "binding");
        ErrorStatusListViewHolder errorStatusListViewHolder = new ErrorStatusListViewHolder(this, binding);
        o(binding, errorStatusListViewHolder);
        return errorStatusListViewHolder;
    }

    public final void t(a listener) {
        j.h(listener, "listener");
        this.mListener = listener;
    }

    public final void u(List<RobotErrorInfo> list) {
        ArrayList arrayList;
        if (list != null) {
            List<RobotErrorInfo> list2 = list;
            arrayList = new ArrayList(s.s(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(RobotErrorStatusItem.INSTANCE.a((RobotErrorInfo) it.next()));
            }
        } else {
            arrayList = null;
        }
        this.mErrorStatusItemList = arrayList;
        notifyDataSetChanged();
    }
}
