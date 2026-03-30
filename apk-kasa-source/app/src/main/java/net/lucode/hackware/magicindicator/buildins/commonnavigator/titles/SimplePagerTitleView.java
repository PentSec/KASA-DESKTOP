package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.widget.TextView;
import pg0.b;

/* JADX INFO: loaded from: classes8.dex */
public class SimplePagerTitleView extends TextView implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f83428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f83429b;

    public SimplePagerTitleView(Context context) {
        super(context, null);
        e(context);
    }

    private void e(Context context) {
        setGravity(17);
        int iA = og0.b.a(context, 10.0d);
        setPadding(iA, 0, iA, 0);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
    }

    public void b(int i11, int i12) {
        setTextColor(this.f83429b);
    }

    public void c(int i11, int i12) {
        setTextColor(this.f83428a);
    }

    @Override // pg0.b
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // pg0.b
    public int getContentLeft() {
        String string;
        Rect rect = new Rect();
        if (getText().toString().contains("\n")) {
            string = "";
            for (String str : getText().toString().split("\\n")) {
                if (str.length() > string.length()) {
                    string = str;
                }
            }
        } else {
            string = getText().toString();
        }
        getPaint().getTextBounds(string, 0, string.length(), rect);
        return (getLeft() + (getWidth() / 2)) - (rect.width() / 2);
    }

    @Override // pg0.b
    public int getContentRight() {
        String string;
        Rect rect = new Rect();
        if (getText().toString().contains("\n")) {
            string = "";
            for (String str : getText().toString().split("\\n")) {
                if (str.length() > string.length()) {
                    string = str;
                }
            }
        } else {
            string = getText().toString();
        }
        getPaint().getTextBounds(string, 0, string.length(), rect);
        return getLeft() + (getWidth() / 2) + (rect.width() / 2);
    }

    @Override // pg0.b
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public int getNormalColor() {
        return this.f83429b;
    }

    public int getSelectedColor() {
        return this.f83428a;
    }

    public void setNormalColor(int i11) {
        this.f83429b = i11;
    }

    public void setSelectedColor(int i11) {
        this.f83428a = i11;
    }

    public void a(int i11, int i12, float f11, boolean z11) {
    }

    public void d(int i11, int i12, float f11, boolean z11) {
    }
}
