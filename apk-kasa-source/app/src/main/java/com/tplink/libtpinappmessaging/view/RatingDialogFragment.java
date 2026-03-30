package com.tplink.libtpinappmessaging.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.card.MaterialCardView;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.RatingContext;
import com.tplink.libtpinappmessaging.view.TPFunctionRateCardView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: RatingDialogFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0087\u00012\u00020\u00012\u00020\u0002:\u0001-B\t¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH\u0002J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\b\u0010\u0014\u001a\u00020\bH\u0002J\b\u0010\u0015\u001a\u00020\bH\u0002J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J&\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u000e\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010!\u001a\u00020\bJ\b\u0010\"\u001a\u00020\u000bH\u0016J\u0018\u0010'\u001a\u00020\u00032\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0016J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020(H\u0016J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010+\u001a\u00020*H\u0016R\u0016\u0010/\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0018\u00103\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010.R\u0018\u00105\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010.R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010>\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000b0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u000b0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000b0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010HR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u000b0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010LR\u0016\u0010S\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010=R\u0016\u0010U\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010=R\u0018\u0010X\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010[R\u0016\u0010b\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010f\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010aR\u0016\u0010j\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010eR\u0016\u0010l\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010aR\u0016\u0010o\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010aR\u0016\u0010u\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010w\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010nR\u0016\u0010{\u001a\u00020x8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010\u007f\u001a\u00020|8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b}\u0010~R\u0018\u0010\u0081\u0001\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010aR\u0019\u0010\u0084\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b=\u0010\u0083\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/RatingDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Lcom/tplink/libtpinappmessaging/windowmanager/a;", "Lpf0/j;", "Gd", "Landroid/view/View;", "view", "qd", "", "satisfied", "ce", "", "pd", "isShow", "Ld", "", "count", "Sd", "Wd", "jd", "sd", "rd", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "Lj70/k;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Ed", "kd", "Q4", "Landroid/app/Activity;", "activity", "Landroidx/fragment/app/FragmentManager;", "manager", "Z9", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", "Y5", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "a", "Ljava/lang/String;", "pageId", "b", "titleText", "c", "satisfiedCustomText", "d", "dissatisfiedCustomText", "Lcom/tplink/libtpinappmessaging/cloud/nbu/bean/iam/RatingContext$SatisfiedContent;", "e", "Lcom/tplink/libtpinappmessaging/cloud/nbu/bean/iam/RatingContext$SatisfiedContent;", "satisfiedContent", "f", "dissatisfiedContent", "g", "Z", "isSatisfiedFromUser", "Lcom/tplink/libtpinappmessaging/view/TPFunctionRateCardView$b;", "i", "Lcom/tplink/libtpinappmessaging/view/TPFunctionRateCardView$b;", "mAdapter", "k", "Lj70/k;", "mOnSubmitClickListener", "", "o", "Ljava/util/List;", "mSatisfiedStrList", "", "p", "Ljava/util/Set;", "mSatisfiedSelectedSet", "q", "mDissatisfiedStrList", "r", "mDissatisfiedSelectedSet", "s", "isSatisfiedFeedbackAllowed", "v", "isDissatisfiedFeedbackAllowed", "w", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", "onWindowDismissListener", "Landroid/widget/ImageView;", "x", "Landroid/widget/ImageView;", "startIv", "y", "endIv", "Landroid/widget/TextView;", "z", "Landroid/widget/TextView;", "ratingTitle", "Lcom/google/android/material/card/MaterialCardView;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/google/android/material/card/MaterialCardView;", "satisfiedCard", "B", "satisfiedTitle", "H", "dissatisfiedCard", "I", "dissatisfiedTitle", "L", "Landroid/view/View;", "feedbackView", "M", "subtitle", "Landroidx/recyclerview/widget/RecyclerView;", "P", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Q", "editTextCard", "Landroid/widget/EditText;", ExifInterface.LONGITUDE_WEST, "Landroid/widget/EditText;", "editText", "Landroid/widget/Button;", "X", "Landroid/widget/Button;", "submitBtn", "Y", "errorText", "Landroidx/core/widget/NestedScrollView;", "Landroidx/core/widget/NestedScrollView;", "scrollView", "<init>", "()V", "b1", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class RatingDialogFragment extends DialogFragment implements com.tplink.libtpinappmessaging.windowmanager.a {

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private MaterialCardView satisfiedCard;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private TextView satisfiedTitle;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private MaterialCardView dissatisfiedCard;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private TextView dissatisfiedTitle;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private View feedbackView;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private TextView subtitle;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private RecyclerView recyclerView;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private View editTextCard;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private EditText editText;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private Button submitBtn;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private TextView errorText;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private NestedScrollView scrollView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String satisfiedCustomText;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String dissatisfiedCustomText;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private RatingContext.SatisfiedContent satisfiedContent;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private RatingContext.SatisfiedContent dissatisfiedContent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private j70.k mOnSubmitClickListener;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean isSatisfiedFeedbackAllowed;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean isDissatisfiedFeedbackAllowed;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private com.tplink.libtpinappmessaging.windowmanager.b onWindowDismissListener;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private ImageView startIv;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private ImageView endIv;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private TextView ratingTitle;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Map<Integer, View> f69722p0 = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String pageId = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String titleText = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isSatisfiedFromUser = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final TPFunctionRateCardView.b mAdapter = new TPFunctionRateCardView.b();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final List<String> mSatisfiedStrList = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Set<String> mSatisfiedSelectedSet = new HashSet();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final List<String> mDissatisfiedStrList = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Set<String> mDissatisfiedSelectedSet = new HashSet();

    /* JADX INFO: renamed from: com.tplink.libtpinappmessaging.view.RatingDialogFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RatingDialogFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/RatingDialogFragment$a;", "", "", "pageId", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "Lcom/tplink/libtpinappmessaging/cloud/nbu/bean/iam/RatingContext$SatisfiedContent;", "satisfiedContent", "dissatisfiedContent", "Lcom/tplink/libtpinappmessaging/view/RatingDialogFragment;", "a", "DISSATISFIED_CONTENT", "Ljava/lang/String;", "OTHER", "PAGE_ID", "SATISFIED_CONTENT", "TITLE", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RatingDialogFragment a(String pageId, String title, RatingContext.SatisfiedContent satisfiedContent, RatingContext.SatisfiedContent dissatisfiedContent) {
            RatingDialogFragment ratingDialogFragment = new RatingDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("page_id", pageId);
            bundle.putString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, title);
            bundle.putSerializable("satisfied_content", satisfiedContent);
            bundle.putSerializable("dissatisfied_content", dissatisfiedContent);
            ratingDialogFragment.setArguments(bundle);
            return ratingDialogFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(RatingDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ld((this$0.isSatisfiedFromUser && this$0.isSatisfiedFeedbackAllowed && this$0.mSatisfiedSelectedSet.contains("Other")) || (!this$0.isSatisfiedFromUser && this$0.isDissatisfiedFeedbackAllowed && this$0.mDissatisfiedSelectedSet.contains("Other")));
        Button button = this$0.submitBtn;
        if (button == null) {
            kotlin.jvm.internal.j.y("submitBtn");
            button = null;
        }
        button.setEnabled(this$0.kd());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(RatingDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Wd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(RatingDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.jd();
    }

    private final void Gd() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCancelable(false);
        }
        Dialog dialog3 = getDialog();
        Window window = dialog3 != null ? dialog3.getWindow() : null;
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
    }

    private final void Ld(boolean z11) {
        View view = null;
        if (!z11) {
            View view2 = this.editTextCard;
            if (view2 == null) {
                kotlin.jvm.internal.j.y("editTextCard");
                view2 = null;
            }
            view2.setVisibility(8);
            EditText editText = this.editText;
            if (editText == null) {
                kotlin.jvm.internal.j.y("editText");
            } else {
                view = editText;
            }
            view.setVisibility(8);
            return;
        }
        View view3 = this.editTextCard;
        if (view3 == null) {
            kotlin.jvm.internal.j.y("editTextCard");
            view3 = null;
        }
        view3.setVisibility(0);
        EditText editText2 = this.editText;
        if (editText2 == null) {
            kotlin.jvm.internal.j.y("editText");
            editText2 = null;
        }
        editText2.setVisibility(0);
        if (this.isSatisfiedFromUser) {
            EditText editText3 = this.editText;
            if (editText3 == null) {
                kotlin.jvm.internal.j.y("editText");
                editText3 = null;
            }
            RatingContext.SatisfiedContent satisfiedContent = this.satisfiedContent;
            editText3.setHint(satisfiedContent != null ? satisfiedContent.getPlaceHolder() : null);
            EditText editText4 = this.editText;
            if (editText4 == null) {
                kotlin.jvm.internal.j.y("editText");
                editText4 = null;
            }
            editText4.setText(this.satisfiedCustomText);
        } else {
            EditText editText5 = this.editText;
            if (editText5 == null) {
                kotlin.jvm.internal.j.y("editText");
                editText5 = null;
            }
            RatingContext.SatisfiedContent satisfiedContent2 = this.dissatisfiedContent;
            editText5.setHint(satisfiedContent2 != null ? satisfiedContent2.getPlaceHolder() : null);
            EditText editText6 = this.editText;
            if (editText6 == null) {
                kotlin.jvm.internal.j.y("editText");
                editText6 = null;
            }
            editText6.setText(this.dissatisfiedCustomText);
        }
        NestedScrollView nestedScrollView = this.scrollView;
        if (nestedScrollView == null) {
            kotlin.jvm.internal.j.y("scrollView");
        } else {
            view = nestedScrollView;
        }
        view.post(new Runnable() { // from class: com.tplink.libtpinappmessaging.view.i
            @Override // java.lang.Runnable
            public final void run() {
                RatingDialogFragment.Od(this.f69835a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(RatingDialogFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        NestedScrollView nestedScrollView = this$0.scrollView;
        View view = null;
        if (nestedScrollView == null) {
            kotlin.jvm.internal.j.y("scrollView");
            nestedScrollView = null;
        }
        View view2 = this$0.feedbackView;
        if (view2 == null) {
            kotlin.jvm.internal.j.y("feedbackView");
        } else {
            view = view2;
        }
        nestedScrollView.scrollTo(0, view.getBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Sd(int i11) {
        View view = null;
        if (i11 <= 500) {
            TextView textView = this.errorText;
            if (textView == null) {
                kotlin.jvm.internal.j.y("errorText");
                textView = null;
            }
            textView.setVisibility(8);
            View view2 = this.editTextCard;
            if (view2 == null) {
                kotlin.jvm.internal.j.y("editTextCard");
            } else {
                view = view2;
            }
            view.setBackgroundResource(a70.b.iac_shape_rect_gray_dark_alpha_24);
            return;
        }
        TextView textView2 = this.errorText;
        if (textView2 == null) {
            kotlin.jvm.internal.j.y("errorText");
            textView2 = null;
        }
        textView2.setText(getString(a70.e.character_limit_exceeded, Integer.valueOf(i11), 500));
        TextView textView3 = this.errorText;
        if (textView3 == null) {
            kotlin.jvm.internal.j.y("errorText");
            textView3 = null;
        }
        textView3.setVisibility(0);
        View view3 = this.editTextCard;
        if (view3 == null) {
            kotlin.jvm.internal.j.y("editTextCard");
        } else {
            view = view3;
        }
        view.setBackgroundResource(a70.b.tpds_shape_rect_error);
    }

    private final void Wd() {
        j70.k kVar = this.mOnSubmitClickListener;
        if (kVar != null) {
            String str = this.pageId;
            boolean z11 = this.isSatisfiedFromUser;
            kVar.b(str, "satisfy", 0, z11 ? "satisfied" : "dissatisfied", z11 ? this.mSatisfiedSelectedSet : this.mDissatisfiedSelectedSet, pd());
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    private final void ce(boolean z11) {
        this.isSatisfiedFromUser = z11;
        MaterialCardView materialCardView = this.satisfiedCard;
        Button button = null;
        if (materialCardView == null) {
            kotlin.jvm.internal.j.y("satisfiedCard");
            materialCardView = null;
        }
        materialCardView.setChecked(z11);
        MaterialCardView materialCardView2 = this.dissatisfiedCard;
        if (materialCardView2 == null) {
            kotlin.jvm.internal.j.y("dissatisfiedCard");
            materialCardView2 = null;
        }
        materialCardView2.setChecked(!z11);
        View view = this.feedbackView;
        if (view == null) {
            kotlin.jvm.internal.j.y("feedbackView");
            view = null;
        }
        view.setVisibility(8);
        View view2 = this.editTextCard;
        if (view2 == null) {
            kotlin.jvm.internal.j.y("editTextCard");
            view2 = null;
        }
        view2.setVisibility(8);
        EditText editText = this.editText;
        if (editText == null) {
            kotlin.jvm.internal.j.y("editText");
            editText = null;
        }
        editText.setVisibility(8);
        boolean z12 = this.isSatisfiedFromUser;
        if (z12 && this.satisfiedContent != null) {
            View view3 = this.feedbackView;
            if (view3 == null) {
                kotlin.jvm.internal.j.y("feedbackView");
                view3 = null;
            }
            view3.setVisibility(0);
            RatingContext.SatisfiedContent satisfiedContent = this.satisfiedContent;
            if (satisfiedContent != null) {
                if (satisfiedContent.isHasSubTitle()) {
                    TextView textView = this.subtitle;
                    if (textView == null) {
                        kotlin.jvm.internal.j.y("subtitle");
                        textView = null;
                    }
                    textView.setVisibility(0);
                    TextView textView2 = this.subtitle;
                    if (textView2 == null) {
                        kotlin.jvm.internal.j.y("subtitle");
                        textView2 = null;
                    }
                    textView2.setText(satisfiedContent.getSubTitle());
                } else {
                    TextView textView3 = this.subtitle;
                    if (textView3 == null) {
                        kotlin.jvm.internal.j.y("subtitle");
                        textView3 = null;
                    }
                    textView3.setVisibility(8);
                }
                this.mAdapter.r(this.mSatisfiedStrList, this.mSatisfiedSelectedSet);
                if (this.isSatisfiedFeedbackAllowed && this.mSatisfiedSelectedSet.contains("Other")) {
                    Ld(true);
                }
            }
        } else if (!z12 && this.dissatisfiedContent != null) {
            View view4 = this.feedbackView;
            if (view4 == null) {
                kotlin.jvm.internal.j.y("feedbackView");
                view4 = null;
            }
            view4.setVisibility(0);
            RatingContext.SatisfiedContent satisfiedContent2 = this.dissatisfiedContent;
            if (satisfiedContent2 != null) {
                if (satisfiedContent2.isHasSubTitle()) {
                    TextView textView4 = this.subtitle;
                    if (textView4 == null) {
                        kotlin.jvm.internal.j.y("subtitle");
                        textView4 = null;
                    }
                    textView4.setVisibility(0);
                    TextView textView5 = this.subtitle;
                    if (textView5 == null) {
                        kotlin.jvm.internal.j.y("subtitle");
                        textView5 = null;
                    }
                    textView5.setText(satisfiedContent2.getSubTitle());
                } else {
                    TextView textView6 = this.subtitle;
                    if (textView6 == null) {
                        kotlin.jvm.internal.j.y("subtitle");
                        textView6 = null;
                    }
                    textView6.setVisibility(8);
                }
                this.mAdapter.r(this.mDissatisfiedStrList, this.mDissatisfiedSelectedSet);
                if (this.isDissatisfiedFeedbackAllowed && this.mDissatisfiedSelectedSet.contains("Other")) {
                    Ld(true);
                }
            }
        }
        Button button2 = this.submitBtn;
        if (button2 == null) {
            kotlin.jvm.internal.j.y("submitBtn");
        } else {
            button = button2;
        }
        button.setEnabled(kd());
    }

    private final void jd() {
        j70.k kVar = this.mOnSubmitClickListener;
        if (kVar != null) {
            kVar.a(this.pageId, "satisfy");
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    private final String pd() {
        boolean z11 = this.isSatisfiedFromUser;
        if (z11 && this.isSatisfiedFeedbackAllowed) {
            return this.satisfiedCustomText;
        }
        if (z11 || !this.isDissatisfiedFeedbackAllowed) {
            return null;
        }
        return this.dissatisfiedCustomText;
    }

    private final void qd(View view) {
        View viewFindViewById = view.findViewById(a70.c.start_iv);
        kotlin.jvm.internal.j.g(viewFindViewById, "view.findViewById(R.id.start_iv)");
        this.startIv = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(a70.c.end_iv);
        kotlin.jvm.internal.j.g(viewFindViewById2, "view.findViewById(R.id.end_iv)");
        this.endIv = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(a70.c.rating_title);
        kotlin.jvm.internal.j.g(viewFindViewById3, "view.findViewById(R.id.rating_title)");
        this.ratingTitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(a70.c.satisfied_card);
        kotlin.jvm.internal.j.g(viewFindViewById4, "view.findViewById(R.id.satisfied_card)");
        this.satisfiedCard = (MaterialCardView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(a70.c.satisfied_title);
        kotlin.jvm.internal.j.g(viewFindViewById5, "view.findViewById(R.id.satisfied_title)");
        this.satisfiedTitle = (TextView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(a70.c.dissatisfied_card);
        kotlin.jvm.internal.j.g(viewFindViewById6, "view.findViewById(R.id.dissatisfied_card)");
        this.dissatisfiedCard = (MaterialCardView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(a70.c.dissatisfied_title);
        kotlin.jvm.internal.j.g(viewFindViewById7, "view.findViewById(R.id.dissatisfied_title)");
        this.dissatisfiedTitle = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(a70.c.rate_detail_card);
        kotlin.jvm.internal.j.g(viewFindViewById8, "view.findViewById(R.id.rate_detail_card)");
        this.feedbackView = viewFindViewById8;
        View viewFindViewById9 = view.findViewById(a70.c.rate_subtitle_text);
        kotlin.jvm.internal.j.g(viewFindViewById9, "view.findViewById(R.id.rate_subtitle_text)");
        this.subtitle = (TextView) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(a70.c.rate_parts_rv);
        kotlin.jvm.internal.j.g(viewFindViewById10, "view.findViewById(R.id.rate_parts_rv)");
        this.recyclerView = (RecyclerView) viewFindViewById10;
        View viewFindViewById11 = view.findViewById(a70.c.suggestions_card);
        kotlin.jvm.internal.j.g(viewFindViewById11, "view.findViewById(R.id.suggestions_card)");
        this.editTextCard = viewFindViewById11;
        View viewFindViewById12 = view.findViewById(a70.c.suggestions_text);
        kotlin.jvm.internal.j.g(viewFindViewById12, "view.findViewById(R.id.suggestions_text)");
        this.editText = (EditText) viewFindViewById12;
        View viewFindViewById13 = view.findViewById(a70.c.rate_submit_btn);
        kotlin.jvm.internal.j.g(viewFindViewById13, "view.findViewById(R.id.rate_submit_btn)");
        this.submitBtn = (Button) viewFindViewById13;
        View viewFindViewById14 = view.findViewById(a70.c.error_text);
        kotlin.jvm.internal.j.g(viewFindViewById14, "view.findViewById(R.id.error_text)");
        this.errorText = (TextView) viewFindViewById14;
        View viewFindViewById15 = view.findViewById(a70.c.scroll_view);
        kotlin.jvm.internal.j.g(viewFindViewById15, "view.findViewById(R.id.scroll_view)");
        this.scrollView = (NestedScrollView) viewFindViewById15;
        MaterialCardView materialCardView = this.satisfiedCard;
        MaterialCardView materialCardView2 = null;
        if (materialCardView == null) {
            kotlin.jvm.internal.j.y("satisfiedCard");
            materialCardView = null;
        }
        Context contextRequireContext = requireContext();
        int i11 = a70.b.iac_shape_rect_rating_bg;
        materialCardView.setBackground(ContextCompat.getDrawable(contextRequireContext, i11));
        MaterialCardView materialCardView3 = this.dissatisfiedCard;
        if (materialCardView3 == null) {
            kotlin.jvm.internal.j.y("dissatisfiedCard");
        } else {
            materialCardView2 = materialCardView3;
        }
        materialCardView2.setBackground(ContextCompat.getDrawable(requireContext(), i11));
    }

    private final boolean rd() {
        if (!TextUtils.isEmpty(this.dissatisfiedCustomText)) {
            String str = this.dissatisfiedCustomText;
            kotlin.jvm.internal.j.e(str);
            if (str.length() > 500) {
                return false;
            }
        }
        return true;
    }

    private final boolean sd() {
        if (!TextUtils.isEmpty(this.satisfiedCustomText)) {
            String str = this.satisfiedCustomText;
            kotlin.jvm.internal.j.e(str);
            if (str.length() > 500) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(RatingDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ce(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(RatingDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ce(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean yd(RatingDialogFragment this$0, TextView textView, int i11, KeyEvent keyEvent) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (6 != i11) {
            return false;
        }
        wb0.a.g(this$0.requireActivity());
        return false;
    }

    public final void Ed(j70.k listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mOnSubmitClickListener = listener;
    }

    @Override // com.tplink.libtpinappmessaging.windowmanager.a
    public String Q4() {
        String simpleName = ModalDialogFragment.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "ModalDialogFragment::class.java.simpleName");
        return simpleName;
    }

    @Override // com.tplink.libtpinappmessaging.windowmanager.a
    public void Y5(com.tplink.libtpinappmessaging.windowmanager.b listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.onWindowDismissListener = listener;
    }

    @Override // com.tplink.libtpinappmessaging.windowmanager.a
    public void Z9(Activity activity, FragmentManager manager) {
        kotlin.jvm.internal.j.h(activity, "activity");
        kotlin.jvm.internal.j.h(manager, "manager");
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        show(manager, Q4());
    }

    public void _$_clearFindViewByIdCache() {
        this.f69722p0.clear();
    }

    public final boolean kd() {
        if (this.isSatisfiedFromUser) {
            return sd();
        }
        if (this.mDissatisfiedStrList.isEmpty()) {
            return true;
        }
        if (!(!this.mDissatisfiedSelectedSet.isEmpty())) {
            return false;
        }
        if (this.mDissatisfiedSelectedSet.contains("Other")) {
            return rd();
        }
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        Serializable serializable2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("page_id") : null;
        if (string == null) {
            string = "";
        }
        this.pageId = string;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE) : null;
        this.titleText = string2 != null ? string2 : "";
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (serializable2 = arguments3.getSerializable("satisfied_content")) != null) {
            RatingContext.SatisfiedContent satisfiedContent = (RatingContext.SatisfiedContent) serializable2;
            this.satisfiedContent = satisfiedContent;
            this.isSatisfiedFeedbackAllowed = satisfiedContent.isEnableCustomEditing();
        }
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (serializable = arguments4.getSerializable("dissatisfied_content")) == null) {
            return;
        }
        RatingContext.SatisfiedContent satisfiedContent2 = (RatingContext.SatisfiedContent) serializable;
        this.dissatisfiedContent = satisfiedContent2;
        this.isDissatisfiedFeedbackAllowed = satisfiedContent2.isEnableCustomEditing();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        List<String> ratingOptions;
        List<String> ratingOptions2;
        kotlin.jvm.internal.j.h(inflater, "inflater");
        Gd();
        View view = inflater.inflate(a70.d.iac_layout_bottomsheet_rate_card_dialog, container, false);
        kotlin.jvm.internal.j.g(view, "view");
        qd(view);
        TextView textView = this.ratingTitle;
        ImageView imageView = null;
        if (textView == null) {
            kotlin.jvm.internal.j.y("ratingTitle");
            textView = null;
        }
        textView.setText(this.titleText);
        TextView textView2 = this.satisfiedTitle;
        if (textView2 == null) {
            kotlin.jvm.internal.j.y("satisfiedTitle");
            textView2 = null;
        }
        RatingContext.SatisfiedContent satisfiedContent = this.satisfiedContent;
        textView2.setText(satisfiedContent != null ? satisfiedContent.getUserAttitude() : null);
        TextView textView3 = this.dissatisfiedTitle;
        if (textView3 == null) {
            kotlin.jvm.internal.j.y("dissatisfiedTitle");
            textView3 = null;
        }
        RatingContext.SatisfiedContent satisfiedContent2 = this.dissatisfiedContent;
        textView3.setText(satisfiedContent2 != null ? satisfiedContent2.getUserAttitude() : null);
        MaterialCardView materialCardView = this.satisfiedCard;
        if (materialCardView == null) {
            kotlin.jvm.internal.j.y("satisfiedCard");
            materialCardView = null;
        }
        materialCardView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RatingDialogFragment.td(this.f69829a, view2);
            }
        });
        MaterialCardView materialCardView2 = this.dissatisfiedCard;
        if (materialCardView2 == null) {
            kotlin.jvm.internal.j.y("dissatisfiedCard");
            materialCardView2 = null;
        }
        materialCardView2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RatingDialogFragment.ud(this.f69830a, view2);
            }
        });
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            kotlin.jvm.internal.j.y("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new FlexboxLayoutManager(getContext()));
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.j.y("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(this.mAdapter);
        RatingContext.SatisfiedContent satisfiedContent3 = this.satisfiedContent;
        if (satisfiedContent3 != null && (ratingOptions2 = satisfiedContent3.getRatingOptions()) != null) {
            this.mSatisfiedStrList.addAll(ratingOptions2);
        }
        RatingContext.SatisfiedContent satisfiedContent4 = this.dissatisfiedContent;
        if (satisfiedContent4 != null && (ratingOptions = satisfiedContent4.getRatingOptions()) != null) {
            this.mDissatisfiedStrList.addAll(ratingOptions);
        }
        EditText editText = this.editText;
        if (editText == null) {
            kotlin.jvm.internal.j.y("editText");
            editText = null;
        }
        editText.addTextChangedListener(new b());
        EditText editText2 = this.editText;
        if (editText2 == null) {
            kotlin.jvm.internal.j.y("editText");
            editText2 = null;
        }
        editText2.setImeActionLabel(getString(a70.e.submit), 6);
        EditText editText3 = this.editText;
        if (editText3 == null) {
            kotlin.jvm.internal.j.y("editText");
            editText3 = null;
        }
        editText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tplink.libtpinappmessaging.view.e
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView4, int i11, KeyEvent keyEvent) {
                return RatingDialogFragment.yd(this.f69831a, textView4, i11, keyEvent);
            }
        });
        this.mAdapter.q(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RatingDialogFragment.Ad(this.f69832a, view2);
            }
        });
        Button button = this.submitBtn;
        if (button == null) {
            kotlin.jvm.internal.j.y("submitBtn");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RatingDialogFragment.Cd(this.f69833a, view2);
            }
        });
        ImageView imageView2 = this.endIv;
        if (imageView2 == null) {
            kotlin.jvm.internal.j.y("endIv");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RatingDialogFragment.Dd(this.f69834a, view2);
            }
        });
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.j.h(dialog, "dialog");
        super.onDismiss(dialog);
        com.tplink.libtpinappmessaging.windowmanager.b bVar = this.onWindowDismissListener;
        if (bVar != null) {
            bVar.onDismiss();
        }
    }

    /* JADX INFO: compiled from: RatingDialogFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/libtpinappmessaging/view/RatingDialogFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (RatingDialogFragment.this.isSatisfiedFromUser) {
                RatingDialogFragment.this.satisfiedCustomText = String.valueOf(editable);
            } else {
                RatingDialogFragment.this.dissatisfiedCustomText = String.valueOf(editable);
            }
            RatingDialogFragment.this.Sd(String.valueOf(editable).length());
            Button button = RatingDialogFragment.this.submitBtn;
            if (button == null) {
                kotlin.jvm.internal.j.y("submitBtn");
                button = null;
            }
            button.setEnabled(RatingDialogFragment.this.kd());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
