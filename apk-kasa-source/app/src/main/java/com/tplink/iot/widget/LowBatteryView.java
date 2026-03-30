package com.tplink.iot.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.w0;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplinkra.iot.devices.DeviceRegistry;
import hq.LowBatteryStatus;

/* JADX INFO: loaded from: classes6.dex */
public class LowBatteryView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f62667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f62668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f62669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f62670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f62671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f62672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f62673g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f62674i;

    public interface a {
        void a();
    }

    public LowBatteryView(Context context) {
        this(context, null);
    }

    private boolean b(@NonNull String str) {
        return str.startsWith("S210") || str.startsWith("S220") || str.startsWith("T300") || str.startsWith("T315") || str.startsWith("E100") || str.startsWith(DeviceRegistry.Energy.KE100) || str.startsWith(DeviceRegistry.Energy.KE110);
    }

    private boolean c(@NonNull String str) {
        return str.startsWith("T110") || str.startsWith("T100") || str.startsWith("T310") || str.startsWith("S200B") || str.startsWith("S200D");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        a aVar = this.f62674i;
        if (aVar != null) {
            aVar.a();
        }
    }

    private void f(LowBatteryStatus lowBatteryStatus) {
        h(lowBatteryStatus.a());
        int i11 = lowBatteryStatus.getIsLow() ? 2131231901 : 2131231900;
        if (m.i()) {
            i11 = lowBatteryStatus.getIsLow() ? R.drawable.ic_very_low_battery_kasaui : R.drawable.ic_low_battery_icon_kasaui;
        }
        this.f62670d.setCompoundDrawablesRelativeWithIntrinsicBounds(i11, 0, 0, 0);
        this.f62671e.setVisibility(lowBatteryStatus.getIsLow() ? 0 : 8);
    }

    private void g(LowBatteryStatus lowBatteryStatus) {
        h(lowBatteryStatus.a());
        this.f62670d.setCompoundDrawablesRelativeWithIntrinsicBounds(m.i() ? R.drawable.ic_low_battery_icon_kasaui : 2131231900, 0, 0, 0);
        this.f62671e.setVisibility(8);
    }

    private void h(boolean z11) {
        setVisibility(z11 ? 0 : 8);
    }

    public void e(LowBatteryStatus lowBatteryStatus) {
        int i11 = this.f62673g;
        if (i11 == 0) {
            f(lowBatteryStatus);
        } else if (i11 == 1) {
            g(lowBatteryStatus);
        } else {
            if (i11 != 2) {
                return;
            }
            setVisibility(8);
        }
    }

    public void setCallback(a aVar) {
        this.f62674i = aVar;
    }

    public void setLowBatteryModeByDeviceModel(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            this.f62673g = 2;
        } else if (b(str)) {
            this.f62673g = 0;
        } else if (c(str)) {
            this.f62673g = 1;
        }
    }

    public LowBatteryView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LowBatteryView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f62667a = 0;
        this.f62668b = 1;
        this.f62669c = 2;
        this.f62673g = 2;
        View viewInflate = View.inflate(context, m.i() ? R.layout.layout_lower_battery_view_kasaui : R.layout.layout_low_battery_view, this);
        this.f62670d = (TextView) viewInflate.findViewById(R.id.tv_low_battery);
        this.f62671e = (TextView) viewInflate.findViewById(R.id.tv_remind_replace_battery);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_replace_battery_hint);
        this.f62672f = textView;
        w0.o(textView, context.getString(R.string.switch_how_to_replace_battery), ContextCompat.getColor(context, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.widget.f
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f63323a.d();
            }
        });
    }
}
