package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r36 extends t54 implements x83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ b46 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r36(b46 b46Var, int i) {
        super(0);
        this.V = i;
        this.W = b46Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        long jI;
        long j;
        int i = this.V;
        float fC = 0.0f;
        b46 b46Var = this.W;
        switch (i) {
            case 0:
                return Boolean.valueOf(b46Var.k.getValue() != null);
            case 1:
                return b46Var.a.a();
            case 2:
                a46 a46VarD = b46Var.d();
                if (a46VarD != null) {
                    o94 o94Var = (o94) b46Var.a.a().U;
                    int iOrdinal = o94Var.p.ordinal();
                    if (iOrdinal == 0) {
                        jI = o94Var.i() & 4294967295L;
                    } else {
                        if (iOrdinal != 1) {
                            ev2.m();
                            return null;
                        }
                        jI = o94Var.i() >> 32;
                    }
                    long jA = a46VarD.a();
                    fC = (((int) jI) - sj8.c(d79.a((int) (jA >> 32), (int) (jA & 4294967295L)), b46Var.f())) - 1.0f;
                }
                return Float.valueOf(fC);
            case 3:
                a46 a46VarD2 = b46Var.d();
                if (a46VarD2 != null) {
                    long jA2 = a46VarD2.a();
                    float fC2 = sj8.c(d79.a((int) (jA2 >> 32), (int) (jA2 & 4294967295L)), b46Var.f());
                    long jB = a46VarD2.b();
                    int iOrdinal2 = b46Var.f().ordinal();
                    if (iOrdinal2 == 0) {
                        j = jB & 4294967295L;
                    } else {
                        if (iOrdinal2 != 1) {
                            ev2.m();
                            return null;
                        }
                        j = jB >> 32;
                    }
                    fC = (fC2 + ((int) j)) - 1.0f;
                }
                return Float.valueOf(fC);
            default:
                return b46Var.f();
        }
    }
}
