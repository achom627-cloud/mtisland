package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j9a {
    public static final /* synthetic */ int a = 0;

    public static final void a(Object obj, int i, t84 t84Var, ij1 ij1Var, ra3 ra3Var, int i2) {
        int i3;
        ra3Var.c0(872548579);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.h(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.h(t84Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var.h(ij1Var) ? 2048 : 1024;
        }
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            boolean zF = ra3Var.f(obj) | ra3Var.f(t84Var);
            Object objO = ra3Var.O();
            Object obj2 = wk1.a;
            if (zF || objO == obj2) {
                objO = new s84(obj, t84Var);
                ra3Var.k0(objO);
            }
            s84 s84Var = (s84) objO;
            s84Var.c = i;
            ji5 ji5Var = s84Var.g;
            dx5 dx5Var = hl5.a;
            s84 s84Var2 = (s84) ra3Var.j(dx5Var);
            dw6 dw6VarD = x4a.d();
            z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
            dw6 dw6VarE = x4a.e(dw6VarD);
            try {
                if (s84Var2 != ((s84) ji5Var.getValue())) {
                    ji5Var.setValue(s84Var2);
                    if (s84Var.d > 0) {
                        s84 s84Var3 = s84Var.e;
                        if (s84Var3 != null) {
                            s84Var3.b();
                        }
                        if (s84Var2 != null) {
                            s84Var2.a();
                        } else {
                            s84Var2 = null;
                        }
                        s84Var.e = s84Var2;
                    }
                }
                x4a.g(dw6VarD, dw6VarE, z83VarE);
                boolean zF2 = ra3Var.f(s84Var);
                Object objO2 = ra3Var.O();
                if (zF2 || objO2 == obj2) {
                    objO2 = new h84(1, s84Var);
                    ra3Var.k0(objO2);
                }
                f79.a(s84Var, (z83) objO2, ra3Var);
                e39.a(dx5Var.a(s84Var), ij1Var, ra3Var, ((i3 >> 6) & 112) | 8);
            } catch (Throwable th) {
                x4a.g(dw6VarD, dw6VarE, z83VarE);
                throw th;
            }
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ui(obj, i, t84Var, ij1Var, i2);
        }
    }

    public static final long b(float f, long j) {
        return (Float.isNaN(f) || f >= 1.0f) ? j : ef1.b(ef1.e(j) * f, j);
    }
}
