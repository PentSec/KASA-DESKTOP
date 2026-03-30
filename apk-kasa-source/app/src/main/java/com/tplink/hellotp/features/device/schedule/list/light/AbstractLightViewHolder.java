package com.tplink.hellotp.features.device.schedule.list.light;

import ae.a;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.device.schedule.list.base.AbstractScheduleListViewHolder;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Schedule;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import re.DeviceScheduleListViewModel;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: compiled from: AbstractLightViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/light/AbstractLightViewHolder;", "Lcom/tplink/hellotp/features/device/schedule/list/base/AbstractScheduleListViewHolder;", "Lre/c;", "viewModel", "Lpf0/j;", "H", "I", "G", "l", "", "C", ExifInterface.LONGITUDE_EAST, "", "D", "F", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "k", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractLightViewHolder extends AbstractScheduleListViewHolder {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f15734o;

    /* JADX INFO: compiled from: AbstractLightViewHolder.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15735a;

        static {
            int[] iArr = new int[LightMode.values().length];
            try {
                iArr[LightMode.LAST_STATUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LightMode.CIRCADIAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15735a = iArr;
        }
    }

    static {
        String simpleName = AbstractLightViewHolder.class.getSimpleName();
        j.g(simpleName, "AbstractLightViewHolder::class.java.simpleName");
        f15734o = simpleName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractLightViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
    }

    private final void G(DeviceScheduleListViewModel deviceScheduleListViewModel) {
        Integer brightness = deviceScheduleListViewModel.getSchedule().getLightState().getBrightness();
        if (brightness != null) {
            int iIntValue = brightness.intValue();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iIntValue);
            sb2.append('%');
            String string = sb2.toString();
            getTvAction().setText(string);
            getTvAction().setContentDescription(this.itemView.getContext().getString(p.talkback_set_brightness, string));
        }
    }

    private final void H(DeviceScheduleListViewModel deviceScheduleListViewModel) {
        if (D(deviceScheduleListViewModel) == 0) {
            F(deviceScheduleListViewModel);
        } else {
            getIvAction().setImageResource(D(deviceScheduleListViewModel));
        }
    }

    private final void I(DeviceScheduleListViewModel deviceScheduleListViewModel) {
        if (TextUtils.isEmpty(E(deviceScheduleListViewModel))) {
            G(deviceScheduleListViewModel);
        } else {
            getTvAction().setText(E(deviceScheduleListViewModel));
            getTvAction().setContentDescription(C(deviceScheduleListViewModel));
        }
    }

    protected String C(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        return "";
    }

    protected int D(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        Schedule schedule = viewModel.getSchedule();
        LightState lightState = schedule.getLightState();
        LightMode mode = lightState != null ? lightState.getMode() : null;
        int i11 = mode == null ? -1 : b.f15735a[mode.ordinal()];
        if (i11 == 1) {
            Integer relayState = schedule.getLightState().getRelayState();
            return (relayState != null && relayState.intValue() == 1) ? h.ic_power_on_small : h.ic_power_off_small;
        }
        if (i11 != 2) {
            return 0;
        }
        return h.ic_auto_white_button;
    }

    protected String E(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        Schedule schedule = viewModel.getSchedule();
        Context context = this.itemView.getContext();
        LightState lightState = schedule.getLightState();
        LightMode mode = lightState != null ? lightState.getMode() : null;
        int i11 = mode == null ? -1 : b.f15735a[mode.ordinal()];
        if (i11 == 1) {
            Integer relayState = schedule.getLightState().getRelayState();
            String string = (relayState != null && relayState.intValue() == 1) ? context.getString(p.device_on_uppercase) : context.getString(p.device_off_uppercase);
            j.g(string, "{\n                if(sch…_uppercase)\n            }");
            return string;
        }
        if (i11 != 2) {
            return "";
        }
        String string2 = context.getString(p.device_on_uppercase);
        j.g(string2, "context.getString(R.string.device_on_uppercase)");
        return string2;
    }

    protected void F(DeviceScheduleListViewModel viewModel) {
        Drawable drawableMutate;
        j.h(viewModel, "viewModel");
        DeviceContext deviceContext = viewModel.getDeviceContext();
        LightState lightState = viewModel.getSchedule().getLightState();
        if (lightState != null) {
            int iG = a.g(deviceContext, lightState);
            try {
                getIvAction().setImageResource(h.shape_preset_circle);
                Drawable drawable = getIvAction().getDrawable();
                Drawable current = (drawable == null || (drawableMutate = drawable.mutate()) == null) ? null : drawableMutate.getCurrent();
                if (current != null) {
                    LayerDrawable layerDrawable = current instanceof LayerDrawable ? (LayerDrawable) current : null;
                    Drawable drawableFindDrawableByLayerId = layerDrawable != null ? layerDrawable.findDrawableByLayerId(i.shape_fill) : null;
                    if (drawableFindDrawableByLayerId != null) {
                        drawableFindDrawableByLayerId.mutate();
                        Drawable current2 = drawableFindDrawableByLayerId.getCurrent();
                        j.g(current2, "it.current");
                        current2.mutate();
                        GradientDrawable gradientDrawable = current2 instanceof GradientDrawable ? (GradientDrawable) current2 : null;
                        if (gradientDrawable != null) {
                            gradientDrawable.setColor(iG);
                            pf0.j jVar = pf0.j.f86523a;
                        }
                    }
                }
            } catch (ClassCastException e11) {
                r.b(ScheduleLightViewHolder.INSTANCE.a(), Log.getStackTraceString(e11));
                pf0.j jVar2 = pf0.j.f86523a;
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.base.AbstractScheduleListViewHolder
    public void l(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        super.l(viewModel);
        H(viewModel);
        I(viewModel);
    }
}
