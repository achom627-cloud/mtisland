package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fz0 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ an0 Z;
    public final /* synthetic */ bn0 a0;
    public final /* synthetic */ xy6 b0;
    public final /* synthetic */ float c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ f26 f0;
    public final /* synthetic */ float g0;
    public final /* synthetic */ gr1 h0;
    public final /* synthetic */ xy6 i0;
    public final /* synthetic */ f26 j0;
    public final /* synthetic */ z83 k0;
    public final /* synthetic */ f26 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz0(an0 an0Var, bn0 bn0Var, xy6 xy6Var, float f, boolean z, boolean z2, f26 f26Var, float f2, gr1 gr1Var, xy6 xy6Var2, f26 f26Var2, z83 z83Var, f26 f26Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = an0Var;
        this.a0 = bn0Var;
        this.b0 = xy6Var;
        this.c0 = f;
        this.d0 = z;
        this.e0 = z2;
        this.f0 = f26Var;
        this.g0 = f2;
        this.h0 = gr1Var;
        this.i0 = xy6Var2;
        this.j0 = f26Var2;
        this.k0 = z83Var;
        this.l0 = f26Var3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((fz0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new fz0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        ez0 ez0Var = null;
        if (i == 0) {
            fy9.e(obj);
            final an0 an0Var = this.Z;
            lj ljVar = an0Var.c;
            float f = this.a0.i;
            final boolean z = this.e0;
            final f26 f26Var = this.f0;
            final float f2 = this.g0;
            final gr1 gr1Var = this.h0;
            final xy6 xy6Var = this.i0;
            x83 x83Var = new x83() { // from class: cz0
                @Override // defpackage.x83
                public final Object c() {
                    if (!z) {
                        jz0.B(f26Var, f2, gr1Var, an0Var, xy6Var);
                    }
                    return mm7.a;
                }
            };
            f26 f26Var2 = this.j0;
            boolean z2 = this.d0;
            dz0 dz0Var = z2 ? new dz0(f26Var2, this.k0, f26Var, f2, gr1Var, an0Var, xy6Var, 0) : null;
            if (z2) {
                ez0Var = new ez0(this.l0, f26Var2, this.k0, 0);
            }
            this.Y = 1;
            Object objB = qz0.B(ljVar, f, this.b0, this.c0, 0.8f, x83Var, dz0Var, ez0Var, null, this, 896);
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
