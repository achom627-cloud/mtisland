package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bw3 extends z35 {
    public static final sf Y0;
    public final w77 W0;
    public aw3 X0;

    static {
        sf sfVarB = j2a.b();
        int i = ef1.k;
        sfVarB.h(ef1.f);
        sfVarB.n(1.0f);
        sfVarB.o(1);
        Y0 = sfVarB;
    }

    public bw3(u64 u64Var) {
        super(u64Var);
        w77 w77Var = new w77();
        w77Var.X = 0;
        this.W0 = w77Var;
        w77Var.b0 = this;
        this.X0 = u64Var.b0 != null ? new aw3(this) : null;
    }

    @Override // defpackage.nn4
    public final int X(int i) {
        ds1 ds1VarT = this.o0.t();
        sn4 sn4VarN = ds1VarT.N();
        u64 u64Var = (u64) ds1VarT.V;
        return sn4VarN.i((z35) u64Var.z0.e, u64Var.m(), i);
    }

    @Override // defpackage.z35
    public final void a1() {
        if (this.X0 == null) {
            this.X0 = new aw3(this);
        }
    }

    @Override // defpackage.nn4
    public final int c0(int i) {
        ds1 ds1VarT = this.o0.t();
        sn4 sn4VarN = ds1VarT.N();
        u64 u64Var = (u64) ds1VarT.V;
        return sn4VarN.b((z35) u64Var.z0.e, u64Var.m(), i);
    }

    @Override // defpackage.z35
    public final ch4 d1() {
        return this.X0;
    }

    @Override // defpackage.nn4
    public final tl5 e(long j) {
        u0(j);
        u64 u64Var = this.o0;
        ty4 ty4VarZ = u64Var.z();
        Object[] objArr = ty4VarZ.U;
        int i = ty4VarZ.W;
        for (int i2 = 0; i2 < i; i2++) {
            ((u64) objArr[i2]).A0.p.f0 = s64.W;
        }
        z1(u64Var.q0.f(this, u64Var.m(), j));
        q1();
        return this;
    }

    @Override // defpackage.nn4
    public final int e0(int i) {
        ds1 ds1VarT = this.o0.t();
        sn4 sn4VarN = ds1VarT.N();
        u64 u64Var = (u64) ds1VarT.V;
        return sn4VarN.g((z35) u64Var.z0.e, u64Var.m(), i);
    }

    @Override // defpackage.z35
    public final ku4 f1() {
        return this.W0;
    }

    @Override // defpackage.nn4
    public final int g(int i) {
        ds1 ds1VarT = this.o0.t();
        sn4 sn4VarN = ds1VarT.N();
        u64 u64Var = (u64) ds1VarT.V;
        return sn4VarN.a((z35) u64Var.z0.e, u64Var.m(), i);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0073 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.z35
    public final void m1(y35 y35Var, long j, jk3 jk3Var, int i, boolean z) {
        int i2;
        boolean z2;
        Object[] objArr;
        int i3;
        u64 u64Var;
        long jB;
        u64 u64Var2 = this.o0;
        boolean z3 = false;
        if (y35Var.i(u64Var2)) {
            if (!H1(j)) {
                i2 = i;
                if (i2 == 1 && (Float.floatToRawIntBits(X0(j, e1())) & Integer.MAX_VALUE) < 2139095040) {
                    z2 = false;
                }
                if (z3) {
                    int i4 = jk3Var.W;
                    ty4 ty4VarY = u64Var2.y();
                    objArr = ty4VarY.U;
                    i3 = ty4VarY.W - 1;
                    while (i3 >= 0) {
                        u64Var = (u64) objArr[i3];
                        if (u64Var.J()) {
                            y35Var.f(u64Var, j, jk3Var, i2, z2);
                            jB = jk3Var.b();
                            if (kc9.c(jB) >= 0.0f && kc9.f(jB) && !kc9.e(jB) && !y35Var.h(jk3Var, u64Var)) {
                                break;
                            }
                        }
                        i3--;
                        i2 = i;
                    }
                    jk3Var.W = i4;
                }
            }
            i2 = i;
            z2 = z;
            z3 = true;
            if (z3) {
                int i5 = jk3Var.W;
                ty4 ty4VarY2 = u64Var2.y();
                objArr = ty4VarY2.U;
                i3 = ty4VarY2.W - 1;
                while (i3 >= 0) {
                    u64Var = (u64) objArr[i3];
                    if (u64Var.J()) {
                        y35Var.f(u64Var, j, jk3Var, i2, z2);
                        jB = jk3Var.b();
                        if (kc9.c(jB) >= 0.0f) {
                            continue;
                        }
                    }
                    i3--;
                    i2 = i;
                }
                jk3Var.W = i5;
            }
        }
        i2 = i;
        z2 = z;
        if (z3) {
            int i6 = jk3Var.W;
            ty4 ty4VarY3 = u64Var2.y();
            objArr = ty4VarY3.U;
            i3 = ty4VarY3.W - 1;
            while (i3 >= 0) {
                u64Var = (u64) objArr[i3];
                if (u64Var.J()) {
                    y35Var.f(u64Var, j, jk3Var, i2, z2);
                    jB = jk3Var.b();
                    if (kc9.c(jB) >= 0.0f) {
                        continue;
                    }
                }
                i3--;
                i2 = i;
            }
            jk3Var.W = i6;
        }
    }

    @Override // defpackage.tl5
    public final void n0(long j, float f, z83 z83Var) {
        w1(j, f, z83Var, null);
        if (this.h0) {
            return;
        }
        this.o0.A0.p.B0();
    }

    @Override // defpackage.z35, defpackage.tl5
    public final void o0(long j, float f, tg3 tg3Var) {
        w1(j, f, null, tg3Var);
        if (this.h0) {
            return;
        }
        this.o0.A0.p.B0();
    }

    @Override // defpackage.z35
    public final void v1(am0 am0Var, tg3 tg3Var) throws Throwable {
        u64 u64Var = this.o0;
        of5 of5VarA = x64.a(u64Var);
        ty4 ty4VarY = u64Var.y();
        Object[] objArr = ty4VarY.U;
        int i = ty4VarY.W;
        for (int i2 = 0; i2 < i; i2++) {
            u64 u64Var2 = (u64) objArr[i2];
            if (u64Var2.J()) {
                u64Var2.i(am0Var, tg3Var);
            }
        }
        if (((uc) of5VarA).getShowLayoutBounds()) {
            long j = this.W;
            am0Var.q(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, Y0);
        }
    }

    @Override // defpackage.ah4
    public final int w0(p9 p9Var) {
        aw3 aw3Var = this.X0;
        if (aw3Var != null) {
            return aw3Var.w0(p9Var);
        }
        rn4 rn4Var = this.o0.A0.p;
        v64 v64Var = rn4Var.s0;
        if (!rn4Var.g0) {
            if (rn4Var.Z.d == q64.U) {
                v64Var.f = true;
                if (v64Var.b) {
                    rn4Var.q0 = true;
                    rn4Var.r0 = true;
                }
            } else {
                v64Var.g = true;
            }
        }
        bw3 bw3VarR = rn4Var.r();
        boolean z = bw3VarR.i0;
        bw3VarR.i0 = true;
        rn4Var.t();
        bw3VarR.i0 = z;
        Integer num = (Integer) v64Var.i.get(p9Var);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }
}
