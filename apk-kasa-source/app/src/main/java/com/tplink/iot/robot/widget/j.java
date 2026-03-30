package com.tplink.iot.robot.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.kasa_android.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotCleanErrorPopup.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0018\u0010\u0019J\"\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\nR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/robot/widget/j;", "Landroid/widget/PopupWindow;", "Landroid/view/View;", "view", "", "xOffset", "yOffset", "Lpf0/j;", "a", "Landroid/app/Activity;", "Landroid/app/Activity;", "mActivity", "", "", "b", "Ljava/util/List;", "mErrorMsg", "c", "Landroid/view/View;", "mRootView", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "mErrorTv", "<init>", "(Landroid/app/Activity;Ljava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class j extends PopupWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Activity mActivity;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<String> mErrorMsg;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final View mRootView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final TextView mErrorTv;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Activity mActivity, List<String> mErrorMsg) {
        super(mActivity);
        kotlin.jvm.internal.j.h(mActivity, "mActivity");
        kotlin.jvm.internal.j.h(mErrorMsg, "mErrorMsg");
        this.mActivity = mActivity;
        this.mErrorMsg = mErrorMsg;
        Object systemService = mActivity.getSystemService("layout_inflater");
        kotlin.jvm.internal.j.f(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.layout_robot_clean_error_popup, (ViewGroup) null);
        kotlin.jvm.internal.j.g(viewInflate, "inflater.inflate(R.layou…_clean_error_popup, null)");
        this.mRootView = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.tv_popup_content);
        TextView textView = (TextView) viewFindViewById;
        StringBuilder sb2 = new StringBuilder();
        Iterator<T> it = mErrorMsg.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append("\n");
        }
        textView.setText(sb2.toString());
        kotlin.jvm.internal.j.g(viewFindViewById, "mRootView.findViewById<T…)\n            }\n        }");
        this.mErrorTv = textView;
        View view = this.mRootView;
        view.measure(0, 0);
        setHeight(view.getMeasuredHeight());
        setWidth(view.getMeasuredWidth());
        setContentView(view);
        setBackgroundDrawable(ContextCompat.getDrawable(this.mActivity, R.drawable.bg_common_transparent));
        setClippingEnabled(false);
    }

    @SuppressLint({"RtlHardcoded"})
    public final void a(View view, int i11, int i12) {
        setAnimationStyle(R.style.popup_bottom_style);
        showAtLocation(view, 51, i11 - va0.a.r(30, this.mActivity), (i12 - getHeight()) + va0.a.r(72, this.mActivity));
    }
}
