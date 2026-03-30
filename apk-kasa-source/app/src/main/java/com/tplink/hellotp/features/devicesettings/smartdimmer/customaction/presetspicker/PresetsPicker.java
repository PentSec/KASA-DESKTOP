package com.tplink.hellotp.features.devicesettings.smartdimmer.customaction.presetspicker;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Checkable;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.smartdimmer.customaction.presetspicker.item.PresetsItemView;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.i;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import java.util.Arrays;
import java.util.List;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class PresetsPicker extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PresetsItemView f17248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PresetsItemView f17249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PresetsItemView f17250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PresetsItemView f17251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private tg.a f17252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f17253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<PresetsItemView> f17254g;

    class a implements i {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        public void v9(Checkable checkable, boolean z11) {
            PresetsPicker.this.d();
        }
    }

    public PresetsPicker(Context context) {
        super(context);
    }

    private void c(int i11, int i12, int i13) {
        ug.a aVar = new ug.a(Integer.valueOf(i13), Integer.valueOf(i12), Integer.valueOf(i11));
        if (i11 == 0) {
            this.f17248a.w(aVar);
            return;
        }
        if (i11 == 1) {
            this.f17249b.w(aVar);
        } else if (i11 == 2) {
            this.f17250c.w(aVar);
        } else {
            if (i11 != 3) {
                return;
            }
            this.f17251d.w(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        List<PresetsItemView> list = this.f17254g;
        if (list == null || list.size() == 0) {
            return;
        }
        int size = this.f17254g.size();
        for (int i11 = 0; i11 < size; i11++) {
            PresetsItemView presetsItemView = this.f17254g.get(i11);
            if (presetsItemView.getBrightnessText() != null) {
                presetsItemView.setContentDescription(getContext().getString(presetsItemView.isChecked() ? p.talkback_state_selected : p.talkback_state_unselected, getContext().getString(p.talkback_brightness_value, presetsItemView.getBrightnessText().toString())));
            }
        }
    }

    private void e() {
        if (this.f17252e.a() == null || this.f17252e.b() == null) {
            return;
        }
        List<LightState> listB = this.f17252e.b();
        DeviceContext deviceContextA = this.f17252e.a();
        if (listB.size() < 4) {
            return;
        }
        for (int i11 = 0; i11 < 4; i11++) {
            LightState lightState = listB.get(i11);
            if (lightState != null) {
                int iG = ae.a.g(deviceContextA, lightState);
                int iJ = Utils.J(lightState.getBrightness(), 0);
                c(Utils.J(lightState.getIndex(), -1), ae.a.a(iG, iJ / 100.0f), iJ);
            }
        }
    }

    public void b(tg.a aVar) {
        this.f17252e = aVar;
        e();
    }

    public void f(int i11) {
        this.f17253f.b();
        if (i11 == 0) {
            this.f17248a.setChecked(true);
        } else if (i11 == 1) {
            this.f17249b.setChecked(true);
        } else if (i11 == 2) {
            this.f17250c.setChecked(true);
        } else if (i11 == 3) {
            this.f17251d.setChecked(true);
        }
        d();
    }

    @Nullable
    public Integer getSelectedPresetIndex() {
        int iD = this.f17253f.d();
        if (iD == u7.i.preset_one) {
            return this.f17248a.getPresetsItemViewViewModel().c();
        }
        if (iD == u7.i.preset_two) {
            return this.f17249b.getPresetsItemViewViewModel().c();
        }
        if (iD == u7.i.preset_three) {
            return this.f17250c.getPresetsItemViewViewModel().c();
        }
        if (iD == u7.i.preset_four) {
            return this.f17251d.getPresetsItemViewViewModel().c();
        }
        return null;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f17248a = (PresetsItemView) findViewById(u7.i.preset_one);
        this.f17249b = (PresetsItemView) findViewById(u7.i.preset_two);
        this.f17250c = (PresetsItemView) findViewById(u7.i.preset_three);
        PresetsItemView presetsItemView = (PresetsItemView) findViewById(u7.i.preset_four);
        this.f17251d = presetsItemView;
        this.f17254g = Arrays.asList(this.f17248a, this.f17249b, this.f17250c, presetsItemView);
        c cVar = new c(this.f17248a, this.f17249b, this.f17250c, this.f17251d);
        this.f17253f = cVar;
        cVar.e(new a());
        this.f17248a.setChecked(true);
    }

    public PresetsPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PresetsPicker(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
