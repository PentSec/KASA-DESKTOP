package com.tplink.hellotp.features.device.schedule.list.light;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.ui.Size;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Schedule;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import pf0.f;
import re.DeviceScheduleListViewModel;
import u7.h;
import u7.p;
import yf0.a;

/* JADX INFO: compiled from: ScheduleLightViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0014R\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/light/ScheduleLightViewHolder;", "Lcom/tplink/hellotp/features/device/schedule/list/light/AbstractLightViewHolder;", "Lre/c;", "viewModel", "", "D", "", ExifInterface.LONGITUDE_EAST, "Lpf0/j;", "F", "Lcom/tplink/hellotp/features/device/detail/light/preset/a;", "p", "Lpf0/f;", "K", "()Lcom/tplink/hellotp/features/device/detail/light/preset/a;", "lightPresetImageViewRenderer", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "q", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ScheduleLightViewHolder extends AbstractLightViewHolder {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f15740r;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final f lightPresetImageViewRenderer;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.schedule.list.light.ScheduleLightViewHolder$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ScheduleLightViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/list/light/ScheduleLightViewHolder$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return ScheduleLightViewHolder.f15740r;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ScheduleLightViewHolder.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15742a;

        static {
            int[] iArr = new int[Action.values().length];
            try {
                iArr[Action.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f15742a = iArr;
        }
    }

    static {
        String simpleName = ScheduleLightViewHolder.class.getSimpleName();
        j.g(simpleName, "ScheduleLightViewHolder::class.java.simpleName");
        f15740r = simpleName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScheduleLightViewHolder(View itemView) {
        super(itemView);
        j.h(itemView, "itemView");
        this.lightPresetImageViewRenderer = kotlin.b.b(new a<com.tplink.hellotp.features.device.detail.light.preset.a>() { // from class: com.tplink.hellotp.features.device.schedule.list.light.ScheduleLightViewHolder$lightPresetImageViewRenderer$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final com.tplink.hellotp.features.device.detail.light.preset.a invoke() {
                return new com.tplink.hellotp.features.device.detail.light.preset.a();
            }
        });
    }

    private final com.tplink.hellotp.features.device.detail.light.preset.a K() {
        return (com.tplink.hellotp.features.device.detail.light.preset.a) this.lightPresetImageViewRenderer.getValue();
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.light.AbstractLightViewHolder
    protected int D(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        int iD = super.D(viewModel);
        if (iD != 0) {
            return iD;
        }
        Action action = viewModel.getSchedule().getAction();
        if ((action == null ? -1 : b.f15742a[action.ordinal()]) == 1) {
            return h.ic_power_off_small;
        }
        return 0;
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.light.AbstractLightViewHolder
    protected String E(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        String strE = super.E(viewModel);
        if (!TextUtils.isEmpty(strE)) {
            return strE;
        }
        Schedule schedule = viewModel.getSchedule();
        Context context = this.itemView.getContext();
        Action action = schedule.getAction();
        if ((action == null ? -1 : b.f15742a[action.ordinal()]) != 1) {
            return "";
        }
        String string = context.getString(p.device_off_uppercase);
        j.g(string, "context.getString(R.string.device_off_uppercase)");
        return string;
    }

    @Override // com.tplink.hellotp.features.device.schedule.list.light.AbstractLightViewHolder
    protected void F(DeviceScheduleListViewModel viewModel) {
        j.h(viewModel, "viewModel");
        super.F(viewModel);
        DeviceContext deviceContext = viewModel.getDeviceContext();
        LightState lightState = viewModel.getSchedule().getLightState();
        if (lightState != null) {
            K().d(getIvAction(), deviceContext, lightState, (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : new Size(28, 28, 0));
        }
    }
}
