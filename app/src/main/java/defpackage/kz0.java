package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kz0 extends e67 implements n93 {
    public final /* synthetic */ float A0;
    public final /* synthetic */ xy6 B0;
    public final /* synthetic */ float C0;
    public final /* synthetic */ xy6 D0;
    public final /* synthetic */ xy6 E0;
    public final /* synthetic */ xy6 F0;
    public f26 Y;
    public int Z;
    public final /* synthetic */ z83 a0;
    public final /* synthetic */ x83 b0;
    public final /* synthetic */ float c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ an0 e0;
    public final /* synthetic */ ed0 f0;
    public final /* synthetic */ bn0 g0;
    public final /* synthetic */ xy6 h0;
    public final /* synthetic */ float i0;
    public final /* synthetic */ boolean j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ xy6 l0;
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
    public kz0(z83 z83Var, x83 x83Var, float f, boolean z, an0 an0Var, ed0 ed0Var, bn0 bn0Var, xy6 xy6Var, float f2, boolean z2, boolean z3, xy6 xy6Var2, float f3, xy6 xy6Var3, float f4, float f5, boolean z4, float f6, boolean z5, boolean z6, float f7, xy6 xy6Var4, float f8, xy6 xy6Var5, float f9, boolean z7, float f10, xy6 xy6Var6, float f11, xy6 xy6Var7, xy6 xy6Var8, xy6 xy6Var9, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = z83Var;
        this.b0 = x83Var;
        this.c0 = f;
        this.d0 = z;
        this.e0 = an0Var;
        this.f0 = ed0Var;
        this.g0 = bn0Var;
        this.h0 = xy6Var;
        this.i0 = f2;
        this.j0 = z2;
        this.k0 = z3;
        this.l0 = xy6Var2;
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

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((kz0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new kz0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0, this.D0, this.E0, this.F0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        f26 f26Var;
        z83 z83Var;
        int i = this.Z;
        if (i == 0) {
            fy9.e(obj);
            f26 f26Var2 = new f26();
            jz0 jz0Var = new jz0(this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, f26Var2, this.a0, new f26(), this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, this.C0, this.D0, this.E0, this.F0, null);
            this.Y = f26Var2;
            this.Z = 1;
            Object objD = l69.d(jz0Var, this);
            hr1 hr1Var = hr1.U;
            if (objD == hr1Var) {
                return hr1Var;
            }
            f26Var = f26Var2;
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f26Var = this.Y;
            fy9.e(obj);
        }
        if (!f26Var.U && (z83Var = this.a0) != null) {
            z83Var.n(et7.Y);
        }
        this.b0.c();
        return mm7.a;
    }
}
