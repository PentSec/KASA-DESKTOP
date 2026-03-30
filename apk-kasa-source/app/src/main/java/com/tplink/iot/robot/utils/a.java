package com.tplink.iot.robot.utils;

import android.content.Context;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import kotlin.Metadata;
import pf0.j;

/* JADX INFO: compiled from: RobotBindingAdapterUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0006"}, d2 = {"Landroid/widget/TextView;", "textView", "Lcu/e;", "data", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    @BindingAdapter({"robot_map_timestamp"})
    public static final void a(TextView textView, cu.e data) {
        j jVar;
        kotlin.jvm.internal.j.h(textView, "textView");
        kotlin.jvm.internal.j.h(data, "data");
        Context context = textView.getContext();
        kotlin.jvm.internal.j.g(context, "textView.context");
        String strF = data.f(context);
        if (strF != null) {
            textView.setText(strF);
            textView.setVisibility(0);
            jVar = j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            textView.setVisibility(8);
        }
    }
}
