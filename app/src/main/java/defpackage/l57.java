package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l57 {
    public static final ql1 a = new ql1(new cm6(10));

    public static final void a(final lu4 lu4Var, mo6 mo6Var, final long j, long j2, float f, float f2, w50 w50Var, final ij1 ij1Var, ra3 ra3Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            mo6Var = ej9.a;
        }
        final mo6 mo6Var2 = mo6Var;
        long jB = (i2 & 8) != 0 ? hg1.b(j, ra3Var) : j2;
        float f3 = (i2 & 16) != 0 ? 0.0f : f;
        final float f4 = (i2 & 32) != 0 ? 0.0f : f2;
        final w50 w50Var2 = (i2 & 64) != 0 ? null : w50Var;
        ql1 ql1Var = a;
        final float f5 = ((ch2) ra3Var.j(ql1Var)).U + f3;
        e39.b(new gx5[]{ao1.a.a(new ef1(jB)), ql1Var.a(new ch2(f5))}, i29.c(421772006, new n93() { // from class: i57
            @Override // defpackage.n93
            public final Object k(Object obj, Object obj2) {
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                boolean zR = ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2);
                mm7 mm7Var = mm7.a;
                if (!zR) {
                    ra3Var2.U();
                    return mm7Var;
                }
                lu4 lu4VarC = l57.c(lu4Var, mo6Var2, l57.d(j, f5, ra3Var2), w50Var2, ((dc2) ra3Var2.j(ol1.h)).C(f4));
                Object objO = ra3Var2.O();
                lo8 lo8Var = wk1.a;
                if (objO == lo8Var) {
                    objO = new ri6(17);
                    ra3Var2.k0(objO);
                }
                lu4 lu4VarB = pk6.b(lu4VarC, false, (z83) objO);
                Object objO2 = ra3Var2.O();
                if (objO2 == lo8Var) {
                    objO2 = q15.e;
                    ra3Var2.k0(objO2);
                }
                lu4 lu4VarA = h67.a(lu4VarB, mm7Var, (PointerInputEventHandler) objO2);
                sn4 sn4VarD = o70.d(ro3.V, true);
                int iHashCode = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL = ra3Var2.l();
                lu4 lu4VarD = x29.d(ra3Var2, lu4VarA);
                qk1.h.getClass();
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(u64.M0);
                } else {
                    ra3Var2.n0();
                }
                t58.e(m7a.a0, ra3Var2, sn4VarD);
                t58.e(m7a.Z, ra3Var2, qk5VarL);
                t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                t58.d(ra3Var2);
                t58.e(m7a.Y, ra3Var2, lu4VarD);
                j33.r(0, ij1Var, ra3Var2, true);
                return mm7Var;
            }
        }, ra3Var), ra3Var, 56);
    }

    public static final void b(final x83 x83Var, final lu4 lu4Var, boolean z, final mo6 mo6Var, final long j, long j2, float f, float f2, w50 w50Var, nx4 nx4Var, final ij1 ij1Var, ra3 ra3Var, int i, int i2) {
        final boolean z2 = (i2 & 4) != 0 ? true : z;
        float f3 = (i2 & 64) != 0 ? 0.0f : f;
        final float f4 = (i2 & 128) != 0 ? 0.0f : f2;
        final w50 w50Var2 = (i2 & 256) != 0 ? null : w50Var;
        nx4 nx4Var2 = (i2 & 512) == 0 ? nx4Var : null;
        if (nx4Var2 == null) {
            ra3Var.a0(-1701074900);
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = hi0.e(ra3Var);
            }
            nx4Var2 = (nx4) objO;
        } else {
            ra3Var.a0(2023335947);
        }
        ra3Var.p(false);
        final nx4 nx4Var3 = nx4Var2;
        ql1 ql1Var = a;
        final float f5 = ((ch2) ra3Var.j(ql1Var)).U + f3;
        e39.b(new gx5[]{ao1.a.a(new ef1(j2)), ql1Var.a(new ch2(f5))}, i29.c(849208527, new n93() { // from class: j57
            @Override // defpackage.n93
            public final Object k(Object obj, Object obj2) {
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    dl3 dl3Var = ty3.a;
                    lu4 lu4VarC = lu4Var.c(ct4.b);
                    ql1 ql1Var2 = k76.a;
                    ((x76) ra3Var2.j(ql1Var2)).getClass();
                    lu4 lu4VarC2 = lu4VarC.c(iu4.b);
                    long jD = l57.d(j, f5, ra3Var2);
                    float fC = ((dc2) ra3Var2.j(ol1.h)).C(f4);
                    mo6 mo6Var2 = mo6Var;
                    lu4 lu4VarC3 = l57.c(lu4VarC2, mo6Var2, jD, w50Var2, fC);
                    ((x76) ra3Var2.j(ql1Var2)).getClass();
                    lu4 lu4VarC4 = u58.a(lu4VarC3, nx4Var3, k76.a(0L, mo6Var2, 215), z2, null, x83Var, 24).c(new va1(new c60(29)));
                    sn4 sn4VarD = o70.d(ro3.V, true);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, lu4VarC4);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(u64.M0);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, sn4VarD);
                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD);
                    j33.r(0, ij1Var, ra3Var2, true);
                } else {
                    ra3Var2.U();
                }
                return mm7.a;
            }
        }, ra3Var), ra3Var, 56);
    }

    public static final lu4 c(lu4 lu4Var, mo6 mo6Var, long j, w50 w50Var, float f) {
        lu4 v50Var = iu4.b;
        lu4 lu4VarC = lu4Var.c(f > 0.0f ? j89.c(v50Var, 0.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, mo6Var, false, null, 1042399) : v50Var);
        if (w50Var != null) {
            v50Var = new v50(w50Var.a, w50Var.b, mo6Var);
        }
        return ln8.e(r48.d(lu4VarC.c(v50Var), j, mo6Var), mo6Var);
    }

    public static final long d(long j, float f, ra3 ra3Var) {
        fg1 fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
        boolean zBooleanValue = ((Boolean) ra3Var.j(hg1.a)).booleanValue();
        long j2 = fg1Var.p;
        if (ef1.d(j, j2) && zBooleanValue) {
            return ch2.b(f, 0.0f) ? j2 : hw4.f(ef1.b(((((float) Math.log(f + 1.0f)) * 4.5f) + 2.0f) / 100.0f, fg1Var.t), j2);
        }
        return j;
    }
}
