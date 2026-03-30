package com.tplink.hellotp.features.devicesettings.camera.sirensettings.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.SirenDuration;
import com.tplink.hellotp.ui.CheckableContainerLayout;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.i;
import gh.b;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCSirenDurationChoiceView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CheckableContainerLayout f16758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CheckableContainerLayout f16759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CheckableContainerLayout f16760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private gh.a f16761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private gh.a f16762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private gh.a f16763f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f16764g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SirenDuration f16765i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i f16766k;

    class a implements i<CheckableContainerLayout> {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void v9(CheckableContainerLayout checkableContainerLayout, boolean z11) {
            KCSirenDurationChoiceView.this.d(KCSirenDurationChoiceView.this.f16764g.d());
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16768a;

        static {
            int[] iArr = new int[SirenDuration.values().length];
            f16768a = iArr;
            try {
                iArr[SirenDuration.LONGEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16768a[SirenDuration.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16768a[SirenDuration.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public KCSirenDurationChoiceView(Context context) {
        super(context);
        this.f16766k = new a();
    }

    private void c() {
        this.f16761d.a(new b.C0502b().o(getResources().getString(p.camera_cs200_setting_siren_5_minutes)).n());
        this.f16762e.a(new b.C0502b().o(getResources().getString(p.camera_kc200_setting_siren_2_minutes)).n());
        this.f16763f.a(new b.C0502b().o(getResources().getString(p.camera_kc200_setting_siren_30_seconds)).n());
        c cVar = new c(this.f16758a, this.f16759b, this.f16760c);
        this.f16764g = cVar;
        cVar.e(this.f16766k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i11) {
        if (i11 == u7.i.radio_longest) {
            f();
        } else if (i11 == u7.i.radio_long) {
            e();
        } else if (i11 == u7.i.radio_short) {
            g();
        }
    }

    private void e() {
        this.f16759b.setChecked(true);
        this.f16765i = SirenDuration.LONG;
    }

    private void f() {
        this.f16758a.setChecked(true);
        this.f16765i = SirenDuration.LONGEST;
    }

    private void g() {
        this.f16760c.setChecked(true);
        this.f16765i = SirenDuration.SHORT;
    }

    public SirenDuration getSelectedSirenDuration() {
        return this.f16765i;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        CheckableContainerLayout checkableContainerLayout = (CheckableContainerLayout) findViewById(u7.i.radio_longest);
        this.f16758a = checkableContainerLayout;
        this.f16761d = new gh.a(checkableContainerLayout);
        CheckableContainerLayout checkableContainerLayout2 = (CheckableContainerLayout) findViewById(u7.i.radio_long);
        this.f16759b = checkableContainerLayout2;
        this.f16762e = new gh.a(checkableContainerLayout2);
        CheckableContainerLayout checkableContainerLayout3 = (CheckableContainerLayout) findViewById(u7.i.radio_short);
        this.f16760c = checkableContainerLayout3;
        this.f16763f = new gh.a(checkableContainerLayout3);
        c();
    }

    public void setSelectedSirenDuration(SirenDuration sirenDuration) {
        if (sirenDuration == null) {
            return;
        }
        int i11 = b.f16768a[sirenDuration.ordinal()];
        if (i11 == 1) {
            f();
        } else if (i11 == 2) {
            e();
        } else {
            if (i11 != 3) {
                return;
            }
            g();
        }
    }

    public KCSirenDurationChoiceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16766k = new a();
    }

    public KCSirenDurationChoiceView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16766k = new a();
    }
}
