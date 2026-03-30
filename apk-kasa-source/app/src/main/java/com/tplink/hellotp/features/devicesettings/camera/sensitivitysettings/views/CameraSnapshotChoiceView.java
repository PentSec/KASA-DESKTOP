package com.tplink.hellotp.features.devicesettings.camera.sensitivitysettings.views;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.ui.singlechoicelistitemview.ListItemViewWithCheckBox;
import java.util.ArrayList;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CameraSnapshotChoiceView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ListItemViewWithCheckBox f16712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListItemViewWithCheckBox f16713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f16714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PrivacyMode f16715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f16716e;

    public enum PrivacyMode {
        RECORD,
        NO_RECORD
    }

    class a implements i<ListItemViewWithCheckBox> {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void v9(ListItemViewWithCheckBox listItemViewWithCheckBox, boolean z11) {
            PrivacyMode privacyModeF = CameraSnapshotChoiceView.this.f(listItemViewWithCheckBox.getId());
            if (privacyModeF != null) {
                CameraSnapshotChoiceView.this.f16715d = privacyModeF;
                CameraSnapshotChoiceView cameraSnapshotChoiceView = CameraSnapshotChoiceView.this;
                cameraSnapshotChoiceView.setupDescription(cameraSnapshotChoiceView.f16715d);
                c cVar = CameraSnapshotChoiceView.this.f16716e;
                if (cVar != null) {
                    cVar.a(privacyModeF);
                }
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16718a;

        static {
            int[] iArr = new int[PrivacyMode.values().length];
            f16718a = iArr;
            try {
                iArr[PrivacyMode.RECORD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16718a[PrivacyMode.NO_RECORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface c {
        void a(PrivacyMode privacyMode);
    }

    public CameraSnapshotChoiceView(Context context) {
        super(context);
        this.f16715d = PrivacyMode.RECORD;
    }

    private void e(PrivacyMode privacyMode) {
        int i11 = b.f16718a[privacyMode.ordinal()];
        if (i11 == 1) {
            this.f16712a.setChecked(true);
        } else if (i11 == 2) {
            this.f16713b.setChecked(true);
        }
        setupDescription(privacyMode);
        c cVar = this.f16716e;
        if (cVar != null) {
            cVar.a(privacyMode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public PrivacyMode f(int i11) {
        if (i11 == u7.i.record_snapshots) {
            return PrivacyMode.RECORD;
        }
        if (i11 == u7.i.not_record_snapshots) {
            return PrivacyMode.NO_RECORD;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupDescription(PrivacyMode privacyMode) {
        if (privacyMode == PrivacyMode.RECORD) {
            this.f16714c.setText(p.camera_record_snapshots_description);
        } else {
            this.f16714c.setText(p.camera_do_not_record_snapshots_description);
        }
    }

    public PrivacyMode getCurrentMode() {
        return this.f16715d;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        ArrayList arrayList = new ArrayList();
        ListItemViewWithCheckBox listItemViewWithCheckBox = (ListItemViewWithCheckBox) findViewById(u7.i.record_snapshots);
        this.f16712a = listItemViewWithCheckBox;
        listItemViewWithCheckBox.setItemTitle(resources.getString(p.camera_snapshots_record_snapshots));
        arrayList.add(this.f16712a);
        ListItemViewWithCheckBox listItemViewWithCheckBox2 = (ListItemViewWithCheckBox) findViewById(u7.i.not_record_snapshots);
        this.f16713b = listItemViewWithCheckBox2;
        listItemViewWithCheckBox2.setItemTitle(resources.getString(p.camera_snapshots_do_not_record_snapshots));
        arrayList.add(this.f16713b);
        this.f16714c = (TextView) findViewById(u7.i.detail_text);
        new com.tplink.hellotp.ui.c((View[]) arrayList.toArray(new View[0])).e(new a());
    }

    public void setCurrentMode(PrivacyMode privacyMode) {
        this.f16715d = privacyMode;
        e(privacyMode);
    }

    public void setOnModeChangeListener(c cVar) {
        this.f16716e = cVar;
    }

    public CameraSnapshotChoiceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16715d = PrivacyMode.RECORD;
    }

    public CameraSnapshotChoiceView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16715d = PrivacyMode.RECORD;
    }
}
