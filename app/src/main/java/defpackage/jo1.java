package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jo1 extends ku4 implements kl1, zn4 {
    public vd5 i0;
    public final wf6 j0;
    public boolean k0;
    public m80 l0;
    public final jf6 m0;
    public boolean o0;
    public boolean q0;
    public final d80 n0 = new d80(0);
    public long p0 = -1;

    public jo1(vd5 vd5Var, wf6 wf6Var, boolean z, m80 m80Var, jf6 jf6Var) {
        this.i0 = vd5Var;
        this.j0 = wf6Var;
        this.k0 = z;
        this.l0 = m80Var;
        this.m0 = jf6Var;
    }

    public static final float X0(jo1 jo1Var, m80 m80Var, long j) {
        float f;
        x16 x16Var;
        int iCompare;
        long j2 = jo1Var.p0;
        ty4 ty4Var = jo1Var.n0.a;
        int i = ty4Var.W - 1;
        Object[] objArr = ty4Var.U;
        if (i < objArr.length) {
            x16Var = null;
            while (true) {
                if (i < 0) {
                    f = 0.0f;
                    break;
                }
                x16 x16Var2 = (x16) ((go1) objArr[i]).a.c();
                if (x16Var2 != null) {
                    long jD = x16Var2.d();
                    long jF = m6a.f(jo1Var.Y0());
                    f = 0.0f;
                    int iOrdinal = jo1Var.i0.ordinal();
                    if (iOrdinal == 0) {
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jD & 4294967295L)), Float.intBitsToFloat((int) (jF & 4294967295L)));
                    } else {
                        if (iOrdinal != 1) {
                            ev2.m();
                            return 0.0f;
                        }
                        iCompare = Float.compare(Float.intBitsToFloat((int) (jD >> 32)), Float.intBitsToFloat((int) (jF >> 32)));
                    }
                    if (iCompare > 0) {
                        if (x16Var != null) {
                            break;
                        }
                        x16Var = x16Var2;
                        break;
                    }
                    x16Var = x16Var2;
                }
                i--;
            }
        } else {
            f = 0.0f;
            x16Var = null;
        }
        if (x16Var == null) {
            x16 x16Var3 = jo1Var.o0 ? (x16) jo1Var.m0.c() : null;
            if (x16Var3 == null) {
                return f;
            }
            x16Var = x16Var3;
        }
        long jF2 = m6a.f(j2);
        int iOrdinal2 = jo1Var.i0.ordinal();
        if (iOrdinal2 == 0) {
            float f2 = x16Var.b;
            return m80Var.a(f2 - ((int) (j & 4294967295L)), x16Var.d - f2, Float.intBitsToFloat((int) (jF2 & 4294967295L)));
        }
        if (iOrdinal2 == 1) {
            float f3 = x16Var.a;
            return m80Var.a(f3 - ((int) (j >> 32)), x16Var.c - f3, Float.intBitsToFloat((int) (jF2 >> 32)));
        }
        ev2.m();
        return f;
    }

    public static boolean Z0(jo1 jo1Var, x16 x16Var, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = jo1Var.Y0();
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long jB1 = jo1Var.b1(x16Var, j3, j2);
        return Math.abs(Float.intBitsToFloat((int) (jB1 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jB1 & 4294967295L))) <= 0.5f;
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    public final long Y0() {
        long j = this.p0;
        if (tx3.a(j, -1L)) {
            return 0L;
        }
        return j;
    }

    public final void a1(long j) {
        m80 m80Var = this.l0;
        if (m80Var == null) {
            m80Var = (m80) d39.b(this, o80.a);
        }
        m80 m80Var2 = m80Var;
        if (this.q0) {
            yv3.c("launchAnimation called when previous animation was running");
        }
        m80 m80Var3 = this.l0;
        if (m80Var3 == null) {
            m80Var3 = (m80) d39.b(this, o80.a);
        }
        m80Var3.getClass();
        m80.a.getClass();
        bo7 bo7Var = new bo7(l80.b);
        t7a.e(L0(), null, jr1.X, new io1(this, bo7Var, m80Var2, j, null), 1);
    }

    public final long b1(x16 x16Var, long j, long j2) {
        long jF = m6a.f(j);
        int iOrdinal = this.i0.ordinal();
        if (iOrdinal == 0) {
            m80 m80Var = this.l0;
            if (m80Var == null) {
                m80Var = (m80) d39.b(this, o80.a);
            }
            float f = x16Var.b;
            return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(m80Var.a(f - ((int) (j2 & 4294967295L)), x16Var.d - f, Float.intBitsToFloat((int) (jF & 4294967295L))))) & 4294967295L);
        }
        if (iOrdinal != 1) {
            ev2.m();
            return 0L;
        }
        m80 m80Var2 = this.l0;
        if (m80Var2 == null) {
            m80Var2 = (m80) d39.b(this, o80.a);
        }
        float f2 = x16Var.a;
        return (((long) Float.floatToRawIntBits(m80Var2.a(f2 - ((int) (j2 >> 32)), x16Var.c - f2, Float.intBitsToFloat((int) (jF >> 32))))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
    }

    @Override // defpackage.zn4
    public final void c(long j) {
        int iE;
        long j2;
        long jY0 = Y0();
        this.p0 = j;
        int iOrdinal = this.i0.ordinal();
        if (iOrdinal == 0) {
            iE = oz3.e((int) (j & 4294967295L), (int) (jY0 & 4294967295L));
        } else {
            if (iOrdinal != 1) {
                ev2.m();
                return;
            }
            iE = oz3.e((int) (j >> 32), (int) (jY0 >> 32));
        }
        if (iE >= 0) {
            return;
        }
        if (this.k0) {
            j2 = 0;
        } else {
            j2 = this.i0 == vd5.U ? ((long) (((int) (jY0 & 4294967295L)) - ((int) (j & 4294967295L)))) & 4294967295L : ((long) (((int) (jY0 >> 32)) - ((int) (j >> 32)))) << 32;
        }
        long j3 = j2;
        x16 x16Var = (x16) this.m0.c();
        if (x16Var == null || this.q0 || this.o0 || !Z0(this, x16Var, jY0, 0L, 2) || Z0(this, x16Var, 0L, j3, 1)) {
            return;
        }
        this.o0 = true;
        a1(j3);
    }
}
