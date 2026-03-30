package rn;

import android.content.Context;
import android.view.View;
import androidx.annotation.StringRes;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AbstractProxyView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\t\u001a\u00020\bH\u0004J\u0012\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0004¨\u0006\u000e"}, d2 = {"Lrn/b;", "Lrn/c;", "Landroid/view/View;", ExifInterface.GPS_DIRECTION_TRUE, "", "id", "G", "(I)Landroid/view/View;", "Landroid/content/Context;", "K", "", "M", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class b implements c {
    protected final <T extends View> T G(int id2) {
        return (T) getRootView().findViewById(id2);
    }

    protected final Context K() {
        Context context = getRootView().getContext();
        j.g(context, "rootView.context");
        return context;
    }

    protected final String M(@StringRes int id2) {
        String string = K().getString(id2);
        j.g(string, "getContext().getString(id)");
        return string;
    }
}
