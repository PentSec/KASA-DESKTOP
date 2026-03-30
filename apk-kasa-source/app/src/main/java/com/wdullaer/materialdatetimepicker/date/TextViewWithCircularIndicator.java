package com.wdullaer.materialdatetimepicker.date;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import te0.b;

/* JADX INFO: loaded from: classes7.dex */
public class TextViewWithCircularIndicator extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Paint f73883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f73885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f73886d;

    public TextViewWithCircularIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f73883a = new Paint();
        this.f73884b = ContextCompat.getColor(context, te0.a.mdtp_accent_color);
        this.f73885c = context.getResources().getString(b.mdtp_item_is_selected);
        b();
    }

    private ColorStateList a(int i11, boolean z11) {
        int[][] iArr = {new int[]{R.attr.state_pressed}, new int[]{R.attr.state_selected}, new int[0]};
        int[] iArr2 = new int[3];
        iArr2[0] = i11;
        iArr2[1] = -1;
        iArr2[2] = z11 ? -1 : ViewCompat.MEASURED_STATE_MASK;
        return new ColorStateList(iArr, iArr2);
    }

    private void b() {
        this.f73883a.setFakeBoldText(true);
        this.f73883a.setAntiAlias(true);
        this.f73883a.setColor(this.f73884b);
        this.f73883a.setTextAlign(Paint.Align.CENTER);
        this.f73883a.setStyle(Paint.Style.FILL);
        this.f73883a.setAlpha(255);
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        CharSequence text = getText();
        return this.f73886d ? String.format(this.f73885c, text) : text;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        if (this.f73886d) {
            int width = getWidth();
            int height = getHeight();
            canvas.drawCircle(width / 2, height / 2, Math.min(width, height) / 2, this.f73883a);
        }
        setSelected(this.f73886d);
        super.onDraw(canvas);
    }

    public void setAccentColor(int i11, boolean z11) {
        this.f73884b = i11;
        this.f73883a.setColor(i11);
        setTextColor(a(i11, z11));
    }
}
