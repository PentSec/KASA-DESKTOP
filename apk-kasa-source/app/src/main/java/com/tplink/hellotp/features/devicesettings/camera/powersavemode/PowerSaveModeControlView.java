package com.tplink.hellotp.features.devicesettings.camera.powersavemode;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import com.tplinkra.iot.devices.camera.impl.PowerSaveModeType;
import java.util.ArrayList;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class PowerSaveModeControlView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ListItemViewWithCheckBox f16540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListItemViewWithCheckBox f16541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ListItemViewWithCheckBox f16542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f16543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f16544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i f16545f;

    class a implements i<ListItemViewWithCheckBox> {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void v9(ListItemViewWithCheckBox listItemViewWithCheckBox, boolean z11) {
            int id2 = listItemViewWithCheckBox.getId();
            if (id2 == u7.i.power_save_mode_always) {
                PowerSaveModeControlView.this.setDescriptionText(PowerSaveModeType.ON);
            } else if (id2 == u7.i.power_save_mode_automatically) {
                PowerSaveModeControlView.this.setDescriptionText(PowerSaveModeType.AUTO);
            } else if (id2 == u7.i.power_save_mode_never) {
                PowerSaveModeControlView.this.setDescriptionText(PowerSaveModeType.OFF);
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16547a;

        static {
            int[] iArr = new int[PowerSaveModeType.values().length];
            f16547a = iArr;
            try {
                iArr[PowerSaveModeType.ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16547a[PowerSaveModeType.AUTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16547a[PowerSaveModeType.OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public PowerSaveModeControlView(Context context) {
        super(context);
        this.f16545f = new a();
    }

    private void b() {
        this.f16540a.a(d(PowerSaveModeType.ON));
        this.f16542c.a(d(PowerSaveModeType.AUTO));
        this.f16541b.a(d(PowerSaveModeType.OFF));
    }

    private int c(PowerSaveModeType powerSaveModeType) {
        int i11 = b.f16547a[powerSaveModeType.ordinal()];
        if (i11 == 1) {
            return p.power_save_mode_setting_always;
        }
        if (i11 == 2) {
            return p.power_save_mode_setting_automatically;
        }
        if (i11 != 3) {
            return -1;
        }
        return p.power_save_mode_setting_never;
    }

    private xn.b d(PowerSaveModeType powerSaveModeType) {
        int iC = c(powerSaveModeType);
        return new xn.a(iC != -1 ? getResources().getString(iC) : "", powerSaveModeType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDescriptionText(PowerSaveModeType powerSaveModeType) {
        int i11 = b.f16547a[powerSaveModeType.ordinal()];
        if (i11 == 1) {
            this.f16543d.setText(p.power_save_mode_always_description);
        } else if (i11 == 2) {
            this.f16543d.setText(p.power_save_mode_automatically_description);
        } else {
            if (i11 != 3) {
                return;
            }
            this.f16543d.setText(p.power_save_mode_never_description);
        }
    }

    @Nullable
    public PowerSaveModeType getPowerSaveModeType() {
        int iD = this.f16544e.d();
        if (iD == u7.i.power_save_mode_always) {
            return PowerSaveModeType.ON;
        }
        if (iD == u7.i.power_save_mode_automatically) {
            return PowerSaveModeType.AUTO;
        }
        if (iD == u7.i.power_save_mode_never) {
            return PowerSaveModeType.OFF;
        }
        return null;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f16540a = (ListItemViewWithCheckBox) findViewById(u7.i.power_save_mode_always);
        this.f16542c = (ListItemViewWithCheckBox) findViewById(u7.i.power_save_mode_automatically);
        this.f16541b = (ListItemViewWithCheckBox) findViewById(u7.i.power_save_mode_never);
        this.f16543d = (TextView) findViewById(u7.i.description_text);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f16540a);
        arrayList.add(this.f16542c);
        arrayList.add(this.f16541b);
        b();
        c cVar = new c((View[]) arrayList.toArray(new View[0]));
        this.f16544e = cVar;
        cVar.e(this.f16545f);
    }

    public void setPowerSaveModeType(PowerSaveModeType powerSaveModeType) {
        if (powerSaveModeType == null) {
            return;
        }
        int i11 = b.f16547a[powerSaveModeType.ordinal()];
        if (i11 == 1) {
            this.f16544e.g(this.f16540a);
        } else if (i11 == 2) {
            this.f16544e.g(this.f16542c);
        } else {
            if (i11 != 3) {
                return;
            }
            this.f16544e.g(this.f16541b);
        }
    }

    public PowerSaveModeControlView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16545f = new a();
    }

    public PowerSaveModeControlView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16545f = new a();
    }
}
