package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vs2 extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ xs2 W;
    public final /* synthetic */ long X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vs2(xs2 xs2Var, long j, int i) {
        super(1);
        this.V = i;
        this.W = xs2Var;
        this.X = j;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        z83 z83Var;
        z83 z83Var2;
        z83 z83Var3;
        z83 z83Var4;
        int iOrdinal;
        int i = this.V;
        long j = this.X;
        long jC = 0;
        xs2 xs2Var = this.W;
        switch (i) {
            case 0:
                int iOrdinal2 = ((js2) obj).ordinal();
                if (iOrdinal2 == 0) {
                    o81 o81Var = xs2Var.n0.a.c;
                    if (o81Var != null && (z83Var = o81Var.b) != null) {
                        j = ((tx3) z83Var.n(new tx3(j))).a;
                    }
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        ev2.m();
                        return null;
                    }
                    o81 o81Var2 = xs2Var.o0.a.c;
                    if (o81Var2 != null && (z83Var2 = o81Var2.b) != null) {
                        j = ((tx3) z83Var2.n(new tx3(j))).a;
                    }
                }
                return new tx3(j);
            case 1:
                js2 js2Var = (js2) obj;
                if (js2Var == js2.W && xs2Var.o0.a.b == null) {
                    jC = xs2Var.p0.i;
                } else {
                    tt6 tt6Var = xs2Var.n0.a.b;
                    long j2 = (tt6Var == null || (z83Var4 = tt6Var.a) == null) ? 0L : ((lx3) z83Var4.n(new tx3(j))).a;
                    tt6 tt6Var2 = xs2Var.o0.a.b;
                    long j3 = (tt6Var2 == null || (z83Var3 = tt6Var2.a) == null) ? 0L : ((lx3) z83Var3.n(new tx3(j))).a;
                    int iOrdinal3 = js2Var.ordinal();
                    if (iOrdinal3 == 0) {
                        jC = j2;
                    } else if (iOrdinal3 != 1) {
                        if (iOrdinal3 != 2) {
                            ev2.m();
                            return null;
                        }
                        jC = j3;
                    }
                }
                return new lx3(jC);
            default:
                js2 js2Var2 = (js2) obj;
                if (xs2Var.t0 != null && xs2Var.Z0() != null && !oz3.d(xs2Var.t0, xs2Var.Z0()) && (iOrdinal = js2Var2.ordinal()) != 0 && iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        ev2.m();
                        return null;
                    }
                    o81 o81Var3 = xs2Var.o0.a.c;
                    if (o81Var3 != null) {
                        z83 z83Var5 = o81Var3.b;
                        long j4 = this.X;
                        long j5 = ((tx3) z83Var5.n(new tx3(j4))).a;
                        o9 o9VarZ0 = xs2Var.Z0();
                        o9VarZ0.getClass();
                        d64 d64Var = d64.U;
                        long jA = o9VarZ0.a(j4, j5, d64Var);
                        o9 o9Var = xs2Var.t0;
                        o9Var.getClass();
                        jC = lx3.c(jA, o9Var.a(j4, j5, d64Var));
                    }
                }
                return new lx3(jC);
        }
    }
}
