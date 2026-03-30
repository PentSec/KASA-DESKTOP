package com.tplink.hellotp.features.device.schedule.list.plug;

import android.view.View;
import com.tplink.hellotp.features.device.schedule.list.base.AbstractScheduleListViewHolder;
import com.tplinkra.iot.devices.common.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import re.DeviceScheduleListViewModel;
import u7.h;
import u7.p;

/* JADX INFO: compiled from: SchedulePlugViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/plug/SchedulePlugViewHolder;", "Lcom/tplink/hellotp/features/device/schedule/list/base/AbstractScheduleListViewHolder;", "Lre/c;", "viewModel", "Lpf0/j;", "C", "D", "l", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SchedulePlugViewHolder extends AbstractScheduleListViewHolder {

    /* JADX INFO: compiled from: SchedulePlugViewHolder.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15743a;

        static {
            int[] iArr = new int[Action.values().length];
            try {
                iArr[Action.ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f15743a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SchedulePlugViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
    }

    private final void D(DeviceScheduleListViewModel deviceScheduleListViewModel) {
        Action action = deviceScheduleListViewModel.getSchedule().getAction();
        if ((action == null ? -1 : a.f15743a[action.ordinal()]) == 1) {
            getIvAction().setImageResource(h.ic_power_on_small);
            getTvAction().setText(this.itemView.getContext().getString(p.device_on_uppercase));
            getTvAction().setContentDescription(this.itemView.getContext().getString(p.turn_device_on));
        } else {
            getIvAction().setImageResource(h.ic_power_off_small);
            getTvAction().setText(this.itemView.getContext().getString(p.device_off_uppercase));
            getTvAction().setContentDescription(this.itemView.getContext().getString(p.turn_device_off));
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.base.AbstractScheduleListViewHolder
    public void l(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        super.l(viewModel);
        D(viewModel);
        C(viewModel);
    }

    private final void C(DeviceScheduleListViewModel deviceScheduleListViewModel) {
    }
}
