package com.tplink.iot.kasadevices.kasatrv.view;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.hellotp.features.device.DevicePowerButtonView2;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.widget.trv.TempCircleSlidePicker;
import com.tplink.kasa_android.R;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVControlPicker.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0002\u0006\u0014B\u0007¢\u0006\u0004\b=\u0010>J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\rH\u0002J\"\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015J\u0018\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0018\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\b\u0010\u001b\u001a\u00020\u0005H\u0016J\u0012\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0016J&\u0010\"\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000fJ\u000e\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0011J\u000e\u0010%\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0011J\u001e\u0010)\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0011J\u001e\u0010-\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00112\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*J\u001e\u0010.\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00112\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*J\u000e\u0010/\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0011R\u0018\u00101\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u00100R\u0018\u00103\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00104R$\u0010<\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/a;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/widget/trv/TempCircleSlidePicker$a;", "Landroid/view/ViewGroup;", "viewContainer", "Lpf0/j;", "a", "Lcom/tplink/hellotp/ui/TextViewPlus;", "textViewPlus", "k", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView2;", "pageView", "j", "Lcom/tplink/iot/widget/trv/TempCircleSlidePicker;", "l", "", "temp", "", "lastFromUser", "isClick", "b", "Landroid/view/View;", "controlView", "m", "Q3", "na", "B", "r0", "v", "onClick", "targetTemp", "currentTemp", "minTemp", "maxTemp", "c", PreviewAudio.AUDIO_ENABLE, "d", "h", "isOn", "inProgress", "isReachable", "g", "", "primaryText", "secondaryText", "e", "i", "n", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView2;", "powerControlView", "Lcom/tplink/iot/widget/trv/TempCircleSlidePicker;", "tempControlView", "Lcom/tplink/hellotp/ui/TextViewPlus;", "smartControlTipsView", "Lcom/tplink/iot/kasadevices/kasatrv/view/a$b;", "Lcom/tplink/iot/kasadevices/kasatrv/view/a$b;", "getListener", "()Lcom/tplink/iot/kasadevices/kasatrv/view/a$b;", "f", "(Lcom/tplink/iot/kasadevices/kasatrv/view/a$b;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a implements View.OnClickListener, TempCircleSlidePicker.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f43519f = a.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private DevicePowerButtonView2 powerControlView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TempCircleSlidePicker tempControlView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TextViewPlus smartControlTipsView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private b listener;

    /* JADX INFO: compiled from: KasaTRVControlPicker.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J \u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&J\b\u0010\u000b\u001a\u00020\u0004H&J\b\u0010\f\u001a\u00020\u0004H&¨\u0006\r"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/a$b;", "", "", "isOn", "Lpf0/j;", "zg", "", "temp", "lastFromUser", "isClick", "L3", "B", "r0", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void B();

        void L3(float f11, boolean z11, boolean z12);

        void r0();

        void zg(boolean z11);
    }

    private final void a(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        if (childCount < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            View childView = viewGroup.getChildAt(i11);
            kotlin.jvm.internal.j.g(childView, "childView");
            if (m(childView) || i11 == childCount) {
                return;
            } else {
                i11++;
            }
        }
    }

    private final void b(float f11, boolean z11, boolean z12) {
        b bVar = this.listener;
        if (bVar != null) {
            bVar.L3(f11, z11, z12);
        }
    }

    private final void j(DevicePowerButtonView2 devicePowerButtonView2) {
        this.powerControlView = devicePowerButtonView2;
        if (devicePowerButtonView2 != null) {
            devicePowerButtonView2.setOnClickListener(this);
        }
    }

    private final void k(TextViewPlus textViewPlus) {
        this.smartControlTipsView = textViewPlus;
    }

    private final void l(TempCircleSlidePicker tempCircleSlidePicker) {
        this.tempControlView = tempCircleSlidePicker;
        if (tempCircleSlidePicker != null) {
            tempCircleSlidePicker.setTempChangeListener(this);
        }
    }

    @Override // com.tplink.iot.widget.trv.TempCircleSlidePicker.a, com.tplink.iot.kasadevices.kasatrv.widget.CountDownProgressBar.b
    public void B() {
        b bVar = this.listener;
        if (bVar != null) {
            bVar.B();
        }
    }

    @Override // com.tplink.iot.widget.trv.TempCircleSlidePicker.a
    public void Q3(float f11, boolean z11) {
        com.tplink.hellotp.util.r.f(f43519f, "onTempChanged");
        b(f11, z11, false);
    }

    public final void c(float f11, float f12, float f13, float f14) {
        DevicePowerButtonView2 devicePowerButtonView2 = this.powerControlView;
        if (devicePowerButtonView2 != null) {
            devicePowerButtonView2.w();
        }
        TempCircleSlidePicker tempCircleSlidePicker = this.tempControlView;
        if (tempCircleSlidePicker != null) {
            tempCircleSlidePicker.setTemp(f11, f12, f13, f14);
        }
    }

    public final void d(boolean z11) {
        TempCircleSlidePicker tempCircleSlidePicker = this.tempControlView;
        if (tempCircleSlidePicker == null) {
            return;
        }
        tempCircleSlidePicker.setChildProtectionEnabled(z11);
    }

    public final void e(boolean z11, String primaryText, String secondaryText) {
        kotlin.jvm.internal.j.h(primaryText, "primaryText");
        kotlin.jvm.internal.j.h(secondaryText, "secondaryText");
        DevicePowerButtonView2 devicePowerButtonView2 = this.powerControlView;
        View viewFindViewById = devicePowerButtonView2 != null ? devicePowerButtonView2.findViewById(R.id.container_text) : null;
        if (z11) {
            if (viewFindViewById == null) {
                return;
            }
            viewFindViewById.setVisibility(8);
            return;
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        DevicePowerButtonView2 devicePowerButtonView22 = this.powerControlView;
        View viewFindViewById2 = devicePowerButtonView22 != null ? devicePowerButtonView22.findViewById(R.id.ll_window_open) : null;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        DevicePowerButtonView2 devicePowerButtonView23 = this.powerControlView;
        if (devicePowerButtonView23 != null) {
            devicePowerButtonView23.setButtonTextView(primaryText, secondaryText);
        }
    }

    public final void f(b bVar) {
        this.listener = bVar;
    }

    public final void g(boolean z11, boolean z12, boolean z13) {
        if (z13) {
            DevicePowerButtonView2 devicePowerButtonView2 = this.powerControlView;
            if (devicePowerButtonView2 != null) {
                devicePowerButtonView2.setPowerState(z11);
            }
            DevicePowerButtonView2 devicePowerButtonView22 = this.powerControlView;
            if (devicePowerButtonView22 != null) {
                devicePowerButtonView22.setEnabled(true);
            }
        } else {
            DevicePowerButtonView2 devicePowerButtonView23 = this.powerControlView;
            if (devicePowerButtonView23 != null) {
                devicePowerButtonView23.setPowerState(false);
            }
            DevicePowerButtonView2 devicePowerButtonView24 = this.powerControlView;
            if (devicePowerButtonView24 != null) {
                devicePowerButtonView24.setEnabled(false);
            }
        }
        DevicePowerButtonView2 devicePowerButtonView25 = this.powerControlView;
        if (devicePowerButtonView25 != null) {
            devicePowerButtonView25.B(z12);
        }
    }

    public final void h(boolean z11) {
        TempCircleSlidePicker tempCircleSlidePicker = this.tempControlView;
        if (tempCircleSlidePicker == null) {
            return;
        }
        tempCircleSlidePicker.setWindowOpenEnabled(z11);
    }

    public final void i(boolean z11, String primaryText, String secondaryText) {
        kotlin.jvm.internal.j.h(primaryText, "primaryText");
        kotlin.jvm.internal.j.h(secondaryText, "secondaryText");
        DevicePowerButtonView2 devicePowerButtonView2 = this.powerControlView;
        View viewFindViewById = devicePowerButtonView2 != null ? devicePowerButtonView2.findViewById(R.id.container_text) : null;
        if (!z11) {
            if (viewFindViewById == null) {
                return;
            }
            viewFindViewById.setVisibility(8);
            return;
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        DevicePowerButtonView2 devicePowerButtonView22 = this.powerControlView;
        View viewFindViewById2 = devicePowerButtonView22 != null ? devicePowerButtonView22.findViewById(R.id.ll_window_open) : null;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
        }
        DevicePowerButtonView2 devicePowerButtonView23 = this.powerControlView;
        if (devicePowerButtonView23 != null) {
            devicePowerButtonView23.setButtonTextView(primaryText, secondaryText);
        }
    }

    public final boolean m(View controlView) {
        kotlin.jvm.internal.j.h(controlView, "controlView");
        if (controlView instanceof DevicePowerButtonView2) {
            j((DevicePowerButtonView2) controlView);
            return true;
        }
        if (controlView instanceof TempCircleSlidePicker) {
            l((TempCircleSlidePicker) controlView);
            return false;
        }
        if (controlView instanceof TextViewPlus) {
            TextViewPlus textViewPlus = (TextViewPlus) controlView;
            if (textViewPlus.getId() == R.id.tv_smart_control_tips) {
                k(textViewPlus);
                return true;
            }
        } else if (controlView instanceof ViewGroup) {
            a((ViewGroup) controlView);
        }
        return false;
    }

    public final void n(boolean z11) {
        DevicePowerButtonView2 devicePowerButtonView2 = this.powerControlView;
        View viewFindViewById = devicePowerButtonView2 != null ? devicePowerButtonView2.findViewById(R.id.container_text) : null;
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setVisibility(z11 ? 0 : 8);
    }

    @Override // com.tplink.iot.widget.trv.TempCircleSlidePicker.a
    public void na(float f11, boolean z11) {
        com.tplink.hellotp.util.r.f(f43519f, "onTempClickChanged");
        b(f11, z11, true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar;
        com.tplink.hellotp.util.r.f(f43519f, "onClick");
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.button_power || (bVar = this.listener) == null) {
            return;
        }
        DevicePowerButtonView2 devicePowerButtonView2 = this.powerControlView;
        bVar.zg(devicePowerButtonView2 != null ? devicePowerButtonView2.w() : false);
    }

    @Override // com.tplink.iot.widget.trv.TempCircleSlidePicker.a
    public void r0() {
        b bVar = this.listener;
        if (bVar != null) {
            bVar.r0();
        }
    }
}
