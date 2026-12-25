package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e0 extends f14 implements rp1, gr1 {
    public final xq1 Y;

    public e0(xq1 xq1Var, boolean z) {
        super(z);
        Y((t04) xq1Var.Q(m7a.d0));
        this.Y = xq1Var.F(this);
    }

    public final void A0(jr1 jr1Var, e0 e0Var, n93 n93Var) {
        Object objK;
        int iOrdinal = jr1Var.ordinal();
        mm7 mm7Var = mm7.a;
        if (iOrdinal == 0) {
            try {
                s69.c(o6a.c(o6a.a(e0Var, this, n93Var)), mm7Var);
                return;
            } catch (Throwable th) {
                kaa.b(this, th);
                throw null;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                n93Var.getClass();
                o6a.c(o6a.a(e0Var, this, n93Var)).j(mm7Var);
                return;
            }
            if (iOrdinal != 3) {
                ev2.m();
                return;
            }
            try {
                xq1 xq1Var = this.Y;
                Object objE = bu9.e(xq1Var, null);
                try {
                    if (n93Var instanceof u00) {
                        qj7.f(2, n93Var);
                        objK = n93Var.k(e0Var, this);
                    } else {
                        objK = o6a.e(n93Var, e0Var, this);
                    }
                    bu9.c(xq1Var, objE);
                    if (objK != hr1.U) {
                        j(objK);
                    }
                } catch (Throwable th2) {
                    bu9.c(xq1Var, objE);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                if (th instanceof te2) {
                    th = ((te2) th).U;
                }
                j(fy9.c(th));
            }
        }
    }

    @Override // defpackage.f14
    public final String B() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // defpackage.f14
    public final void X(ii1 ii1Var) {
        j69.b(this.Y, ii1Var);
    }

    @Override // defpackage.gr1
    public final xq1 g() {
        return this.Y;
    }

    @Override // defpackage.rp1
    public final xq1 i() {
        return this.Y;
    }

    @Override // defpackage.rp1
    public final void j(Object obj) {
        Throwable thA = j66.a(obj);
        if (thA != null) {
            obj = new hi1(thA, false);
        }
        Object objF0 = f0(obj);
        if (objF0 == l99.b) {
            return;
        }
        e(objF0);
    }

    @Override // defpackage.f14
    public final void k0(Object obj) {
        if (!(obj instanceof hi1)) {
            z0(obj);
        } else {
            hi1 hi1Var = (hi1) obj;
            y0(hi1Var.a, hi1.b.get(hi1Var) == 1);
        }
    }

    public void z0(Object obj) {
    }

    public void y0(Throwable th, boolean z) {
    }
}
