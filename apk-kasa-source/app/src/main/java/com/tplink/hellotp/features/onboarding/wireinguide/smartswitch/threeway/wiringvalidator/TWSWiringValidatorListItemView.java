package com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.wiringvalidator;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class TWSWiringValidatorListItemView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f20077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f20078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f20079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageButton f20080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageButton f20081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f20082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ml.c f20083g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ml.b f20084i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View.OnClickListener f20085k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f20086o;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TWSWiringValidatorListItemView tWSWiringValidatorListItemView = TWSWiringValidatorListItemView.this;
            tWSWiringValidatorListItemView.h(TWSWiringValidatorListItemView.b(tWSWiringValidatorListItemView));
            if (TWSWiringValidatorListItemView.this.f20084i != null) {
                TWSWiringValidatorListItemView.this.f20084i.b();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TWSWiringValidatorListItemView tWSWiringValidatorListItemView = TWSWiringValidatorListItemView.this;
            tWSWiringValidatorListItemView.h(TWSWiringValidatorListItemView.a(tWSWiringValidatorListItemView));
            if (TWSWiringValidatorListItemView.this.f20084i != null) {
                TWSWiringValidatorListItemView.this.f20084i.a();
            }
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20089a;

        static {
            int[] iArr = new int[TWSWireColor.values().length];
            f20089a = iArr;
            try {
                iArr[TWSWireColor.BLACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20089a[TWSWireColor.RED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20089a[TWSWireColor.WHITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20089a[TWSWireColor.BROWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20089a[TWSWireColor.ORANGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20089a[TWSWireColor.PURPLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20089a[TWSWireColor.DARK_BLUE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20089a[TWSWireColor.LIGHT_BLUE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20089a[TWSWireColor.GREY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20089a[TWSWireColor.YELLOW.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20089a[TWSWireColor.GREEN_YELLOW.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20089a[TWSWireColor.GREEN.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f20089a[TWSWireColor.COPPER.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public TWSWiringValidatorListItemView(Context context) {
        super(context);
        this.f20085k = new a();
        this.f20086o = new b();
    }

    static /* synthetic */ int a(TWSWiringValidatorListItemView tWSWiringValidatorListItemView) {
        int i11 = tWSWiringValidatorListItemView.f20082f + 1;
        tWSWiringValidatorListItemView.f20082f = i11;
        return i11;
    }

    static /* synthetic */ int b(TWSWiringValidatorListItemView tWSWiringValidatorListItemView) {
        int i11 = tWSWiringValidatorListItemView.f20082f - 1;
        tWSWiringValidatorListItemView.f20082f = i11;
        return i11;
    }

    private int f(TWSWireColor tWSWireColor) {
        switch (c.f20089a[tWSWireColor.ordinal()]) {
            case 1:
                return p.color_black;
            case 2:
                return p.color_red;
            case 3:
                return p.color_white;
            case 4:
                return p.color_brown;
            case 5:
                return p.color_orange;
            case 6:
                return p.color_purple;
            case 7:
                return p.color_dark_blue;
            case 8:
                return p.color_light_blue;
            case 9:
                return p.color_grey;
            case 10:
                return p.color_yellow;
            case 11:
                return p.color_green_yellow;
            case 12:
                return p.color_green;
            case 13:
                return p.color_copper;
            default:
                return p.color_black;
        }
    }

    private int g(TWSWireColor tWSWireColor) {
        switch (c.f20089a[tWSWireColor.ordinal()]) {
            case 1:
                return h.pill_bg_black;
            case 2:
                return h.pill_bg_red;
            case 3:
                return h.pill_bg_white;
            case 4:
                return h.pill_bg_brown;
            case 5:
                return h.pill_bg_orange;
            case 6:
                return h.pill_bg_purple;
            case 7:
                return h.pill_bg_dark_blue;
            case 8:
                return h.pill_bg_light_blue;
            case 9:
                return h.pill_bg_grey;
            case 10:
                return h.pill_bg_yellow;
            case 11:
                return h.pill_bg_green_yellow;
            case 12:
                return h.pill_bg_green;
            case 13:
                return h.pill_bg_copper;
            default:
                return h.pill_bg_black;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i11) {
        this.f20078b.setText(String.valueOf(i11));
        this.f20083g.d(i11);
        this.f20080d.setEnabled(i11 > 0);
        this.f20081e.setEnabled(i11 < 99);
    }

    public void e(ml.c cVar) {
        this.f20077a.setImageResource(g(cVar.a()));
        int iB = cVar.b();
        this.f20082f = iB;
        this.f20078b.setText(String.valueOf(iB));
        this.f20079c.setText(f(cVar.a()));
        this.f20083g = cVar;
        this.f20080d.setOnClickListener(this.f20085k);
        this.f20080d.setEnabled(this.f20082f > 0);
        this.f20081e.setOnClickListener(this.f20086o);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20077a = (ImageView) findViewById(i.pill_background);
        this.f20078b = (TextView) findViewById(i.wire_count);
        this.f20079c = (TextView) findViewById(i.color_text);
        this.f20080d = (ImageButton) findViewById(i.subtract_button);
        this.f20081e = (ImageButton) findViewById(i.add_button);
    }

    public void setListItemDelegate(ml.b bVar) {
        this.f20084i = bVar;
    }

    public TWSWiringValidatorListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20085k = new a();
        this.f20086o = new b();
    }

    public TWSWiringValidatorListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f20085k = new a();
        this.f20086o = new b();
    }
}
