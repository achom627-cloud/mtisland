package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class py0 extends e67 implements n93 {
    public /* synthetic */ Object Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ an0 a0;
    public final /* synthetic */ ed0 b0;
    public final /* synthetic */ float c0;
    public final /* synthetic */ bn0 d0;
    public final /* synthetic */ xy6 e0;
    public final /* synthetic */ float f0;
    public final /* synthetic */ xy6 g0;
    public final /* synthetic */ float h0;
    public final /* synthetic */ float i0;
    public final /* synthetic */ xy6 j0;
    public final /* synthetic */ float k0;
    public final /* synthetic */ xy6 l0;
    public final /* synthetic */ float m0;
    public final /* synthetic */ xy6 n0;
    public final /* synthetic */ f26 o0;
    public final /* synthetic */ z83 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py0(float f, an0 an0Var, ed0 ed0Var, float f2, bn0 bn0Var, xy6 xy6Var, float f3, xy6 xy6Var2, float f4, float f5, xy6 xy6Var3, float f6, xy6 xy6Var4, float f7, xy6 xy6Var5, f26 f26Var, z83 z83Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = f;
        this.a0 = an0Var;
        this.b0 = ed0Var;
        this.c0 = f2;
        this.d0 = bn0Var;
        this.e0 = xy6Var;
        this.f0 = f3;
        this.g0 = xy6Var2;
        this.h0 = f4;
        this.i0 = f5;
        this.j0 = xy6Var3;
        this.k0 = f6;
        this.l0 = xy6Var4;
        this.m0 = f7;
        this.n0 = xy6Var5;
        this.o0 = f26Var;
        this.p0 = z83Var;
    }

    public static final void z(f26 f26Var, f26 f26Var2, f26 f26Var3, float f, bn0 bn0Var, gr1 gr1Var, an0 an0Var, xy6 xy6Var) {
        if (f26Var.U || !f26Var2.U || !f26Var3.U || f < 0.5f) {
            return;
        }
        f26Var.U = true;
        float f2 = 0.25f * f;
        float f3 = bn0Var.j * 0.12f;
        float f4 = f2 > f3 ? f3 : f2;
        qz0.m(gr1Var, an0Var.b, bn0Var.f, -f4, xy6Var, null, null, null, 112);
        qz0.m(gr1Var, an0Var.d, bn0Var.j, f4, xy6Var, null, null, null, 112);
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((py0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        py0 py0Var = new py0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, rp1Var);
        py0Var.Y = obj;
        return py0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        gr1 gr1Var = (gr1) this.Y;
        fy9.e(obj);
        f26 f26Var = new f26();
        float f = this.Z;
        rp1 rp1Var = null;
        an0 an0Var = this.a0;
        if (f == 0.0f) {
            t7a.e(gr1Var, null, null, new fy0(an0Var, this.b0, this.c0, (rp1) null), 3);
        }
        f26 f26Var2 = new f26();
        f26 f26Var3 = new f26();
        f26 f26Var4 = new f26();
        an0 an0Var2 = this.a0;
        bn0 bn0Var = this.d0;
        xy6 xy6Var = this.e0;
        t7a.e(gr1Var, null, null, new gy0(an0Var2, bn0Var, xy6Var, this.f0, null, 0), 3);
        bn0 bn0Var2 = this.d0;
        t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var2, xy6Var, rp1Var, 9), 3);
        xy6 xy6Var2 = this.g0;
        t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var2, xy6Var2, rp1Var, 10), 3);
        float f2 = this.i0;
        an0 an0Var3 = this.a0;
        bn0 bn0Var3 = this.d0;
        float f3 = this.h0;
        xy6 xy6Var3 = this.j0;
        t7a.e(gr1Var, null, null, new iy0(an0Var3, bn0Var3, xy6Var, f3, f26Var3, f26Var4, f26Var2, f2, gr1Var, xy6Var3, null), 3);
        z83 z83Var = this.p0;
        float f4 = this.k0;
        an0 an0Var4 = this.a0;
        bn0 bn0Var4 = this.d0;
        xy6 xy6Var4 = this.l0;
        float f5 = this.m0;
        float f6 = this.Z;
        xy6 xy6Var5 = this.n0;
        t7a.e(gr1Var, null, null, new my0(f4, gr1Var, an0Var4, bn0Var4, xy6Var4, f5, f26Var2, f26Var, f6, xy6Var5, f26Var4, f26Var3, this.i0, xy6Var3, this.o0, z83Var, null), 3);
        t7a.e(gr1Var, null, null, new ny0(an0Var, xy6Var2, rp1Var, 0), 3);
        t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var2, xy6Var5, rp1Var, 11), 3);
        t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var2, xy6Var2, rp1Var, 12), 3);
        return t7a.e(gr1Var, null, null, new cy0(this.b0, this.a0, this.d0, xy6Var2, null, 1), 3);
    }
}
