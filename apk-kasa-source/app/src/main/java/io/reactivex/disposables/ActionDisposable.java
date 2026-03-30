package io.reactivex.disposables;

import io.reactivex.internal.util.ExceptionHelper;

/* JADX INFO: loaded from: classes7.dex */
final class ActionDisposable extends ReferenceDisposable<df0.a> {
    private static final long serialVersionUID = -8219729196779211169L;

    ActionDisposable(df0.a aVar) {
        super(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.reactivex.disposables.ReferenceDisposable
    public void onDisposed(df0.a aVar) {
        try {
            aVar.run();
        } catch (Throwable th2) {
            throw ExceptionHelper.e(th2);
        }
    }
}
