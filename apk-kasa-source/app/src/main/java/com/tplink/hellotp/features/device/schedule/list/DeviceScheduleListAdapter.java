package com.tplink.hellotp.features.device.schedule.list;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.schedule.list.base.AbstractScheduleListViewHolder;
import com.tplink.hellotp.features.device.schedule.list.camera.ScheduleCameraViewHolder;
import com.tplink.hellotp.features.device.schedule.list.light.ScheduleDimmerViewHolder;
import com.tplink.hellotp.features.device.schedule.list.light.ScheduleLightViewHolder;
import com.tplink.hellotp.features.device.schedule.list.plug.SchedulePlugViewHolder;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.events.EventConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import re.DeviceScheduleListViewModel;

/* JADX INFO: compiled from: DeviceScheduleListAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u001d\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0014\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\b\u0010\r\u001a\u00020\u0005H\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u0005J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0013J\u000e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0005J\u0016\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/DeviceScheduleListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/hellotp/features/device/schedule/list/base/AbstractScheduleListViewHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "p", "", "Lre/c;", "viewModels", "Lpf0/j;", "r", "getItemCount", "holder", "position", "o", "getItemViewType", "m", "", "n", "q", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "s", "a", "Ljava/util/List;", "Lre/b;", "b", "Lre/b;", "rowActionListener", "<init>", "(Ljava/util/List;Lre/b;)V", "c", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceScheduleListAdapter extends RecyclerView.Adapter<AbstractScheduleListViewHolder> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f15681d = DeviceScheduleListAdapter.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private List<DeviceScheduleListViewModel> viewModels;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private re.b rowActionListener;

    public DeviceScheduleListAdapter(List<DeviceScheduleListViewModel> viewModels, re.b rowActionListener) {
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
        return this.viewModels.get(position).getViewType();
    }

    public final DeviceScheduleListViewModel m(int position) {
        try {
            return this.viewModels.get(position);
        } catch (IndexOutOfBoundsException e11) {
            r.e(f15681d, e11.getMessage());
            return null;
        }
    }

    public final List<DeviceScheduleListViewModel> n() {
        return this.viewModels;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AbstractScheduleListViewHolder holder, int i11) {
        j.h(holder, "holder");
        holder.l(this.viewModels.get(i11));
        holder.y(this.rowActionListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public AbstractScheduleListViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        if (viewType == 10) {
            View itemView = LayoutInflater.from(parent.getContext()).inflate(u7.j.item_schedule_regular_time, parent, false);
            j.g(itemView, "itemView");
            return new ScheduleLightViewHolder(itemView);
        }
        if (viewType == 11) {
            View itemView2 = LayoutInflater.from(parent.getContext()).inflate(u7.j.item_schedule_sunset_sunrise, parent, false);
            j.g(itemView2, "itemView");
            return new ScheduleLightViewHolder(itemView2);
        }
        if (viewType == 20) {
            View itemView3 = LayoutInflater.from(parent.getContext()).inflate(u7.j.item_schedule_regular_time, parent, false);
            j.g(itemView3, "itemView");
            return new SchedulePlugViewHolder(itemView3);
        }
        if (viewType == 21) {
            View itemView4 = LayoutInflater.from(parent.getContext()).inflate(u7.j.item_schedule_sunset_sunrise, parent, false);
            j.g(itemView4, "itemView");
            return new SchedulePlugViewHolder(itemView4);
        }
        if (viewType == 30) {
            View itemView5 = LayoutInflater.from(parent.getContext()).inflate(u7.j.item_schedule_regular_time, parent, false);
            j.g(itemView5, "itemView");
            return new ScheduleCameraViewHolder(itemView5);
        }
        if (viewType == 31) {
            View itemView6 = LayoutInflater.from(parent.getContext()).inflate(u7.j.item_schedule_sunset_sunrise, parent, false);
            j.g(itemView6, "itemView");
            return new ScheduleCameraViewHolder(itemView6);
        }
        if (viewType == 40) {
            View itemView7 = LayoutInflater.from(parent.getContext()).inflate(u7.j.item_schedule_regular_time, parent, false);
            j.g(itemView7, "itemView");
            return new ScheduleDimmerViewHolder(itemView7);
        }
        if (viewType != 41) {
            View itemView8 = LayoutInflater.from(parent.getContext()).inflate(u7.j.item_schedule_regular_time, parent, false);
            j.g(itemView8, "itemView");
            return new SchedulePlugViewHolder(itemView8);
        }
        View itemView9 = LayoutInflater.from(parent.getContext()).inflate(u7.j.item_schedule_sunset_sunrise, parent, false);
        j.g(itemView9, "itemView");
        return new ScheduleDimmerViewHolder(itemView9);
    }

    public final void q(int i11) {
        this.viewModels.remove(i11);
        notifyItemRemoved(i11);
    }

    public final void r(List<DeviceScheduleListViewModel> viewModels) {
        j.h(viewModels, "viewModels");
        this.viewModels = viewModels;
    }

    public final void s(int i11, boolean z11) {
        this.viewModels.get(i11).getSchedule().setEnabled(Boolean.valueOf(z11));
        notifyItemChanged(i11);
    }
}
