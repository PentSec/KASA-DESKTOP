package com.tplink.iot.dailysummary.widget;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SummaryExpiredDialogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0003\u0012\u001b\u0015B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J$\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0016R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/dailysummary/widget/SummaryExpiredDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/dailysummary/widget/SummaryExpiredDialogFragment$b;", "summaryExpiredDialogListener", "Lpf0/j;", "Jc", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "v", "onClick", "Lcom/tplink/iot/dailysummary/widget/SummaryExpiredDialogFragment$ExpiredStatus;", "a", "Lcom/tplink/iot/dailysummary/widget/SummaryExpiredDialogFragment$ExpiredStatus;", "mExpiredStatus", "b", "Lcom/tplink/iot/dailysummary/widget/SummaryExpiredDialogFragment$b;", "mSummaryExpiredDialogListener", "<init>", "(Lcom/tplink/iot/dailysummary/widget/SummaryExpiredDialogFragment$ExpiredStatus;)V", "d", "ExpiredStatus", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryExpiredDialogFragment extends DialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ExpiredStatus mExpiredStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private b mSummaryExpiredDialogListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f25357c;

    /* JADX INFO: compiled from: SummaryExpiredDialogFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/dailysummary/widget/SummaryExpiredDialogFragment$ExpiredStatus;", "", "(Ljava/lang/String;I)V", "STATUS_OPEN_AUTO_CREATE", "STATUS_CLOSE_AUTO_CREATE", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ExpiredStatus {
        STATUS_OPEN_AUTO_CREATE,
        STATUS_CLOSE_AUTO_CREATE
    }

    /* JADX INFO: compiled from: SummaryExpiredDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/dailysummary/widget/SummaryExpiredDialogFragment$b;", "", "Lpf0/j;", AbstractAuthentication.cancel, "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a();

        void cancel();
    }

    /* JADX INFO: compiled from: SummaryExpiredDialogFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25358a;

        static {
            int[] iArr = new int[ExpiredStatus.values().length];
            try {
                iArr[ExpiredStatus.STATUS_CLOSE_AUTO_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExpiredStatus.STATUS_OPEN_AUTO_CREATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f25358a = iArr;
        }
    }

    public SummaryExpiredDialogFragment(ExpiredStatus mExpiredStatus) {
        j.h(mExpiredStatus, "mExpiredStatus");
        this.f25357c = new LinkedHashMap();
        this.mExpiredStatus = mExpiredStatus;
    }

    public final void Jc(b summaryExpiredDialogListener) {
        j.h(summaryExpiredDialogListener, "summaryExpiredDialogListener");
        this.mSummaryExpiredDialogListener = summaryExpiredDialogListener;
    }

    public void _$_clearFindViewByIdCache() {
        this.f25357c.clear();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_dialog_summary_expired_open_auto_create) {
            b bVar2 = this.mSummaryExpiredDialogListener;
            if (bVar2 != null) {
                bVar2.a();
                return;
            }
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.btn_dialog_summary_expired_ok || (bVar = this.mSummaryExpiredDialogListener) == null) {
            return;
        }
        bVar.cancel();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String string;
        j.h(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.dialog_summary_expired, container, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_dialog_summary_expired);
        ExpiredStatus expiredStatus = this.mExpiredStatus;
        int[] iArr = c.f25358a;
        int i11 = iArr[expiredStatus.ordinal()];
        if (i11 == 1) {
            string = getString(R.string.daily_summary_expired_dialog_not_open_auto_create, 3);
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            string = getString(R.string.daily_summary_expired_dialog_open_auto_create);
        }
        textView.setText(string);
        View viewFindViewById = viewInflate.findViewById(R.id.btn_dialog_summary_expired_open_auto_create);
        int i12 = iArr[this.mExpiredStatus.ordinal()];
        if (i12 == 1) {
            viewFindViewById.setVisibility(0);
            viewFindViewById.setOnClickListener(this);
        } else if (i12 == 2) {
            viewFindViewById.setVisibility(8);
            viewFindViewById.setOnClickListener(null);
        }
        viewInflate.findViewById(R.id.btn_dialog_summary_expired_ok).setOnClickListener(this);
        j.g(viewInflate, "inflater.inflate(\n      …DialogFragment)\n        }");
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
