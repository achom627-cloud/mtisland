package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h5a {
    public static final void a(lu4 lu4Var, dx5 dx5Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-714464401);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(dx5Var) ? 32 : 16;
        }
        int i3 = i & 384;
        ij1 ij1Var2 = xp8.a;
        if (i3 == 0) {
            i2 |= ra3Var.h(ij1Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 2048 : 1024;
        }
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                Object ji5Var = new ji5(null, lo8.Z);
                ra3Var.k0(ji5Var);
                objO = ji5Var;
            }
            b20 b20VarC = c(ij1Var2, ra3Var, (i2 >> 6) & 14);
            e39.a(dx5Var.a(b20VarC), i29.c(274270255, new vq3(lu4Var, (oy4) objO, ij1Var, b20VarC, 5), ra3Var), ra3Var, 56);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(i, 3, lu4Var, dx5Var, ij1Var);
        }
    }

    public static final void b(ra3 ra3Var, lu4 lu4Var) {
        be beVar = be.j;
        int iHashCode = Long.hashCode(ra3Var.T);
        lu4 lu4VarD = x29.d(ra3Var, lu4Var);
        qk5 qk5VarL = ra3Var.l();
        qk1.h.getClass();
        ra3Var.e0();
        if (ra3Var.S) {
            ra3Var.k(u64.M0);
        } else {
            ra3Var.n0();
        }
        t58.e(m7a.a0, ra3Var, beVar);
        t58.e(m7a.Z, ra3Var, qk5VarL);
        t58.d(ra3Var);
        t58.e(m7a.Y, ra3Var, lu4VarD);
        t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
        ra3Var.p(true);
    }

    public static final b20 c(ij1 ij1Var, ra3 ra3Var, int i) {
        boolean z = (((i & 14) ^ 6) > 4 && ra3Var.f(ij1Var)) || (i & 6) == 4;
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        if (z || objO == obj) {
            objO = new b20(ij1Var);
            ra3Var.k0(objO);
        }
        b20 b20Var = (b20) objO;
        boolean zF = ra3Var.f(b20Var);
        Object objO2 = ra3Var.O();
        if (zF || objO2 == obj) {
            objO2 = new x(13, b20Var);
            ra3Var.k0(objO2);
        }
        f79.a(b20Var, (z83) objO2, ra3Var);
        return b20Var;
    }
}
