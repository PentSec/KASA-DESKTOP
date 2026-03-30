package com.tplink.iot.Utils;

import android.widget.ImageView;
import androidx.annotation.ColorRes;
import com.tplink.kasa_android.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: TapoKasaUiCompatUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\b\u0010\u0004\u001a\u00020\u0003H\u0007¨\u0006\u0005"}, d2 = {"Landroid/widget/ImageView;", "Lpf0/j;", "b", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class g1 {
    @ColorRes
    public static final int a() {
        return com.tplink.libbaseui.base.core.m.i() ? R.color.common_iot_main_blue : R.color.common_iot_purple;
    }

    public static final void b(ImageView imageView) {
        kotlin.jvm.internal.j.h(imageView, "<this>");
        imageView.setImageResource(com.tplink.libbaseui.base.core.m.i() ? R.drawable.ic_green_check : R.drawable.ic_blue_check);
    }
}
