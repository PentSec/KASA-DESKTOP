package com.tplink.iot.adapter.quicksetup.sub;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.adapter.quicksetup.sub.SubPairingDeviceAdapter;
import com.tplink.iot.databinding.ItemSimpleDeviceInfoBinding;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.camerahub.PairingDeviceInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import rp.a;
import sx.f;

/* JADX INFO: compiled from: SubPairingDeviceAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001$B\u000f\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001c\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001c\u0010\u000b\u001a\u00020\n2\n\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0016\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007J\u0014\u0010\u0013\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001c\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006%"}, d2 = {"Lcom/tplink/iot/adapter/quicksetup/sub/SubPairingDeviceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/adapter/quicksetup/sub/SubPairingDeviceAdapter$PairingDeviceVH;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "o", "holder", "position", "Lpf0/j;", "n", "getItemCount", "", "Lcom/tplink/libtapocameranetwork/model/camerahub/PairingDeviceInfo;", "newData", "q", "Lrp/a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "p", "", "a", "Ljava/util/List;", "mData", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "b", "Landroid/view/LayoutInflater;", "mLayoutInflater", "c", "Lrp/a;", "mOnItemClickListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "PairingDeviceVH", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubPairingDeviceAdapter extends RecyclerView.Adapter<PairingDeviceVH> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<PairingDeviceInfo> mData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mLayoutInflater;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a<PairingDeviceInfo> mOnItemClickListener;

    /* JADX INFO: compiled from: SubPairingDeviceAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/adapter/quicksetup/sub/SubPairingDeviceAdapter$PairingDeviceVH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/libtapocameranetwork/model/camerahub/PairingDeviceInfo;", "deviceInfo", "Lpf0/j;", "l", "Lcom/tplink/iot/databinding/ItemSimpleDeviceInfoBinding;", "a", "Lcom/tplink/iot/databinding/ItemSimpleDeviceInfoBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/adapter/quicksetup/sub/SubPairingDeviceAdapter;Lcom/tplink/iot/databinding/ItemSimpleDeviceInfoBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class PairingDeviceVH extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemSimpleDeviceInfoBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SubPairingDeviceAdapter f24644b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PairingDeviceVH(SubPairingDeviceAdapter subPairingDeviceAdapter, ItemSimpleDeviceInfoBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f24644b = subPairingDeviceAdapter;
            this.mBinding = mBinding;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void m(SubPairingDeviceAdapter this$0, PairingDeviceInfo deviceInfo, View view) {
            j.h(this$0, "this$0");
            j.h(deviceInfo, "$deviceInfo");
            a aVar = this$0.mOnItemClickListener;
            if (aVar != null) {
                aVar.T4(deviceInfo);
            }
        }

        public final void l(final PairingDeviceInfo deviceInfo) {
            j.h(deviceInfo, "deviceInfo");
            ItemSimpleDeviceInfoBinding itemSimpleDeviceInfoBinding = this.mBinding;
            final SubPairingDeviceAdapter subPairingDeviceAdapter = this.f24644b;
            itemSimpleDeviceInfoBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: rp.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SubPairingDeviceAdapter.PairingDeviceVH.m(subPairingDeviceAdapter, deviceInfo, view);
                }
            });
            itemSimpleDeviceInfoBinding.f36688a.setImageResource(f.f(SubDeviceModel.fromValue(deviceInfo.getDeviceModel())));
            itemSimpleDeviceInfoBinding.f36692e.setText(deviceInfo.getDeviceModel());
            TextView textView = itemSimpleDeviceInfoBinding.f36691d;
            textView.setText(textView.getContext().getString(R.string.mac_prefix, deviceInfo.getMac()));
        }
    }

    public SubPairingDeviceAdapter(Context context) {
        j.h(context, "context");
        this.mData = new ArrayList();
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mData.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(PairingDeviceVH holder, int i11) {
        j.h(holder, "holder");
        holder.l(this.mData.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public PairingDeviceVH onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        ItemSimpleDeviceInfoBinding itemSimpleDeviceInfoBindingD = ItemSimpleDeviceInfoBinding.d(this.mLayoutInflater, parent, false);
        j.g(itemSimpleDeviceInfoBindingD, "inflate(mLayoutInflater, parent, false)");
        return new PairingDeviceVH(this, itemSimpleDeviceInfoBindingD);
    }

    public final void p(a<PairingDeviceInfo> listener) {
        j.h(listener, "listener");
        this.mOnItemClickListener = listener;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void q(List<PairingDeviceInfo> newData) {
        j.h(newData, "newData");
        this.mData.clear();
        this.mData.addAll(newData);
        notifyDataSetChanged();
    }
}
