package com.tplink.iot.kasadevices.kasatrv.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: compiled from: BindProcessAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b \u0010!J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindProcessAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/BindViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "holder", "position", "Lpf0/j;", "o", "getItemCount", "", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/e;", "newData", "q", "n", "m", "Landroid/content/Context;", "a", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "mContext", "", "b", "Ljava/util/List;", "getData", "()Ljava/util/List;", "data", "context", "<init>", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BindProcessAdapter extends RecyclerView.Adapter<BindViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<BindTrvItemBean> data;

    public BindProcessAdapter(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        this.mContext = context;
        this.data = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    public final List<BindTrvItemBean> m() {
        return SequencesKt___SequencesKt.s(SequencesKt___SequencesKt.k(CollectionsKt___CollectionsKt.F(this.data), new yf0.l<BindTrvItemBean, Boolean>() { // from class: com.tplink.iot.kasadevices.kasatrv.adapter.BindProcessAdapter$getFailedDevices$1
            @Override // yf0.l
            public final Boolean invoke(BindTrvItemBean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.valueOf(it.getStatus() == 2);
            }
        }));
    }

    public final List<BindTrvItemBean> n() {
        return SequencesKt___SequencesKt.s(SequencesKt___SequencesKt.k(CollectionsKt___CollectionsKt.F(this.data), new yf0.l<BindTrvItemBean, Boolean>() { // from class: com.tplink.iot.kasadevices.kasatrv.adapter.BindProcessAdapter$getOnlineSelectedDevices$1
            @Override // yf0.l
            public final Boolean invoke(BindTrvItemBean it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.valueOf(!it.getDevice().isDeviceOffLine());
            }
        }));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(BindViewHolder holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        BindTrvItemBean bindTrvItemBean = this.data.get(i11);
        BaseALIoTDevice device = bindTrvItemBean.getDevice();
        holder.getTvDeviceName().setText(com.tplink.iot.Utils.iot.q.h(this.mContext, device.getDeviceType(), device.getDeviceName(), device.getDeviceModel()));
        com.tplink.iot.Utils.iot.q.t(this.mContext, device, holder.getIvAvatar());
        holder.getTvLocation().setText(com.tplink.iot.Utils.iot.q.e(this.mContext, device));
        if (bindTrvItemBean.getDevice().isDeviceOffLine()) {
            holder.itemView.setAlpha(0.4f);
            holder.getCvOffline().setVisibility(0);
        } else {
            holder.itemView.setAlpha(1.0f);
            holder.getCvOffline().setVisibility(8);
        }
        if (bindTrvItemBean.getStatus() == 3) {
            holder.getTvStatus().setVisibility(8);
        } else {
            holder.p(bindTrvItemBean.getStatus(), this.mContext);
            holder.getTvStatus().setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public BindViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.item_bind_trv, parent, false);
        kotlin.jvm.internal.j.g(viewInflate, "from(mContext)\n         …_bind_trv, parent, false)");
        return new BindViewHolder(viewInflate);
    }

    public final void q(List<BindTrvItemBean> newData) {
        kotlin.jvm.internal.j.h(newData, "newData");
        this.data.clear();
        this.data.addAll(newData);
        notifyDataSetChanged();
    }
}
