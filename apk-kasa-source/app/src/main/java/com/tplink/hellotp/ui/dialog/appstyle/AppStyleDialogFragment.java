package com.tplink.hellotp.ui.dialog.appstyle;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import com.tplink.hellotp.ui.TriggeredStateContainerView;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class AppStyleDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f22488p = "AppStyleDialogFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private mn.a f22489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f22490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f22491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private ImageView f22492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private TextView f22493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Button f22494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f22495g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TriggeredStateContainerView f22496i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DialogInterface.OnDismissListener f22497k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f22498o;

    class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f22499a;

        a(View view) {
            this.f22499a = view;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f22499a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (AppStyleDialogFragment.this.getDialog().getWindow() == null) {
                return true;
            }
            WindowManager.LayoutParams attributes = AppStyleDialogFragment.this.getDialog().getWindow().getAttributes();
            attributes.width = AppStyleDialogFragment.this.f22489a.b();
            attributes.height = AppStyleDialogFragment.this.f22489a.f();
            AppStyleDialogFragment.this.getDialog().getWindow().setAttributes(attributes);
            return true;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AppStyleDialogFragment.this.f22498o != null) {
                AppStyleDialogFragment.this.f22498o.onClick(view);
            }
            AppStyleDialogFragment.this.dismiss();
        }
    }

    private void Pc() {
        mn.a aVar = this.f22489a;
        if (aVar != null) {
            Wc(aVar);
            cd(this.f22489a);
            Zc(this.f22489a);
            jd(this.f22489a);
            Vc(this.f22489a);
        }
    }

    private void Rc() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("EXTRA_VIEW_MODEL");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            try {
                this.f22489a = (mn.a) JsonUtils.c(string, com.tplink.hellotp.ui.dialog.appstyle.b.class);
            } catch (Exception e11) {
                r.b(f22488p, Log.getStackTraceString(e11));
            }
        }
    }

    public static AppStyleDialogFragment Tc(mn.a aVar) {
        AppStyleDialogFragment appStyleDialogFragment = new AppStyleDialogFragment();
        Bundle bundle = new Bundle();
        try {
            String strP = JsonUtils.p((com.tplink.hellotp.ui.dialog.appstyle.b) aVar);
            if (!TextUtils.isEmpty(strP)) {
                bundle.putString("EXTRA_VIEW_MODEL", strP);
            }
        } catch (Exception e11) {
            r.b(f22488p, Log.getStackTraceString(e11));
        }
        appStyleDialogFragment.setArguments(bundle);
        return appStyleDialogFragment;
    }

    private void Vc(mn.a aVar) {
        if (TextUtils.isEmpty(aVar.g())) {
            return;
        }
        this.f22494f.setText(aVar.g());
    }

    private void Wc(mn.a aVar) {
        if (TextUtils.isEmpty(aVar.a())) {
            this.f22490b.setVisibility(4);
            return;
        }
        this.f22490b.setVisibility(0);
        this.f22490b.setText(aVar.a());
    }

    private void Zc(mn.a aVar) {
        if (this.f22492d == null) {
            return;
        }
        if (aVar.e() > 0) {
            int iE = aVar.e();
            this.f22492d.setVisibility(0);
            this.f22492d.setImageResource(iE);
        } else {
            if (this.f22495g == null) {
                this.f22492d.setVisibility(4);
                return;
            }
            this.f22492d.setVisibility(0);
            this.f22492d.setImageDrawable(this.f22495g);
            this.f22496i.setActivated(true);
        }
    }

    private void cd(mn.a aVar) {
        if (TextUtils.isEmpty(aVar.c())) {
            this.f22491c.setVisibility(4);
            return;
        }
        this.f22491c.setVisibility(0);
        this.f22491c.setText(aVar.c());
    }

    private void jd(mn.a aVar) {
        if (this.f22493e == null) {
            return;
        }
        if (TextUtils.isEmpty(aVar.h())) {
            this.f22493e.setVisibility(4);
            return;
        }
        this.f22493e.setVisibility(0);
        this.f22493e.setText(aVar.h());
    }

    public void Uc(View.OnClickListener onClickListener) {
        this.f22498o = onClickListener;
    }

    public void Yc(Drawable drawable) {
        this.f22495g = drawable;
    }

    public void gd(DialogInterface.OnDismissListener onDismissListener) {
        this.f22497k = onDismissListener;
    }

    public void kd(AppCompatActivity appCompatActivity) {
        try {
            show(appCompatActivity.getSupportFragmentManager(), f22488p);
        } catch (IllegalStateException e11) {
            r.g(f22488p, Log.getStackTraceString(e11));
        }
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
        Rc();
        int iD = j.dialog_app_style;
        mn.a aVar = this.f22489a;
        if (aVar != null && aVar.d() > 0) {
            iD = this.f22489a.d();
        }
        View viewInflate = layoutInflater.inflate(iD, viewGroup);
        viewInflate.getViewTreeObserver().addOnPreDrawListener(new a(viewInflate));
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.f22497k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f22490b = (TextView) view.findViewById(i.dialog_title_text);
        this.f22491c = (TextView) view.findViewById(i.dialog_main_text);
        this.f22492d = (ImageView) view.findViewById(i.dialog_main_image);
        this.f22493e = (TextView) view.findViewById(i.dialog_sub_text);
        this.f22496i = (TriggeredStateContainerView) view.findViewById(i.triggered_container_view);
        Button button = (Button) view.findViewById(i.actionButton);
        this.f22494f = button;
        button.setOnClickListener(new b());
        Pc();
    }
}
