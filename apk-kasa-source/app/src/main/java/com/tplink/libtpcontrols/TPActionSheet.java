package com.tplink.libtpcontrols;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.commit451.nativestackblur.NativeStackBlur;
import com.tplink.libtpcontrols.model.ActionSheetParams;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class TPActionSheet extends Fragment implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f68176i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FragmentManager f68169a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f68170b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinearLayout f68171c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LayoutInflater f68172d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f68173e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Activity f68174f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f68175g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f68177k = null;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            TPActionSheet.this.Wc();
            TPActionSheet.this.Uc();
            TPActionSheet.this.f68170b.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Uc() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f68170b, AppEnvironment.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(400L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f68171c, "translationY", r2.getHeight(), 0.0f);
        objectAnimatorOfFloat2.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
    }

    private void Vc(TextView textView, ActionSheetParams actionSheetParams) {
        if (!TextUtils.isEmpty(actionSheetParams.b())) {
            textView.setText(actionSheetParams.b());
        } else if (actionSheetParams.d() != -1) {
            textView.setText(actionSheetParams.d());
        }
        if (actionSheetParams.c() != -1) {
            textView.setTextColor(ContextCompat.getColorStateList(this.f68174f, actionSheetParams.c()));
        }
        if (actionSheetParams.a() > 0) {
            textView.setBackgroundResource(kd());
        }
        if (kd() <= 0 || actionSheetParams.a() > 0) {
            return;
        }
        textView.setBackgroundResource(kd());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wc() {
        View decorView = this.f68177k;
        if (decorView == null) {
            decorView = this.f68174f.getWindow().getDecorView();
        }
        decorView.setDrawingCacheEnabled(true);
        decorView.buildDrawingCache();
        Bitmap drawingCache = decorView.getDrawingCache();
        for (int i11 = 0; i11 < this.f68176i; i11++) {
            Yc(this.f68171c.getChildAt(i11), drawingCache);
        }
        decorView.setDrawingCacheEnabled(false);
    }

    private void Yc(View view, Bitmap bitmap) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, iArr[0], iArr[1], iArr[0] + view.getWidth() > bitmap.getWidth() ? bitmap.getWidth() - iArr[0] : view.getWidth(), iArr[1] + view.getHeight() > bitmap.getHeight() ? bitmap.getHeight() - iArr[1] : view.getHeight());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
        ((ImageView) view.findViewById(i.action_sheet_bg)).setImageDrawable(new BitmapDrawable(getResources(), NativeStackBlur.process(bitmapCreateBitmap, BR.onBoardingViewModel)));
    }

    private int Zc() {
        return Math.abs(wb0.a.c(this.f68174f) - this.f68174f.getWindow().getDecorView().getHeight());
    }

    private Animation cd() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(400L);
        alphaAnimation.setFillAfter(true);
        return alphaAnimation;
    }

    private void gd() {
        ArrayList arrayList = (ArrayList) getArguments().get("ARG_ACTION_SHEET_ITEM_PARAMS_LIST");
        if (arrayList != null) {
            this.f68176i = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            ActionSheetParams actionSheetParams = null;
            ActionSheetParams actionSheetParams2 = null;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ActionSheetParams actionSheetParams3 = (ActionSheetParams) arrayList.get(i11);
                if (actionSheetParams3.e()) {
                    actionSheetParams2 = actionSheetParams3;
                } else if (actionSheetParams3.f()) {
                    actionSheetParams = actionSheetParams3;
                } else {
                    arrayList2.add(actionSheetParams3);
                }
            }
            if (actionSheetParams != null) {
                TextView textView = (TextView) ((ViewGroup) this.f68172d.inflate(j.tpaction_sheet_title, this.f68171c)).getChildAt(0).findViewById(i.action_sheet_item);
                textView.setTag(0);
                Vc(textView, actionSheetParams);
            }
            int i12 = 0;
            while (true) {
                if (i12 >= arrayList2.size()) {
                    break;
                }
                ActionSheetParams actionSheetParams4 = (ActionSheetParams) arrayList2.get(i12);
                int i13 = actionSheetParams == null ? i12 : i12 + 1;
                if (arrayList2.size() != 1 || actionSheetParams2 == null || actionSheetParams != null) {
                    if (arrayList2.size() == 1 && actionSheetParams2 == null && actionSheetParams == null) {
                        Button button = (Button) ((ViewGroup) this.f68172d.inflate(j.tpaction_sheet_single_without_cancel_action, this.f68171c)).getChildAt(i13).findViewById(i.action_sheet_item);
                        button.setTag(0);
                        Vc(button, actionSheetParams4);
                        button.setOnClickListener(this);
                        break;
                    }
                    if (arrayList2.size() == 1 && actionSheetParams2 != null) {
                        Button button2 = (Button) ((ViewGroup) this.f68172d.inflate(j.tpaction_sheet_bottom, this.f68171c)).getChildAt(i13).findViewById(i.action_sheet_item);
                        button2.setTag(0);
                        Vc(button2, actionSheetParams4);
                        button2.setOnClickListener(this);
                        break;
                    }
                    if (arrayList2.size() == 1) {
                        Button button3 = (Button) ((ViewGroup) this.f68172d.inflate(j.tpaction_sheet_bottom_without_cancel_action, this.f68171c)).getChildAt(i13).findViewById(i.action_sheet_item);
                        button3.setTag(0);
                        Vc(button3, actionSheetParams4);
                        button3.setOnClickListener(this);
                        break;
                    }
                    Button button4 = (Button) ((i12 == 0 && actionSheetParams == null) ? ((ViewGroup) this.f68172d.inflate(j.tpaction_sheet_top, this.f68171c)).getChildAt(i13).findViewById(i.action_sheet_item) : (i12 != arrayList2.size() - 1 || actionSheetParams2 == null) ? (i12 == arrayList2.size() - 1 && actionSheetParams2 == null) ? ((ViewGroup) this.f68172d.inflate(j.tpaction_sheet_bottom_without_cancel_action, this.f68171c)).getChildAt(i13).findViewById(i.action_sheet_item) : ((ViewGroup) this.f68172d.inflate(j.tpaction_sheet_middle, this.f68171c)).getChildAt(i13).findViewById(i.action_sheet_item) : ((ViewGroup) this.f68172d.inflate(j.tpaction_sheet_bottom, this.f68171c)).getChildAt(i13).findViewById(i.action_sheet_item));
                    button4.setTag(Integer.valueOf(i12));
                    Vc(button4, actionSheetParams4);
                    button4.setOnClickListener(this);
                    i12++;
                } else {
                    Button button5 = (Button) ((ViewGroup) this.f68172d.inflate(j.tpaction_sheet_single, this.f68171c)).getChildAt(i13).findViewById(i.action_sheet_item);
                    button5.setTag(0);
                    Vc(button5, actionSheetParams4);
                    button5.setOnClickListener(this);
                    break;
                }
            }
            if (actionSheetParams2 != null) {
                Button button6 = (Button) ((ViewGroup) this.f68172d.inflate(j.tpaction_sheet_cancel, this.f68171c)).getChildAt(arrayList.size() - 1).findViewById(i.action_sheet_item);
                button6.setTag(-1);
                Vc(button6, actionSheetParams2);
                button6.setOnClickListener(this);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f68171c.getLayoutParams();
            layoutParams.setMargins(0, 0, 0, Zc());
            this.f68171c.setLayoutParams(layoutParams);
        }
    }

    private Animation jd() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        return translateAnimation;
    }

    private int kd() {
        return getArguments().getInt("ARG_ACTION_SHEET_ITEM_BG_COLOR");
    }

    private boolean pd() {
        return getArguments().getBoolean("ARG_CANCELABLE_ONTOUCHOUTSIDE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            fragmentManager.popBackStack();
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rd() {
        this.f68170b.startAnimation(cd());
        this.f68171c.startAnimation(jd());
        ((ViewGroup) this.f68174f.getWindow().getDecorView()).removeView(this.f68170b);
    }

    public void dismiss() {
        if (this.f68175g) {
            return;
        }
        this.f68175g = true;
        new Handler().post(new Runnable() { // from class: com.tplink.libtpcontrols.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f69105a.qd();
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        int i11 = i.action_sheet_root_view;
        if (id2 != i11 || pd()) {
            dismiss();
            if (view.getId() == i11) {
                this.f68173e = false;
            } else {
                ((Integer) view.getTag()).intValue();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f68174f = getActivity();
        if (bundle != null) {
            this.f68175g = bundle.getBoolean("EXTRA_DISMISSED");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View currentFocus;
        InputMethodManager inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        if (inputMethodManager.isActive() && (currentFocus = getActivity().getCurrentFocus()) != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        this.f68172d = layoutInflater;
        View viewInflate = layoutInflater.inflate(j.tpaction_sheet_main, viewGroup, true);
        this.f68170b = viewInflate;
        viewInflate.setOnClickListener(this);
        this.f68171c = (LinearLayout) this.f68170b.findViewById(i.action_sheet_container);
        gd();
        ((ViewGroup) getActivity().getWindow().getDecorView()).addView(this.f68170b);
        this.f68170b.getViewTreeObserver().addOnPreDrawListener(new a());
        return this.f68170b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f68170b.postDelayed(new Runnable() { // from class: com.tplink.libtpcontrols.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f69103a.rd();
            }
        }, 200L);
        this.f68175g = true;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("EXTRA_DISMISSED", this.f68175g);
    }
}
