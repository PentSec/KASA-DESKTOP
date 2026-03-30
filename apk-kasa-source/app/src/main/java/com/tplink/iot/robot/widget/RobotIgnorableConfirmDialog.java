package com.tplink.iot.robot.widget;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotIgnorableConfirmDialog.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0002\u0012\u0015B7\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b \u0010!J\u0010\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J$\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0016R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotIgnorableConfirmDialog;", "Landroidx/fragment/app/DialogFragment;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/robot/widget/RobotIgnorableConfirmDialog$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "Jc", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "v", "onClick", "", "a", "Ljava/lang/String;", "mTitleText", "b", "mContentText", "c", "mConfirmText", "d", "mCancelText", "e", "mConfirmAndIgnoreText", "f", "Lcom/tplink/iot/robot/widget/RobotIgnorableConfirmDialog$b;", "mListener", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "i", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotIgnorableConfirmDialog extends DialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String mTitleText;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mContentText;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String mConfirmText;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String mCancelText;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String mConfirmAndIgnoreText;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b mListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f49017g;

    /* JADX INFO: compiled from: RobotIgnorableConfirmDialog.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotIgnorableConfirmDialog$b;", "", "Lpf0/j;", "b", "a", AbstractAuthentication.cancel, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a();

        void b();

        void cancel();
    }

    public RobotIgnorableConfirmDialog(String str, String mContentText, String str2, String str3, String str4) {
        kotlin.jvm.internal.j.h(mContentText, "mContentText");
        this.f49017g = new LinkedHashMap();
        this.mTitleText = str;
        this.mContentText = mContentText;
        this.mConfirmText = str2;
        this.mCancelText = str3;
        this.mConfirmAndIgnoreText = str4;
    }

    public final void Jc(b bVar) {
        this.mListener = bVar;
    }

    public void _$_clearFindViewByIdCache() {
        this.f49017g.clear();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_dialog_robot_confirm_yes) {
            b bVar2 = this.mListener;
            if (bVar2 != null) {
                bVar2.b();
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_dialog_robot_confirm_and_ignore) {
            b bVar3 = this.mListener;
            if (bVar3 != null) {
                bVar3.a();
                return;
            }
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.tv_dialog_robot_confirm_cancel || (bVar = this.mListener) == null) {
            return;
        }
        bVar.cancel();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        pf0.j jVar;
        kotlin.jvm.internal.j.h(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.dialog_robot_ignorable_confirm, container, false);
        kotlin.jvm.internal.j.g(viewInflate, "inflater.inflate(\n      …ontainer, false\n        )");
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_dialog_robot_confirm_title);
        String str = this.mTitleText;
        pf0.j jVar2 = null;
        if (str != null) {
            textView.setText(str);
            textView.setVisibility(0);
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            textView.setVisibility(8);
        }
        ((TextView) viewInflate.findViewById(R.id.tv_dialog_robot_confirm_content)).setText(this.mContentText);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_dialog_robot_confirm_yes);
        String str2 = this.mConfirmText;
        if (str2 != null) {
            textView2.setText(str2);
        }
        textView2.setOnClickListener(this);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.tv_dialog_robot_confirm_and_ignore);
        String str3 = this.mConfirmAndIgnoreText;
        if (str3 != null) {
            textView3.setVisibility(0);
            textView3.setText(str3);
            textView3.setOnClickListener(this);
            jVar2 = pf0.j.f86523a;
        }
        if (jVar2 == null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.tv_dialog_robot_confirm_cancel);
        String str4 = this.mCancelText;
        if (str4 != null) {
            textView4.setText(str4);
        }
        textView4.setOnClickListener(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
