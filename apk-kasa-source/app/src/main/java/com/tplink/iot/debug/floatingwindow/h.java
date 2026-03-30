package com.tplink.iot.debug.floatingwindow;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;

/* JADX INFO: compiled from: DebugItemModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0005\u001a\u00020\u00042\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0002\"\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\u0004J'\u0010\u000b\u001a\u0004\u0018\u00010\n*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u00022\u0006\u0010\t\u001a\u00020\bH\u0004¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/h;", "", "", "data", "Lpf0/j;", "e", "([Ljava/lang/Object;)V", "d", "", FirebaseAnalytics.Param.INDEX, "", "b", "([Ljava/lang/Object;I)Ljava/lang/String;", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "Landroid/view/View;", "()Landroid/view/View;", "infoContentView", "<init>", "(Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String title;

    public h(String title) {
        kotlin.jvm.internal.j.h(title, "title");
        this.title = title;
    }

    public abstract View a();

    protected final String b(Object[] objArr, int i11) {
        kotlin.jvm.internal.j.h(objArr, "<this>");
        Object objV = kotlin.collections.m.v(objArr, i11);
        if (objV instanceof String) {
            return (String) objV;
        }
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final void d() {
        View viewA = a();
        ViewParent parent = viewA.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(viewA);
        }
    }

    public abstract void e(Object... data);
}
