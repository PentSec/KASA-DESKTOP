package com.tplink.iot.widget.actionsheet;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tplink.iot.databinding.LayoutBottomActionSheetBinding;
import com.tplink.iot.widget.actionsheet.BottomActionSheet;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BottomActionSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u001b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b?\u0010@J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u000f\u001a\u00020\u0003H\u0002J$\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0001\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0015\u001a\u00020\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\u0014\u0010\u0019\u001a\u00020\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017J\u0010\u0010\u001a\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007J%\u0010\u001d\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010 \u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u00102\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b \u0010\u001eJ\u000e\u0010\"\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u000bJ\u000e\u0010$\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u000bJ\b\u0010&\u001a\u00020%H\u0016R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010/R\u0016\u00107\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b6\u00102R\u0016\u0010:\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010)¨\u0006B"}, d2 = {"Lcom/tplink/iot/widget/actionsheet/BottomActionSheet;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/LayoutBottomActionSheetBinding;", "Lpf0/j;", "ud", "Landroid/widget/TextView;", "tv", "Lfz/a;", "item", "sd", "yd", "", "visible", "rd", "Dd", "Ad", "", "text", "", "textColor", "Cd", "getLayoutId", "initView", "", "items", "cd", "gd", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "colorId", "qd", "(Ljava/lang/String;Ljava/lang/Integer;)V", HitTask.PushType.MESSAGE, "jd", "cancelable", "kd", "hideable", "pd", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "", "g", "Ljava/util/List;", "mItems", "i", "Lfz/a;", "mBottomItem", "k", "Ljava/lang/String;", "mTitle", "o", "I", "mTitleColorId", "p", "mMessage", "q", "mMessageColorId", "r", "Z", "mCancelable", "s", "mHideable", "v", "mActionViews", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BottomActionSheet extends BaseBottomSheetFragment<LayoutBottomActionSheetBinding> {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private fz.a mBottomItem;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mTitle;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String mMessage;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean mCancelable;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean mHideable;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f62824w = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<fz.a> mItems = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @ColorRes
    private int mTitleColorId = R.color.common_iot_dark_black;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @ColorRes
    private int mMessageColorId = R.color.common_iot_dark_black;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final List<TextView> mActionViews = new ArrayList();

    /* JADX INFO: compiled from: BottomActionSheet.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b&\u0010'J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\t\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\rJ\u0006\u0010\u0013\u001a\u00020\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015R \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0016\u0010#\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\"R\u0016\u0010%\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"¨\u0006("}, d2 = {"Lcom/tplink/iot/widget/actionsheet/BottomActionSheet$a;", "", "Lfz/a;", "item", "a", "b", "d", "", "textId", "g", "", "text", "h", "", "cancelable", "e", "hideable", "f", "Lcom/tplink/iot/widget/actionsheet/BottomActionSheet;", "c", "Landroid/content/Context;", "Landroid/content/Context;", "mContext", "", "Ljava/util/Map;", "mActionSheetItemMap", "Lfz/a;", "mBottomActionItem", "Ljava/lang/String;", "_title", "Ljava/lang/Integer;", "_titleColorId", "_message", "_messageColorId", "Z", "_cancelable", "i", "_hideable", "<init>", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Context mContext;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Map<Integer, fz.a> mActionSheetItemMap;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private fz.a mBottomActionItem;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private String _title;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private Integer _titleColorId;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private String _message;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private Integer _messageColorId;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private boolean _cancelable;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private boolean _hideable;

        public a(Context mContext) {
            j.h(mContext, "mContext");
            this.mContext = mContext;
            this.mActionSheetItemMap = new LinkedHashMap();
        }

        public final a a(fz.a item) {
            j.h(item, "item");
            this.mActionSheetItemMap.put(1, item);
            return this;
        }

        public final a b(fz.a item) {
            j.h(item, "item");
            this.mActionSheetItemMap.put(2, item);
            return this;
        }

        public final BottomActionSheet c() {
            List listG0 = CollectionsKt___CollectionsKt.g0(this.mActionSheetItemMap.keySet());
            ArrayList arrayList = new ArrayList();
            Iterator it = listG0.iterator();
            while (it.hasNext()) {
                fz.a aVar = this.mActionSheetItemMap.get(Integer.valueOf(((Number) it.next()).intValue()));
                if (aVar != null) {
                    arrayList.add(aVar);
                }
            }
            BottomActionSheet bottomActionSheet = new BottomActionSheet();
            bottomActionSheet.qd(this._title, this._titleColorId);
            bottomActionSheet.jd(this._message, this._messageColorId);
            bottomActionSheet.cd(arrayList);
            bottomActionSheet.gd(this.mBottomActionItem);
            bottomActionSheet.kd(this._cancelable);
            bottomActionSheet.pd(this._hideable);
            return bottomActionSheet;
        }

        public final a d(fz.a item) {
            this.mBottomActionItem = item;
            return this;
        }

        public final a e(boolean cancelable) {
            this._cancelable = cancelable;
            return this;
        }

        public final a f(boolean hideable) {
            this._hideable = hideable;
            return this;
        }

        public final a g(@StringRes int textId) {
            this._message = this.mContext.getString(textId);
            return this;
        }

        public final a h(String text) {
            j.h(text, "text");
            this._message = text;
            return this;
        }
    }

    private final void Ad() {
        TextView textView = getMBinding().f36855i;
        j.g(textView, "mBinding.tvMessage");
        Cd(textView, this.mMessage, this.mMessageColorId);
    }

    private final void Cd(TextView textView, String str, @ColorRes int i11) {
        if (str == null || str.length() == 0) {
            textView.setText("");
            textView.setTextColor(ContextCompat.getColor(requireContext(), i11));
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            textView.setTextColor(ContextCompat.getColor(requireContext(), i11));
            textView.setVisibility(0);
        }
    }

    private final void Dd() {
        TextView textView = getMBinding().f36856k;
        j.g(textView, "mBinding.tvTitle");
        Cd(textView, this.mTitle, this.mTitleColorId);
        View view = getMBinding().f36849b;
        j.g(view, "mBinding.placeholderTop");
        TextView textView2 = getMBinding().f36856k;
        j.g(textView2, "mBinding.tvTitle");
        view.setVisibility((textView2.getVisibility() == 0) ^ true ? 0 : 8);
    }

    private final void rd(boolean z11) {
        LayoutBottomActionSheetBinding mBinding = getMBinding();
        TextView tvActionBottom = mBinding.f36854g;
        j.g(tvActionBottom, "tvActionBottom");
        tvActionBottom.setVisibility(z11 ? 0 : 8);
        View dividerBottom = mBinding.f36848a;
        j.g(dividerBottom, "dividerBottom");
        dividerBottom.setVisibility(z11 ? 0 : 8);
    }

    private final void sd(TextView textView, final fz.a aVar) {
        int color;
        String text = aVar.getText();
        if (text == null) {
            Integer textId = aVar.getTextId();
            text = getString(textId != null ? textId.intValue() : R.string.common_ok);
            j.g(text, "getString(item.textId ?: R.string.common_ok)");
        }
        Integer textColor = aVar.getTextColor();
        if (textColor != null) {
            color = textColor.intValue();
        } else {
            Context contextRequireContext = requireContext();
            Integer textColorId = aVar.getTextColorId();
            color = ContextCompat.getColor(contextRequireContext, textColorId != null ? textColorId.intValue() : R.color.common_iot_main_blue);
        }
        textView.setText(text);
        textView.setTextColor(color);
        textView.setOnClickListener(new View.OnClickListener() { // from class: fz.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomActionSheet.td(this.f76214a, aVar, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(BottomActionSheet this$0, fz.a item, View view) {
        j.h(this$0, "this$0");
        j.h(item, "$item");
        this$0.dismissAllowingStateLoss();
        View.OnClickListener onClickListener = item.getOnClickListener();
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    private final void ud() {
        Iterator<T> it = this.mActionViews.iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setVisibility(8);
        }
        int i11 = 0;
        for (Object obj : CollectionsKt___CollectionsKt.k0(this.mItems, this.mActionViews.size())) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            TextView textView = this.mActionViews.get(i11);
            textView.setVisibility(0);
            sd(textView, (fz.a) obj);
            i11 = i12;
        }
    }

    private final void yd() {
        rd(this.mBottomItem != null);
        fz.a aVar = this.mBottomItem;
        if (aVar != null) {
            TextView textView = getMBinding().f36854g;
            j.g(textView, "mBinding.tvActionBottom");
            sd(textView, aVar);
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f62824w.clear();
    }

    public final void cd(List<fz.a> items) {
        j.h(items, "items");
        this.mItems.clear();
        this.mItems.addAll(items);
        if (isVisible()) {
            ud();
        }
    }

    public final void gd(fz.a aVar) {
        this.mBottomItem = aVar;
        if (isVisible()) {
            yd();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.layout_bottom_action_sheet;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().cancelable(this.mCancelable).hideable(this.mHideable).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        List<TextView> list = this.mActionViews;
        TextView textView = getMBinding().f36850c;
        j.g(textView, "mBinding.tvAction1");
        list.add(textView);
        TextView textView2 = getMBinding().f36851d;
        j.g(textView2, "mBinding.tvAction2");
        list.add(textView2);
        TextView textView3 = getMBinding().f36852e;
        j.g(textView3, "mBinding.tvAction3");
        list.add(textView3);
        TextView textView4 = getMBinding().f36853f;
        j.g(textView4, "mBinding.tvAction4");
        list.add(textView4);
        Dd();
        Ad();
        ud();
        yd();
    }

    public final void jd(String message, @ColorRes Integer colorId) {
        this.mMessage = message;
        if (colorId != null) {
            this.mMessageColorId = colorId.intValue();
        }
        if (isVisible()) {
            Ad();
        }
    }

    public final void kd(boolean z11) {
        this.mCancelable = z11;
        setCancelable(z11);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void pd(boolean z11) {
        this.mHideable = z11;
        BottomSheetBehavior<FrameLayout> behavior = getBehavior();
        if (behavior == null) {
            return;
        }
        behavior.setHideable(z11);
    }

    public final void qd(String title, @ColorRes Integer colorId) {
        this.mTitle = title;
        if (colorId != null) {
            this.mTitleColorId = colorId.intValue();
        }
        if (isVisible()) {
            Dd();
        }
    }
}
