package com.tplink.iot.view.iotplug.energymonitor.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ConfiguredPlugAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010 \u001a\u00020\u0014¢\u0006\u0004\b!\u0010\"J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\n\u0010\u0013\u001a\u00020\n*\u00020\u0002R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/adapter/ConfiguredPlugAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/view/iotplug/energymonitor/adapter/SyncViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "holder", "position", "Lpf0/j;", "q", "getItemCount", "", "Lcom/tplink/iot/view/iotplug/energymonitor/adapter/c;", "newData", "u", "", "o", "p", "Landroid/content/Context;", "a", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "mContext", "", "b", "Ljava/util/List;", "getData", "()Ljava/util/List;", "data", "context", "<init>", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ConfiguredPlugAdapter extends RecyclerView.Adapter<SyncViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<ConfiguredPlugItemBean> data;

    public ConfiguredPlugAdapter(Context context) {
        j.h(context, "context");
        this.mContext = context;
        this.data = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(ConfiguredPlugAdapter this$0, View view) {
        j.h(this$0, "this$0");
        Iterator<ConfiguredPlugItemBean> it = this$0.data.iterator();
        while (it.hasNext()) {
            it.next().c(false);
        }
        this$0.data.get(0).c(true);
        this$0.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(ConfiguredPlugAdapter this$0, int i11, View view) {
        j.h(this$0, "this$0");
        Iterator<ConfiguredPlugItemBean> it = this$0.data.iterator();
        while (it.hasNext()) {
            it.next().c(false);
        }
        this$0.data.get(i11).c(true);
        this$0.notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    public final String o() {
        for (ConfiguredPlugItemBean configuredPlugItemBean : this.data) {
            if (configuredPlugItemBean.getIsChecked()) {
                BaseALIoTDevice device = configuredPlugItemBean.getDevice();
                if (device != null) {
                    return device.getDeviceIdMD5();
                }
                return null;
            }
        }
        return null;
    }

    public final void p(SyncViewHolder syncViewHolder) {
        j.h(syncViewHolder, "<this>");
        syncViewHolder.getCheckBox().setVisibility(8);
        syncViewHolder.getTvStatus().setVisibility(8);
        syncViewHolder.getCvOffline().setVisibility(8);
        syncViewHolder.getIvStatus().setImageResource(2131233360);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(SyncViewHolder holder, final int i11) {
        j.h(holder, "holder");
        if (i11 == 0) {
            holder.getIvAvatar().setImageResource(R.drawable.ic_custom);
            holder.getTvDeviceName().setText(R.string.common_custom);
            p(holder);
            holder.getTvLocation().setVisibility(8);
            holder.getIvStatus().setVisibility(this.data.get(0).getIsChecked() ? 0 : 8);
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ConfiguredPlugAdapter.r(this.f51271a, view);
                }
            });
            return;
        }
        ConfiguredPlugItemBean configuredPlugItemBean = this.data.get(i11);
        BaseALIoTDevice device = configuredPlugItemBean.getDevice();
        p(holder);
        holder.getTvDeviceName().setText(q.h(this.mContext, device != null ? device.getDeviceType() : null, device != null ? device.getDeviceName() : null, device != null ? device.getDeviceModel() : null));
        q.t(this.mContext, device, holder.getIvAvatar());
        holder.getTvLocation().setText(q.e(this.mContext, device));
        holder.getIvStatus().setVisibility(configuredPlugItemBean.getIsChecked() ? 0 : 8);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.adapter.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConfiguredPlugAdapter.s(this.f51272a, i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public SyncViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.item_sync_to_plug, parent, false);
        j.g(viewInflate, "from(mContext)\n         …c_to_plug, parent, false)");
        return new SyncViewHolder(viewInflate);
    }

    public final void u(List<ConfiguredPlugItemBean> newData) {
        j.h(newData, "newData");
        this.data.clear();
        this.data.addAll(newData);
        this.data.add(0, new ConfiguredPlugItemBean(null, true));
        notifyDataSetChanged();
    }
}
