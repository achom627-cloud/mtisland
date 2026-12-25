package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ku1 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ zg5 V;
    public final /* synthetic */ float W;
    public final /* synthetic */ long X;
    public final /* synthetic */ qz6 Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ ku1(oy4 oy4Var, zg5 zg5Var, float f, long j, qz6 qz6Var) {
        this.Z = oy4Var;
        this.V = zg5Var;
        this.W = f;
        this.X = j;
        this.Y = qz6Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        zg5 zg5Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        qz6 qz6Var = this.Y;
        Object obj3 = this.Z;
        switch (i) {
            case 0:
                dc2 dc2Var = (dc2) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    iu4 iu4Var = iu4.b;
                    zg5 zg5Var2 = this.V;
                    if (zg5Var2 == null || ((Number) qz6Var.getValue()).floatValue() == 0.0f) {
                        ra3Var.a0(-712143619);
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        int iHashCode = Long.hashCode(ra3Var.T);
                        qk5 qk5VarL = ra3Var.l();
                        lu4 lu4VarD = x29.d(ra3Var, iu4Var);
                        qk1.h.getClass();
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(u64.M0);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(m7a.a0, ra3Var, sn4VarD);
                        t58.e(m7a.Z, ra3Var, qk5VarL);
                        t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                        t58.d(ra3Var);
                        t58.e(m7a.Y, ra3Var, lu4VarD);
                        ra3Var.p(true);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(-712671456);
                        uq3.b(zg5Var2, null, j89.c(nt6.i(s1a.a(iu4Var, ((Number) qz6Var.getValue()).floatValue()), 24.0f), 0.0f, 0.0f, 0.0f, -dc2Var.C(28.0f), 0.0f, this.W, null, false, null, 1048311), this.X, ra3Var, 56, 0);
                        ra3Var.p(false);
                    }
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            default:
                float f = this.W;
                long j = this.X;
                lj2 lj2Var = (lj2) obj;
                p95 p95Var = (p95) obj2;
                lj2Var.getClass();
                if (((Boolean) ((oy4) obj3).getValue()).booleanValue() || (zg5Var = this.V) == null) {
                    return mm7Var;
                }
                float fIntBitsToFloat = Float.intBitsToFloat((int) (zg5Var.i() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (zg5Var.i() & 4294967295L));
                float f2 = fIntBitsToFloat / 2.0f;
                float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (p95Var.a >> 32)) - f2) - lj2Var.C(8.0f);
                float f3 = fIntBitsToFloat2 / 2.0f;
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (p95Var.a & 4294967295L)) - f3;
                lj2Var.J().q();
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f3 + fIntBitsToFloat4)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2 + fIntBitsToFloat3)) << 32);
                ic1 ic1VarJ = lj2Var.J();
                long jY = ic1VarJ.y();
                ic1VarJ.q().m();
                try {
                    ((i36) ic1VarJ.V).R(f, jFloatToRawIntBits);
                    ((i36) lj2Var.J().V).U(fIntBitsToFloat3, fIntBitsToFloat4);
                    try {
                        zg5Var.g(lj2Var, (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), 1.0f - ((Number) qz6Var.getValue()).floatValue(), new o40(5, j));
                        ((i36) lj2Var.J().V).U(-fIntBitsToFloat3, -fIntBitsToFloat4);
                        uq1.r(ic1VarJ, jY);
                        return mm7Var;
                    } catch (Throwable th) {
                        ((i36) lj2Var.J().V).U(-fIntBitsToFloat3, -fIntBitsToFloat4);
                        throw th;
                    }
                } catch (Throwable th2) {
                    uq1.r(ic1VarJ, jY);
                    throw th2;
                }
        }
    }

    public /* synthetic */ ku1(zg5 zg5Var, qz6 qz6Var, dc2 dc2Var, float f, long j) {
        this.V = zg5Var;
        this.Y = qz6Var;
        this.Z = dc2Var;
        this.W = f;
        this.X = j;
    }
}
