package com.tplink.iot.dailysummary.view.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import com.tplink.kasa_android.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextBindingAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0004H\u0007J\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0004H\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/dailysummary/view/adapter/s;", "", "Landroid/widget/TextView;", "view", "", "stringId", "Lpf0/j;", "d", "(Landroid/widget/TextView;Ljava/lang/Integer;)V", "", "date", "b", "momentsNum", "c", "itemNum", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f25093a = new s();

    private s() {
    }

    @BindingAdapter({"summary_select_num_string"})
    public static final void a(TextView view, int i11) {
        kotlin.jvm.internal.j.h(view, "view");
        try {
            if (i11 > 1) {
                String string = view.getContext().getString(R.string.memory_filter_selects);
                kotlin.jvm.internal.j.g(string, "view.context.getString(R…ng.memory_filter_selects)");
                view.setText(kotlin.text.t.y(string, "%s", String.valueOf(i11), false, 4, null));
            } else if (i11 == 1) {
                String string2 = view.getContext().getString(R.string.memory_filter_select);
                kotlin.jvm.internal.j.g(string2, "view.context.getString(R…ing.memory_filter_select)");
                view.setText(kotlin.text.t.y(string2, "%s", String.valueOf(i11), false, 4, null));
            } else {
                view.setText(R.string.daily_summary_select_item_none);
            }
        } catch (Exception unused) {
        }
    }

    @BindingAdapter({"summary_date_string"})
    public static final void b(TextView view, String str) {
        kotlin.jvm.internal.j.h(view, "view");
        if (str != null) {
            try {
                Context context = view.getContext();
                kotlin.jvm.internal.j.g(context, "view.context");
                view.setText(com.tplink.iot.dailysummary.util.a.b(context, str));
            } catch (Exception unused) {
            }
        }
    }

    @BindingAdapter({"summary_moments_num_string"})
    public static final void c(TextView view, int i11) {
        kotlin.jvm.internal.j.h(view, "view");
        try {
            if (i11 > 1) {
                String string = view.getContext().getString(R.string.daily_summary_moments);
                kotlin.jvm.internal.j.g(string, "view.context.getString(R…ng.daily_summary_moments)");
                view.setText(kotlin.text.t.y(string, "%s", String.valueOf(i11), false, 4, null));
            } else if (i11 == 1) {
                String string2 = view.getContext().getString(R.string.daily_summary_moment);
                kotlin.jvm.internal.j.g(string2, "view.context.getString(R…ing.daily_summary_moment)");
                view.setText(kotlin.text.t.y(string2, "%s", String.valueOf(i11), false, 4, null));
            } else {
                view.setText(R.string.daily_summary_status_none_info);
            }
        } catch (Exception unused) {
        }
    }

    @BindingAdapter({"text_string_id"})
    public static final void d(TextView view, Integer stringId) {
        pf0.j jVar;
        kotlin.jvm.internal.j.h(view, "view");
        if (stringId != null) {
            try {
                view.setText(stringId.intValue());
                jVar = pf0.j.f86523a;
            } catch (Exception unused) {
                return;
            }
        } else {
            jVar = null;
        }
        if (jVar == null) {
            view.setText("");
        }
    }
}
