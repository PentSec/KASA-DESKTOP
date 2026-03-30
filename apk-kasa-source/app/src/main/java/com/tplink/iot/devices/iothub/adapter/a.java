package com.tplink.iot.devices.iothub.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.BindingAdapter;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AlarmBindingAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¨\u0006\r"}, d2 = {"Landroid/widget/TextView;", "textView", "", NotificationCompat.CATEGORY_PROGRESS, "Lpf0/j;", "b", "(Landroid/widget/TextView;Ljava/lang/Integer;)V", "c", "Landroid/view/View;", "view", "", "invisible", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    @BindingAdapter({"invisible"})
    public static final void a(View view, boolean z11) {
        j.h(view, "view");
        view.setVisibility(z11 ? 4 : 0);
    }

    @BindingAdapter({"volumeHintColor"})
    public static final void b(TextView textView, Integer num) {
        j.h(textView, "textView");
        int i11 = Integer.parseInt(textView.getTag().toString());
        if (num != null && i11 == num.intValue()) {
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.common_iot_dark_black));
        } else {
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.common_iot_light_gray));
        }
    }

    @BindingAdapter({"volumeHintColorKasa"})
    public static final void c(TextView textView, Integer num) {
        j.h(textView, "textView");
        int i11 = Integer.parseInt(textView.getTag().toString());
        if (num != null && i11 == num.intValue()) {
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.common_iot_main_blue));
        } else {
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.color_7C7C7C));
        }
    }
}
