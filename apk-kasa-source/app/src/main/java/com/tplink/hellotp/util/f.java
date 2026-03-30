package com.tplink.hellotp.util;

import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import kotlin.Metadata;

/* JADX INFO: compiled from: ClipDownloadUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/tplink/hellotp/util/f;", "", "<init>", "()V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f23000b = f.class.getSimpleName();

    /* JADX INFO: renamed from: com.tplink.hellotp.util.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ClipDownloadUtils.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002R\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/util/f$a;", "", "", "downloadUri", "downloadFileName", "Landroid/app/DownloadManager$Request;", "b", "c", "Landroid/content/Context;", "context", "", "a", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final DownloadManager.Request b(String downloadUri, String downloadFileName) {
            if (TextUtils.isEmpty(downloadUri)) {
                return null;
            }
            return new DownloadManager.Request(Uri.parse(downloadUri)).setTitle(downloadFileName).setVisibleInDownloadsUi(true).setNotificationVisibility(1).setDestinationInExternalPublicDir(c(), downloadFileName);
        }

        private final String c() {
            String DIRECTORY_DOWNLOADS = Environment.DIRECTORY_DOWNLOADS;
            kotlin.jvm.internal.j.g(DIRECTORY_DOWNLOADS, "DIRECTORY_DOWNLOADS");
            return DIRECTORY_DOWNLOADS;
        }

        public final boolean a(Context context, String downloadUri, String downloadFileName) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(downloadUri, "downloadUri");
            kotlin.jvm.internal.j.h(downloadFileName, "downloadFileName");
            try {
                DownloadManager.Request requestB = b(downloadUri, downloadFileName);
                if (requestB == null) {
                    r.b(f.f23000b, "Unable to access the video.");
                    return false;
                }
                Object systemService = context.getSystemService(UriStreamType.SD_DOWNLOAD);
                kotlin.jvm.internal.j.f(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
                ((DownloadManager) systemService).enqueue(requestB);
                return true;
            } catch (IllegalStateException e11) {
                r.c(f.f23000b, "Failed to get directory", e11);
                return false;
            }
        }

        private Companion() {
        }
    }
}
