package com.tplink.iot.Utils.extension;

import android.text.SpannableString;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.core.app.NotificationCompat;
import com.tplink.iot.kasahome.widget.PointKasaTextView;
import com.tplink.iot.widget.OrderTextView;
import com.tplink.libbaseui.base.widget.PointTextView;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewCompat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u001a\u001a\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006\u001a\u0018\u0010\f\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n\u001a\u0018\u0010\u000f\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u000e\u001a\u00020\r\u001a\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0001\u0010\u0010\u001a\u00020\n\u001a\u0018\u0010\u0014\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0013\u001a\u00020\u0012¨\u0006\u0015"}, d2 = {"Landroid/view/View;", "view", "", "text", "Lpf0/j;", "d", "Landroid/text/SpannableString;", "c", "Landroid/widget/SeekBar;", "seekBar", "", NotificationCompat.CATEGORY_PROGRESS, "b", "", "isVisible", "f", "resId", "a", "", "size", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class w {
    public static final void a(View view, @DrawableRes int i11) {
        if (view != null && (view instanceof ImageView)) {
            ((ImageView) view).setImageResource(i11);
        }
    }

    public static final void b(SeekBar seekBar, int i11) {
        if (seekBar == null) {
            return;
        }
        seekBar.setProgress(i11, true);
    }

    public static final void c(View view, SpannableString spannableString) {
        String str = spannableString != null ? spannableString : "";
        if (view instanceof TextView) {
            ((TextView) view).setText(spannableString);
            return;
        }
        if (view instanceof PointTextView) {
            ((PointTextView) view).setContent(str);
        } else if (view instanceof OrderTextView) {
            ((OrderTextView) view).setContent(str);
        } else if (view instanceof PointKasaTextView) {
            ((PointKasaTextView) view).setContent(str);
        }
    }

    public static final void d(View view, String str) {
        String str2 = str == null ? "" : str;
        if (view instanceof TextView) {
            ((TextView) view).setText(str);
            return;
        }
        if (view instanceof PointTextView) {
            ((PointTextView) view).setContent(str2);
        } else if (view instanceof OrderTextView) {
            ((OrderTextView) view).setContent(str2);
        } else if (view instanceof PointKasaTextView) {
            ((PointKasaTextView) view).setContent(str2);
        }
    }

    public static final void e(View view, float f11) {
        if (view == null) {
            return;
        }
        if (view instanceof PointTextView) {
            ((PointTextView) view).setPointTextSize(f11);
        } else if (view instanceof TextView) {
            ((TextView) view).setTextSize(0, f11);
        }
    }

    public static final void f(View view, boolean z11) {
        if (view == null) {
            return;
        }
        view.setVisibility(z11 ? 0 : 8);
    }
}
