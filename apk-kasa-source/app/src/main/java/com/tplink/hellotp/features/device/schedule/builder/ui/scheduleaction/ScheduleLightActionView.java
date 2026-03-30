package com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction;

import ae.f;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionItemViewModel;
import com.tplink.hellotp.features.device.detail.light.preset.d;
import com.tplink.hellotp.features.device.detail.light.preset.e;
import com.tplink.hellotp.features.device.schedule.builder.ui.ScheduleLightPresetSelectionView;
import com.tplink.hellotp.ui.CheckableContainerLayout;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.i;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import en.a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ScheduleLightActionView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 s2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005:\u0002*\nB\u0013\b\u0016\u0012\b\u0010k\u001a\u0004\u0018\u00010j¢\u0006\u0004\bl\u0010mB\u001d\b\u0016\u0012\b\u0010k\u001a\u0004\u0018\u00010j\u0012\b\u0010o\u001a\u0004\u0018\u00010n¢\u0006\u0004\bl\u0010pB%\b\u0016\u0012\b\u0010k\u001a\u0004\u0018\u00010j\u0012\b\u0010o\u001a\u0004\u0018\u00010n\u0012\u0006\u0010q\u001a\u00020#¢\u0006\u0004\bl\u0010rJ\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000f\u001a\u00020\bH\u0014J\"\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\bH\u0014J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0012\u0010\u001a\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0014J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010 \u001a\u00020\bH\u0014J$\u0010'\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016J\u0010\u0010(\u001a\u00020\b2\u0006\u0010$\u001a\u00020#H\u0014J\u0018\u0010)\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0014R$\u00100\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00103\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\n\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R\u0018\u00104\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010+R\u0018\u00105\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010+R$\u0010<\u001a\u0004\u0018\u0001068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\r\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010C\u001a\u0004\u0018\u00010=8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\t\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010DR$\u0010L\u001a\u0004\u0018\u00010F8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010NR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR.\u0010]\u001a\u0004\u0018\u00010\u000b2\b\u0010V\u001a\u0004\u0018\u00010\u000b8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R*\u0010e\u001a\u00020^2\u0006\u0010V\u001a\u00020^8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006t"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/ScheduleLightActionView;", "Landroid/widget/LinearLayout;", "Len/a$d;", "Lcom/tplink/hellotp/ui/i;", "Lcom/tplink/hellotp/ui/CheckableImageView;", "Lcom/tplink/hellotp/features/device/detail/light/preset/e;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "f", "b", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "e", "setBrightnessText", "onFinishInflate", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/ScheduleLightActionView$b;", "locationRequiredListener", "d", "l", "buttonView", "", "isChecked", "h", "setDataForRadioButtonActions", "i", "g", "Lcom/tplink/hellotp/features/device/detail/light/preset/d;", NotificationCompat.CATEGORY_EVENT, "onEvent", "k", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "position", "Landroid/view/View;", "v", "W9", "c", "j", "a", "Lcom/tplink/hellotp/ui/CheckableImageView;", "getRadioTurnOff", "()Lcom/tplink/hellotp/ui/CheckableImageView;", "setRadioTurnOff", "(Lcom/tplink/hellotp/ui/CheckableImageView;)V", "radioTurnOff", "getRadioTurnOn", "setRadioTurnOn", "radioTurnOn", "radioCurrent", "radioPreset", "Lcom/tplink/hellotp/ui/c;", "Lcom/tplink/hellotp/ui/c;", "getCheckableRadioGroup", "()Lcom/tplink/hellotp/ui/c;", "setCheckableRadioGroup", "(Lcom/tplink/hellotp/ui/c;)V", "checkableRadioGroup", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/ScheduleLightPresetSelectionView;", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/ScheduleLightPresetSelectionView;", "getPresetsView", "()Lcom/tplink/hellotp/features/device/schedule/builder/ui/ScheduleLightPresetSelectionView;", "setPresetsView", "(Lcom/tplink/hellotp/features/device/schedule/builder/ui/ScheduleLightPresetSelectionView;)V", "presetsView", "Landroid/view/View;", "currentSettingView", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "getCurrentStateImageView", "()Landroid/widget/ImageView;", "setCurrentStateImageView", "(Landroid/widget/ImageView;)V", "currentStateImageView", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "currentBrightnessTextView", "o", "Lcom/tplinkra/iot/devices/DeviceContext;", AbstractSmartDevice.getDeviceContext, "()Lcom/tplinkra/iot/devices/DeviceContext;", "setDeviceContext", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "<set-?>", "p", "Lcom/tplinkra/iot/devices/common/LightState;", "getSelectedLightState", "()Lcom/tplinkra/iot/devices/common/LightState;", "setSelectedLightState", "(Lcom/tplinkra/iot/devices/common/LightState;)V", "selectedLightState", "", "q", "Ljava/lang/String;", "getActionForAnalytics", "()Ljava/lang/String;", "setActionForAnalytics", "(Ljava/lang/String;)V", "actionForAnalytics", "r", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/ScheduleLightActionView$b;", "s", "Lcom/tplinkra/iot/devices/common/Schedule;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class ScheduleLightActionView extends LinearLayout implements a.d, i<CheckableImageView>, e {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f15560x;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private CheckableImageView radioTurnOff;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private CheckableImageView radioTurnOn;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private CheckableImageView radioCurrent;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private CheckableImageView radioPreset;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.ui.c checkableRadioGroup;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ScheduleLightPresetSelectionView presetsView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private View currentSettingView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ImageView currentStateImageView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private TextView currentBrightnessTextView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private LightState selectedLightState;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private String actionForAnalytics;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private b locationRequiredListener;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private Schedule schedule;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f15575v = new LinkedHashMap();

    /* JADX INFO: compiled from: ScheduleLightActionView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/ScheduleLightActionView$b;", "", "Lpf0/j;", "D5", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void D5();
    }

    /* JADX INFO: compiled from: ScheduleLightActionView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f15577b;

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
            f15576a = iArr;
            int[] iArr2 = new int[Action.values().length];
            try {
                iArr2[Action.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            f15577b = iArr2;
        }
    }

    static {
        String simpleName = ScheduleLightActionView.class.getSimpleName();
        j.g(simpleName, "ScheduleLightActionView::class.java.simpleName");
        f15560x = simpleName;
    }

    public ScheduleLightActionView(Context context) {
        super(context);
        this.actionForAnalytics = "off";
    }

    private final void b() {
        LightState lightState = this.selectedLightState;
        if (lightState != null) {
            lightState.setBrightness(0);
        }
        LightState lightState2 = this.selectedLightState;
        if (lightState2 != null) {
            lightState2.setColorTemperature(0);
        }
        LightState lightState3 = this.selectedLightState;
        if (lightState3 != null) {
            lightState3.setHue(0);
        }
        LightState lightState4 = this.selectedLightState;
        if (lightState4 == null) {
            return;
        }
        lightState4.setSaturation(0);
    }

    private final void e(LightState lightState) {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            j(deviceContext, lightState);
            setBrightnessText(lightState);
        }
    }

    private final void f(DeviceContext deviceContext) {
        ScheduleLightPresetSelectionView scheduleLightPresetSelectionView = this.presetsView;
        if (scheduleLightPresetSelectionView != null) {
            scheduleLightPresetSelectionView.Va(this);
        }
        ScheduleLightPresetSelectionView scheduleLightPresetSelectionView2 = this.presetsView;
        if (scheduleLightPresetSelectionView2 != null) {
            scheduleLightPresetSelectionView2.setDeviceContext(deviceContext);
        }
        g(deviceContext);
        ScheduleLightPresetSelectionView scheduleLightPresetSelectionView3 = this.presetsView;
        if (scheduleLightPresetSelectionView3 == null) {
            return;
        }
        scheduleLightPresetSelectionView3.setExternalItemClickListener(this);
    }

    private final void setBrightnessText(LightState lightState) {
        Integer brightness = lightState.getBrightness();
        if (brightness != null) {
            int iIntValue = brightness.intValue();
            TextView textView = this.currentBrightnessTextView;
            if (textView != null) {
                textView.setVisibility(0);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(iIntValue);
            sb2.append('%');
            String string = sb2.toString();
            TextView textView2 = this.currentBrightnessTextView;
            if (textView2 != null) {
                textView2.setText(string);
            }
        }
    }

    @Override // en.a.d
    public void W9(RecyclerView recyclerView, int i11, View view) {
        if (i11 >= 0) {
            c(i11);
        }
    }

    public View a(int i11) {
        Map<Integer, View> map = this.f15575v;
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

    protected void c(int i11) {
        LightState lightState;
        ScheduleLightPresetSelectionView scheduleLightPresetSelectionView = this.presetsView;
        LightPresetSelectionItemViewModel lightPresetSelectionItemViewModelO = scheduleLightPresetSelectionView != null ? scheduleLightPresetSelectionView.O(i11) : null;
        if (lightPresetSelectionItemViewModelO == null || (lightState = lightPresetSelectionItemViewModelO.getLightState()) == null) {
            return;
        }
        this.selectedLightState = lightState;
        if (!f.h(lightState)) {
            LightState lightState2 = this.selectedLightState;
            if (lightState2 != null) {
                lightState2.setMode(LightMode.CUSTOMIZE_PRESET);
            }
            this.actionForAnalytics = EnumAutoLightControlType.TYPE_PRESET;
            return;
        }
        b bVar = this.locationRequiredListener;
        if (bVar != null) {
            bVar.D5();
        }
        LightState lightState3 = this.selectedLightState;
        if (lightState3 != null) {
            lightState3.setMode(LightMode.CIRCADIAN);
        }
        b();
        this.actionForAnalytics = "auto_white";
    }

    public void d(DeviceContext deviceContext, Schedule schedule, b locationRequiredListener) {
        j.h(deviceContext, "deviceContext");
        j.h(locationRequiredListener, "locationRequiredListener");
        this.deviceContext = deviceContext;
        this.schedule = schedule;
        this.locationRequiredListener = locationRequiredListener;
        f(deviceContext);
    }

    protected void g(DeviceContext deviceContext) {
        List<LightPresetSelectionItemViewModel> listI;
        j.h(deviceContext, "deviceContext");
        List<LightState> listR = f.r(deviceContext);
        bd.e eVar = new bd.e();
        if (listR == null || (listI = eVar.c(deviceContext, listR)) == null) {
            listI = r.i();
        }
        ScheduleLightPresetSelectionView scheduleLightPresetSelectionView = this.presetsView;
        if (scheduleLightPresetSelectionView != null) {
            scheduleLightPresetSelectionView.a0(listI);
        }
    }

    public final String getActionForAnalytics() {
        return this.actionForAnalytics;
    }

    protected final com.tplink.hellotp.ui.c getCheckableRadioGroup() {
        return this.checkableRadioGroup;
    }

    protected final ImageView getCurrentStateImageView() {
        return this.currentStateImageView;
    }

    protected final DeviceContext getDeviceContext() {
        return this.deviceContext;
    }

    protected final ScheduleLightPresetSelectionView getPresetsView() {
        return this.presetsView;
    }

    protected final CheckableImageView getRadioTurnOff() {
        return this.radioTurnOff;
    }

    protected final CheckableImageView getRadioTurnOn() {
        return this.radioTurnOn;
    }

    public final LightState getSelectedLightState() {
        return this.selectedLightState;
    }

    @Override // com.tplink.hellotp.ui.i
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void v9(CheckableImageView checkableImageView, boolean z11) {
        ScheduleLightPresetSelectionView scheduleLightPresetSelectionView;
        if (z11) {
            Integer numValueOf = checkableImageView != null ? Integer.valueOf(checkableImageView.getId()) : null;
            int i11 = u7.i.checkbox_turn_off;
            if (numValueOf != null && numValueOf.intValue() == i11) {
                ScheduleLightPresetSelectionView scheduleLightPresetSelectionView2 = this.presetsView;
                if (scheduleLightPresetSelectionView2 != null) {
                    scheduleLightPresetSelectionView2.setVisibility(8);
                }
                this.actionForAnalytics = "off";
            } else {
                int i12 = u7.i.checkbox_turn_on;
                if (numValueOf != null && numValueOf.intValue() == i12) {
                    ScheduleLightPresetSelectionView scheduleLightPresetSelectionView3 = this.presetsView;
                    if (scheduleLightPresetSelectionView3 != null) {
                        scheduleLightPresetSelectionView3.setVisibility(8);
                    }
                    this.actionForAnalytics = "last_on_state";
                } else {
                    int i13 = u7.i.checkbox_current;
                    if (numValueOf != null && numValueOf.intValue() == i13) {
                        ScheduleLightPresetSelectionView scheduleLightPresetSelectionView4 = this.presetsView;
                        if (scheduleLightPresetSelectionView4 != null) {
                            scheduleLightPresetSelectionView4.setVisibility(8);
                        }
                        this.actionForAnalytics = "current";
                    } else {
                        int i14 = u7.i.checkbox_preset;
                        if (numValueOf != null && numValueOf.intValue() == i14 && (scheduleLightPresetSelectionView = this.presetsView) != null) {
                            scheduleLightPresetSelectionView.setVisibility(0);
                        }
                    }
                }
            }
            setDataForRadioButtonActions(checkableImageView);
            com.tplink.hellotp.ui.c cVar = this.checkableRadioGroup;
            if (cVar != null) {
                cVar.f();
            }
        }
    }

    protected void i(Schedule schedule) {
        CheckableImageView checkableImageView;
        pf0.j jVar;
        j.h(schedule, "schedule");
        LightState lightState = schedule.getLightState();
        pf0.j jVar2 = null;
        if (lightState != null) {
            this.selectedLightState = lightState;
            LightMode mode = lightState.getMode();
            int i11 = mode == null ? -1 : c.f15576a[mode.ordinal()];
            if (i11 == 1) {
                Integer relayState = lightState.getRelayState();
                if (relayState != null && relayState.intValue() == 0) {
                    CheckableImageView checkableImageView2 = this.radioTurnOff;
                    if (checkableImageView2 != null) {
                        checkableImageView2.setChecked(true);
                    }
                } else {
                    CheckableImageView checkableImageView3 = this.radioTurnOn;
                    if (checkableImageView3 != null) {
                        checkableImageView3.setChecked(true);
                    }
                }
                jVar = pf0.j.f86523a;
            } else if (i11 != 2) {
                LightState lightStateE = f.e(this.deviceContext, lightState, f.r(this.deviceContext));
                if (lightStateE != null) {
                    ScheduleLightPresetSelectionView scheduleLightPresetSelectionView = this.presetsView;
                    if (scheduleLightPresetSelectionView != null) {
                        Integer index = lightStateE.getIndex();
                        j.g(index, "presetLightState.index");
                        scheduleLightPresetSelectionView.setItemSelected(index.intValue(), true);
                    }
                    CheckableImageView checkableImageView4 = this.radioPreset;
                    if (checkableImageView4 != null) {
                        checkableImageView4.setChecked(true);
                    }
                    ScheduleLightPresetSelectionView scheduleLightPresetSelectionView2 = this.presetsView;
                    if (scheduleLightPresetSelectionView2 != null) {
                        scheduleLightPresetSelectionView2.setVisibility(0);
                    }
                } else {
                    CheckableImageView checkableImageView5 = this.radioCurrent;
                    if (checkableImageView5 != null) {
                        checkableImageView5.setChecked(true);
                    }
                    View view = this.currentSettingView;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    e(lightState);
                }
                jVar = pf0.j.f86523a;
            } else {
                DeviceContext deviceContext = this.deviceContext;
                if (deviceContext != null) {
                    ScheduleLightPresetSelectionView scheduleLightPresetSelectionView3 = this.presetsView;
                    if (scheduleLightPresetSelectionView3 != null) {
                        scheduleLightPresetSelectionView3.Y0(deviceContext, f.h(lightState));
                    }
                    CheckableImageView checkableImageView6 = this.radioPreset;
                    if (checkableImageView6 != null) {
                        checkableImageView6.setChecked(true);
                    }
                    ScheduleLightPresetSelectionView scheduleLightPresetSelectionView4 = this.presetsView;
                    if (scheduleLightPresetSelectionView4 != null) {
                        scheduleLightPresetSelectionView4.setVisibility(0);
                    }
                    jVar = pf0.j.f86523a;
                }
            }
            jVar2 = jVar;
        }
        if (jVar2 == null) {
            Action action = schedule.getAction();
            if ((action != null ? c.f15577b[action.ordinal()] : -1) != 1 || (checkableImageView = this.radioTurnOff) == null) {
                return;
            }
            checkableImageView.setChecked(true);
        }
    }

    protected void j(DeviceContext deviceContext, LightState lightState) {
        Drawable drawableMutate;
        j.h(deviceContext, "deviceContext");
        j.h(lightState, "lightState");
        int iG = ae.a.g(deviceContext, lightState);
        try {
            ImageView imageView = this.currentStateImageView;
            Drawable drawable = imageView != null ? imageView.getDrawable() : null;
            Drawable current = (drawable == null || (drawableMutate = drawable.mutate()) == null) ? null : drawableMutate.getCurrent();
            if (current != null) {
                LayerDrawable layerDrawable = current instanceof LayerDrawable ? (LayerDrawable) current : null;
                Drawable drawableFindDrawableByLayerId = layerDrawable != null ? layerDrawable.findDrawableByLayerId(u7.i.shape_fill) : null;
                if (drawableFindDrawableByLayerId != null) {
                    drawableFindDrawableByLayerId.mutate();
                    Drawable current2 = drawableFindDrawableByLayerId.getCurrent();
                    j.g(current2, "it.current");
                    current2.mutate();
                    GradientDrawable gradientDrawable = current2 instanceof GradientDrawable ? (GradientDrawable) current2 : null;
                    if (gradientDrawable != null) {
                        gradientDrawable.setColor(iG);
                    }
                }
            }
        } catch (ClassCastException e11) {
            com.tplink.hellotp.util.r.b(f15560x, Log.getStackTraceString(e11));
        }
    }

    protected void k() {
        ScheduleLightPresetSelectionView scheduleLightPresetSelectionView = this.presetsView;
        if (scheduleLightPresetSelectionView != null) {
            scheduleLightPresetSelectionView.setItemSelected(0, true);
        }
    }

    protected void l() {
        CheckableImageView checkableImageView = this.radioTurnOff;
        if (checkableImageView != null) {
            checkableImageView.setOnCheckedChangeListener(this);
        }
        CheckableImageView checkableImageView2 = this.radioTurnOn;
        if (checkableImageView2 != null) {
            checkableImageView2.setOnCheckedChangeListener(this);
        }
        CheckableImageView checkableImageView3 = this.radioCurrent;
        if (checkableImageView3 != null) {
            checkableImageView3.setOnCheckedChangeListener(this);
        }
        CheckableImageView checkableImageView4 = this.radioPreset;
        if (checkableImageView4 != null) {
            checkableImageView4.setOnCheckedChangeListener(this);
        }
        View view = this.currentSettingView;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.preset.e
    public void onEvent(com.tplink.hellotp.features.device.detail.light.preset.d event) {
        pf0.j jVar;
        CheckableImageView checkableImageView;
        j.h(event, "event");
        if (event instanceof d.RefreshPresets) {
            k();
            Schedule schedule = this.schedule;
            if (schedule != null) {
                i(schedule);
                jVar = pf0.j.f86523a;
            } else {
                jVar = null;
            }
            if (jVar != null || (checkableImageView = this.radioTurnOff) == null) {
                return;
            }
            checkableImageView.setChecked(true);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i11 = u7.i.checkbox_turn_off;
        this.radioTurnOff = (CheckableImageView) a(i11);
        int i12 = u7.i.checkbox_turn_on;
        this.radioTurnOn = (CheckableImageView) a(i12);
        int i13 = u7.i.checkbox_current;
        this.radioCurrent = (CheckableImageView) a(i13);
        int i14 = u7.i.checkbox_preset;
        this.radioPreset = (CheckableImageView) a(i14);
        this.presetsView = (ScheduleLightPresetSelectionView) a(u7.i.layout_preset_view);
        this.currentStateImageView = (ImageView) a(u7.i.iv_current_state);
        this.currentBrightnessTextView = (TextViewPlus) a(u7.i.tv_current_brightness);
        this.currentSettingView = (CheckableContainerLayout) a(u7.i.layout_current_setting);
        this.checkableRadioGroup = new com.tplink.hellotp.ui.c(this, (CheckableImageView) a(i11), (CheckableImageView) a(i12), (CheckableImageView) a(i13), (CheckableImageView) a(i14));
        l();
    }

    protected final void setActionForAnalytics(String str) {
        j.h(str, "<set-?>");
        this.actionForAnalytics = str;
    }

    protected final void setCheckableRadioGroup(com.tplink.hellotp.ui.c cVar) {
        this.checkableRadioGroup = cVar;
    }

    protected final void setCurrentStateImageView(ImageView imageView) {
        this.currentStateImageView = imageView;
    }

    protected void setDataForRadioButtonActions(CheckableImageView checkableImageView) {
        Integer numValueOf = checkableImageView != null ? Integer.valueOf(checkableImageView.getId()) : null;
        int i11 = u7.i.checkbox_turn_off;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            LightState lightState = new LightState();
            this.selectedLightState = lightState;
            lightState.setMode(LightMode.LAST_STATUS);
            LightState lightState2 = this.selectedLightState;
            if (lightState2 != null) {
                lightState2.setRelayState(0);
            }
            b();
            return;
        }
        int i12 = u7.i.checkbox_turn_on;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            LightState lightState3 = new LightState();
            this.selectedLightState = lightState3;
            lightState3.setMode(LightMode.LAST_STATUS);
            LightState lightState4 = this.selectedLightState;
            if (lightState4 != null) {
                lightState4.setRelayState(1);
            }
            b();
            return;
        }
        int i13 = u7.i.checkbox_current;
        if (numValueOf != null && numValueOf.intValue() == i13) {
            DeviceContext deviceContext = this.deviceContext;
            DeviceState deviceState = deviceContext != null ? deviceContext.getDeviceState() : null;
            LightDeviceState lightDeviceState = deviceState instanceof LightDeviceState ? (LightDeviceState) deviceState : null;
            LightState lightState5 = lightDeviceState != null ? lightDeviceState.getLightState() : null;
            this.selectedLightState = lightState5;
            if (lightState5 == null) {
                return;
            }
            lightState5.setMode(LightMode.CUSTOMIZE_PRESET);
            return;
        }
        int i14 = u7.i.checkbox_preset;
        if (numValueOf != null && numValueOf.intValue() == i14) {
            ScheduleLightPresetSelectionView scheduleLightPresetSelectionView = this.presetsView;
            Integer numValueOf2 = scheduleLightPresetSelectionView != null ? Integer.valueOf(scheduleLightPresetSelectionView.getSelectedItemPosition()) : null;
            if (numValueOf2 == null || numValueOf2.intValue() < 0) {
                return;
            }
            c(numValueOf2.intValue());
        }
    }

    protected final void setDeviceContext(DeviceContext deviceContext) {
        this.deviceContext = deviceContext;
    }

    protected final void setPresetsView(ScheduleLightPresetSelectionView scheduleLightPresetSelectionView) {
        this.presetsView = scheduleLightPresetSelectionView;
    }

    protected final void setRadioTurnOff(CheckableImageView checkableImageView) {
        this.radioTurnOff = checkableImageView;
    }

    protected final void setRadioTurnOn(CheckableImageView checkableImageView) {
        this.radioTurnOn = checkableImageView;
    }

    protected final void setSelectedLightState(LightState lightState) {
        this.selectedLightState = lightState;
    }

    public ScheduleLightActionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.actionForAnalytics = "off";
    }

    public ScheduleLightActionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.actionForAnalytics = "off";
    }
}
