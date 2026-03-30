package com.tplink.iot.dailysummary.widget;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.kasa_android.R;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SummaryRetryCreateDialogFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0002\u0011\u0017B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/dailysummary/widget/SummaryRetryCreateDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Landroid/view/View$OnClickListener;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "v", "Lpf0/j;", "onClick", "Lcom/tplink/iot/dailysummary/widget/SummaryRetryCreateDialogFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Jc", "a", "Lcom/tplink/iot/dailysummary/widget/SummaryRetryCreateDialogFragment$b;", "mListener", "<init>", "()V", "c", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SummaryRetryCreateDialogFragment extends DialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private b mListener;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f25363b = new LinkedHashMap();

    /* JADX INFO: compiled from: SummaryRetryCreateDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/dailysummary/widget/SummaryRetryCreateDialogFragment$b;", "", "Lpf0/j;", "a", "b", AbstractAuthentication.cancel, "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a();

        void b();

        void cancel();
    }

    public final void Jc(b listener) {
        j.h(listener, "listener");
        this.mListener = listener;
    }

    public void _$_clearFindViewByIdCache() {
        this.f25363b.clear();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        b bVar;
        j.h(v11, "v");
        int id2 = v11.getId();
        if (id2 == R.id.btn_cancel_retry_summary) {
            b bVar2 = this.mListener;
            if (bVar2 != null) {
                bVar2.cancel();
                return;
            }
            return;
        }
        if (id2 != R.id.btn_go_to_feed_back) {
            if (id2 == R.id.btn_retry_create_summary && (bVar = this.mListener) != null) {
                bVar.a();
                return;
            }
            return;
        }
        b bVar3 = this.mListener;
        if (bVar3 != null) {
            bVar3.b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.dialog_retry_create_summary, container, false);
        j.g(viewInflate, "inflater.inflate(\n      …ontainer, false\n        )");
        viewInflate.findViewById(R.id.btn_retry_create_summary).setOnClickListener(this);
        viewInflate.findViewById(R.id.btn_go_to_feed_back).setOnClickListener(this);
        viewInflate.findViewById(R.id.btn_cancel_retry_summary).setOnClickListener(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
