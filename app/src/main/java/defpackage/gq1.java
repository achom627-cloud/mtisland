package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gq1 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ rb7 V;

    public /* synthetic */ gq1(rb7 rb7Var, int i) {
        this.U = i;
        this.V = rb7Var;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0120  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        x16 x16Var;
        c64 c64VarC;
        char c;
        float fIntBitsToFloat;
        c64 c64VarC2;
        c64 c64VarC3;
        c64 c64VarC4;
        c64 c64VarC5;
        int i = this.U;
        rb7 rb7Var = this.V;
        switch (i) {
            case 0:
                return new j4(9, rb7Var);
            case 1:
                rb7Var.r();
                return mm7.a;
            default:
                c64 c64Var = (c64) obj;
                hb4 hb4Var = rb7Var.d;
                x16 x16Var2 = x16.e;
                if (hb4Var == null) {
                    x16Var = x16Var2;
                } else {
                    if (hb4Var.p) {
                        hb4Var = null;
                    }
                    if (hb4Var != null) {
                        s95 s95Var = rb7Var.b;
                        long j = rb7Var.n().b;
                        int i2 = ad7.c;
                        int iL = s95Var.l((int) (j >> 32));
                        int iL2 = rb7Var.b.l((int) (rb7Var.n().b & 4294967295L));
                        hb4 hb4Var2 = rb7Var.d;
                        long jT = 0;
                        long jT2 = (hb4Var2 == null || (c64VarC5 = hb4Var2.c()) == null) ? 0L : c64VarC5.T(rb7Var.l(true));
                        hb4 hb4Var3 = rb7Var.d;
                        if (hb4Var3 != null && (c64VarC4 = hb4Var3.c()) != null) {
                            jT = c64VarC4.T(rb7Var.l(false));
                        }
                        hb4 hb4Var4 = rb7Var.d;
                        float fIntBitsToFloat2 = 0.0f;
                        if (hb4Var4 == null || (c64VarC3 = hb4Var4.c()) == null) {
                            c = ' ';
                            fIntBitsToFloat = 0.0f;
                        } else {
                            tc7 tc7VarD = hb4Var.d();
                            c = ' ';
                            fIntBitsToFloat = Float.intBitsToFloat((int) (c64VarC3.T((((long) Float.floatToRawIntBits(tc7VarD != null ? tc7VarD.a.c(iL).b : 0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32)) & 4294967295L));
                        }
                        hb4 hb4Var5 = rb7Var.d;
                        if (hb4Var5 != null && (c64VarC2 = hb4Var5.c()) != null) {
                            tc7 tc7VarD2 = hb4Var.d();
                            fIntBitsToFloat2 = Float.intBitsToFloat((int) (c64VarC2.T((((long) Float.floatToRawIntBits(0.0f)) << c) | (((long) Float.floatToRawIntBits(tc7VarD2 != null ? tc7VarD2.a.c(iL2).b : 0.0f)) & 4294967295L)) & 4294967295L));
                        }
                        int i3 = (int) (jT2 >> c);
                        int i4 = (int) (jT >> c);
                        x16Var = new x16(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)), (hb4Var.a.g.b() * 25.0f) + Math.max(Float.intBitsToFloat((int) (jT2 & 4294967295L)), Float.intBitsToFloat((int) (jT & 4294967295L))));
                    } else {
                        x16Var = x16Var2;
                    }
                }
                hb4 hb4Var6 = rb7Var.d;
                if (hb4Var6 == null || (c64VarC = hb4Var6.c()) == null) {
                    return null;
                }
                return (c64VarC.F() && c64Var.F()) ? nv9.c(c64Var.z(g8a.d(c64VarC).c(x16Var.e())), x16Var.d()) : x16Var2;
        }
    }
}
