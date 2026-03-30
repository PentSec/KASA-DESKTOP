package com.tplink.iot.dailysummary.view.adapter;

import androidx.databinding.BindingAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.dailysummary.widget.SummaryTimeAxisLayout;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import eq.SummaryPlayerThumbnail;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Metadata;

/* JADX INFO: compiled from: TimeAxisBindingAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007J!\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\bH\u0007J,\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u001a\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0012j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\u0013H\u0007¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/dailysummary/view/adapter/t;", "", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisLayout;", "timeAxisLayout", "Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisLayout$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "e", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "d", "(Lcom/tplink/iot/dailysummary/widget/SummaryTimeAxisLayout;Ljava/lang/Long;)V", "Ljava/util/LinkedList;", "Leq/b;", "thumbnailList", "b", "currentTime", "c", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "splitPointList", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f25094a = new t();

    private t() {
    }

    @BindingAdapter({"summary_clip_split_point_list"})
    public static final void a(SummaryTimeAxisLayout timeAxisLayout, ArrayList<Long> arrayList) {
        kotlin.jvm.internal.j.h(timeAxisLayout, "timeAxisLayout");
        if (arrayList != null) {
            timeAxisLayout.setClipSplitPointList(arrayList);
        }
    }

    @BindingAdapter({"summary_thumbnail_list"})
    public static final void b(SummaryTimeAxisLayout timeAxisLayout, LinkedList<SummaryPlayerThumbnail> linkedList) {
        kotlin.jvm.internal.j.h(timeAxisLayout, "timeAxisLayout");
        if (linkedList != null) {
            timeAxisLayout.setThumbnailList(linkedList);
        }
    }

    @BindingAdapter({"player_currentTime"})
    public static final void c(SummaryTimeAxisLayout timeAxisLayout, long j11) {
        kotlin.jvm.internal.j.h(timeAxisLayout, "timeAxisLayout");
        timeAxisLayout.setPlayerCurrentTime(j11);
    }

    @BindingAdapter({"summary_duration"})
    public static final void d(SummaryTimeAxisLayout timeAxisLayout, Long duration) {
        kotlin.jvm.internal.j.h(timeAxisLayout, "timeAxisLayout");
        if (duration != null) {
            timeAxisLayout.setSummaryDuration(duration.longValue());
        }
    }

    @BindingAdapter({"time_changed_listener"})
    public static final void e(SummaryTimeAxisLayout timeAxisLayout, SummaryTimeAxisLayout.b bVar) {
        kotlin.jvm.internal.j.h(timeAxisLayout, "timeAxisLayout");
        timeAxisLayout.setOnTimeChangedListener(bVar);
    }
}
