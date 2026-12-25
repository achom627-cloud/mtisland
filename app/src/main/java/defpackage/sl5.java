package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sl5 implements dc2 {
    public boolean U;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(sl5 sl5Var, tl5 tl5Var) {
        sl5Var.getClass();
        if (tl5Var instanceof dv4) {
            ((dv4) tl5Var).p(sl5Var.U);
        }
    }

    public static void k(sl5 sl5Var, tl5 tl5Var, long j) {
        sl5Var.getClass();
        a(sl5Var, tl5Var);
        tl5Var.n0(lx3.d(j, tl5Var.Y), 0.0f, null);
    }

    public static void l(sl5 sl5Var, tl5 tl5Var, int i, int i2) {
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (sl5Var.e() == d64.U || sl5Var.g() == 0) {
            a(sl5Var, tl5Var);
            tl5Var.n0(lx3.d(j, tl5Var.Y), 0.0f, null);
        } else {
            int iG = (sl5Var.g() - tl5Var.U) - ((int) (j >> 32));
            a(sl5Var, tl5Var);
            tl5Var.n0(lx3.d((((long) iG) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), tl5Var.Y), 0.0f, null);
        }
    }

    public static void m(sl5 sl5Var, tl5 tl5Var, int i, int i2, z83 z83Var, int i3) {
        if ((i3 & 8) != 0) {
            z83Var = ul5.a;
        }
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (sl5Var.e() == d64.U || sl5Var.g() == 0) {
            a(sl5Var, tl5Var);
            tl5Var.n0(lx3.d(j, tl5Var.Y), 0.0f, z83Var);
        } else {
            a(sl5Var, tl5Var);
            tl5Var.n0(lx3.d((((long) ((sl5Var.g() - tl5Var.U) - ((int) (j >> 32)))) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), tl5Var.Y), 0.0f, z83Var);
        }
    }

    public static void p(sl5 sl5Var, tl5 tl5Var, long j) {
        p75 p75Var = ul5.a;
        if (sl5Var.e() == d64.U || sl5Var.g() == 0) {
            a(sl5Var, tl5Var);
            tl5Var.n0(lx3.d(j, tl5Var.Y), 0.0f, p75Var);
        } else {
            int iG = (sl5Var.g() - tl5Var.U) - ((int) (j >> 32));
            a(sl5Var, tl5Var);
            tl5Var.n0(lx3.d((((long) ((int) (j & 4294967295L))) & 4294967295L) | (((long) iG) << 32), tl5Var.Y), 0.0f, p75Var);
        }
    }

    public static void r(sl5 sl5Var, tl5 tl5Var, long j, tg3 tg3Var) {
        if (sl5Var.e() == d64.U || sl5Var.g() == 0) {
            a(sl5Var, tl5Var);
            tl5Var.o0(lx3.d(j, tl5Var.Y), 0.0f, tg3Var);
        } else {
            int iG = (sl5Var.g() - tl5Var.U) - ((int) (j >> 32));
            a(sl5Var, tl5Var);
            tl5Var.o0(lx3.d((((long) ((int) (j & 4294967295L))) & 4294967295L) | (((long) iG) << 32), tl5Var.Y), 0.0f, tg3Var);
        }
    }

    public static void s(sl5 sl5Var, tl5 tl5Var, int i, int i2, z83 z83Var, int i3) {
        if ((i3 & 8) != 0) {
            z83Var = ul5.a;
        }
        sl5Var.getClass();
        a(sl5Var, tl5Var);
        tl5Var.n0(lx3.d((((long) i2) & 4294967295L) | (((long) i) << 32), tl5Var.Y), 0.0f, z83Var);
    }

    public static void t(sl5 sl5Var, tl5 tl5Var, long j) {
        p75 p75Var = ul5.a;
        sl5Var.getClass();
        a(sl5Var, tl5Var);
        tl5Var.n0(lx3.d(j, tl5Var.Y), 0.0f, p75Var);
    }

    public float c(gl3 gl3Var) {
        return Float.NaN;
    }

    public abstract d64 e();

    public abstract int g();

    public final void i(tl5 tl5Var, int i, int i2, float f) {
        a(this, tl5Var);
        tl5Var.n0(lx3.d((((long) i2) & 4294967295L) | (((long) i) << 32), tl5Var.Y), f, null);
    }
}
