package com.tplink.iot.kasame.geofencing;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.databinding.ItemGeofencingEnabledSmartActionBinding;
import com.tplink.iot.mfa.accountsetting.view.TerminalListItemDecoration;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofencingEnabledSmartActionAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002!\"B!\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/GeofencingEnabledSmartActionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/kasame/geofencing/GeofencingEnabledSmartActionAdapter$GeofencingEnabledSmartActionViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "holder", "position", "Lpf0/j;", "n", "getItemCount", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfoList", "q", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "b", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mSmartActionViewModel", "", "c", "Z", "enabledList", "d", "Ljava/util/List;", "<init>", "(Landroid/content/Context;Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;Z)V", "GeofencingEnabledSmartActionViewHolder", "UnScrollableLinearLayoutManager", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GeofencingEnabledSmartActionAdapter extends RecyclerView.Adapter<GeofencingEnabledSmartActionViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SmartActionViewModel mSmartActionViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean enabledList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private List<? extends SmartInfo> smartInfoList;

    /* JADX INFO: compiled from: GeofencingEnabledSmartActionAdapter.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/GeofencingEnabledSmartActionAdapter$GeofencingEnabledSmartActionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "Lpf0/j;", "k", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "b", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mSmartActionViewModel", "Lcom/tplink/iot/databinding/ItemGeofencingEnabledSmartActionBinding;", "c", "Lcom/tplink/iot/databinding/ItemGeofencingEnabledSmartActionBinding;", "l", "()Lcom/tplink/iot/databinding/ItemGeofencingEnabledSmartActionBinding;", "item", "", "d", "Z", "enabledList", "<init>", "(Landroid/content/Context;Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;Lcom/tplink/iot/databinding/ItemGeofencingEnabledSmartActionBinding;Z)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class GeofencingEnabledSmartActionViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Context context;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final SmartActionViewModel mSmartActionViewModel;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final ItemGeofencingEnabledSmartActionBinding item;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final boolean enabledList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GeofencingEnabledSmartActionViewHolder(Context context, SmartActionViewModel mSmartActionViewModel, ItemGeofencingEnabledSmartActionBinding item, boolean z11) {
            super(item.getRoot());
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(mSmartActionViewModel, "mSmartActionViewModel");
            kotlin.jvm.internal.j.h(item, "item");
            this.context = context;
            this.mSmartActionViewModel = mSmartActionViewModel;
            this.item = item;
            this.enabledList = z11;
        }

        public final void k(SmartInfo smartInfo) {
            kotlin.jvm.internal.j.h(smartInfo, "smartInfo");
            this.item.f36323a.setAdapter(new TerminalTriggerAdapter(this.context, smartInfo, this.mSmartActionViewModel, this.enabledList));
            this.item.f36323a.setLayoutManager(new UnScrollableLinearLayoutManager(this.context));
            this.item.f36323a.addItemDecoration(new TerminalListItemDecoration(this.context));
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final ItemGeofencingEnabledSmartActionBinding getItem() {
            return this.item;
        }
    }

    /* JADX INFO: compiled from: GeofencingEnabledSmartActionAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/GeofencingEnabledSmartActionAdapter$UnScrollableLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "canScrollVertically", "", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class UnScrollableLinearLayoutManager extends LinearLayoutManager {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnScrollableLinearLayoutManager(Context context) {
            super(context);
            kotlin.jvm.internal.j.h(context, "context");
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            return false;
        }
    }

    public /* synthetic */ GeofencingEnabledSmartActionAdapter(Context context, SmartActionViewModel smartActionViewModel, boolean z11, int i11, kotlin.jvm.internal.f fVar) {
        this(context, smartActionViewModel, (i11 & 4) != 0 ? false : z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(GeofencingEnabledSmartActionAdapter this$0, SmartInfo smartInfo, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(smartInfo, "$smartInfo");
        this$0.context.startActivity(SmartActionDetailActivity.INSTANCE.f(this$0.context, 4, smartInfo, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.smartInfoList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(GeofencingEnabledSmartActionViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        final SmartInfo smartInfo = this.smartInfoList.get(i11);
        holder.getItem().f(smartInfo);
        holder.getItem().f36325c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasame.geofencing.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GeofencingEnabledSmartActionAdapter.o(this.f46041a, smartInfo, view);
            }
        });
        holder.k(smartInfo);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public GeofencingEnabledSmartActionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        Context context = this.context;
        SmartActionViewModel smartActionViewModel = this.mSmartActionViewModel;
        ItemGeofencingEnabledSmartActionBinding itemGeofencingEnabledSmartActionBindingD = ItemGeofencingEnabledSmartActionBinding.d(LayoutInflater.from(context), parent, false);
        kotlin.jvm.internal.j.g(itemGeofencingEnabledSmartActionBindingD, "inflate(LayoutInflater.f…(context), parent, false)");
        return new GeofencingEnabledSmartActionViewHolder(context, smartActionViewModel, itemGeofencingEnabledSmartActionBindingD, this.enabledList);
    }

    public final void q(List<? extends SmartInfo> smartInfoList) {
        kotlin.jvm.internal.j.h(smartInfoList, "smartInfoList");
        this.smartInfoList = smartInfoList;
        notifyDataSetChanged();
    }

    public GeofencingEnabledSmartActionAdapter(Context context, SmartActionViewModel mSmartActionViewModel, boolean z11) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(mSmartActionViewModel, "mSmartActionViewModel");
        this.context = context;
        this.mSmartActionViewModel = mSmartActionViewModel;
        this.enabledList = z11;
        this.smartInfoList = kotlin.collections.r.i();
    }
}
