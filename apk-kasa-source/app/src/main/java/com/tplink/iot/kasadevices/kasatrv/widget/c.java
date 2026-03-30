package com.tplink.iot.kasadevices.kasatrv.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ShowDescPopupWindow.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/widget/c;", "Landroid/widget/PopupWindow;", "", "text", "Lpf0/j;", "a", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "tvShowDesc", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends PopupWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TextView tvShowDesc;

    public c(Context context) {
        super(context);
        setBackgroundDrawable(null);
        setOutsideTouchable(false);
        setFocusable(true);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.show_desc_popup_layout, (ViewGroup) null, false);
        j.g(viewInflate, "from(context).inflate(\n …    null, false\n        )");
        this.tvShowDesc = (TextView) viewInflate.findViewById(R.id.tv_show_desc);
        setContentView(viewInflate);
    }

    public final void a(String str) {
        TextView textView = this.tvShowDesc;
        if (textView == null) {
            return;
        }
        textView.setText(str);
    }
}
