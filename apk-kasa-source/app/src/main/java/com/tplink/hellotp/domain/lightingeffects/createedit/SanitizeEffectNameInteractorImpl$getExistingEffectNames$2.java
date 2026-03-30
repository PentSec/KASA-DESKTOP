package com.tplink.hellotp.domain.lightingeffects.createedit;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: SanitizeEffectNameInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.domain.lightingeffects.createedit.SanitizeEffectNameInteractorImpl$getExistingEffectNames$2", f = "SanitizeEffectNameInteractor.kt", l = {65, 73}, m = "invokeSuspend")
final class SanitizeEffectNameInteractorImpl$getExistingEffectNames$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super List<String>>, Object> {
    final /* synthetic */ String $currentName;
    Object L$0;
    int label;
    final /* synthetic */ SanitizeEffectNameInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SanitizeEffectNameInteractorImpl$getExistingEffectNames$2(SanitizeEffectNameInteractorImpl sanitizeEffectNameInteractorImpl, String str, kotlin.coroutines.c<? super SanitizeEffectNameInteractorImpl$getExistingEffectNames$2> cVar) {
        super(2, cVar);
        this.this$0 = sanitizeEffectNameInteractorImpl;
        this.$currentName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SanitizeEffectNameInteractorImpl$getExistingEffectNames$2(this.this$0, this.$currentName, cVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|64|(1:(1:(11:6|60|7|37|(5:40|(1:42)(1:43)|(3:67|45|70)(1:69)|68|38)|66|46|51|(1:56)|(1:58)|59)(2:11|12))(2:13|14))(3:16|17|(1:19))|20|(5:23|(1:25)(1:26)|(3:72|28|75)(1:74)|73|21)|71|29|62|33|(1:35)(9:36|37|(1:38)|66|46|51|(2:53|56)|(0)|59)) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c7, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c8, code lost:
    
        r0 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ab A[Catch: Exception -> 0x0018, TryCatch #0 {Exception -> 0x0018, blocks: (B:7:0x0013, B:37:0x0098, B:38:0x00a5, B:40:0x00ab, B:42:0x00b7, B:45:0x00bf, B:46:0x00c3), top: B:60:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.domain.lightingeffects.createedit.SanitizeEffectNameInteractorImpl$getExistingEffectNames$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super List<String>> cVar) {
        return ((SanitizeEffectNameInteractorImpl$getExistingEffectNames$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
