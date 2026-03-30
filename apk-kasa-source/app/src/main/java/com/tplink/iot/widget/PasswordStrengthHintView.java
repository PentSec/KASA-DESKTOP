package com.tplink.iot.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class PasswordStrengthHintView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f62680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f62681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f62682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f62683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f62684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f62685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f62686g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f62687i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f62688k;

    public PasswordStrengthHintView(Context context) {
        this(context, null);
    }

    private int a(int i11) {
        return getContext().getResources().getColor(i11);
    }

    private int b(String str) {
        if (str != null && str.length() != 0) {
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < str.length(); i15++) {
                char cCharAt = str.charAt(i15);
                if ('0' <= cCharAt && cCharAt <= '9') {
                    i13++;
                } else if ('a' <= cCharAt && cCharAt <= 'z') {
                    i11++;
                } else if ('A' > cCharAt || cCharAt > 'Z') {
                    i14++;
                } else {
                    i12++;
                }
            }
            int i16 = 25;
            int i17 = str.length() <= 4 ? 5 : str.length() <= 7 ? 10 : 25;
            int i18 = i11 + i12;
            int i19 = 20;
            int i21 = i18 == 0 ? 0 : (i11 == 0 || i12 == 0) ? 10 : 20;
            if (i13 == 0) {
                i19 = 0;
            } else if (1 == i13) {
                i19 = 10;
            }
            if (i14 == 0) {
                i16 = 0;
            } else if (1 == i14) {
                i16 = 10;
            }
            int i22 = i17 + i21 + i19 + i16 + ((i12 == 0 || i11 == 0 || i13 == 0 || i14 == 0) ? (i18 == 0 || i13 == 0 || i14 == 0) ? (i18 == 0 || i13 == 0) ? 0 : 2 : 3 : 5);
            if (i22 >= 80) {
                return 1;
            }
            if (i22 >= 50) {
                return 0;
            }
        }
        return -1;
    }

    public void setPasswordStrength(String str) {
        int iB = b(str);
        if (iB == 1) {
            this.f62683d.setBackgroundColor(a(R.color.common_iot_green));
            this.f62684e.setBackgroundColor(a(R.color.common_iot_green));
            this.f62685f.setBackgroundColor(a(R.color.common_iot_green));
            this.f62686g.setVisibility(8);
            this.f62687i.setVisibility(8);
            this.f62688k.setVisibility(0);
            return;
        }
        if (iB == 0) {
            this.f62683d.setBackgroundColor(a(R.color.common_iot_orange));
            this.f62684e.setBackgroundColor(a(R.color.common_iot_orange));
            this.f62685f.setBackgroundColor(a(R.color.common_iot_divider));
            this.f62686g.setVisibility(8);
            this.f62687i.setVisibility(0);
            this.f62688k.setVisibility(8);
            return;
        }
        this.f62683d.setBackgroundColor(a(R.color.common_iot_red));
        this.f62684e.setBackgroundColor(a(R.color.common_iot_divider));
        this.f62685f.setBackgroundColor(a(R.color.common_iot_divider));
        this.f62686g.setVisibility(0);
        this.f62687i.setVisibility(8);
        this.f62688k.setVisibility(8);
    }

    public PasswordStrengthHintView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PasswordStrengthHintView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f62680a = -1;
        this.f62681b = 0;
        this.f62682c = 1;
        LayoutInflater.from(context).inflate(R.layout.view_password_strength_hint_layout, (ViewGroup) this, true);
        this.f62683d = findViewById(R.id.line1);
        this.f62684e = findViewById(R.id.line2);
        this.f62685f = findViewById(R.id.line3);
        this.f62686g = (TextView) findViewById(R.id.tv_strength_weak);
        this.f62687i = (TextView) findViewById(R.id.tv_strength_medium);
        this.f62688k = (TextView) findViewById(R.id.tv_strength_strong);
    }
}
