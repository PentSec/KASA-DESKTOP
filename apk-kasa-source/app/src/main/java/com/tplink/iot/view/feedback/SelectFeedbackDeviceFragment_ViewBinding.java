package com.tplink.iot.view.feedback;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import com.tplink.iot.view.ipcamera.widget.tipsbar.TipsBar;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class SelectFeedbackDeviceFragment_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SelectFeedbackDeviceFragment f50173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f50174c;

    class a extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SelectFeedbackDeviceFragment f50175c;

        a(SelectFeedbackDeviceFragment selectFeedbackDeviceFragment) {
            this.f50175c = selectFeedbackDeviceFragment;
        }

        @Override // b.b
        public void b(View view) {
            this.f50175c.feedback();
        }
    }

    @UiThread
    public SelectFeedbackDeviceFragment_ViewBinding(SelectFeedbackDeviceFragment selectFeedbackDeviceFragment, View view) {
        this.f50173b = selectFeedbackDeviceFragment;
        selectFeedbackDeviceFragment.mToolbar = (Toolbar) b.c.d(view, R.id.toolbar, "field 'mToolbar'", Toolbar.class);
        selectFeedbackDeviceFragment.mToolbarTitle = (TextView) b.c.d(view, R.id.toolbar_title, "field 'mToolbarTitle'", TextView.class);
        selectFeedbackDeviceFragment.mSelectFeedbackDeviceRV = (RecyclerView) b.c.d(view, R.id.recycle_select_feedback_device_list, "field 'mSelectFeedbackDeviceRV'", RecyclerView.class);
        View viewC = b.c.c(view, R.id.btn_feedback_device, "field 'mFeedbackBtn' and method 'feedback'");
        selectFeedbackDeviceFragment.mFeedbackBtn = (TextView) b.c.b(viewC, R.id.btn_feedback_device, "field 'mFeedbackBtn'", TextView.class);
        this.f50174c = viewC;
        viewC.setOnClickListener(new a(selectFeedbackDeviceFragment));
        selectFeedbackDeviceFragment.mTipsBar = (TipsBar) b.c.d(view, R.id.tips_bar, "field 'mTipsBar'", TipsBar.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        SelectFeedbackDeviceFragment selectFeedbackDeviceFragment = this.f50173b;
        if (selectFeedbackDeviceFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f50173b = null;
        selectFeedbackDeviceFragment.mToolbar = null;
        selectFeedbackDeviceFragment.mToolbarTitle = null;
        selectFeedbackDeviceFragment.mSelectFeedbackDeviceRV = null;
        selectFeedbackDeviceFragment.mFeedbackBtn = null;
        selectFeedbackDeviceFragment.mTipsBar = null;
        this.f50174c.setOnClickListener(null);
        this.f50174c = null;
    }
}
