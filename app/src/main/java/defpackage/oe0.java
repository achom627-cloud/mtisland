package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oe0 implements o93 {
    public static final oe0 V = new oe0(0);
    public static final oe0 W = new oe0(1);
    public static final oe0 X = new oe0(2);
    public static final oe0 Y = new oe0(3);
    public static final oe0 Z = new oe0(4);
    public final /* synthetic */ int U;

    public /* synthetic */ oe0(int i) {
        this.U = i;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                try {
                    uq1.u((w56) obj2);
                    break;
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
                return mm7Var;
            case 1:
                ((Number) obj3).intValue();
                return mm7Var;
            case 2:
                return null;
            case 3:
                long j = ((p95) obj2).a;
                long j2 = ((ef1) obj3).a;
                hu6 hu6Var = hu6.a;
                hu6.h((lj2) obj, j, j2);
                return mm7Var;
            default:
                long j3 = ((p95) obj2).a;
                long j4 = ((ef1) obj3).a;
                hu6 hu6Var2 = hu6.a;
                hu6.h((lj2) obj, j3, j4);
                return mm7Var;
        }
    }
}
