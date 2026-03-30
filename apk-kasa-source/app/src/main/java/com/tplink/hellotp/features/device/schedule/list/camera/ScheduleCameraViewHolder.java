package com.tplink.hellotp.features.device.schedule.list.camera;

import android.content.Context;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.device.schedule.list.base.AbstractScheduleListViewHolder;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.Schedule;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import re.DeviceScheduleListViewModel;
import u7.h;
import u7.p;

/* JADX INFO: compiled from: ScheduleCameraViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/camera/ScheduleCameraViewHolder;", "Lcom/tplink/hellotp/features/device/schedule/list/base/AbstractScheduleListViewHolder;", "Lre/c;", "viewModel", "Lpf0/j;", ExifInterface.LONGITUDE_EAST, "F", "", "C", "", "D", "l", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ScheduleCameraViewHolder extends AbstractScheduleListViewHolder {

    /* JADX INFO: compiled from: ScheduleCameraViewHolder.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15726a;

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
            try {
                iArr[Action.PATROL_ON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Action.PATROL_OFF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f15726a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScheduleCameraViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
    }

    private final int C(DeviceScheduleListViewModel viewModel) {
        Action action = viewModel.getSchedule().getAction();
        int i11 = action == null ? -1 : a.f15726a[action.ordinal()];
        if (i11 == 1) {
            return h.ic_power_on_small;
        }
        if (i11 == 2) {
            return h.ic_power_off_small;
        }
        if (i11 == 3) {
            return h.ic_patrol_on_small;
        }
        if (i11 != 4) {
            return 0;
        }
        return h.ic_patrol_off_small;
    }

    private final String D(DeviceScheduleListViewModel viewModel) {
        Schedule schedule = viewModel.getSchedule();
        Context context = this.itemView.getContext();
        Action action = schedule.getAction();
        int i11 = action == null ? -1 : a.f15726a[action.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        return "";
                    }
                }
            }
            String string = context.getString(p.device_off_uppercase);
            j.g(string, "context.getString(R.string.device_off_uppercase)");
            return string;
        }
        String string2 = context.getString(p.device_on_uppercase);
        j.g(string2, "context.getString(R.string.device_on_uppercase)");
        return string2;
    }

    private final void E(DeviceScheduleListViewModel deviceScheduleListViewModel) {
        int iC = C(deviceScheduleListViewModel);
        if (iC != 0) {
            getIvAction().setImageResource(iC);
        }
    }

    private final void F(DeviceScheduleListViewModel deviceScheduleListViewModel) {
        getTvAction().setText(D(deviceScheduleListViewModel));
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.base.AbstractScheduleListViewHolder
    public void l(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        super.l(viewModel);
        E(viewModel);
        F(viewModel);
    }
}
