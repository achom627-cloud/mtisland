package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yy0 extends e67 implements n93 {
    public /* synthetic */ Object Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ ed0 c0;
    public final /* synthetic */ an0 d0;
    public final /* synthetic */ bn0 e0;
    public final /* synthetic */ xy6 f0;
    public final /* synthetic */ lj g0;
    public final /* synthetic */ float h0;
    public final /* synthetic */ xy6 i0;
    public final /* synthetic */ lj j0;
    public final /* synthetic */ float k0;
    public final /* synthetic */ xy6 l0;
    public final /* synthetic */ z83 m0;
    public final /* synthetic */ lj n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ xy6 p0;
    public final /* synthetic */ lj q0;
    public final /* synthetic */ float r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy0(float f, boolean z, boolean z2, ed0 ed0Var, an0 an0Var, bn0 bn0Var, xy6 xy6Var, lj ljVar, float f2, xy6 xy6Var2, lj ljVar2, float f3, xy6 xy6Var3, z83 z83Var, lj ljVar3, float f4, xy6 xy6Var4, lj ljVar4, float f5, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = f;
        this.a0 = z;
        this.b0 = z2;
        this.c0 = ed0Var;
        this.d0 = an0Var;
        this.e0 = bn0Var;
        this.f0 = xy6Var;
        this.g0 = ljVar;
        this.h0 = f2;
        this.i0 = xy6Var2;
        this.j0 = ljVar2;
        this.k0 = f3;
        this.l0 = xy6Var3;
        this.m0 = z83Var;
        this.n0 = ljVar3;
        this.o0 = f4;
        this.p0 = xy6Var4;
        this.q0 = ljVar4;
        this.r0 = f5;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        yy0 yy0Var = (yy0) v((rp1) obj2, (gr1) obj);
        mm7 mm7Var = mm7.a;
        yy0Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        yy0 yy0Var = new yy0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, rp1Var);
        yy0Var.Y = obj;
        return yy0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        gr1 gr1Var = (gr1) this.Y;
        fy9.e(obj);
        float f = this.Z;
        float f2 = 0.0f;
        ed0 ed0Var = this.c0;
        an0 an0Var = this.d0;
        rp1 rp1Var = null;
        if (f == 0.0f) {
            t7a.e(gr1Var, null, null, new uy0(an0Var, ed0Var, rp1Var, 0), 3);
        }
        if (this.a0 && !this.b0) {
            f2 = 5.0f / (ed0Var.N + 1.0f);
        }
        float f3 = f2;
        float f4 = this.h0;
        lj ljVar = this.g0;
        xy6 xy6Var = this.i0;
        t7a.e(gr1Var, null, null, new yk(ljVar, f4, xy6Var, f3, (rp1) null), 3);
        t7a.e(gr1Var, null, null, new wy0(this.j0, this.k0, xy6Var, f3, this.a0, this.Z, gr1Var, this.d0, this.l0, this.m0, null), 3);
        float f5 = this.o0;
        lj ljVar2 = this.n0;
        xy6 xy6Var2 = this.p0;
        t7a.e(gr1Var, null, null, new xy0(ljVar2, f5, xy6Var2, null, 0), 3);
        t7a.e(gr1Var, null, null, new xy0(this.q0, this.r0, xy6Var2, null, 1), 3);
        xy6 xy6Var3 = this.f0;
        t7a.e(gr1Var, null, null, new ny0(an0Var, xy6Var3, null, 3), 3);
        qz0.a(gr1Var, ed0Var, an0Var, this.e0, xy6Var3);
        return mm7.a;
    }
}
