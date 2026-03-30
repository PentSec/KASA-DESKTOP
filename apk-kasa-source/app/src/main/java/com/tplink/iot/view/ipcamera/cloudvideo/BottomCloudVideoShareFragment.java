package com.tplink.iot.view.ipcamera.cloudvideo;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import pf0.j;
import rz.e;
import rz.g;
import rz.i;
import yf0.l;
import yf0.q;

/* JADX INFO: compiled from: BottomCloudVideoShareFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0002HIB\u0007¢\u0006\u0004\bE\u0010FJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0002J\b\u0010\f\u001a\u00020\u0005H\u0002J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00103\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u0010*R\u0016\u00105\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u0010*R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u00108R\u0016\u0010<\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u00108R\u0016\u0010>\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u00108R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010A¨\u0006J"}, d2 = {"Lcom/tplink/iot/view/ipcamera/cloudvideo/BottomCloudVideoShareFragment;", "Lcom/tplink/libbaseui/base/view/colorbulb/BaseBottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "", "isEncrypt", "Lpf0/j;", "rd", "", "copyStr", "td", FirebaseAnalytics.Param.CONTENT, "Cd", "sd", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "", "getLayoutId", "Landroid/view/View;", "view", "Lc", "v", "onClick", "Lcom/tplink/iot/view/ipcamera/cloudvideo/BottomCloudVideoShareFragment$a;", "callback", "Ad", "d", "Z", "e", "Ljava/lang/String;", "shareUrl", "f", "password", "", "g", "Ljava/lang/Long;", "expireTime", "i", "Lcom/tplink/iot/view/ipcamera/cloudvideo/BottomCloudVideoShareFragment$a;", "Landroid/widget/ImageView;", "k", "Landroid/widget/ImageView;", "ivEncrypt", "Landroid/widget/Button;", "o", "Landroid/widget/Button;", "btnShareAndCopy", "p", "btnCopy", "q", "ivClose", "r", "ivShare", "Landroid/widget/TextView;", "s", "Landroid/widget/TextView;", "tvShareLink", "tvShareLinkNotEncrypt", "w", "tvShareCode", "x", "tvShareTitle", "Landroid/widget/LinearLayout;", "y", "Landroid/widget/LinearLayout;", "shareLinkAndCodeContainer", "z", "shareLinkContainer", "<init>", "()V", "B", "a", "b", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BottomCloudVideoShareFragment extends BaseBottomSheetDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String H;
    private static String I;
    private static String L;
    private static String M;
    private static String P;
    private static final String Q;
    private static final String W;
    private static final String X;
    private static final String Y;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isEncrypt;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String shareUrl;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String password;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private a callback;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ImageView ivEncrypt;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private Button btnShareAndCopy;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Button btnCopy;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private ImageView ivClose;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private ImageView ivShare;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private TextView tvShareLink;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private TextView tvShareLinkNotEncrypt;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private TextView tvShareCode;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private TextView tvShareTitle;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private LinearLayout shareLinkAndCodeContainer;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private LinearLayout shareLinkContainer;
    public Map<Integer, View> A = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Long expireTime = 0L;

    /* JADX INFO: compiled from: BottomCloudVideoShareFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J<\u0010\t\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0007H&J<\u0010\n\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0007H&¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/ipcamera/cloudvideo/BottomCloudVideoShareFragment$a;", "", "Lkotlin/Function3;", "", "", "Lpf0/j;", FirebaseAnalytics.Param.SUCCESS, "Lkotlin/Function1;", "failure", "b", "a", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(q<? super String, ? super String, ? super Long, j> qVar, l<? super String, j> lVar);

        void b(q<? super String, ? super String, ? super Long, j> qVar, l<? super String, j> lVar);
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.ipcamera.cloudvideo.BottomCloudVideoShareFragment$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BottomCloudVideoShareFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b!\u0010\"J7\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000f\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0013R\"\u0010\u0017\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u000f\"\u0004\b\u001c\u0010\u0013R\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\rR\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010\rR\u0014\u0010 \u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010\r¨\u0006#"}, d2 = {"Lcom/tplink/iot/view/ipcamera/cloudvideo/BottomCloudVideoShareFragment$b;", "", "", "shareUrl", "password", "", "expireTime", "", "isKasa", "Lcom/tplink/iot/view/ipcamera/cloudvideo/BottomCloudVideoShareFragment;", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Z)Lcom/tplink/iot/view/ipcamera/cloudvideo/BottomCloudVideoShareFragment;", "TAG", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "SHARE_URL", "d", "setSHARE_URL", "(Ljava/lang/String;)V", "SHARE_PASSWORD", "c", "setSHARE_PASSWORD", "CLOUD_VIDEO_TYPES", "a", "setCLOUD_VIDEO_TYPES", "EXPIRE_TIME", "b", "setEXPIRE_TIME", "KASA_CLOUD_VIDEO_TYPES", "SHARE_TYPE", "TAPO_AND_KASA_VIDEO_TYPES", "TAPO_CLOUD_VIDEO_TYPES", "<init>", "()V", "libbaseui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return BottomCloudVideoShareFragment.M;
        }

        public final String b() {
            return BottomCloudVideoShareFragment.P;
        }

        public final String c() {
            return BottomCloudVideoShareFragment.L;
        }

        public final String d() {
            return BottomCloudVideoShareFragment.I;
        }

        public final String e() {
            return BottomCloudVideoShareFragment.H;
        }

        public final BottomCloudVideoShareFragment f(String shareUrl, String password, Long expireTime, boolean isKasa) {
            BottomCloudVideoShareFragment bottomCloudVideoShareFragment = new BottomCloudVideoShareFragment();
            Bundle bundle = new Bundle();
            bundle.putString(d(), shareUrl);
            bundle.putString(c(), password);
            bundle.putLong(b(), expireTime != null ? expireTime.longValue() : 1L);
            bundle.putString(a(), isKasa ? BottomCloudVideoShareFragment.X : BottomCloudVideoShareFragment.W);
            bottomCloudVideoShareFragment.setArguments(bundle);
            return bottomCloudVideoShareFragment;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = BottomCloudVideoShareFragment.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "BottomCloudVideoShareFra…nt::class.java.simpleName");
        H = simpleName;
        I = "share_url";
        L = "share_password";
        M = "cloud_video";
        P = "expire_time";
        Q = HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE;
        W = "tapo_cloud_videos";
        X = "kasa_cloud_videos";
        Y = "tapo_and_kasa_cloud_videos";
    }

    private final void Cd(String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType(Q);
        startActivity(Intent.createChooser(intent, "Video Sharing"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rd(boolean z11) {
        this.isEncrypt = z11;
        LinearLayout linearLayout = null;
        if (z11) {
            ImageView imageView = this.ivEncrypt;
            if (imageView == null) {
                kotlin.jvm.internal.j.y("ivEncrypt");
                imageView = null;
            }
            imageView.setBackgroundResource(e.icon_multi_select);
            LinearLayout linearLayout2 = this.shareLinkAndCodeContainer;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.j.y("shareLinkAndCodeContainer");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(0);
            LinearLayout linearLayout3 = this.shareLinkContainer;
            if (linearLayout3 == null) {
                kotlin.jvm.internal.j.y("shareLinkContainer");
            } else {
                linearLayout = linearLayout3;
            }
            linearLayout.setVisibility(4);
            return;
        }
        ImageView imageView2 = this.ivEncrypt;
        if (imageView2 == null) {
            kotlin.jvm.internal.j.y("ivEncrypt");
            imageView2 = null;
        }
        imageView2.setBackgroundResource(e.icon_redio_unselect);
        LinearLayout linearLayout4 = this.shareLinkAndCodeContainer;
        if (linearLayout4 == null) {
            kotlin.jvm.internal.j.y("shareLinkAndCodeContainer");
            linearLayout4 = null;
        }
        linearLayout4.setVisibility(4);
        LinearLayout linearLayout5 = this.shareLinkContainer;
        if (linearLayout5 == null) {
            kotlin.jvm.internal.j.y("shareLinkContainer");
        } else {
            linearLayout = linearLayout5;
        }
        linearLayout.setVisibility(0);
    }

    private final void sd() {
        final boolean z11 = !this.isEncrypt;
        if (z11) {
            a aVar = this.callback;
            if (aVar != null) {
                aVar.b(new q<String, String, Long, j>() { // from class: com.tplink.iot.view.ipcamera.cloudvideo.BottomCloudVideoShareFragment$changeEncryptState$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // yf0.q
                    public /* bridge */ /* synthetic */ j invoke(String str, String str2, Long l11) {
                        invoke(str, str2, l11.longValue());
                        return j.f86523a;
                    }

                    public final void invoke(String url, String password, long j11) {
                        kotlin.jvm.internal.j.h(url, "url");
                        kotlin.jvm.internal.j.h(password, "password");
                        TextView textView = this.this$0.tvShareLink;
                        TextView textView2 = null;
                        if (textView == null) {
                            kotlin.jvm.internal.j.y("tvShareLink");
                            textView = null;
                        }
                        textView.setText(url);
                        TextView textView3 = this.this$0.tvShareLinkNotEncrypt;
                        if (textView3 == null) {
                            kotlin.jvm.internal.j.y("tvShareLinkNotEncrypt");
                            textView3 = null;
                        }
                        textView3.setText(url);
                        TextView textView4 = this.this$0.tvShareCode;
                        if (textView4 == null) {
                            kotlin.jvm.internal.j.y("tvShareCode");
                        } else {
                            textView2 = textView4;
                        }
                        textView2.setText(this.this$0.getString(i.cloud_video_share_code, password));
                        this.this$0.rd(z11);
                    }
                }, new l<String, j>() { // from class: com.tplink.iot.view.ipcamera.cloudvideo.BottomCloudVideoShareFragment$changeEncryptState$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String it) {
                        kotlin.jvm.internal.j.h(it, "it");
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ j invoke(String str) {
                        invoke2(str);
                        return j.f86523a;
                    }
                });
                return;
            }
            return;
        }
        a aVar2 = this.callback;
        if (aVar2 != null) {
            aVar2.a(new q<String, String, Long, j>() { // from class: com.tplink.iot.view.ipcamera.cloudvideo.BottomCloudVideoShareFragment$changeEncryptState$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // yf0.q
                public /* bridge */ /* synthetic */ j invoke(String str, String str2, Long l11) {
                    invoke(str, str2, l11.longValue());
                    return j.f86523a;
                }

                public final void invoke(String url, String str, long j11) {
                    kotlin.jvm.internal.j.h(url, "url");
                    kotlin.jvm.internal.j.h(str, "<anonymous parameter 1>");
                    TextView textView = this.this$0.tvShareLink;
                    TextView textView2 = null;
                    if (textView == null) {
                        kotlin.jvm.internal.j.y("tvShareLink");
                        textView = null;
                    }
                    textView.setText(url);
                    TextView textView3 = this.this$0.tvShareLinkNotEncrypt;
                    if (textView3 == null) {
                        kotlin.jvm.internal.j.y("tvShareLinkNotEncrypt");
                        textView3 = null;
                    }
                    textView3.setText(url);
                    TextView textView4 = this.this$0.tvShareCode;
                    if (textView4 == null) {
                        kotlin.jvm.internal.j.y("tvShareCode");
                    } else {
                        textView2 = textView4;
                    }
                    textView2.setText(this.this$0.getString(i.cloud_video_share_code, ""));
                    this.this$0.rd(z11);
                }
            }, new l<String, j>() { // from class: com.tplink.iot.view.ipcamera.cloudvideo.BottomCloudVideoShareFragment$changeEncryptState$4
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String it) {
                    kotlin.jvm.internal.j.h(it, "it");
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ j invoke(String str) {
                    invoke2(str);
                    return j.f86523a;
                }
            });
        }
    }

    private final void td(String str) {
        try {
            Object systemService = requireContext().getSystemService("clipboard");
            kotlin.jvm.internal.j.f(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Label", str));
        } catch (Exception unused) {
        }
    }

    public static final BottomCloudVideoShareFragment ud(String str, String str2, Long l11, boolean z11) {
        return INSTANCE.f(str, str2, l11, z11);
    }

    public final void Ad(a aVar) {
        this.callback = aVar;
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected void Lc(View view) {
        kotlin.jvm.internal.j.h(view, "view");
        setCancelable(false);
        View viewFindViewById = view.findViewById(rz.f.iv_selected);
        kotlin.jvm.internal.j.g(viewFindViewById, "view.findViewById(R.id.iv_selected)");
        this.ivEncrypt = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(rz.f.btn_copy_and_share);
        kotlin.jvm.internal.j.g(viewFindViewById2, "view.findViewById(R.id.btn_copy_and_share)");
        this.btnShareAndCopy = (Button) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(rz.f.btn_copy);
        kotlin.jvm.internal.j.g(viewFindViewById3, "view.findViewById(R.id.btn_copy)");
        this.btnCopy = (Button) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(rz.f.iv_close);
        kotlin.jvm.internal.j.g(viewFindViewById4, "view.findViewById(R.id.iv_close)");
        this.ivClose = (ImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(rz.f.iv_share_grey);
        kotlin.jvm.internal.j.g(viewFindViewById5, "view.findViewById(R.id.iv_share_grey)");
        this.ivShare = (ImageView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(rz.f.tv_share_link);
        kotlin.jvm.internal.j.g(viewFindViewById6, "view.findViewById(R.id.tv_share_link)");
        this.tvShareLink = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(rz.f.tv_share_link_not_encrypt);
        kotlin.jvm.internal.j.g(viewFindViewById7, "view.findViewById(R.id.tv_share_link_not_encrypt)");
        this.tvShareLinkNotEncrypt = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(rz.f.tv_share_code);
        kotlin.jvm.internal.j.g(viewFindViewById8, "view.findViewById(R.id.tv_share_code)");
        this.tvShareCode = (TextView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(rz.f.tv_share);
        kotlin.jvm.internal.j.g(viewFindViewById9, "view.findViewById(R.id.tv_share)");
        this.tvShareTitle = (TextView) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(rz.f.tv_share_link_and_code_container);
        kotlin.jvm.internal.j.g(viewFindViewById10, "view.findViewById(R.id.t…_link_and_code_container)");
        this.shareLinkAndCodeContainer = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = view.findViewById(rz.f.tv_share_link_container);
        kotlin.jvm.internal.j.g(viewFindViewById11, "view.findViewById(R.id.tv_share_link_container)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById11;
        this.shareLinkContainer = linearLayout;
        TextView textView = null;
        if (linearLayout == null) {
            kotlin.jvm.internal.j.y("shareLinkContainer");
            linearLayout = null;
        }
        linearLayout.setVisibility(4);
        ImageView imageView = this.ivEncrypt;
        if (imageView == null) {
            kotlin.jvm.internal.j.y("ivEncrypt");
            imageView = null;
        }
        imageView.setOnClickListener(this);
        Button button = this.btnShareAndCopy;
        if (button == null) {
            kotlin.jvm.internal.j.y("btnShareAndCopy");
            button = null;
        }
        button.setOnClickListener(this);
        Button button2 = this.btnCopy;
        if (button2 == null) {
            kotlin.jvm.internal.j.y("btnCopy");
            button2 = null;
        }
        button2.setOnClickListener(this);
        ImageView imageView2 = this.ivClose;
        if (imageView2 == null) {
            kotlin.jvm.internal.j.y("ivClose");
            imageView2 = null;
        }
        imageView2.setOnClickListener(this);
        Bundle arguments = getArguments();
        if (arguments == null) {
            this.shareUrl = "";
            this.password = "";
            return;
        }
        this.shareUrl = String.valueOf(arguments.getString(I));
        this.password = String.valueOf(arguments.getString(L));
        this.expireTime = Long.valueOf(arguments.getLong(P));
        TextView textView2 = this.tvShareLink;
        if (textView2 == null) {
            kotlin.jvm.internal.j.y("tvShareLink");
            textView2 = null;
        }
        textView2.setText(this.shareUrl);
        TextView textView3 = this.tvShareLinkNotEncrypt;
        if (textView3 == null) {
            kotlin.jvm.internal.j.y("tvShareLinkNotEncrypt");
            textView3 = null;
        }
        textView3.setText(this.shareUrl);
        TextView textView4 = this.tvShareCode;
        if (textView4 == null) {
            kotlin.jvm.internal.j.y("tvShareCode");
            textView4 = null;
        }
        textView4.setText(getString(i.cloud_video_share_code, this.password));
        Long l11 = this.expireTime;
        if (l11 != null) {
            long jLongValue = l11.longValue() / ((long) 86400);
            if (jLongValue <= 1) {
                TextView textView5 = this.tvShareTitle;
                if (textView5 == null) {
                    kotlin.jvm.internal.j.y("tvShareTitle");
                } else {
                    textView = textView5;
                }
                textView.setText(getString(i.cloud_video_share_introduce, Long.valueOf(jLongValue)));
            } else {
                TextView textView6 = this.tvShareTitle;
                if (textView6 == null) {
                    kotlin.jvm.internal.j.y("tvShareTitle");
                } else {
                    textView = textView6;
                }
                textView.setText(getString(i.cloud_video_share_introduce2, Long.valueOf(jLongValue)));
            }
        }
        rd(!TextUtils.isEmpty(this.password));
        qb0.a.d(H, "ShareUrl:" + this.shareUrl + "  ShareCode:" + this.password);
    }

    public void _$_clearFindViewByIdCache() {
        this.A.clear();
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment
    protected int getLayoutId() {
        return g.layout_share_cloud_video;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        String string;
        kotlin.jvm.internal.j.h(v11, "v");
        int id2 = v11.getId();
        if (this.isEncrypt) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.shareUrl);
            sb2.append('\n');
            TextView textView = this.tvShareCode;
            if (textView == null) {
                kotlin.jvm.internal.j.y("tvShareCode");
                textView = null;
            }
            sb2.append((Object) textView.getText());
            string = sb2.toString();
        } else {
            string = this.shareUrl;
        }
        if (id2 == rz.f.iv_selected) {
            qb0.a.d(H, "onClickEncrypt");
            sd();
            return;
        }
        if (id2 == rz.f.btn_copy_and_share) {
            qb0.a.d(H, "onClickCopyAndShare");
            dismiss();
            if (string != null) {
                Cd(string);
                return;
            }
            return;
        }
        if (id2 != rz.f.btn_copy) {
            if (id2 == rz.f.iv_close) {
                qb0.a.d(H, "onClickClose");
                dismiss();
                return;
            }
            return;
        }
        qb0.a.d(H, "onClickCopy");
        if (string != null) {
            td(string);
        }
        dismiss();
        f0.Q(requireActivity(), getString(i.cloud_video_copied_successfully), new f0.g() { // from class: com.tplink.iot.view.ipcamera.cloudvideo.a
            @Override // com.tplink.libbaseui.base.utils.f0.g
            public final void onDismiss() {
                BottomCloudVideoShareFragment.yd();
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.BaseBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        this.f64326c = true;
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        kotlin.jvm.internal.j.g(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd() {
    }
}
