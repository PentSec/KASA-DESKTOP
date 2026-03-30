package com.tplink.common;

import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import kotlin.Metadata;
import u7.q;

/* JADX INFO: compiled from: DialogUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/common/d;", "", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.common.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DialogUtils.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/common/d$a;", "", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/tplink/common/d$b;", "dialogBuilder", "", "tag", "Lpf0/j;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(FragmentActivity activity, b dialogBuilder, String tag) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(dialogBuilder, "dialogBuilder");
            kotlin.jvm.internal.j.h(tag, "tag");
            if (((AlertStyleDialogFragment) activity.getSupportFragmentManager().findFragmentByTag(tag)) == null) {
                AlertDialog.Builder builder = new AlertDialog.Builder(activity, q.AppDialogAlert);
                builder.setPositiveButton(dialogBuilder.getPositiveButtonText(), dialogBuilder.getPositiveButtonClickListener()).setNegativeButton(dialogBuilder.getNegativeButtonText(), dialogBuilder.getNegativeButtonClickListener());
                AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(dialogBuilder.getTitle(), dialogBuilder.getMessage(), builder);
                alertStyleDialogFragmentGd.setCancelable(false);
                if (alertStyleDialogFragmentGd.isVisible()) {
                    return;
                }
                alertStyleDialogFragmentGd.sd(activity, tag);
                activity.getSupportFragmentManager().executePendingTransactions();
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DialogUtils.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002J\b\u0010\b\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0002J\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002J\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0013\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/tplink/common/d$b;", "", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "l", "f", HitTask.PushType.MESSAGE, "g", "a", "positiveButtonText", "k", "e", "Landroid/content/DialogInterface$OnClickListener;", "d", "positiveButtonClickListener", "j", "negativeButtonText", "i", "c", "b", "negativeButtonClickListener", "h", "Ljava/lang/String;", "Landroid/content/DialogInterface$OnClickListener;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String title;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private String message;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private String positiveButtonText;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private DialogInterface.OnClickListener positiveButtonClickListener;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private String negativeButtonText;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private DialogInterface.OnClickListener negativeButtonClickListener;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final DialogInterface.OnClickListener getNegativeButtonClickListener() {
            return this.negativeButtonClickListener;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getNegativeButtonText() {
            return this.negativeButtonText;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final DialogInterface.OnClickListener getPositiveButtonClickListener() {
            return this.positiveButtonClickListener;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getPositiveButtonText() {
            return this.positiveButtonText;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final b g(String message) {
            this.message = message;
            return this;
        }

        public final b h(DialogInterface.OnClickListener negativeButtonClickListener) {
            this.negativeButtonClickListener = negativeButtonClickListener;
            return this;
        }

        public final b i(String negativeButtonText) {
            this.negativeButtonText = negativeButtonText;
            return this;
        }

        public final b j(DialogInterface.OnClickListener positiveButtonClickListener) {
            this.positiveButtonClickListener = positiveButtonClickListener;
            return this;
        }

        public final b k(String positiveButtonText) {
            this.positiveButtonText = positiveButtonText;
            return this;
        }

        public final b l(String title) {
            kotlin.jvm.internal.j.h(title, "title");
            this.title = title;
            return this;
        }
    }
}
