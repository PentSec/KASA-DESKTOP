package com.tplink.hellotp.features.device.schedule.list.light;

import android.content.Context;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.Schedule;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import re.DeviceScheduleListViewModel;
import u7.h;
import u7.p;

/* JADX INFO: compiled from: ScheduleDimmerViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/light/ScheduleDimmerViewHolder;", "Lcom/tplink/hellotp/features/device/schedule/list/light/AbstractLightViewHolder;", "Lre/c;", "viewModel", "Lpf0/j;", "J", "l", "", ExifInterface.LONGITUDE_EAST, "C", "", "D", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "p", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ScheduleDimmerViewHolder extends AbstractLightViewHolder {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f15737q;

    /* JADX INFO: compiled from: ScheduleDimmerViewHolder.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15738a;

        static {
            int[] iArr = new int[Action.values().length];
            try {
                iArr[Action.ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Action.OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15738a = iArr;
        }
    }

    static {
        String simpleName = ScheduleDimmerViewHolder.class.getSimpleName();
        j.g(simpleName, "ScheduleDimmerViewHolder::class.java.simpleName");
        f15737q = simpleName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScheduleDimmerViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.light.AbstractLightViewHolder
    protected String C(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        Schedule schedule = viewModel.getSchedule();
        Context context = this.itemView.getContext();
        Action action = schedule.getAction();
        int i11 = action == null ? -1 : b.f15738a[action.ordinal()];
        if (i11 == 1) {
            String string = context.getString(p.turn_device_on);
            j.g(string, "context.getString(R.string.turn_device_on)");
            return string;
        }
        if (i11 != 2) {
            return "";
        }
        String string2 = context.getString(p.turn_device_off);
        j.g(string2, "context.getString(R.string.turn_device_off)");
        return string2;
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.light.AbstractLightViewHolder
    protected int D(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        Action action = viewModel.getSchedule().getAction();
        int i11 = action == null ? -1 : b.f15738a[action.ordinal()];
        if (i11 == 1) {
            return h.ic_power_on_small;
        }
        if (i11 != 2) {
            return 0;
        }
        return h.ic_power_off_small;
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.light.AbstractLightViewHolder
    protected String E(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        Schedule schedule = viewModel.getSchedule();
        Context context = this.itemView.getContext();
        Action action = schedule.getAction();
        int i11 = action == null ? -1 : b.f15738a[action.ordinal()];
        if (i11 == 1) {
            String string = context.getString(p.device_on_uppercase);
            j.g(string, "context.getString(R.string.device_on_uppercase)");
            return string;
        }
        if (i11 != 2) {
            return "";
        }
        String string2 = context.getString(p.device_off_uppercase);
        j.g(string2, "context.getString(R.string.device_off_uppercase)");
        return string2;
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.light.AbstractLightViewHolder, com.tplink.hellotp.features.device.schedule.list.base.AbstractScheduleListViewHolder
    public void l(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        super.l(viewModel);
        J(viewModel);
    }

    private final void J(DeviceScheduleListViewModel deviceScheduleListViewModel) {
    }
}
