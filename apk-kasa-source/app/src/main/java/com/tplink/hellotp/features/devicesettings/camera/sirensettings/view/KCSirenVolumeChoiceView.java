package com.tplink.hellotp.features.devicesettings.camera.sirensettings.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.AlertSoundVolume;
import com.tplink.hellotp.ui.CheckableContainerLayout;
import com.tplink.hellotp.ui.i;
import gh.b;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCSirenVolumeChoiceView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CheckableContainerLayout f16769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CheckableContainerLayout f16770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CheckableContainerLayout f16771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private gh.a f16772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private gh.a f16773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private gh.a f16774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplink.hellotp.ui.c f16775g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AlertSoundVolume.Setting f16776i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f16777k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i f16778o;

    class a implements i<CheckableContainerLayout> {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void v9(CheckableContainerLayout checkableContainerLayout, boolean z11) {
            KCSirenVolumeChoiceView.this.d(KCSirenVolumeChoiceView.this.f16775g.d());
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16780a;

        static {
            int[] iArr = new int[AlertSoundVolume.Setting.values().length];
            f16780a = iArr;
            try {
                iArr[AlertSoundVolume.Setting.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16780a[AlertSoundVolume.Setting.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16780a[AlertSoundVolume.Setting.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface c {
        void G7(AlertSoundVolume.Setting setting);
    }

    public KCSirenVolumeChoiceView(Context context) {
        super(context);
        this.f16778o = new a();
    }

    private void c() {
        this.f16772d.a(new b.C0502b().o(getResources().getString(p.camera_kc200_setting_siren_high)).n());
        this.f16773e.a(new b.C0502b().o(getResources().getString(p.camera_kc200_setting_siren_medium)).n());
        this.f16774f.a(new b.C0502b().o(getResources().getString(p.camera_kc200_setting_siren_low)).n());
        com.tplink.hellotp.ui.c cVar = new com.tplink.hellotp.ui.c(this.f16769a, this.f16770b, this.f16771c);
        this.f16775g = cVar;
        cVar.e(this.f16778o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i11) {
        if (i11 == u7.i.radio_high) {
            setHighChecked(false);
        } else if (i11 == u7.i.radio_medium) {
            setMediumChecked(false);
        } else if (i11 == u7.i.radio_low) {
            setLowChecked(false);
        }
    }

    private void setHighChecked(boolean z11) {
        this.f16769a.setChecked(true);
        AlertSoundVolume.Setting setting = this.f16776i;
        AlertSoundVolume.Setting setting2 = AlertSoundVolume.Setting.HIGH;
        if (setting != setting2) {
            this.f16776i = setting2;
            c cVar = this.f16777k;
            if (cVar == null || z11) {
                return;
            }
            cVar.G7(setting2);
        }
    }

    private void setLowChecked(boolean z11) {
        this.f16771c.setChecked(true);
        AlertSoundVolume.Setting setting = this.f16776i;
        AlertSoundVolume.Setting setting2 = AlertSoundVolume.Setting.LOW;
        if (setting != setting2) {
            this.f16776i = setting2;
            c cVar = this.f16777k;
            if (cVar == null || z11) {
                return;
            }
            cVar.G7(setting2);
        }
    }

    private void setMediumChecked(boolean z11) {
        this.f16770b.setChecked(true);
        AlertSoundVolume.Setting setting = this.f16776i;
        AlertSoundVolume.Setting setting2 = AlertSoundVolume.Setting.MEDIUM;
        if (setting != setting2) {
            this.f16776i = setting2;
            c cVar = this.f16777k;
            if (cVar == null || z11) {
                return;
            }
            cVar.G7(setting2);
        }
    }

    public AlertSoundVolume.Setting getSelectedSirenVolume() {
        return this.f16776i;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        CheckableContainerLayout checkableContainerLayout = (CheckableContainerLayout) findViewById(u7.i.radio_high);
        this.f16769a = checkableContainerLayout;
        this.f16772d = new gh.a(checkableContainerLayout);
        CheckableContainerLayout checkableContainerLayout2 = (CheckableContainerLayout) findViewById(u7.i.radio_medium);
        this.f16770b = checkableContainerLayout2;
        this.f16773e = new gh.a(checkableContainerLayout2);
        CheckableContainerLayout checkableContainerLayout3 = (CheckableContainerLayout) findViewById(u7.i.radio_low);
        this.f16771c = checkableContainerLayout3;
        this.f16774f = new gh.a(checkableContainerLayout3);
        c();
    }

    public void setOnVolumeChangedListener(c cVar) {
        this.f16777k = cVar;
    }

    public void setSelectedSirenVolume(AlertSoundVolume.Setting setting) {
        if (setting == null) {
            return;
        }
        int i11 = b.f16780a[setting.ordinal()];
        if (i11 == 1) {
            setHighChecked(true);
        } else if (i11 == 2) {
            setMediumChecked(true);
        } else {
            if (i11 != 3) {
                return;
            }
            setLowChecked(true);
        }
    }

    public KCSirenVolumeChoiceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16778o = new a();
    }

    public KCSirenVolumeChoiceView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16778o = new a();
    }
}
