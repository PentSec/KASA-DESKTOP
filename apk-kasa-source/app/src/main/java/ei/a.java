package ei;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* JADX INFO: compiled from: ManualSetupEditCellOnClickListener.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    EditText f75210a;

    public a(EditText editText) {
        this.f75210a = editText;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f75210a.requestFocus();
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(this.f75210a, 1);
    }
}
