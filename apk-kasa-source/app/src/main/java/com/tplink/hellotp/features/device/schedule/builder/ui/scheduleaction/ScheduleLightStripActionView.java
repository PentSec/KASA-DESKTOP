package com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionItemViewModel;
import com.tplink.hellotp.features.device.schedule.builder.ui.ScheduleLightPresetSelectionView;
import com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightActionView;
import com.tplink.hellotp.ui.Size;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Schedule;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import pf0.f;
import pf0.j;
import u7.i;

/* JADX INFO: compiled from: ScheduleLightStripActionView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#B\u001d\b\u0016\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b\"\u0010&B%\b\u0016\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\u0006\u0010'\u001a\u00020\u000f¢\u0006\u0004\b\"\u0010(J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\"\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u0012\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0012\u001a\u00020\u0002H\u0014J\u0018\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006)"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/ScheduleLightStripActionView;", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/ScheduleLightActionView;", "Lpf0/j;", "onFinishInflate", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/ScheduleLightActionView$b;", "locationRequiredListener", "d", "g", "Lcom/tplink/hellotp/ui/CheckableImageView;", "buttonView", "setDataForRadioButtonActions", "", "position", "c", "k", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "j", "Lcom/tplink/hellotp/features/device/detail/light/preset/a;", "y", "Lpf0/f;", "getLightPresetImageViewRenderer", "()Lcom/tplink/hellotp/features/device/detail/light/preset/a;", "lightPresetImageViewRenderer", "Landroid/view/View;", "z", "Landroid/view/View;", "presetSettingView", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ScheduleLightStripActionView extends ScheduleLightActionView {
    public Map<Integer, View> A = new LinkedHashMap();

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final f lightPresetImageViewRenderer;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private View presetSettingView;

    public ScheduleLightStripActionView(Context context) {
        super(context);
        this.lightPresetImageViewRenderer = kotlin.b.b(ScheduleLightStripActionView$lightPresetImageViewRenderer$2.INSTANCE);
    }

    private final com.tplink.hellotp.features.device.detail.light.preset.a getLightPresetImageViewRenderer() {
        return (com.tplink.hellotp.features.device.detail.light.preset.a) this.lightPresetImageViewRenderer.getValue();
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightActionView
    public View a(int i11) {
        Map<Integer, View> map = this.A;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightActionView
    protected void c(int i11) {
        LightState selectedLightState;
        LightState lightState;
        ScheduleLightPresetSelectionView presetsView = getPresetsView();
        j jVar = null;
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelO = presetsView != null ? presetsView.O(i11) : null;
        setActionForAnalytics(EnumAutoLightControlType.TYPE_PRESET);
        setSelectedLightState(lightPresetSelectionItemViewModelO != null ? lightPresetSelectionItemViewModelO.getLightState() : null);
        if (lightPresetSelectionItemViewModelO != null && (lightState = lightPresetSelectionItemViewModelO.getLightState()) != null && lightState.getLightingEffectState() != null) {
            LightState selectedLightState2 = getSelectedLightState();
            if (selectedLightState2 != null) {
                selectedLightState2.setMode(LightMode.LIGHTING_EFFECT);
            }
            jVar = j.f86523a;
        }
        if (jVar != null || (selectedLightState = getSelectedLightState()) == null) {
            return;
        }
        selectedLightState.setMode(LightMode.CUSTOMIZE_PRESET);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightActionView
    public void d(DeviceContext deviceContext, Schedule schedule, ScheduleLightActionView.b locationRequiredListener) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        kotlin.jvm.internal.j.h(locationRequiredListener, "locationRequiredListener");
        super.d(deviceContext, schedule, locationRequiredListener);
        View view = this.presetSettingView;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightActionView
    protected void g(DeviceContext deviceContext) {
        com.tplink.hellotp.features.device.detail.light.preset.b bVar;
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        ScheduleLightPresetSelectionView presetsView = getPresetsView();
        if (presetsView == null || (bVar = (com.tplink.hellotp.features.device.detail.light.preset.b) presetsView.getPresenter()) == null) {
            return;
        }
        bVar.l(deviceContext);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightActionView
    protected void j(DeviceContext deviceContext, LightState lightState) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        kotlin.jvm.internal.j.h(lightState, "lightState");
        ImageView currentStateImageView = getCurrentStateImageView();
        if (currentStateImageView != null) {
            getLightPresetImageViewRenderer().d(currentStateImageView, deviceContext, lightState, (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : new Size(28, 28, 0));
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightActionView
    protected void k() {
        List<LightState> listR = ae.f.r(getDeviceContext());
        int i11 = 0;
        if (listR != null && listR.isEmpty()) {
            return;
        }
        View view = this.presetSettingView;
        if (view != null) {
            view.setVisibility(0);
        }
        if (listR != null) {
            for (Object obj : listR) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.r();
                }
                LightState lightState = (LightState) obj;
                if (lightState != null) {
                    kotlin.jvm.internal.j.g(lightState, "lightState");
                    ScheduleLightPresetSelectionView presetsView = getPresetsView();
                    if (presetsView != null) {
                        Integer index = lightState.getIndex();
                        kotlin.jvm.internal.j.g(index, "lightState.index");
                        presetsView.setItemSelected(index.intValue(), true);
                        return;
                    }
                    return;
                }
                i11 = i12;
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightActionView, android.view.View
    protected void onFinishInflate() {
        this.presetSettingView = (LinearLayout) a(i.layout_presets);
        super.onFinishInflate();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002b  */
    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightActionView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void setDataForRadioButtonActions(com.tplink.hellotp.ui.CheckableImageView r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto Lc
            int r1 = r7.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto Ld
        Lc:
            r1 = r0
        Ld:
            int r2 = u7.i.checkbox_turn_off
            r3 = 0
            r4 = 1
            if (r1 != 0) goto L14
            goto L1c
        L14:
            int r5 = r1.intValue()
            if (r5 != r2) goto L1c
        L1a:
            r2 = r4
            goto L29
        L1c:
            int r2 = u7.i.checkbox_turn_on
            if (r1 != 0) goto L21
            goto L28
        L21:
            int r5 = r1.intValue()
            if (r5 != r2) goto L28
            goto L1a
        L28:
            r2 = r3
        L29:
            if (r2 == 0) goto L2d
        L2b:
            r3 = r4
            goto L39
        L2d:
            int r2 = u7.i.checkbox_preset
            if (r1 != 0) goto L32
            goto L39
        L32:
            int r5 = r1.intValue()
            if (r5 != r2) goto L39
            goto L2b
        L39:
            if (r3 == 0) goto L3f
            super.setDataForRadioButtonActions(r7)
            goto L91
        L3f:
            int r7 = u7.i.checkbox_current
            if (r1 != 0) goto L44
            goto L91
        L44:
            int r1 = r1.intValue()
            if (r1 != r7) goto L91
            com.tplinkra.iot.devices.DeviceContext r7 = r6.getDeviceContext()
            if (r7 == 0) goto L55
            com.tplinkra.iot.devices.common.DeviceState r7 = r7.getDeviceState()
            goto L56
        L55:
            r7 = r0
        L56:
            boolean r1 = r7 instanceof com.tplinkra.iot.devices.light.impl.LightDeviceState
            if (r1 == 0) goto L5d
            com.tplinkra.iot.devices.light.impl.LightDeviceState r7 = (com.tplinkra.iot.devices.light.impl.LightDeviceState) r7
            goto L5e
        L5d:
            r7 = r0
        L5e:
            if (r7 == 0) goto L65
            com.tplinkra.iot.devices.common.LightState r7 = r7.getLightState()
            goto L66
        L65:
            r7 = r0
        L66:
            r6.setSelectedLightState(r7)
            com.tplinkra.iot.devices.common.LightState r7 = r6.getSelectedLightState()
            if (r7 == 0) goto L83
            com.tplinkra.iot.devices.common.LightingEffectStateMeta r7 = r7.getLightingEffectState()
            if (r7 == 0) goto L83
            com.tplinkra.iot.devices.common.LightState r7 = r6.getSelectedLightState()
            if (r7 != 0) goto L7c
            goto L81
        L7c:
            com.tplinkra.iot.devices.common.LightMode r0 = com.tplinkra.iot.devices.common.LightMode.LIGHTING_EFFECT
            r7.setMode(r0)
        L81:
            pf0.j r0 = pf0.j.f86523a
        L83:
            if (r0 != 0) goto L91
            com.tplinkra.iot.devices.common.LightState r7 = r6.getSelectedLightState()
            if (r7 != 0) goto L8c
            goto L91
        L8c:
            com.tplinkra.iot.devices.common.LightMode r0 = com.tplinkra.iot.devices.common.LightMode.CUSTOMIZE_PRESET
            r7.setMode(r0)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightStripActionView.setDataForRadioButtonActions(com.tplink.hellotp.ui.CheckableImageView):void");
    }

    public ScheduleLightStripActionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.lightPresetImageViewRenderer = kotlin.b.b(ScheduleLightStripActionView$lightPresetImageViewRenderer$2.INSTANCE);
    }

    public ScheduleLightStripActionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.lightPresetImageViewRenderer = kotlin.b.b(ScheduleLightStripActionView$lightPresetImageViewRenderer$2.INSTANCE);
    }
}
