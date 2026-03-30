package com.tplink.iot.robot.widget;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.databinding.FragmentRobotAboutMapManagementBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotAboutMapManagementBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u001f\u0010 J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0016J\u0012\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013R\u0016\u0010\u0018\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotAboutMapManagementBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentRobotAboutMapManagementBinding;", "Landroid/view/View$OnClickListener;", "Landroid/widget/ImageView;", "imageView", "Landroid/view/View;", "answerView", "", "showAnswer", "Lpf0/j;", "Zc", "", "getLayoutId", "initView", "view", "onClick", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Landroidx/fragment/app/FragmentManager;", "fm", "cd", "g", "Z", "showAnswer1", "i", "showAnswer2", "k", "showAnswer3", "o", "Landroidx/fragment/app/FragmentManager;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotAboutMapManagementBottomFragment extends BaseBottomSheetFragment<FragmentRobotAboutMapManagementBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean showAnswer1;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean showAnswer2;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean showAnswer3;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private FragmentManager fm;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f48931p = new LinkedHashMap();

    private final void Zc(ImageView imageView, View view, boolean z11) {
        imageView.setImageResource(z11 ? R.mipmap.ic_collapse : R.mipmap.ic_unfold);
        view.setVisibility(z11 ? 0 : 8);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f48931p.clear();
    }

    public final void cd(FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        this.fm = fm2;
        showSingle(fm2);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_about_map_management;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(true).skipCollapsed(true).cancelable(true).hideable(true).draggable(false);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().d(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = getMBinding().f33927c.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            dismissAllowingStateLoss();
            return;
        }
        int id3 = getMBinding().f33937r.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            FragmentManager fragmentManager = this.fm;
            if (fragmentManager != null) {
                RobotAboutMapDetailBottomFragment.INSTANCE.a(R.string.robot_map_smart_optimize, R.mipmap.img_robot_map_optimize, R.string.robot_map_smart_optimize_tip2).Zc(fragmentManager);
                return;
            }
            return;
        }
        int id4 = getMBinding().f33936q.getId();
        if (numValueOf != null && numValueOf.intValue() == id4) {
            FragmentManager fragmentManager2 = this.fm;
            if (fragmentManager2 != null) {
                RobotAboutMapDetailBottomFragment.INSTANCE.a(R.string.robot_map_edit, R.mipmap.img_robot_edit_map, R.string.robot_map_edit_tip).Zc(fragmentManager2);
                return;
            }
            return;
        }
        int id5 = getMBinding().H.getId();
        if (numValueOf != null && numValueOf.intValue() == id5) {
            this.showAnswer1 = !this.showAnswer1;
            this.showAnswer2 = false;
            this.showAnswer3 = false;
            AppCompatImageView appCompatImageView = getMBinding().f33930f;
            kotlin.jvm.internal.j.g(appCompatImageView, "mBinding.ivQuestion1");
            TextView textView = getMBinding().f33938s;
            kotlin.jvm.internal.j.g(textView, "mBinding.tvAnswer1");
            Zc(appCompatImageView, textView, this.showAnswer1);
            AppCompatImageView appCompatImageView2 = getMBinding().f33931g;
            kotlin.jvm.internal.j.g(appCompatImageView2, "mBinding.ivQuestion2");
            TextView textView2 = getMBinding().f33939v;
            kotlin.jvm.internal.j.g(textView2, "mBinding.tvAnswer2");
            Zc(appCompatImageView2, textView2, this.showAnswer2);
            AppCompatImageView appCompatImageView3 = getMBinding().f33932i;
            kotlin.jvm.internal.j.g(appCompatImageView3, "mBinding.ivQuestion3");
            TextView textView3 = getMBinding().f33940w;
            kotlin.jvm.internal.j.g(textView3, "mBinding.tvAnswer3");
            Zc(appCompatImageView3, textView3, this.showAnswer3);
            return;
        }
        int id6 = getMBinding().I.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            this.showAnswer1 = false;
            this.showAnswer2 = !this.showAnswer2;
            this.showAnswer3 = false;
            AppCompatImageView appCompatImageView4 = getMBinding().f33930f;
            kotlin.jvm.internal.j.g(appCompatImageView4, "mBinding.ivQuestion1");
            TextView textView4 = getMBinding().f33938s;
            kotlin.jvm.internal.j.g(textView4, "mBinding.tvAnswer1");
            Zc(appCompatImageView4, textView4, this.showAnswer1);
            AppCompatImageView appCompatImageView5 = getMBinding().f33931g;
            kotlin.jvm.internal.j.g(appCompatImageView5, "mBinding.ivQuestion2");
            TextView textView5 = getMBinding().f33939v;
            kotlin.jvm.internal.j.g(textView5, "mBinding.tvAnswer2");
            Zc(appCompatImageView5, textView5, this.showAnswer2);
            AppCompatImageView appCompatImageView6 = getMBinding().f33932i;
            kotlin.jvm.internal.j.g(appCompatImageView6, "mBinding.ivQuestion3");
            TextView textView6 = getMBinding().f33940w;
            kotlin.jvm.internal.j.g(textView6, "mBinding.tvAnswer3");
            Zc(appCompatImageView6, textView6, this.showAnswer3);
            return;
        }
        int id7 = getMBinding().L.getId();
        if (numValueOf != null && numValueOf.intValue() == id7) {
            this.showAnswer1 = false;
            this.showAnswer2 = false;
            this.showAnswer3 = !this.showAnswer3;
            AppCompatImageView appCompatImageView7 = getMBinding().f33930f;
            kotlin.jvm.internal.j.g(appCompatImageView7, "mBinding.ivQuestion1");
            TextView textView7 = getMBinding().f33938s;
            kotlin.jvm.internal.j.g(textView7, "mBinding.tvAnswer1");
            Zc(appCompatImageView7, textView7, this.showAnswer1);
            AppCompatImageView appCompatImageView8 = getMBinding().f33931g;
            kotlin.jvm.internal.j.g(appCompatImageView8, "mBinding.ivQuestion2");
            TextView textView8 = getMBinding().f33939v;
            kotlin.jvm.internal.j.g(textView8, "mBinding.tvAnswer2");
            Zc(appCompatImageView8, textView8, this.showAnswer2);
            AppCompatImageView appCompatImageView9 = getMBinding().f33932i;
            kotlin.jvm.internal.j.g(appCompatImageView9, "mBinding.ivQuestion3");
            TextView textView9 = getMBinding().f33940w;
            kotlin.jvm.internal.j.g(textView9, "mBinding.tvAnswer3");
            Zc(appCompatImageView9, textView9, this.showAnswer3);
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
