package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zy0 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ x83 Z;
    public final /* synthetic */ float a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ ed0 d0;
    public final /* synthetic */ an0 e0;
    public final /* synthetic */ bn0 f0;
    public final /* synthetic */ xy6 g0;
    public final /* synthetic */ lj h0;
    public final /* synthetic */ float i0;
    public final /* synthetic */ xy6 j0;
    public final /* synthetic */ lj k0;
    public final /* synthetic */ float l0;
    public final /* synthetic */ xy6 m0;
    public final /* synthetic */ z83 n0;
    public final /* synthetic */ lj o0;
    public final /* synthetic */ float p0;
    public final /* synthetic */ xy6 q0;
    public final /* synthetic */ lj r0;
    public final /* synthetic */ float s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy0(x83 x83Var, float f, boolean z, boolean z2, ed0 ed0Var, an0 an0Var, bn0 bn0Var, xy6 xy6Var, lj ljVar, float f2, xy6 xy6Var2, lj ljVar2, float f3, xy6 xy6Var3, z83 z83Var, lj ljVar3, float f4, xy6 xy6Var4, lj ljVar4, float f5, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = x83Var;
        this.a0 = f;
        this.b0 = z;
        this.c0 = z2;
        this.d0 = ed0Var;
        this.e0 = an0Var;
        this.f0 = bn0Var;
        this.g0 = xy6Var;
        this.h0 = ljVar;
        this.i0 = f2;
        this.j0 = xy6Var2;
        this.k0 = ljVar2;
        this.l0 = f3;
        this.m0 = xy6Var3;
        this.n0 = z83Var;
        this.o0 = ljVar3;
        this.p0 = f4;
        this.q0 = xy6Var4;
        this.r0 = ljVar4;
        this.s0 = f5;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((zy0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new zy0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            yy0 yy0Var = new yy0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, null);
            this.Y = 1;
            Object objD = l69.d(yy0Var, this);
            hr1 hr1Var = hr1.U;
            if (objD == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        this.Z.c();
        return mm7.a;
    }
}
