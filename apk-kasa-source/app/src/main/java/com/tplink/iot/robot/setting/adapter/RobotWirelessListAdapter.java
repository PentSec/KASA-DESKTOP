package com.tplink.iot.robot.setting.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.c1;
import com.tplink.iot.databinding.ItemNetworkBinding;
import com.tplink.iot.robot.setting.adapter.RobotWirelessListAdapter;
import com.tplink.iot.robot.setting.model.WirelessConnectedStatusEnum;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.WirelessConnectedStatus;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: RobotWirelessListAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB3\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0015¢\u0006\u0004\b\u001b\u0010\u001cJ\u0016\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotWirelessListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/robot/setting/adapter/RobotWirelessListAdapter$ViewHolder;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/WirelessConnectedStatus;", "wirelessList", "Lpf0/j;", "u", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "holder", "position", "p", "getItemCount", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "b", "Lyf0/l;", "onItemRemoveListener", "c", "Ljava/util/List;", "<init>", "(Landroid/content/Context;Ljava/util/List;Lyf0/l;)V", "ViewHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotWirelessListAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l<Integer, j> onItemRemoveListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<WirelessConnectedStatus> wirelessList;

    /* JADX INFO: compiled from: RobotWirelessListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/adapter/RobotWirelessListAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/tplink/iot/databinding/ItemNetworkBinding;", "a", "Lcom/tplink/iot/databinding/ItemNetworkBinding;", "k", "()Lcom/tplink/iot/databinding/ItemNetworkBinding;", "binding", "<init>", "(Lcom/tplink/iot/databinding/ItemNetworkBinding;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ItemNetworkBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ItemNetworkBinding binding) {
            super(binding.getRoot());
            kotlin.jvm.internal.j.h(binding, "binding");
            this.binding = binding;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ItemNetworkBinding getBinding() {
            return this.binding;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RobotWirelessListAdapter(Context context, List<WirelessConnectedStatus> wirelessList, l<? super Integer, j> lVar) {
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(wirelessList, "wirelessList");
        this.context = context;
        this.onItemRemoveListener = lVar;
        ArrayList arrayList = new ArrayList();
        this.wirelessList = arrayList;
        arrayList.addAll(wirelessList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(RobotWirelessListAdapter this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        l<Integer, j> lVar = this$0.onItemRemoveListener;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(WirelessConnectedStatus item, final RobotWirelessListAdapter this$0, final int i11, View view) {
        kotlin.jvm.internal.j.h(item, "$item");
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (kotlin.jvm.internal.j.c(item.getStatus(), WirelessConnectedStatusEnum.CONNECTED.getValue())) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        String string = this$0.context.getString(R.string.common_delete);
        kotlin.jvm.internal.j.g(string, "context.getString(R.string.common_delete)");
        Locale ROOT = Locale.ROOT;
        kotlin.jvm.internal.j.g(ROOT, "ROOT");
        String upperCase = string.toUpperCase(ROOT);
        kotlin.jvm.internal.j.g(upperCase, "this as java.lang.String).toUpperCase(locale)");
        arrayList.add(upperCase);
        c1 c1Var = new c1((Activity) this$0.context, arrayList);
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(ContextCompat.getColor(this$0.context, R.color.color_FF2954));
        c1Var.g(new c1.d() { // from class: ju.h
            @Override // com.tplink.iot.Utils.c1.d
            public final void a(View view2, int i12) {
                RobotWirelessListAdapter.s(this.f80292a, i11, view2, i12);
            }
        });
        c1Var.j(view);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(RobotWirelessListAdapter this$0, int i11, View view, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        l<Integer, j> lVar = this$0.onItemRemoveListener;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.wirelessList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder holder, final int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        final WirelessConnectedStatus wirelessConnectedStatus = this.wirelessList.get(i11);
        ItemNetworkBinding binding = holder.getBinding();
        binding.d(wirelessConnectedStatus);
        binding.f36454d.setOnClickListener(new View.OnClickListener() { // from class: ju.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotWirelessListAdapter.q(this.f80287a, i11, view);
            }
        });
        binding.getRoot().setOnLongClickListener(new View.OnLongClickListener() { // from class: ju.g
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return RobotWirelessListAdapter.r(wirelessConnectedStatus, this, i11, view);
            }
        });
        binding.executePendingBindings();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        kotlin.jvm.internal.j.h(parent, "parent");
        ItemNetworkBinding binding = (ItemNetworkBinding) DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_network, parent, false);
        kotlin.jvm.internal.j.g(binding, "binding");
        return new ViewHolder(binding);
    }

    public final void u(List<WirelessConnectedStatus> list) {
        this.wirelessList.clear();
        if (list != null) {
            this.wirelessList.addAll(list);
        }
        notifyDataSetChanged();
    }
}
