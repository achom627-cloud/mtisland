package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jz0 extends e67 implements n93 {
    public final /* synthetic */ float A0;
    public final /* synthetic */ xy6 B0;
    public final /* synthetic */ float C0;
    public final /* synthetic */ xy6 D0;
    public final /* synthetic */ xy6 E0;
    public final /* synthetic */ xy6 F0;
    public /* synthetic */ Object Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ an0 b0;
    public final /* synthetic */ ed0 c0;
    public final /* synthetic */ bn0 d0;
    public final /* synthetic */ xy6 e0;
    public final /* synthetic */ float f0;
    public final /* synthetic */ boolean g0;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ xy6 i0;
    public final /* synthetic */ f26 j0;
    public final /* synthetic */ z83 k0;
    public final /* synthetic */ f26 l0;
    public final /* synthetic */ float m0;
    public final /* synthetic */ xy6 n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ float p0;
    public final /* synthetic */ boolean q0;
    public final /* synthetic */ float r0;
    public final /* synthetic */ boolean s0;
    public final /* synthetic */ boolean t0;
    public final /* synthetic */ float u0;
    public final /* synthetic */ xy6 v0;
    public final /* synthetic */ float w0;
    public final /* synthetic */ xy6 x0;
    public final /* synthetic */ float y0;
    public final /* synthetic */ boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz0(float f, boolean z, an0 an0Var, ed0 ed0Var, bn0 bn0Var, xy6 xy6Var, float f2, boolean z2, boolean z3, xy6 xy6Var2, f26 f26Var, z83 z83Var, f26 f26Var2, float f3, xy6 xy6Var3, float f4, float f5, boolean z4, float f6, boolean z5, boolean z6, float f7, xy6 xy6Var4, float f8, xy6 xy6Var5, float f9, boolean z7, float f10, xy6 xy6Var6, float f11, xy6 xy6Var7, xy6 xy6Var8, xy6 xy6Var9, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = f;
        this.a0 = z;
        this.b0 = an0Var;
        this.c0 = ed0Var;
        this.d0 = bn0Var;
        this.e0 = xy6Var;
        this.f0 = f2;
        this.g0 = z2;
        this.h0 = z3;
        this.i0 = xy6Var2;
        this.j0 = f26Var;
        this.k0 = z83Var;
        this.l0 = f26Var2;
        this.m0 = f3;
        this.n0 = xy6Var3;
        this.o0 = f4;
        this.p0 = f5;
        this.q0 = z4;
        this.r0 = f6;
        this.s0 = z5;
        this.t0 = z6;
        this.u0 = f7;
        this.v0 = xy6Var4;
        this.w0 = f8;
        this.x0 = xy6Var5;
        this.y0 = f9;
        this.z0 = z7;
        this.A0 = f10;
        this.B0 = xy6Var6;
        this.C0 = f11;
        this.D0 = xy6Var7;
        this.E0 = xy6Var8;
        this.F0 = xy6Var9;
    }

    /* JADX WARN: Type inference failed for: r17v0, types: [bz0] */
    public static final void A(f26 f26Var, f26 f26Var2, f26 f26Var3, boolean z, boolean z2, float f, boolean z3, final boolean z4, boolean z5, final gr1 gr1Var, an0 an0Var, final bn0 bn0Var, float f2, final xy6 xy6Var, float f3, xy6 xy6Var2, f26 f26Var4, z83 z83Var, final f26 f26Var5, final float f4, final xy6 xy6Var3, float f5, boolean z6, ed0 ed0Var, f26 f26Var6, float f6) {
        final an0 an0Var2;
        f26 f26Var7;
        z83 z83Var2;
        int i;
        gr1 gr1Var2;
        float f7;
        f26 f26Var8 = f26Var6;
        if (!f26Var.U && f26Var2.U && f26Var3.U) {
            int i2 = 1;
            f26Var.U = true;
            if (z) {
                boolean z7 = z2 && f >= 0.5f;
                if (z3 || z4 || z7) {
                    an0Var2 = an0Var;
                    f26Var7 = f26Var4;
                    z83Var2 = z83Var;
                } else {
                    an0Var2 = an0Var;
                    f26Var7 = f26Var4;
                    C(f26Var7, z83Var, f26Var5, f4, gr1Var, an0Var2, xy6Var3);
                    z83Var2 = z83Var;
                }
                if (z2) {
                    if (f5 >= 0.5f) {
                        if (z6) {
                            qz0.m(gr1Var, an0Var2.a, bn0Var.e, -f5, xy6Var, null, null, null, 240);
                        }
                        qz0.m(gr1Var, an0Var2.c, bn0Var.i, f5, xy6Var, null, null, f >= 0.5f ? null : new ez0(f26Var8, f26Var7, z83Var2, 2), 176);
                    }
                    if (f >= 0.5f) {
                        int iOrdinal = ed0Var.c.A.ordinal();
                        if (iOrdinal == 0) {
                            f7 = f / 2.0f;
                        } else if (iOrdinal == 1) {
                            f7 = f;
                        } else {
                            if (iOrdinal != 2) {
                                ev2.m();
                                return;
                            }
                            f7 = 0.0f;
                        }
                        if (f7 > 0.0f) {
                            qz0.m(gr1Var, an0Var2.b, bn0Var.f, f7, xy6Var, null, null, null, 240);
                        }
                        f26Var8 = f26Var6;
                        f26 f26Var9 = f26Var7;
                        i2 = i2;
                        an0 an0Var3 = an0Var2;
                        z83Var2 = z83Var;
                        an0Var2 = an0Var3;
                        f26Var7 = f26Var9;
                        i = 3;
                        qz0.m(gr1Var, an0Var2.d, bn0Var.j, -f, xy6Var, null, new dz0(f26Var9, z83Var, f26Var5, f4, gr1Var, an0Var3, xy6Var3, 2), new ez0(f26Var8, f26Var7, z83Var2, 3), 144);
                    } else {
                        f26Var8 = f26Var6;
                        i = 3;
                        i2 = i2;
                    }
                } else {
                    i = 3;
                }
                if (z5) {
                    int i3 = i;
                    final f26 f26Var10 = f26Var7;
                    final z83 z83Var3 = z83Var2;
                    qz0.m(gr1Var, an0Var2.b, bn0Var.f, f2, xy6Var, new x83() { // from class: bz0
                        @Override // defpackage.x83
                        public final Object c() {
                            boolean z8 = z4;
                            gr1 gr1Var3 = gr1Var;
                            an0 an0Var4 = an0Var2;
                            if (!z8) {
                                jz0.C(f26Var10, z83Var3, f26Var5, f4, gr1Var3, an0Var4, xy6Var3);
                            }
                            t7a.e(gr1Var3, null, null, new oo0(an0Var4, bn0Var, xy6Var, null, 21), 3);
                            return mm7.a;
                        }
                    }, null, z4 ? null : new ez0(f26Var8, f26Var10, z83Var3, i2), 160);
                    an0Var2 = an0Var;
                    gr1Var2 = gr1Var;
                    t7a.e(gr1Var2, null, null, new iz0(bn0Var, f2, an0Var, f6, xy6Var, z4, f26Var10, z83Var3, f26Var5, f4, gr1Var, xy6Var3, null), i3);
                } else {
                    gr1Var2 = gr1Var;
                }
                if (f3 > 0.0f) {
                    qz0.m(gr1Var2, an0Var2.k, 1.0f, f3, xy6Var2, null, null, null, 240);
                }
            }
        }
    }

    public static final void B(f26 f26Var, float f, gr1 gr1Var, an0 an0Var, yl ylVar) {
        if (f26Var.U || f <= 0.0f) {
            return;
        }
        f26Var.U = true;
        t7a.e(gr1Var, null, null, new fy0(an0Var, f, ylVar, null, 1), 3);
    }

    public static final void C(f26 f26Var, z83 z83Var, f26 f26Var2, float f, gr1 gr1Var, an0 an0Var, yl ylVar) {
        B(f26Var2, f, gr1Var, an0Var, ylVar);
        if (f26Var.U) {
            return;
        }
        f26Var.U = true;
        if (z83Var != null) {
            z83Var.n(et7.Y);
        }
    }

    public static final void z(f26 f26Var, f26 f26Var2, z83 z83Var) {
        if (f26Var.U || !f26Var2.U) {
            return;
        }
        f26Var.U = true;
        if (z83Var != null) {
            z83Var.n(et7.Y);
        }
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((jz0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        jz0 jz0Var = new jz0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0, this.D0, this.E0, this.F0, rp1Var);
        jz0Var.Y = obj;
        return jz0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        gr1 gr1Var = (gr1) this.Y;
        fy9.e(obj);
        f26 f26Var = new f26();
        float f = this.Z;
        rp1 rp1Var = null;
        an0 an0Var = this.b0;
        if (f == 0.0f) {
            t7a.e(gr1Var, null, null, new uy0(an0Var, this.c0, rp1Var, 1), 3);
        }
        z83 z83Var = this.k0;
        an0 an0Var2 = this.b0;
        bn0 bn0Var = this.d0;
        xy6 xy6Var = this.e0;
        float f2 = this.f0;
        boolean z = this.g0;
        boolean z2 = this.h0;
        float f3 = this.Z;
        xy6 xy6Var2 = this.i0;
        f26 f26Var2 = this.j0;
        f26 f26Var3 = this.l0;
        t7a.e(gr1Var, null, null, new fz0(an0Var2, bn0Var, xy6Var, f2, z, z2, f26Var, f3, gr1Var, xy6Var2, f26Var2, z83Var, f26Var3, null), 3);
        t7a.e(gr1Var, null, null, new gy0(this.b0, this.d0, xy6Var, this.m0, null, 6), 3);
        f26 f26Var4 = new f26();
        boolean z3 = this.a0;
        f26Var4.U = !z3;
        f26 f26Var5 = new f26();
        f26 f26Var6 = new f26();
        rp1 rp1Var2 = null;
        an0 an0Var3 = this.b0;
        bn0 bn0Var2 = this.d0;
        xy6 xy6Var3 = this.n0;
        float f4 = this.o0;
        float f5 = this.p0;
        boolean z4 = this.h0;
        boolean z5 = this.q0;
        float f6 = this.r0;
        boolean z6 = this.s0;
        boolean z7 = this.g0;
        boolean z8 = this.t0;
        float f7 = this.u0;
        xy6 xy6Var4 = this.v0;
        float f8 = this.w0;
        xy6 xy6Var5 = this.x0;
        t7a.e(gr1Var, null, null, new hz0(an0Var3, bn0Var2, xy6Var3, z3, f4, f5, f26Var4, f26Var6, f26Var5, z4, z5, f6, z6, z7, z8, gr1Var, f7, xy6Var4, f8, xy6Var5, f26Var2, this.k0, f26Var, this.Z, xy6Var2, this.y0, this.z0, this.c0, f26Var3, this.A0, rp1Var2, 0), 3);
        an0 an0Var4 = this.b0;
        bn0 bn0Var3 = this.d0;
        xy6 xy6Var6 = this.B0;
        rp1 rp1Var3 = null;
        t7a.e(gr1Var, null, null, new hz0(an0Var4, bn0Var3, xy6Var6, this.a0, this.C0, this.o0, f26Var5, f26Var6, f26Var4, this.h0, this.q0, this.r0, this.s0, this.g0, this.t0, gr1Var, this.u0, xy6Var4, this.w0, xy6Var5, f26Var2, this.k0, f26Var, this.Z, xy6Var2, this.y0, this.z0, this.c0, f26Var3, this.A0, rp1Var2, 1), 3);
        t7a.e(gr1Var, null, null, new ny0(an0Var, this.D0, rp1Var3, 4), 3);
        bn0 bn0Var4 = this.d0;
        t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var4, xy6Var6, rp1Var3, 18), 3);
        t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var4, this.E0, rp1Var3, 19), 3);
        t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var4, xy6Var2, rp1Var3, 20), 3);
        xy6 xy6Var7 = this.F0;
        t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var4, xy6Var7, rp1Var3, 17), 3);
        return t7a.e(gr1Var, null, null, new cy0(this.c0, this.b0, this.d0, xy6Var7, null, 3), 3);
    }
}
