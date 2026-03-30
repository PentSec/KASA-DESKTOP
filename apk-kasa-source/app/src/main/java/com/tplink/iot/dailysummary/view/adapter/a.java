package com.tplink.iot.dailysummary.view.adapter;

import android.widget.ImageView;
import androidx.databinding.BindingAdapter;
import com.tplink.iot.dailysummary.model.SummaryClipItem;
import eq.SummaryItem;
import kotlin.Metadata;

/* JADX INFO: compiled from: ImageBindingAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\r"}, d2 = {"Lcom/tplink/iot/dailysummary/view/adapter/a;", "", "Landroid/widget/ImageView;", "view", "Leq/a;", "summaryItem", "Lpf0/j;", "b", "Lcom/tplink/iot/dailysummary/model/SummaryClipItem;", "clipItem", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f25062a = new a();

    private a() {
    }

    @BindingAdapter({"summary_clip"})
    public static final void a(ImageView view, SummaryClipItem summaryClipItem) {
        kotlin.jvm.internal.j.h(view, "view");
        if (summaryClipItem != null) {
            com.tplink.iot.dailysummary.util.b.a(view, summaryClipItem);
        }
    }

    @BindingAdapter({"summary"})
    public static final void b(ImageView view, SummaryItem summaryItem) {
        kotlin.jvm.internal.j.h(view, "view");
        if (summaryItem == null || summaryItem.getThumbnail() == null) {
            return;
        }
        com.tplink.iot.dailysummary.util.b.b(view, summaryItem);
    }
}
