package com.tplink.iot.view.iotplug.energymonitor.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.kasadevices.tapoplug.view.monitoring.BillSyncToPlugsKasaStyleFragment;
import com.tplink.iot.view.iotplug.energymonitor.bill.BillSyncToPlugsFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import kotlin.sequences.SequencesKt___SequencesKt;
import yf0.l;

/* JADX INFO: compiled from: SyncToOthersAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010*\u001a\u00020\u0018¢\u0006\u0004\b+\u0010,J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0014J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/adapter/SyncToOthersAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/view/iotplug/energymonitor/adapter/SyncViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "r", "holder", "position", "Lpf0/j;", "p", "getItemCount", "", "Lcom/tplink/iot/view/iotplug/energymonitor/adapter/d;", "newData", "u", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSyncToPlugsFragment$a;", "l", "t", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSyncToPlugsKasaStyleFragment$a;", "s", "o", "n", "Landroid/content/Context;", "a", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "mContext", "", "b", "Ljava/util/List;", "getData", "()Ljava/util/List;", "data", "c", "Lcom/tplink/iot/view/iotplug/energymonitor/bill/BillSyncToPlugsFragment$a;", "mOnItemClickListener", "d", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/BillSyncToPlugsKasaStyleFragment$a;", "mOnItemClickKasaListener", "context", "<init>", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SyncToOthersAdapter extends RecyclerView.Adapter<SyncViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<SyncPlugItemBean> data;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private BillSyncToPlugsFragment.a mOnItemClickListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private BillSyncToPlugsKasaStyleFragment.a mOnItemClickKasaListener;

    public SyncToOthersAdapter(Context context) {
        j.h(context, "context");
        this.mContext = context;
        this.data = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(SyncViewHolder holder, SyncToOthersAdapter this$0, int i11, View view) {
        j.h(holder, "$holder");
        j.h(this$0, "this$0");
        holder.getCheckBox().setChecked(!holder.getCheckBox().isChecked());
        this$0.data.get(i11).d(!this$0.data.get(i11).getIsChecked());
        BillSyncToPlugsFragment.a aVar = this$0.mOnItemClickListener;
        if (aVar != null) {
            aVar.a(this$0.data);
        }
        BillSyncToPlugsKasaStyleFragment.a aVar2 = this$0.mOnItemClickKasaListener;
        if (aVar2 != null) {
            aVar2.a(this$0.data);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    public final List<SyncPlugItemBean> n() {
        return SequencesKt___SequencesKt.s(SequencesKt___SequencesKt.k(CollectionsKt___CollectionsKt.F(this.data), new l<SyncPlugItemBean, Boolean>() { // from class: com.tplink.iot.view.iotplug.energymonitor.adapter.SyncToOthersAdapter$getFailedDevices$1
            @Override // yf0.l
            public final Boolean invoke(SyncPlugItemBean it) {
                j.h(it, "it");
                return Boolean.valueOf(it.getStatus() == 2);
            }
        }));
    }

    public final List<SyncPlugItemBean> o() {
        return SequencesKt___SequencesKt.s(SequencesKt___SequencesKt.k(CollectionsKt___CollectionsKt.F(this.data), new l<SyncPlugItemBean, Boolean>() { // from class: com.tplink.iot.view.iotplug.energymonitor.adapter.SyncToOthersAdapter$getOnlineSelectedDevices$1
            @Override // yf0.l
            public final Boolean invoke(SyncPlugItemBean it) {
                j.h(it, "it");
                return Boolean.valueOf(!it.getDevice().isDeviceOffLine() && it.getIsChecked());
            }
        }));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(final SyncViewHolder holder, final int i11) {
        j.h(holder, "holder");
        SyncPlugItemBean syncPlugItemBean = this.data.get(i11);
        BaseALIoTDevice device = syncPlugItemBean.getDevice();
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.adapter.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SyncToOthersAdapter.q(holder, this, i11, view);
            }
        });
        holder.getCheckBox().setChecked(syncPlugItemBean.getIsChecked());
        holder.getTvDeviceName().setText(q.h(this.mContext, device.getDeviceType(), device.getDeviceName(), device.getDeviceModel()));
        q.t(this.mContext, device, holder.getIvAvatar());
        holder.getTvLocation().setText(q.e(this.mContext, device));
        if (syncPlugItemBean.getDevice().isDeviceOffLine()) {
            holder.getCheckBox().setChecked(false);
            holder.itemView.setClickable(false);
            holder.itemView.setAlpha(0.4f);
            holder.getCvOffline().setVisibility(0);
        } else {
            holder.itemView.setClickable(true);
            holder.itemView.setAlpha(1.0f);
            holder.getCvOffline().setVisibility(8);
        }
        if (syncPlugItemBean.getStatus() == 3) {
            holder.getCheckBox().setVisibility(0);
            holder.getLlStatus().setVisibility(8);
        } else {
            holder.s(syncPlugItemBean.getStatus());
            holder.getCheckBox().setVisibility(8);
            holder.getLlStatus().setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public SyncViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.item_sync_to_plug, parent, false);
        j.g(viewInflate, "from(mContext)\n         …c_to_plug, parent, false)");
        return new SyncViewHolder(viewInflate);
    }

    public final void s(BillSyncToPlugsKasaStyleFragment.a l11) {
        j.h(l11, "l");
        this.mOnItemClickKasaListener = l11;
    }

    public final void t(BillSyncToPlugsFragment.a l11) {
        j.h(l11, "l");
        this.mOnItemClickListener = l11;
    }

    public final void u(List<SyncPlugItemBean> newData) {
        j.h(newData, "newData");
        this.data.clear();
        this.data.addAll(newData);
        notifyDataSetChanged();
    }
}
