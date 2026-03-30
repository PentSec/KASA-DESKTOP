package com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionItemViewModel;
import com.tplink.hellotp.features.device.schedule.builder.ui.ScheduleLightPresetSelectionView;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: ScheduleDimmerActionView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0013\b\u0016\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016B\u001d\b\u0016\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0015\u0010\u0019B%\b\u0016\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u001bJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0014R$\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/ScheduleDimmerActionView;", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/ScheduleLightActionView;", "Lcom/tplink/hellotp/ui/CheckableImageView;", "buttonView", "Lpf0/j;", "setDataForRadioButtonActions", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "i", "", "position", "c", "Lcom/tplinkra/iot/devices/common/Action;", "<set-?>", "y", "Lcom/tplinkra/iot/devices/common/Action;", "getSelectedAction", "()Lcom/tplinkra/iot/devices/common/Action;", "selectedAction", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ScheduleDimmerActionView extends ScheduleLightActionView {
    private static final String B;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private Action selectedAction;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Map<Integer, View> f15557z = new LinkedHashMap();

    /* JADX INFO: compiled from: ScheduleDimmerActionView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15558a;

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
            f15558a = iArr;
        }
    }

    static {
        String simpleName = ScheduleDimmerActionView.class.getSimpleName();
        j.g(simpleName, "ScheduleDimmerActionView::class.java.simpleName");
        B = simpleName;
    }

    public ScheduleDimmerActionView(Context context) {
        super(context);
        this.selectedAction = Action.OFF;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightActionView
    public View a(int i11) {
        Map<Integer, View> map = this.f15557z;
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
        LightState lightState;
        ScheduleLightPresetSelectionView presetsView = getPresetsView();
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelO = presetsView != null ? presetsView.O(i11) : null;
        if (lightPresetSelectionItemViewModelO == null || (lightState = lightPresetSelectionItemViewModelO.getLightState()) == null) {
            return;
        }
        setSelectedLightState(lightState);
        LightState selectedLightState = getSelectedLightState();
        if (selectedLightState != null) {
            selectedLightState.setBrightness(lightState.getBrightness());
        }
        LightState selectedLightState2 = getSelectedLightState();
        if (selectedLightState2 == null) {
            return;
        }
        selectedLightState2.setRelayState(1);
    }

    public final Action getSelectedAction() {
        return this.selectedAction;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightActionView
    protected void i(Schedule schedule) {
        j.h(schedule, "schedule");
        Action action = schedule.getAction();
        int i11 = action == null ? -1 : b.f15558a[action.ordinal()];
        if (i11 == 1) {
            CheckableImageView radioTurnOn = getRadioTurnOn();
            if (radioTurnOn == null) {
                return;
            }
            radioTurnOn.setChecked(true);
            return;
        }
        if (i11 != 2) {
            super.i(schedule);
            return;
        }
        CheckableImageView radioTurnOff = getRadioTurnOff();
        if (radioTurnOff == null) {
            return;
        }
        radioTurnOff.setChecked(true);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightActionView
    protected void setDataForRadioButtonActions(CheckableImageView checkableImageView) {
        Integer numValueOf = checkableImageView != null ? Integer.valueOf(checkableImageView.getId()) : null;
        int i11 = i.checkbox_turn_off;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            this.selectedAction = Action.OFF;
            setSelectedLightState(new LightState());
            return;
        }
        int i12 = i.checkbox_turn_on;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            this.selectedAction = Action.ON;
            setSelectedLightState(new LightState());
            return;
        }
        int i13 = i.checkbox_current;
        if (numValueOf == null || numValueOf.intValue() != i13) {
            int i14 = i.checkbox_preset;
            if (numValueOf != null && numValueOf.intValue() == i14) {
                setActionForAnalytics(EnumAutoLightControlType.TYPE_PRESET);
                this.selectedAction = Action.CUSTOM_DIMMER;
                super.setDataForRadioButtonActions(checkableImageView);
                return;
            }
            return;
        }
        this.selectedAction = Action.CUSTOM_DIMMER;
        DeviceContext deviceContext = getDeviceContext();
        DeviceState deviceState = deviceContext != null ? deviceContext.getDeviceState() : null;
        SmartDimmerDeviceState smartDimmerDeviceState = deviceState instanceof SmartDimmerDeviceState ? (SmartDimmerDeviceState) deviceState : null;
        setSelectedLightState(new LightState());
        LightState selectedLightState = getSelectedLightState();
        if (selectedLightState != null) {
            selectedLightState.setBrightness(smartDimmerDeviceState != null ? smartDimmerDeviceState.getBrightness() : null);
        }
        LightState selectedLightState2 = getSelectedLightState();
        if (selectedLightState2 == null) {
            return;
        }
        selectedLightState2.setRelayState(1);
    }

    public ScheduleDimmerActionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.selectedAction = Action.OFF;
    }

    public ScheduleDimmerActionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.selectedAction = Action.OFF;
    }
}
