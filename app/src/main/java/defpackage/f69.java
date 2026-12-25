package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f69 implements e79 {
    public final hy8 a;

    public f69(hu4 hu4Var, hy8 hy8Var) {
        this.a = hy8Var;
    }

    @Override // defpackage.e79
    public final void a(Object obj) {
        z89 z89Var = ((n29) obj).zzc;
        if (z89Var.e) {
            z89Var.e = false;
        }
        throw uq1.g(obj);
    }

    @Override // defpackage.e79
    public final void b(Object obj, Object obj2) {
        i79.o(obj, obj2);
    }

    @Override // defpackage.e79
    public final void c(Object obj, zw7 zw7Var) {
        throw uq1.g(obj);
    }

    @Override // defpackage.e79
    public final n29 d() {
        hy8 hy8Var = this.a;
        if (hy8Var instanceof n29) {
            return (n29) ((n29) hy8Var).j(4);
        }
        b29 b29Var = (b29) ((n29) hy8Var).j(5);
        boolean zH = b29Var.V.h();
        n29 n29Var = b29Var.V;
        if (!zH) {
            return n29Var;
        }
        n29Var.getClass();
        p69.b.a(n29Var.getClass()).a(n29Var);
        n29Var.e();
        return b29Var.V;
    }

    @Override // defpackage.e79
    public final boolean e(n29 n29Var, n29 n29Var2) {
        return n29Var.zzc.equals(n29Var2.zzc);
    }

    @Override // defpackage.e79
    public final int f(n29 n29Var) {
        return n29Var.zzc.hashCode();
    }

    @Override // defpackage.e79
    public final boolean g(Object obj) {
        throw uq1.g(obj);
    }

    @Override // defpackage.e79
    public final int h(hy8 hy8Var) {
        z89 z89Var = ((n29) hy8Var).zzc;
        int i = z89Var.d;
        if (i != -1) {
            return i;
        }
        int iD = 0;
        for (int i2 = 0; i2 < z89Var.a; i2++) {
            int i3 = z89Var.b[i2] >>> 3;
            kz8 kz8Var = (kz8) z89Var.c[i2];
            int iT = vp.T(8);
            int iT2 = vp.T(i3) + vp.T(16);
            int iT3 = vp.T(24);
            int iE = kz8Var.e();
            iD += iT + iT + iT2 + zi8.d(iE, iE, iT3);
        }
        z89Var.d = iD;
        return iD;
    }

    @Override // defpackage.e79
    public final void i(Object obj, byte[] bArr, int i, int i2, qs qsVar) {
        n29 n29Var = (n29) obj;
        if (n29Var.zzc == z89.f) {
            n29Var.zzc = z89.b();
        }
        throw uq1.g(obj);
    }
}
