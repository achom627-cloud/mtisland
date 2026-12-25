package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hz0 extends e67 implements n93 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ ed0 B0;
    public final /* synthetic */ f26 C0;
    public final /* synthetic */ float D0;
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ an0 a0;
    public final /* synthetic */ bn0 b0;
    public final /* synthetic */ xy6 c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ float e0;
    public final /* synthetic */ float f0;
    public final /* synthetic */ f26 g0;
    public final /* synthetic */ f26 h0;
    public final /* synthetic */ f26 i0;
    public final /* synthetic */ boolean j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ float l0;
    public final /* synthetic */ boolean m0;
    public final /* synthetic */ boolean n0;
    public final /* synthetic */ boolean o0;
    public final /* synthetic */ gr1 p0;
    public final /* synthetic */ float q0;
    public final /* synthetic */ xy6 r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ xy6 t0;
    public final /* synthetic */ f26 u0;
    public final /* synthetic */ z83 v0;
    public final /* synthetic */ f26 w0;
    public final /* synthetic */ float x0;
    public final /* synthetic */ xy6 y0;
    public final /* synthetic */ float z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hz0(an0 an0Var, bn0 bn0Var, xy6 xy6Var, boolean z, float f, float f2, f26 f26Var, f26 f26Var2, f26 f26Var3, boolean z2, boolean z3, float f3, boolean z4, boolean z5, boolean z6, gr1 gr1Var, float f4, xy6 xy6Var2, float f5, xy6 xy6Var3, f26 f26Var4, z83 z83Var, f26 f26Var5, float f6, xy6 xy6Var4, float f7, boolean z7, ed0 ed0Var, f26 f26Var6, float f8, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = an0Var;
        this.b0 = bn0Var;
        this.c0 = xy6Var;
        this.d0 = z;
        this.e0 = f;
        this.f0 = f2;
        this.g0 = f26Var;
        this.h0 = f26Var2;
        this.i0 = f26Var3;
        this.j0 = z2;
        this.k0 = z3;
        this.l0 = f3;
        this.m0 = z4;
        this.n0 = z5;
        this.o0 = z6;
        this.p0 = gr1Var;
        this.q0 = f4;
        this.r0 = xy6Var2;
        this.s0 = f5;
        this.t0 = xy6Var3;
        this.u0 = f26Var4;
        this.v0 = z83Var;
        this.w0 = f26Var5;
        this.x0 = f6;
        this.y0 = xy6Var4;
        this.z0 = f7;
        this.A0 = z7;
        this.B0 = ed0Var;
        this.C0 = f26Var6;
        this.D0 = f8;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((hz0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new hz0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0, this.D0, rp1Var, 0);
            default:
                return new hz0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0, this.D0, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        float fL;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        float fFloatValue = this.e0;
        boolean z = this.d0;
        hr1 hr1Var = hr1.U;
        an0 an0Var = this.a0;
        bn0 bn0Var = this.b0;
        x83 x83Var = null;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar = an0Var.b;
                float f = bn0Var.f;
                if (z) {
                    fL = ((bn0Var.f - ((Number) an0Var.b.e()).floatValue()) * ((float) Math.sqrt(fFloatValue)) * 0.35f) + qz0.l(ljVar);
                } else {
                    fL = qz0.l(ljVar);
                }
                if (z) {
                    final int i3 = 0;
                    final f26 f26Var = this.g0;
                    final f26 f26Var2 = this.h0;
                    final f26 f26Var3 = this.i0;
                    final boolean z2 = this.j0;
                    final boolean z3 = this.k0;
                    final float f2 = this.l0;
                    final boolean z4 = this.m0;
                    final boolean z5 = this.n0;
                    final boolean z6 = this.o0;
                    final gr1 gr1Var = this.p0;
                    final an0 an0Var2 = this.a0;
                    final bn0 bn0Var2 = this.b0;
                    final float f3 = this.q0;
                    final xy6 xy6Var = this.r0;
                    final float f4 = this.s0;
                    final xy6 xy6Var2 = this.t0;
                    final f26 f26Var4 = this.u0;
                    final z83 z83Var = this.v0;
                    final f26 f26Var5 = this.w0;
                    final float f5 = this.x0;
                    final xy6 xy6Var3 = this.y0;
                    final float f6 = this.z0;
                    final boolean z7 = this.A0;
                    final ed0 ed0Var = this.B0;
                    final f26 f26Var6 = this.C0;
                    final float f7 = this.D0;
                    x83Var = new x83() { // from class: gz0
                        @Override // defpackage.x83
                        public final Object c() {
                            int i4 = i3;
                            mm7 mm7Var2 = mm7.a;
                            switch (i4) {
                                case 0:
                                    f26 f26Var7 = f26Var;
                                    f26Var7.U = true;
                                    jz0.A(f26Var2, f26Var7, f26Var3, z2, z3, f2, z4, z5, z6, gr1Var, an0Var2, bn0Var2, f3, xy6Var, f4, xy6Var2, f26Var4, z83Var, f26Var5, f5, xy6Var3, f6, z7, ed0Var, f26Var6, f7);
                                    break;
                                default:
                                    f26 f26Var8 = f26Var;
                                    f26Var8.U = true;
                                    jz0.A(f26Var2, f26Var3, f26Var8, z2, z3, f2, z4, z5, z6, gr1Var, an0Var2, bn0Var2, f3, xy6Var, f4, xy6Var2, f26Var4, z83Var, f26Var5, f5, xy6Var3, f6, z7, ed0Var, f26Var6, f7);
                                    break;
                            }
                            return mm7Var2;
                        }
                    };
                }
                this.Z = 1;
                return qz0.B(ljVar, f, this.c0, fL, this.f0, x83Var, null, null, null, this, 992) == hr1Var ? hr1Var : mm7Var;
            default:
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar2 = an0Var.d;
                float f8 = bn0Var.j;
                if (z) {
                    fFloatValue += (bn0Var.j - ((Number) an0Var.d.e()).floatValue()) * ((float) Math.sqrt(this.f0 * 0.45f)) * 0.35f;
                }
                float f9 = fFloatValue;
                final int i5 = 1;
                final f26 f26Var7 = this.g0;
                final f26 f26Var8 = this.h0;
                final f26 f26Var9 = this.i0;
                final boolean z8 = this.j0;
                final boolean z9 = this.k0;
                final float f10 = this.l0;
                final boolean z10 = this.m0;
                final boolean z11 = this.n0;
                final boolean z12 = this.o0;
                final gr1 gr1Var2 = this.p0;
                final an0 an0Var3 = this.a0;
                final bn0 bn0Var3 = this.b0;
                final float f11 = this.q0;
                final xy6 xy6Var4 = this.r0;
                final float f12 = this.s0;
                final xy6 xy6Var5 = this.t0;
                final f26 f26Var10 = this.u0;
                final z83 z83Var2 = this.v0;
                final f26 f26Var11 = this.w0;
                final float f13 = this.x0;
                final xy6 xy6Var6 = this.y0;
                final float f14 = this.z0;
                final boolean z13 = this.A0;
                final ed0 ed0Var2 = this.B0;
                final f26 f26Var12 = this.C0;
                final float f15 = this.D0;
                x83 x83Var2 = new x83() { // from class: gz0
                    @Override // defpackage.x83
                    public final Object c() {
                        int i6 = i5;
                        mm7 mm7Var2 = mm7.a;
                        switch (i6) {
                            case 0:
                                f26 f26Var13 = f26Var7;
                                f26Var13.U = true;
                                jz0.A(f26Var8, f26Var13, f26Var9, z8, z9, f10, z10, z11, z12, gr1Var2, an0Var3, bn0Var3, f11, xy6Var4, f12, xy6Var5, f26Var10, z83Var2, f26Var11, f13, xy6Var6, f14, z13, ed0Var2, f26Var12, f15);
                                break;
                            default:
                                f26 f26Var14 = f26Var7;
                                f26Var14.U = true;
                                jz0.A(f26Var8, f26Var9, f26Var14, z8, z9, f10, z10, z11, z12, gr1Var2, an0Var3, bn0Var3, f11, xy6Var4, f12, xy6Var5, f26Var10, z83Var2, f26Var11, f13, xy6Var6, f14, z13, ed0Var2, f26Var12, f15);
                                break;
                        }
                        return mm7Var2;
                    }
                };
                this.Z = 1;
                return qz0.B(ljVar2, f8, this.c0, f9, 0.8f, x83Var2, null, null, null, this, 992) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
