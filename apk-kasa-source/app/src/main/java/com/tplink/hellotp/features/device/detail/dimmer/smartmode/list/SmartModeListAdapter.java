package com.tplink.hellotp.features.device.detail.dimmer.smartmode.list;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplinkra.iot.events.EventConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import oc.SmartModeViewModel;

/* JADX INFO: compiled from: SmartModeListAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0018\u001bB\u001d\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012\u0012\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u0005J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010J\u0014\u0010\u0014\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012J\u0016\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015R\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006!"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "getItemCount", "holder", "position", "Lpf0/j;", "o", "getItemViewType", "Loc/d;", "m", "", "n", "", "viewModels", "q", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "r", "a", "Ljava/util/List;", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListAdapter$b;", "b", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListAdapter$b;", "rowActionListener", "<init>", "(Ljava/util/List;Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListAdapter$b;)V", "c", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartModeListAdapter extends RecyclerView.Adapter<SmartModeListViewHolder> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f13649d = SmartModeListAdapter.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private List<SmartModeViewModel> viewModels;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private b rowActionListener;

    /* JADX INFO: compiled from: SmartModeListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/smartmode/list/SmartModeListAdapter$b;", "", "Loc/d;", "vm", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lpf0/j;", "l2", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void l2(SmartModeViewModel smartModeViewModel, boolean z11);
    }

    public SmartModeListAdapter(List<SmartModeViewModel> viewModels, b rowActionListener) {
        j.h(viewModels, "viewModels");
        j.h(rowActionListener, "rowActionListener");
        this.viewModels = viewModels;
        this.rowActionListener = rowActionListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.viewModels.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return super.getItemViewType(position);
    }

    public final SmartModeViewModel m(int position) {
        try {
            return this.viewModels.get(position);
        } catch (IndexOutOfBoundsException e11) {
            Log.i(f13649d, String.valueOf(e11.getMessage()));
            return null;
        }
    }

    public final List<SmartModeViewModel> n() {
        return this.viewModels;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(SmartModeListViewHolder holder, int i11) {
        j.h(holder, "holder");
        holder.l(this.viewModels.get(i11));
        holder.n(this.rowActionListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public SmartModeListViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(u7.j.item_smart_mode, parent, false);
        j.g(itemView, "itemView");
        return new SmartModeListViewHolder(itemView);
    }

    public final void q(List<SmartModeViewModel> viewModels) {
        j.h(viewModels, "viewModels");
        this.viewModels = viewModels;
    }

    public final void r(int i11, boolean z11) {
        if (z11) {
            this.viewModels.get(i11).getSmartMode().setEnable(1);
        } else {
            this.viewModels.get(i11).getSmartMode().setEnable(0);
        }
        notifyItemChanged(i11);
    }
}
