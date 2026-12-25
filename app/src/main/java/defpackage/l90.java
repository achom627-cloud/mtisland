package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l90 extends y93 implements o93 {
    public static final l90 b0 = new l90(3, o90.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        o90 o90Var = (o90) obj;
        AtomicLongFieldUpdater atomicLongFieldUpdater = o90.X;
        o90Var.getClass();
        if (obj3 == q90.l) {
            obj3 = new a91(o90Var.v());
        }
        return new c91(obj3);
    }
}
