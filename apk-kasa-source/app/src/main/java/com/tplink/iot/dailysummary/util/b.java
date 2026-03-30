package com.tplink.iot.dailysummary.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.databinding.library.baseAdapters.BR;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.request.g;
import com.tplink.iot.dailysummary.model.SummaryClipItem;
import com.tplink.iot.dailysummary.network.bean.common.SummaryClip;
import com.tplink.kasa_android.R;
import eq.SummaryItem;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: ThumbnailLoadUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f24947a = new g().g0(R.drawable.bg_empty_small).n(R.drawable.bg_empty_small).j(h.f2867d);

    public static void a(ImageView imageView, SummaryClipItem summaryClipItem) {
        com.bumptech.glide.c.u(imageView.getContext()).u(c.a(summaryClipItem)).d(f24947a).f().I0(imageView);
    }

    public static void b(ImageView imageView, SummaryItem summaryItem) {
        com.bumptech.glide.c.u(imageView.getContext()).u(c.c(summaryItem)).d(f24947a).I0(imageView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Bitmap c(Context context, SummaryClip summaryClip) throws ExecutionException, InterruptedException {
        return (Bitmap) com.bumptech.glide.c.u(context).f().Q0(c.b(summaryClip)).j(h.f2867d).X0(BR.speedTagValue, 108).get();
    }
}
