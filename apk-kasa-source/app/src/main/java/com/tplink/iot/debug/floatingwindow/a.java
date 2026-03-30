package com.tplink.iot.debug.floatingwindow;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.tplink.iot.debug.floatingwindow.DebugInfoItemManager;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: DebugItemModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u0006\u001a\u00020\u00052\u0016\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00030\u0002\"\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/a;", "Lcom/tplink/iot/debug/floatingwindow/h;", "", "", "data", "Lpf0/j;", "e", "([Ljava/lang/Object;)V", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "mTextView", "", "c", "Ljava/lang/String;", "mCurActivity", "d", "mCurFragment", "Landroid/view/View;", "a", "()Landroid/view/View;", "infoContentView", "Landroid/content/Context;", "context", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextView mTextView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mCurActivity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mCurFragment;

    public /* synthetic */ a(Context context, String str, int i11, kotlin.jvm.internal.f fVar) {
        this(context, (i11 & 2) != 0 ? DebugInfoItemManager.ItemType.CURRENT_PAGE.getTitle() : str);
    }

    @Override // com.tplink.iot.debug.floatingwindow.h
    public View a() {
        return this.mTextView;
    }

    @Override // com.tplink.iot.debug.floatingwindow.h
    public void e(Object... data) {
        kotlin.jvm.internal.j.h(data, "data");
        String strB = b(data, 0);
        if (strB != null) {
            this.mCurActivity = strB;
        }
        String strB2 = b(data, 1);
        if (strB2 != null) {
            this.mCurFragment = strB2;
        }
        String str = this.mCurActivity;
        String str2 = "";
        if (str != null) {
            str2 = "A: " + str + '\n';
        }
        String str3 = this.mCurFragment;
        if (str3 != null) {
            str2 = str2 + "F: " + str3 + '\n';
        }
        this.mTextView.setText(StringsKt__StringsKt.F0(str2).toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, String title) {
        super(title);
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(title, "title");
        TextView textView = new TextView(context);
        textView.setTextSize(16.0f);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.mTextView = textView;
    }
}
