package p8;

import com.tplinkra.tplink.appserver.AppServer;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CredentialCheckInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lp8/b;", "Lv8/a;", "Lp8/a;", "Lzd0/a;", "l", "Lzd0/a;", "appConfig", "Lcom/tplinkra/tplink/appserver/AppServer;", "m", "Lcom/tplinkra/tplink/appserver/AppServer;", "appServer", "<init>", "(Lzd0/a;Lcom/tplinkra/tplink/appserver/AppServer;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b extends v8.a implements a {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final AppServer appServer;

    public b(zd0.a appConfig, AppServer appServer) {
        j.h(appConfig, "appConfig");
        j.h(appServer, "appServer");
        this.appConfig = appConfig;
        this.appServer = appServer;
    }
}
