package com.tplink.iot.view.home.funcguidance;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: NewFunctionGuidanceFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J&\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u001a\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/tplink/iot/view/home/funcguidance/NewFunctionGuidanceFragment;", "Landroidx/fragment/app/Fragment;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "", "a", "Ljava/lang/String;", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "b", FirebaseAnalytics.Param.CONTENT, "c", "hint", "d", "titleTag", "", "e", "I", "imgId", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NewFunctionGuidanceFragment extends Fragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String content;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String hint;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String titleTag;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int imgId;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f50801f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.home.funcguidance.NewFunctionGuidanceFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NewFunctionGuidanceFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0007¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/home/funcguidance/NewFunctionGuidanceFragment$a;", "", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, FirebaseAnalytics.Param.CONTENT, "hint", "", "imgId", "titleTag", "Lcom/tplink/iot/view/home/funcguidance/NewFunctionGuidanceFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final NewFunctionGuidanceFragment a(String title, String content, String hint, int imgId, String titleTag) {
            j.h(title, "title");
            j.h(content, "content");
            j.h(hint, "hint");
            j.h(titleTag, "titleTag");
            NewFunctionGuidanceFragment newFunctionGuidanceFragment = new NewFunctionGuidanceFragment();
            Bundle bundle = new Bundle();
            bundle.putString("arg_title", title);
            bundle.putString("arg_content", content);
            bundle.putString("arg_hint", hint);
            bundle.putInt("arg_img_id", imgId);
            bundle.putString("arg_title_tag", titleTag);
            newFunctionGuidanceFragment.setArguments(bundle);
            return newFunctionGuidanceFragment;
        }

        private Companion() {
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f50801f.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.title = arguments.getString("arg_title");
            this.content = arguments.getString("arg_content");
            this.hint = arguments.getString("arg_hint");
            this.imgId = arguments.getInt("arg_img_id");
            this.titleTag = arguments.getString("arg_title_tag");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_new_function_guidance, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(R.id.tv_title);
        j.g(viewFindViewById, "view.findViewById(R.id.tv_title)");
        View viewFindViewById2 = view.findViewById(R.id.tv_content);
        j.g(viewFindViewById2, "view.findViewById(R.id.tv_content)");
        View viewFindViewById3 = view.findViewById(R.id.tv_hint);
        j.g(viewFindViewById3, "view.findViewById(R.id.tv_hint)");
        TextView textView = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.iv_new_function);
        j.g(viewFindViewById4, "view.findViewById(R.id.iv_new_function)");
        ImageView imageView = (ImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.tag);
        j.g(viewFindViewById5, "view.findViewById(R.id.tag)");
        CardView cardView = (CardView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.tv_tag);
        j.g(viewFindViewById6, "view.findViewById(R.id.tv_tag)");
        TextView textView2 = (TextView) viewFindViewById6;
        ((TextView) viewFindViewById).setText(this.title);
        ((TextView) viewFindViewById2).setText(this.content);
        String str = this.hint;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        String str2 = this.hint;
        boolean z11 = true;
        textView.setVisibility(str2 == null || str2.length() == 0 ? 8 : 0);
        String str3 = this.titleTag;
        if (str3 != null && str3.length() != 0) {
            z11 = false;
        }
        cardView.setVisibility(z11 ? 8 : 0);
        String str4 = this.titleTag;
        textView2.setText(str4 != null ? str4 : "");
        int i11 = this.imgId;
        if (i11 != 0) {
            imageView.setImageResource(i11);
        }
    }
}
