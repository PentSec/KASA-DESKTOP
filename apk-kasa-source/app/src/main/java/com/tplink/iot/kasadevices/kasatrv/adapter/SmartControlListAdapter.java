package com.tplink.iot.kasadevices.kasatrv.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.ItemGroupSyncSmartControlBinding;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartControlListAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0018*B\u000f\u0012\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b(\u0010)J\u001c\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001c\u0010\u000b\u001a\u00020\n2\n\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u001c\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001f\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006+"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/SmartControlListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/SmartControlListAdapter$SmartControlListViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "holder", "position", "Lpf0/j;", "q", "getItemCount", "", "selectedDeviceIdMD5", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "trvDeviceList", "u", "p", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/SmartControlListAdapter$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "v", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "b", "Landroid/view/LayoutInflater;", "mLayoutInflater", "c", "Ljava/util/List;", "mDataList", "d", "Ljava/lang/String;", "e", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/SmartControlListAdapter$a;", "mOnItemClickedListener", "<init>", "(Landroid/content/Context;)V", "SmartControlListViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartControlListAdapter extends RecyclerView.Adapter<SmartControlListViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mLayoutInflater;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends BaseALIoTDevice> mDataList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String selectedDeviceIdMD5;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private a mOnItemClickedListener;

    /* JADX INFO: compiled from: SmartControlListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/SmartControlListAdapter$SmartControlListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemGroupSyncSmartControlBinding;", "a", "Lcom/tplink/iot/databinding/ItemGroupSyncSmartControlBinding;", "l", "()Lcom/tplink/iot/databinding/ItemGroupSyncSmartControlBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/kasadevices/kasatrv/adapter/SmartControlListAdapter;Lcom/tplink/iot/databinding/ItemGroupSyncSmartControlBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class SmartControlListViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemGroupSyncSmartControlBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SmartControlListAdapter f43200b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmartControlListViewHolder(SmartControlListAdapter smartControlListAdapter, ItemGroupSyncSmartControlBinding mBinding) {
            super(mBinding.getRoot());
            kotlin.jvm.internal.j.h(mBinding, "mBinding");
            this.f43200b = smartControlListAdapter;
            this.mBinding = mBinding;
            mBinding.f36368f.setVisibility(8);
            mBinding.f36364b.setVisibility(0);
        }

        public final void k(BaseALIoTDevice baseALIoTDevice) {
            kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
            ItemGroupSyncSmartControlBinding itemGroupSyncSmartControlBinding = this.mBinding;
            itemGroupSyncSmartControlBinding.f36369g.setText(com.tplink.iot.Utils.iot.q.f(itemGroupSyncSmartControlBinding.getRoot().getContext(), baseALIoTDevice));
            com.tplink.iot.Utils.iot.q.t(this.mBinding.getRoot().getContext(), baseALIoTDevice, this.mBinding.f36366d);
            this.mBinding.f36366d.setActivated(true);
            ItemGroupSyncSmartControlBinding itemGroupSyncSmartControlBinding2 = this.mBinding;
            itemGroupSyncSmartControlBinding2.f36370i.setText(com.tplink.iot.Utils.iot.q.e(itemGroupSyncSmartControlBinding2.getRoot().getContext(), baseALIoTDevice));
            if (kotlin.jvm.internal.j.c(baseALIoTDevice.getDeviceIdMD5(), this.f43200b.selectedDeviceIdMD5)) {
                this.mBinding.f36367e.setVisibility(0);
            } else {
                this.mBinding.f36367e.setVisibility(4);
            }
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final ItemGroupSyncSmartControlBinding getMBinding() {
            return this.mBinding;
        }
    }

    /* JADX INFO: compiled from: SmartControlListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\t"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/SmartControlListAdapter$a;", "", "", "deviceIdMD5", "Lpf0/j;", "G", "", "position", "H", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void G(String str);

        void H(int i11);
    }

    public SmartControlListAdapter(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        this.context = context;
        this.mLayoutInflater = LayoutInflater.from(context);
        this.mDataList = kotlin.collections.r.i();
        this.selectedDeviceIdMD5 = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(SmartControlListAdapter this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        a aVar = this$0.mOnItemClickedListener;
        if (aVar != null) {
            aVar.H(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(SmartControlListAdapter this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        String deviceIdMD5 = this$0.mDataList.get(i11).getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "mDataList[position].deviceIdMD5");
        this$0.selectedDeviceIdMD5 = deviceIdMD5;
        a aVar = this$0.mOnItemClickedListener;
        if (aVar != null) {
            aVar.G(deviceIdMD5);
        }
        this$0.notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mDataList.size();
    }

    public final List<BaseALIoTDevice> p() {
        return this.mDataList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(SmartControlListViewHolder holder, final int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.k(this.mDataList.get(i11));
        holder.getMBinding().f36364b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.adapter.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartControlListAdapter.r(this.f43248a, i11, view);
            }
        });
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.adapter.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SmartControlListAdapter.s(this.f43250a, i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public SmartControlListViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemGroupSyncSmartControlBinding itemGroupSyncSmartControlBindingD = ItemGroupSyncSmartControlBinding.d(this.mLayoutInflater, parent, false);
        kotlin.jvm.internal.j.g(itemGroupSyncSmartControlBindingD, "inflate(\n               …      false\n            )");
        return new SmartControlListViewHolder(this, itemGroupSyncSmartControlBindingD);
    }

    public final void u(String selectedDeviceIdMD5, List<? extends BaseALIoTDevice> trvDeviceList) {
        kotlin.jvm.internal.j.h(selectedDeviceIdMD5, "selectedDeviceIdMD5");
        kotlin.jvm.internal.j.h(trvDeviceList, "trvDeviceList");
        this.selectedDeviceIdMD5 = selectedDeviceIdMD5;
        this.mDataList = trvDeviceList;
        notifyDataSetChanged();
    }

    public final void v(a listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mOnItemClickedListener = listener;
    }
}
