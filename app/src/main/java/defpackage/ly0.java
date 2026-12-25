package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ly0 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ an0 Z;
    public final /* synthetic */ bn0 a0;
    public final /* synthetic */ xy6 b0;
    public final /* synthetic */ float c0;
    public final /* synthetic */ f26 d0;
    public final /* synthetic */ f26 e0;
    public final /* synthetic */ float f0;
    public final /* synthetic */ gr1 g0;
    public final /* synthetic */ xy6 h0;
    public final /* synthetic */ f26 i0;
    public final /* synthetic */ f26 j0;
    public final /* synthetic */ float k0;
    public final /* synthetic */ xy6 l0;
    public final /* synthetic */ f26 m0;
    public final /* synthetic */ z83 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly0(an0 an0Var, bn0 bn0Var, xy6 xy6Var, float f, f26 f26Var, f26 f26Var2, float f2, gr1 gr1Var, xy6 xy6Var2, f26 f26Var3, f26 f26Var4, float f3, xy6 xy6Var3, f26 f26Var5, z83 z83Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = an0Var;
        this.a0 = bn0Var;
        this.b0 = xy6Var;
        this.c0 = f;
        this.d0 = f26Var;
        this.e0 = f26Var2;
        this.f0 = f2;
        this.g0 = gr1Var;
        this.h0 = xy6Var2;
        this.i0 = f26Var3;
        this.j0 = f26Var4;
        this.k0 = f3;
        this.l0 = xy6Var3;
        this.m0 = f26Var5;
        this.n0 = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((ly0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new ly0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            an0 an0Var = this.Z;
            lj ljVar = an0Var.c;
            bn0 bn0Var = this.a0;
            float f = bn0Var.i;
            float fN = qz0.n(qz0.l(ljVar), ((Number) an0Var.c.e()).floatValue(), bn0Var.i, this.c0, 0.0f);
            final f26 f26Var = this.d0;
            final f26 f26Var2 = this.e0;
            final float f2 = this.f0;
            final gr1 gr1Var = this.g0;
            final an0 an0Var2 = this.Z;
            final xy6 xy6Var = this.h0;
            final f26 f26Var3 = this.i0;
            final f26 f26Var4 = this.j0;
            final float f3 = this.k0;
            final bn0 bn0Var2 = this.a0;
            final xy6 xy6Var2 = this.l0;
            x83 x83Var = new x83() { // from class: jy0
                /* JADX WARN: Code duplicated, block: B:6:0x0012  */
                @Override // defpackage.x83
                public final Object c() {
                    an0 an0Var3;
                    f26 f26Var5 = f26Var2;
                    boolean z = f26Var5.U;
                    gr1 gr1Var2 = gr1Var;
                    an0 an0Var4 = an0Var2;
                    if (z) {
                        an0Var3 = an0Var4;
                    } else {
                        float f4 = f2;
                        if (f4 <= 0.0f) {
                            an0Var3 = an0Var4;
                        } else {
                            f26Var5.U = true;
                            an0Var3 = an0Var4;
                            t7a.e(gr1Var2, null, null, new oy0(an0Var3, f4, xy6Var, null, 0), 3);
                        }
                    }
                    f26 f26Var6 = f26Var;
                    f26Var6.U = true;
                    py0.z(f26Var3, f26Var6, f26Var4, f3, bn0Var2, gr1Var2, an0Var3, xy6Var2);
                    return mm7.a;
                }
            };
            ky0 ky0Var = new ky0(this.m0, this.n0);
            this.Y = 1;
            Object objB = qz0.B(ljVar, f, this.b0, fN, 0.9f, x83Var, ky0Var, null, null, this, 960);
            hr1 hr1Var = hr1.U;
            if (objB == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        return mm7.a;
    }
}
