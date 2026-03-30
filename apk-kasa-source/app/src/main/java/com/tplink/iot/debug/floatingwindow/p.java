package com.tplink.iot.debug.floatingwindow;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.tplink.iot.debug.floatingwindow.DebugInfoItemManager;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;

/* JADX INFO: compiled from: DebugItemModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u0006\u001a\u00020\u00052\u0016\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00030\u0002\"\u0004\u0018\u00010\u0003H\u0017¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/p;", "Lcom/tplink/iot/debug/floatingwindow/h;", "", "", "data", "Lpf0/j;", "e", "([Ljava/lang/Object;)V", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "mTextView", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "mMainHandler", "Landroid/view/View;", "a", "()Landroid/view/View;", "infoContentView", "Landroid/content/Context;", "context", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class p extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextView mTextView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Handler mMainHandler;

    public /* synthetic */ p(Context context, String str, int i11, kotlin.jvm.internal.f fVar) {
        this(context, (i11 & 2) != 0 ? DebugInfoItemManager.ItemType.REQUEST_ERROR_REASON.getTitle() : str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(p this$0, Object[] data) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(data, "$data");
        Object objV = kotlin.collections.m.v(data, 0);
        if (!(objV instanceof Object)) {
            objV = null;
        }
        if (objV instanceof Throwable) {
            this$0.mTextView.setText(String.valueOf(objV));
        } else if (objV instanceof String) {
            this$0.mTextView.setText((CharSequence) objV);
        } else {
            this$0.mTextView.setText("Unknown reason.");
        }
    }

    @Override // com.tplink.iot.debug.floatingwindow.h
    public View a() {
        return this.mTextView;
    }

    @Override // com.tplink.iot.debug.floatingwindow.h
    @SuppressLint({"SetTextI18n"})
    public void e(final Object... data) {
        kotlin.jvm.internal.j.h(data, "data");
        this.mMainHandler.post(new Runnable() { // from class: com.tplink.iot.debug.floatingwindow.o
            @Override // java.lang.Runnable
            public final void run() {
                p.g(this.f38976a, data);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, String title) {
        super(title);
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(title, "title");
        TextView textView = new TextView(context);
        textView.setTextSize(14.0f);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.mTextView = textView;
        this.mMainHandler = new Handler(context.getMainLooper());
    }
}
