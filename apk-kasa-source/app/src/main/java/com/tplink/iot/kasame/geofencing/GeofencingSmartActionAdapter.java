package com.tplink.iot.kasame.geofencing;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.databinding.ItemGeofencingSmartActionBinding;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.viewmodel.smart.SmartActionViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: GeofencingSmartActionAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002+\u0016B\u001f\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\u0006\u0010\u001c\u001a\u00020\u0019\u0012\u0006\u0010 \u001a\u00020\u001d¢\u0006\u0004\b)\u0010*J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u0016\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R2\u0010(\u001a\u001e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00120#j\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0012`%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006,"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/GeofencingSmartActionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/kasame/geofencing/GeofencingSmartActionAdapter$GeofencingSmartActionViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "s", "holder", "position", "Lpf0/j;", "p", "getItemCount", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfos", "t", "smartInfo", "", "succeed", "o", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "b", "Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;", "mSmartActionViewModel", "Lcom/tplink/iot/kasame/geofencing/GeofencingSmartActionAdapter$a;", "c", "Lcom/tplink/iot/kasame/geofencing/GeofencingSmartActionAdapter$a;", "onSmartItemClickListener", "d", "Ljava/util/List;", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "e", "Ljava/util/LinkedHashMap;", "enableSmartInfoMap", "<init>", "(Landroid/content/Context;Lcom/tplink/iot/viewmodel/smart/SmartActionViewModel;Lcom/tplink/iot/kasame/geofencing/GeofencingSmartActionAdapter$a;)V", "GeofencingSmartActionViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GeofencingSmartActionAdapter extends RecyclerView.Adapter<GeofencingSmartActionViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final SmartActionViewModel mSmartActionViewModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a onSmartItemClickListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private List<? extends SmartInfo> smartInfos;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private LinkedHashMap<String, Boolean> enableSmartInfoMap;

    /* JADX INFO: compiled from: GeofencingSmartActionAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/GeofencingSmartActionAdapter$GeofencingSmartActionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/databinding/ItemGeofencingSmartActionBinding;", "a", "Lcom/tplink/iot/databinding/ItemGeofencingSmartActionBinding;", "k", "()Lcom/tplink/iot/databinding/ItemGeofencingSmartActionBinding;", "itemview", "<init>", "(Lcom/tplink/iot/databinding/ItemGeofencingSmartActionBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class GeofencingSmartActionViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemGeofencingSmartActionBinding itemview;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GeofencingSmartActionViewHolder(ItemGeofencingSmartActionBinding itemview) {
            super(itemview.getRoot());
            kotlin.jvm.internal.j.h(itemview, "itemview");
            this.itemview = itemview;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ItemGeofencingSmartActionBinding getItemview() {
            return this.itemview;
        }
    }

    /* JADX INFO: compiled from: GeofencingSmartActionAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\n"}, d2 = {"Lcom/tplink/iot/kasame/geofencing/GeofencingSmartActionAdapter$a;", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "smartInfo", "Landroid/widget/CompoundButton;", "buttonView", "", "isChecked", "Lpf0/j;", "a6", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a6(SmartInfo smartInfo, CompoundButton compoundButton, boolean z11);
    }

    public GeofencingSmartActionAdapter(Context context, SmartActionViewModel mSmartActionViewModel, a onSmartItemClickListener) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(mSmartActionViewModel, "mSmartActionViewModel");
        kotlin.jvm.internal.j.h(onSmartItemClickListener, "onSmartItemClickListener");
        this.context = context;
        this.mSmartActionViewModel = mSmartActionViewModel;
        this.onSmartItemClickListener = onSmartItemClickListener;
        this.smartInfos = kotlin.collections.r.i();
        this.enableSmartInfoMap = new LinkedHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(GeofencingSmartActionAdapter this$0, SmartInfo smartInfo, CompoundButton buttonView, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(smartInfo, "$smartInfo");
        a aVar = this$0.onSmartItemClickListener;
        kotlin.jvm.internal.j.g(buttonView, "buttonView");
        aVar.a6(smartInfo, buttonView, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(GeofencingSmartActionAdapter this$0, SmartInfo smartInfo, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(smartInfo, "$smartInfo");
        this$0.context.startActivity(SmartActionDetailActivity.INSTANCE.f(this$0.context, 4, smartInfo, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.smartInfos.size();
    }

    public final void o(SmartInfo smartInfo, boolean z11) {
        kotlin.jvm.internal.j.h(smartInfo, "smartInfo");
        this.enableSmartInfoMap.put(smartInfo.getId(), Boolean.valueOf(z11));
        int size = this.smartInfos.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (kotlin.jvm.internal.j.c(this.smartInfos.get(i11).getId(), smartInfo.getId())) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 != -1) {
            notifyItemChanged(i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(GeofencingSmartActionViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        final SmartInfo smartInfo = this.smartInfos.get(i11);
        holder.getItemview().f36335d.setText(smartInfo.getName());
        holder.getItemview().f36333b.setText(this.mSmartActionViewModel.G(smartInfo));
        holder.getItemview().f36332a.setChecked(kotlin.jvm.internal.j.c(this.enableSmartInfoMap.get(smartInfo.getId()), Boolean.TRUE));
        holder.getItemview().f36332a.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.kasame.geofencing.s
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                GeofencingSmartActionAdapter.q(this.f46107a, smartInfo, compoundButton, z11);
            }
        });
        holder.getItemview().getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasame.geofencing.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GeofencingSmartActionAdapter.r(this.f46109a, smartInfo, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public GeofencingSmartActionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemGeofencingSmartActionBinding itemGeofencingSmartActionBindingD = ItemGeofencingSmartActionBinding.d(LayoutInflater.from(this.context), parent, false);
        kotlin.jvm.internal.j.g(itemGeofencingSmartActionBindingD, "inflate(LayoutInflater.f…(context), parent, false)");
        return new GeofencingSmartActionViewHolder(itemGeofencingSmartActionBindingD);
    }

    public final void t(List<? extends SmartInfo> smartInfos) {
        kotlin.jvm.internal.j.h(smartInfos, "smartInfos");
        this.smartInfos = smartInfos;
        notifyDataSetChanged();
    }
}
