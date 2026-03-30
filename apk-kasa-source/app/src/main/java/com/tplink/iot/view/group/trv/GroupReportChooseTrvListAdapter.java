package com.tplink.iot.view.group.trv;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ItemGroupReportTrvBinding;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110HistoryDataActivity;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: GroupReportChooseTrvListAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\u001c\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001c\u0010\u000b\u001a\u00020\n2\n\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0014\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0019\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupReportChooseTrvListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/view/group/trv/GroupReportChooseTrvListAdapter$GroupReportChooseTrvListViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "holder", "position", "Lpf0/j;", "n", "getItemCount", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "trvDeviceList", "q", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "b", "Landroid/view/LayoutInflater;", "mLayoutInflater", "c", "Ljava/util/List;", "mDataList", "<init>", "(Landroid/content/Context;)V", "GroupReportChooseTrvListViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GroupReportChooseTrvListAdapter extends RecyclerView.Adapter<GroupReportChooseTrvListViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater mLayoutInflater;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends BaseALIoTDevice> mDataList;

    /* JADX INFO: compiled from: GroupReportChooseTrvListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupReportChooseTrvListAdapter$GroupReportChooseTrvListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "baseALIoTDevice", "Lpf0/j;", "k", "Lcom/tplink/iot/databinding/ItemGroupReportTrvBinding;", "a", "Lcom/tplink/iot/databinding/ItemGroupReportTrvBinding;", "mBinding", "<init>", "(Lcom/tplink/iot/view/group/trv/GroupReportChooseTrvListAdapter;Lcom/tplink/iot/databinding/ItemGroupReportTrvBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class GroupReportChooseTrvListViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemGroupReportTrvBinding mBinding;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ GroupReportChooseTrvListAdapter f50525b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GroupReportChooseTrvListViewHolder(GroupReportChooseTrvListAdapter groupReportChooseTrvListAdapter, ItemGroupReportTrvBinding mBinding) {
            super(mBinding.getRoot());
            kotlin.jvm.internal.j.h(mBinding, "mBinding");
            this.f50525b = groupReportChooseTrvListAdapter;
            this.mBinding = mBinding;
        }

        public final void k(BaseALIoTDevice baseALIoTDevice) {
            kotlin.jvm.internal.j.h(baseALIoTDevice, "baseALIoTDevice");
            ItemGroupReportTrvBinding itemGroupReportTrvBinding = this.mBinding;
            itemGroupReportTrvBinding.f36357e.setText(com.tplink.iot.Utils.iot.q.f(itemGroupReportTrvBinding.getRoot().getContext(), baseALIoTDevice));
            com.tplink.iot.Utils.iot.q.t(this.mBinding.getRoot().getContext(), baseALIoTDevice, this.mBinding.f36356d);
            this.mBinding.f36356d.setActivated(true);
            ItemGroupReportTrvBinding itemGroupReportTrvBinding2 = this.mBinding;
            itemGroupReportTrvBinding2.f36358f.setText(com.tplink.iot.Utils.iot.q.e(itemGroupReportTrvBinding2.getRoot().getContext(), baseALIoTDevice));
        }
    }

    public GroupReportChooseTrvListAdapter(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        this.context = context;
        this.mLayoutInflater = LayoutInflater.from(context);
        this.mDataList = kotlin.collections.r.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(GroupReportChooseTrvListAdapter this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Intent intent = es.g.c(this$0.mDataList.get(i11)) ? new Intent(this$0.context, (Class<?>) KasaTRVKe110HistoryDataActivity.class) : new Intent(this$0.context, (Class<?>) KasaTRVTempDetailReportsActivity.class);
        intent.putExtra("device_id_md5", this$0.mDataList.get(i11).getDeviceIdMD5());
        this$0.context.startActivity(intent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mDataList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(GroupReportChooseTrvListViewHolder holder, final int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.k(this.mDataList.get(i11));
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.group.trv.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupReportChooseTrvListAdapter.o(this.f50569a, i11, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public GroupReportChooseTrvListViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemGroupReportTrvBinding itemGroupReportTrvBindingD = ItemGroupReportTrvBinding.d(this.mLayoutInflater, parent, false);
        kotlin.jvm.internal.j.g(itemGroupReportTrvBindingD, "inflate(mLayoutInflater, parent, false)");
        return new GroupReportChooseTrvListViewHolder(this, itemGroupReportTrvBindingD);
    }

    public final void q(List<? extends BaseALIoTDevice> trvDeviceList) {
        kotlin.jvm.internal.j.h(trvDeviceList, "trvDeviceList");
        this.mDataList = trvDeviceList;
        notifyDataSetChanged();
    }
}
