package com.tplink.iot.kasadevices.switchstrip.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.Utils.iot.z;
import com.tplink.iot.databinding.LayoutPowerStripGroupSettingItemBinding;
import com.tplink.iot.kasadevices.switchstrip.adapter.SwitchStripGroupSettingAdapter;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import qs.a;

/* JADX INFO: compiled from: SwitchStripGroupSettingAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0003\u0016\u001a$B\u000f\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0014\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u001c\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u001c\u0010\u000f\u001a\u00020\u00062\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011R\u001c\u0010\u0018\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006%"}, d2 = {"Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter$SwitchStripGroupSettingHolder;", "", "Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter$a;", "data", "Lpf0/j;", "q", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "holder", "position", "n", "getItemCount", "Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "r", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "a", "Landroid/view/LayoutInflater;", "mLayoutInflater", "", "b", "Ljava/util/List;", "deviceGroupInfoList", "c", "Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter$b;", "mOnItemClickListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "SwitchStripGroupSettingHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchStripGroupSettingAdapter extends RecyclerView.Adapter<SwitchStripGroupSettingHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mLayoutInflater;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<DeviceGroupInfo> deviceGroupInfoList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private b mOnItemClickListener;

    /* JADX INFO: compiled from: SwitchStripGroupSettingAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter$SwitchStripGroupSettingHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter$a;", "deviceGroupInfo", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/LayoutPowerStripGroupSettingItemBinding;", "a", "Lcom/tplink/iot/databinding/LayoutPowerStripGroupSettingItemBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter;Lcom/tplink/iot/databinding/LayoutPowerStripGroupSettingItemBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class SwitchStripGroupSettingHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LayoutPowerStripGroupSettingItemBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SwitchStripGroupSettingAdapter f44813b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SwitchStripGroupSettingHolder(SwitchStripGroupSettingAdapter switchStripGroupSettingAdapter, LayoutPowerStripGroupSettingItemBinding mBinding) {
            super(mBinding.getRoot());
            j.h(mBinding, "mBinding");
            this.f44813b = switchStripGroupSettingAdapter;
            this.mBinding = mBinding;
        }

        public final void k(DeviceGroupInfo deviceGroupInfo) {
            j.h(deviceGroupInfo, "deviceGroupInfo");
            LayoutPowerStripGroupSettingItemBinding layoutPowerStripGroupSettingItemBinding = this.mBinding;
            layoutPowerStripGroupSettingItemBinding.f37734a.setText(q.f(layoutPowerStripGroupSettingItemBinding.getRoot().getContext(), deviceGroupInfo.getBaseALIoTDevice()));
            q.t(this.mBinding.getRoot().getContext(), deviceGroupInfo.getBaseALIoTDevice(), this.mBinding.f37735b);
            this.mBinding.f37735b.setActivated(true);
            this.mBinding.f37736c.setText(String.valueOf(deviceGroupInfo.getGroupCount()));
            this.mBinding.f37738e.setText(z.g(deviceGroupInfo.getBaseALIoTDevice().getDeviceType(), a.f87274a.d(deviceGroupInfo.getBaseALIoTDevice())));
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.switchstrip.adapter.SwitchStripGroupSettingAdapter$a, reason: from toString */
    /* JADX INFO: compiled from: SwitchStripGroupSettingAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "a", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "()Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "setBaseALIoTDevice", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;)V", "baseALIoTDevice", "b", "I", "()I", "setGroupCount", "(I)V", "groupCount", "<init>", "(Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class DeviceGroupInfo {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private BaseALIoTDevice baseALIoTDevice;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private int groupCount;

        public DeviceGroupInfo(BaseALIoTDevice baseALIoTDevice, int i11) {
            j.h(baseALIoTDevice, "baseALIoTDevice");
            this.baseALIoTDevice = baseALIoTDevice;
            this.groupCount = i11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final BaseALIoTDevice getBaseALIoTDevice() {
            return this.baseALIoTDevice;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getGroupCount() {
            return this.groupCount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceGroupInfo)) {
                return false;
            }
            DeviceGroupInfo deviceGroupInfo = (DeviceGroupInfo) other;
            return j.c(this.baseALIoTDevice, deviceGroupInfo.baseALIoTDevice) && this.groupCount == deviceGroupInfo.groupCount;
        }

        public int hashCode() {
            return (this.baseALIoTDevice.hashCode() * 31) + Integer.hashCode(this.groupCount);
        }

        public String toString() {
            return "DeviceGroupInfo(baseALIoTDevice=" + this.baseALIoTDevice + ", groupCount=" + this.groupCount + ')';
        }
    }

    /* JADX INFO: compiled from: SwitchStripGroupSettingAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/kasadevices/switchstrip/adapter/SwitchStripGroupSettingAdapter$b;", "", "", "deviceId", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(String str);
    }

    public SwitchStripGroupSettingAdapter(Context context) {
        j.h(context, "context");
        this.mLayoutInflater = LayoutInflater.from(context);
        this.deviceGroupInfoList = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(SwitchStripGroupSettingAdapter this$0, DeviceGroupInfo data, View view) {
        j.h(this$0, "this$0");
        j.h(data, "$data");
        b bVar = this$0.mOnItemClickListener;
        if (bVar != null) {
            String deviceId = data.getBaseALIoTDevice().getDeviceId();
            j.g(deviceId, "data.baseALIoTDevice.deviceId");
            bVar.a(deviceId);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.deviceGroupInfoList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(SwitchStripGroupSettingHolder holder, int i11) {
        j.h(holder, "holder");
        final DeviceGroupInfo deviceGroupInfo = this.deviceGroupInfoList.get(i11);
        holder.k(deviceGroupInfo);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: ps.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SwitchStripGroupSettingAdapter.o(this.f86753a, deviceGroupInfo, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public SwitchStripGroupSettingHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        LayoutPowerStripGroupSettingItemBinding layoutPowerStripGroupSettingItemBindingD = LayoutPowerStripGroupSettingItemBinding.d(this.mLayoutInflater, parent, false);
        j.g(layoutPowerStripGroupSettingItemBindingD, "inflate(\n               …      false\n            )");
        return new SwitchStripGroupSettingHolder(this, layoutPowerStripGroupSettingItemBindingD);
    }

    public final void q(List<DeviceGroupInfo> data) {
        j.h(data, "data");
        this.deviceGroupInfoList.clear();
        this.deviceGroupInfoList.addAll(data);
        notifyDataSetChanged();
    }

    public final void r(b listener) {
        j.h(listener, "listener");
        this.mOnItemClickListener = listener;
    }
}
