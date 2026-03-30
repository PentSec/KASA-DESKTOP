package com.tplink.hellotp.ui.dimmerslidingbar;

import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.utils.h0;
import com.tplinkra.common.utils.Utils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DimmerSlidingBar extends RelativeLayout {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f22522w = "DimmerSlidingBar";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f22523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ClipDrawable f22524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ClipDrawable f22525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ClipDrawable f22526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ClipDrawable f22527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ClipDrawable f22528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f22529g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f22530i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<DimmerMinThresholdSetting> f22531k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DimmerMinThresholdSetting f22532o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22533p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22534q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f22535r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f22536s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View.OnClickListener f22537v;

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            float height = view.getHeight();
            float y11 = (height - motionEvent.getY()) / height;
            if (motionEvent.getAction() == 1) {
                h0.a(DimmerSlidingBar.this.getContext(), 200L);
                DimmerSlidingBar.this.setUIWithValue(y11, true, true);
            } else {
                DimmerSlidingBar.this.setUIWithValue(y11, true, false);
            }
            return true;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DimmerSlidingBar.this.f22532o != null && DimmerSlidingBar.this.f22532o.getValue().intValue() + DimmerSlidingBar.this.f22532o.getIncrement().intValue() <= DimmerSlidingBar.this.f22534q) {
                h0.a(DimmerSlidingBar.this.getContext(), 200L);
                DimmerSlidingBar dimmerSlidingBar = DimmerSlidingBar.this;
                dimmerSlidingBar.setUIWithValue(dimmerSlidingBar.f22532o.getValue().intValue() + DimmerSlidingBar.this.f22532o.getIncrement().intValue());
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DimmerSlidingBar.this.f22532o != null && DimmerSlidingBar.this.f22532o.getValue().intValue() - DimmerSlidingBar.this.f22532o.getDecrement().intValue() >= DimmerSlidingBar.this.f22533p) {
                h0.a(DimmerSlidingBar.this.getContext(), 200L);
                DimmerSlidingBar dimmerSlidingBar = DimmerSlidingBar.this;
                dimmerSlidingBar.setUIWithValue(dimmerSlidingBar.f22532o.getValue().intValue() - DimmerSlidingBar.this.f22532o.getDecrement().intValue());
            }
        }
    }

    public interface d {
        void b(int i11);

        void c(int i11);

        void d(int i11);
    }

    public DimmerSlidingBar(Context context) {
        super(context);
        this.f22533p = 0;
        this.f22534q = 51;
        this.f22535r = "dimmer_calibration_value.json";
        this.f22536s = new b();
        this.f22537v = new c();
    }

    private int d(int i11) {
        return (i11 * 10000) / 100;
    }

    private DimmerMinThresholdSetting e(float f11) {
        int iRound = Math.round(f11 / (1.0f / (this.f22531k.size() - 1)));
        if (iRound <= 0) {
            iRound = 0;
        } else if (iRound > this.f22531k.size() - 1) {
            iRound = this.f22531k.size() - 1;
        }
        return this.f22531k.get(iRound);
    }

    private DimmerMinThresholdSetting f(int i11) {
        DimmerMinThresholdSetting next;
        Iterator<DimmerMinThresholdSetting> it = this.f22531k.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (i11 <= next.getValue().intValue()) {
                break;
            }
        }
        return next == null ? this.f22531k.get(0) : next;
    }

    private void g() {
        DimmerMinThresholdSetting[] dimmerMinThresholdSettingArr;
        String strH = h();
        if (TextUtils.isEmpty(strH) || (dimmerMinThresholdSettingArr = (DimmerMinThresholdSetting[]) Utils.C(strH, DimmerMinThresholdSetting[].class)) == null) {
            return;
        }
        List<DimmerMinThresholdSetting> listAsList = Arrays.asList(dimmerMinThresholdSettingArr);
        this.f22531k = listAsList;
        if (listAsList.isEmpty()) {
            return;
        }
        this.f22532o = this.f22531k.get(0);
    }

    private int getClipValue() {
        return ((this.f22532o.getLevel().intValue() - 1) * 10000) / (this.f22531k.size() - 1);
    }

    private String h() {
        try {
            InputStream inputStreamOpen = getResources().getAssets().open(this.f22535r);
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            return new String(bArr, "UTF-8");
        } catch (IOException e11) {
            r.c(DimmerSlidingBar.class.getSimpleName(), e11.getMessage(), e11);
            return null;
        }
    }

    private void i() {
        this.f22527e.setLevel(d(50));
        this.f22528f.setLevel(d(50));
    }

    private void j() {
        this.f22525c.setLevel(d(50));
        this.f22526d.setLevel(d(50));
    }

    private void k() {
        this.f22527e.setLevel(d(0));
        this.f22528f.setLevel(d(100));
    }

    private void l() {
        this.f22527e.setLevel(d(100));
        this.f22528f.setLevel(d(0));
    }

    private void m() {
        this.f22525c.setLevel(d(0));
        this.f22526d.setLevel(d(100));
    }

    private void n() {
        this.f22525c.setLevel(d(100));
        this.f22526d.setLevel(d(0));
    }

    private void o() {
        int level = getLevel();
        if (level < 4) {
            if (level == 1) {
                n();
                l();
            }
            if (level == 2) {
                n();
                l();
            }
            if (level == 3) {
                n();
                i();
                return;
            }
            return;
        }
        if (level < this.f22531k.size() - 2) {
            n();
            k();
        } else if (level == this.f22531k.size() - 2) {
            j();
            k();
        } else {
            m();
            k();
        }
    }

    public int getLevel() {
        DimmerMinThresholdSetting dimmerMinThresholdSetting = this.f22532o;
        if (dimmerMinThresholdSetting == null) {
            return 1;
        }
        return dimmerMinThresholdSetting.getLevel().intValue();
    }

    public int getValue() {
        DimmerMinThresholdSetting dimmerMinThresholdSetting = this.f22532o;
        if (dimmerMinThresholdSetting == null) {
            return 0;
        }
        return dimmerMinThresholdSetting.getValue().intValue();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        g();
        ImageView imageView = (ImageView) findViewById(i.dimmer_sliding_bar);
        imageView.setOnTouchListener(new a());
        this.f22524b = (ClipDrawable) imageView.getDrawable();
        this.f22525c = (ClipDrawable) ((ImageView) findViewById(i.increase_value_button_light)).getDrawable();
        this.f22526d = (ClipDrawable) ((ImageView) findViewById(i.increase_value_button_dark)).getDrawable();
        this.f22527e = (ClipDrawable) ((ImageView) findViewById(i.decrease_value_button_light)).getDrawable();
        this.f22528f = (ClipDrawable) ((ImageView) findViewById(i.decrease_value_button_dark)).getDrawable();
        n();
        l();
        View viewFindViewById = findViewById(i.increase_btn);
        this.f22529g = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f22536s);
        View viewFindViewById2 = findViewById(i.decrease_btn);
        this.f22530i = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f22537v);
    }

    public void setDimmerSlidingBarListener(d dVar) {
        this.f22523a = dVar;
    }

    public void setForMaxThreshold() {
        this.f22533p = 80;
        this.f22534q = 100;
        this.f22535r = "dimmer_calibration_value_for_max_threshold.json";
        g();
    }

    public void setUIWithValue(int i11) {
        setUIWithValue(i11, true);
    }

    public void setUIWithValue(int i11, boolean z11) {
        d dVar;
        r.a(f22522w, "setUIWithValue: " + i11);
        DimmerMinThresholdSetting dimmerMinThresholdSettingF = f(i11);
        this.f22532o = dimmerMinThresholdSettingF;
        int iIntValue = dimmerMinThresholdSettingF.getValue().intValue();
        this.f22524b.setLevel(getClipValue());
        o();
        if (z11 && (dVar = this.f22523a) != null) {
            dVar.c(iIntValue);
        }
        if (this.f22523a != null) {
            this.f22523a.d((int) (((this.f22532o.getLevel().intValue() - 1) / (this.f22531k.size() - 1)) * getHeight()));
        }
    }

    public DimmerSlidingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22533p = 0;
        this.f22534q = 51;
        this.f22535r = "dimmer_calibration_value.json";
        this.f22536s = new b();
        this.f22537v = new c();
    }

    public void setUIWithValue(float f11, boolean z11, boolean z12) {
        d dVar;
        DimmerMinThresholdSetting dimmerMinThresholdSettingE = e(f11);
        this.f22532o = dimmerMinThresholdSettingE;
        int iIntValue = dimmerMinThresholdSettingE.getValue().intValue();
        this.f22524b.setLevel(getClipValue());
        o();
        if (z11 && (dVar = this.f22523a) != null) {
            if (z12) {
                dVar.c(iIntValue);
            } else {
                dVar.b(iIntValue);
            }
        }
        if (this.f22523a != null) {
            this.f22523a.d((int) (((this.f22532o.getLevel().intValue() - 1) / (this.f22531k.size() - 1)) * getHeight()));
        }
    }

    public DimmerSlidingBar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22533p = 0;
        this.f22534q = 51;
        this.f22535r = "dimmer_calibration_value.json";
        this.f22536s = new b();
        this.f22537v = new c();
    }
}
