package qn;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import kotlin.Metadata;

/* JADX INFO: compiled from: UIComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0005R\u001c\u0010\n\u001a\u00028\u00008&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000f\u001a\u00028\u00018&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lqn/a;", "Lcom/tplink/hellotp/ui/mvp/c;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/hellotp/ui/mvp/b;", "P", "", "getView", "()Lcom/tplink/hellotp/ui/mvp/c;", "setView", "(Lcom/tplink/hellotp/ui/mvp/c;)V", "view", "getPresenter", "()Lcom/tplink/hellotp/ui/mvp/b;", "setPresenter", "(Lcom/tplink/hellotp/ui/mvp/b;)V", "presenter", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a<V extends c, P extends b<V>> {
    P getPresenter();

    V getView();
}
