package com.tplink.iot.kasaapprating.presentation;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.util.r;
import com.tplink.iot.kasaapprating.tracking.Event;
import com.tplink.iot.kasaapprating.tracking.PromptInteraction;
import com.tplink.kasa_android.R;
import io.techery.properratingbar.ProperRatingBar;
import io.techery.properratingbar.e;

/* JADX INFO: loaded from: classes4.dex */
public class AppRatingDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f42097d = "AppRatingDialogFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f42098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ProperRatingBar f42099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f42100c = new a();

    class a implements e {
        a() {
        }

        @Override // io.techery.properratingbar.e
        public void a(ProperRatingBar properRatingBar) {
            boolean zVc = AppRatingDialogFragment.this.Vc(properRatingBar);
            int rating = properRatingBar.getRating();
            xr.a.a().f(Event.USER_RATING_EVENT, Integer.valueOf(rating));
            if (zVc) {
                AppRatingDialogFragment.this.Uc();
                AppRatingDialogFragment.this.cd(rating);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            xr.a.a().f(Event.PROMPT_INTERACTION_EVENT, PromptInteraction.USER_DECLINED_APP_RATING.getValue());
            AppRatingDialogFragment.this.dismiss();
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f42103a;

        c(boolean z11) {
            this.f42103a = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            AppRatingDialogFragment.this.dismiss();
            if (this.f42103a) {
                AppRatingDialogFragment.this.Yc();
            } else {
                AppRatingDialogFragment.this.Zc();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Uc() {
        this.f42099b.setClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Vc(ProperRatingBar properRatingBar) {
        return properRatingBar != null && properRatingBar.getRating() > 0;
    }

    public static AppRatingDialogFragment Wc() {
        AppRatingDialogFragment appRatingDialogFragment = new AppRatingDialogFragment();
        appRatingDialogFragment.setArguments(new Bundle());
        return appRatingDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Yc() {
        new com.tplink.iot.kasaapprating.presentation.b().b(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zc() {
        new com.tplink.iot.kasaapprating.presentation.a().b(getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cd(int i11) {
        View view = getView();
        if (view != null) {
            view.postDelayed(new c(i11 > 4), 300L);
        }
    }

    public void gd(FragmentActivity fragmentActivity) {
        try {
            show(fragmentActivity.getSupportFragmentManager(), f42097d);
            xr.a.a().f(Event.PROMPT_SHOWN_DATE_EVENT, Long.valueOf(System.currentTimeMillis()));
        } catch (IllegalStateException e11) {
            r.g(f42097d, Log.getStackTraceString(e11));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        xr.a.a().f(Event.PROMPT_INTERACTION_EVENT, PromptInteraction.USER_DECLINED_APP_RATING.getValue());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.getWindow().requestFeature(1);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.dialog_app_rating, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f42098a = view.findViewById(R.id.closeButton);
        this.f42099b = (ProperRatingBar) view.findViewById(R.id.ratingBar);
        this.f42098a.setOnClickListener(new b());
        this.f42099b.setListener(this.f42100c);
    }
}
