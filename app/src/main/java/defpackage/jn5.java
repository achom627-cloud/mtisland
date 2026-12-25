package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jn5 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ k21 b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ oy4 d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ oy4 f0;
    public final /* synthetic */ oy4 g0;
    public final /* synthetic */ gi5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jn5(k21 k21Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, oy4 oy4Var5, gi5 gi5Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = k21Var;
        this.c0 = oy4Var;
        this.d0 = oy4Var2;
        this.e0 = oy4Var3;
        this.f0 = oy4Var4;
        this.g0 = oy4Var5;
        this.h0 = gi5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        ps1 ps1Var = (ps1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((jn5) v(rp1Var, ps1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                jn5 jn5Var = new jn5(this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, rp1Var, 0);
                jn5Var.a0 = obj;
                return jn5Var;
            default:
                jn5 jn5Var2 = new jn5(this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, rp1Var, 1);
                jn5Var2.a0 = obj;
                return jn5Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gi5 gi5Var = this.h0;
        oy4 oy4Var = this.g0;
        oy4 oy4Var2 = this.f0;
        oy4 oy4Var3 = this.e0;
        oy4 oy4Var4 = this.d0;
        oy4 oy4Var5 = this.c0;
        k21 k21Var = this.b0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                ps1 ps1Var = (ps1) this.a0;
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    if (ps1Var != null) {
                        oy4Var5.setValue(new tm5(ps1Var.m, ps1Var.t, ps1Var.q, ps1Var.r, ps1Var.s, ps1Var.w, ps1Var.x, ps1Var.n, ps1Var.o));
                        oy4Var4.setValue(ps1Var.e());
                        oy4Var2.setValue(ps1Var.c(k21Var.A, (zn5) oy4Var3.getValue()));
                        oy4Var.setValue(ps1Var.d((ao5) oy4Var.getValue()));
                    }
                    this.a0 = null;
                    this.Z = 1;
                    if (u99.b(1000L, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                vm0.a();
                gi5Var.i(350);
                return mm7Var;
            default:
                ps1 ps1Var2 = (ps1) this.a0;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    if (ps1Var2 != null) {
                        oy4Var5.setValue(new tm5(ps1Var2.m, ps1Var2.t, ps1Var2.q, ps1Var2.r, ps1Var2.s, ps1Var2.w, ps1Var2.x, ps1Var2.n, ps1Var2.o));
                        oy4Var4.setValue(ps1Var2.e());
                        oy4Var2.setValue(ps1Var2.c(k21Var.A, (zn5) oy4Var3.getValue()));
                        oy4Var.setValue(ps1Var2.d((ao5) oy4Var.getValue()));
                    }
                    this.a0 = null;
                    this.Z = 1;
                    if (u99.b(1000L, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    mm7Var = mm7Var;
                }
                vm0.a();
                gi5Var.i(350);
                return mm7Var;
        }
    }
}
