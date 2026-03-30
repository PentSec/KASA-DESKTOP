package com.tplink.iot.debug.floatingwindow;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import com.tplink.iot.debug.TapoDebugActivity;
import com.tplink.iot.debug.floatingwindow.DebugInfoItemManager;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;

/* JADX INFO: compiled from: DebugItemModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0006\u001a\u00020\u00052\u0016\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00030\u0002\"\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/n;", "Lcom/tplink/iot/debug/floatingwindow/h;", "", "", "data", "Lpf0/j;", "e", "([Ljava/lang/Object;)V", "Landroid/widget/Button;", "b", "Landroid/widget/Button;", "mButton", "Landroid/view/View;", "a", "()Landroid/view/View;", "infoContentView", "Landroid/content/Context;", "context", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class n extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Button mButton;

    public /* synthetic */ n(Context context, String str, int i11, kotlin.jvm.internal.f fVar) {
        this(context, (i11 & 2) != 0 ? DebugInfoItemManager.ItemType.ENTER_TAPO_DEBUG_PAGE.getTitle() : str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(Context context, View view) {
        kotlin.jvm.internal.j.h(context, "$context");
        context.startActivity(new Intent(context, (Class<?>) TapoDebugActivity.class));
    }

    @Override // com.tplink.iot.debug.floatingwindow.h
    public View a() {
        return this.mButton;
    }

    @Override // com.tplink.iot.debug.floatingwindow.h
    public void e(Object... data) {
        kotlin.jvm.internal.j.h(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(final Context context, String title) {
        super(title);
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(title, "title");
        Button button = new Button(context);
        button.setText("Go Tapo Debug Page");
        button.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.debug.floatingwindow.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.g(context, view);
            }
        });
        this.mButton = button;
    }
}
