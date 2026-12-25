package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l36 extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l36(int i, Object obj, Object obj2) {
        super(1);
        this.V = i;
        this.W = obj;
        this.X = obj2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.V;
        mm7 mm7Var = mm7.a;
        boolean z = false;
        Object obj2 = this.W;
        Object obj3 = this.X;
        switch (i) {
            case 0:
                c64 c64Var = (c64) obj;
                c64Var.getClass();
                ((oy4) obj2).setValue(new p95(c64Var.T(0L)));
                ((oy4) obj3).setValue(new tx3(c64Var.S()));
                return mm7Var;
            case 1:
                a46 a46Var = (a46) obj;
                a46 a46Var2 = (a46) obj3;
                a46Var.getClass();
                b46 b46Var = (b46) obj2;
                if (b46Var.r.contains(a46Var.a.k)) {
                    int iOrdinal = b46Var.g.ordinal();
                    if (iOrdinal == 0) {
                        int iOrdinal2 = b46Var.f().ordinal();
                        if (iOrdinal2 != 0) {
                            if (iOrdinal2 != 1) {
                                ev2.m();
                                return null;
                            }
                            if (((int) (a46Var.a() & 4294967295L)) == ((int) (a46Var2.a() & 4294967295L))) {
                            }
                        } else if (((int) (a46Var.a() >> 32)) == ((int) (a46Var2.a() >> 32))) {
                        }
                    } else if (iOrdinal != 1) {
                        ev2.m();
                        return null;
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                ((sl5) obj).i((tl5) obj2, 0, 0, ((u08) obj3).i0);
                return mm7Var;
        }
    }
}
