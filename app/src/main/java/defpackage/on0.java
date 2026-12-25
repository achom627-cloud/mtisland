package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class on0 extends e67 implements n93 {
    public /* synthetic */ Object Y;
    public final /* synthetic */ ie3 Z;
    public final /* synthetic */ ed0 a0;
    public final /* synthetic */ ch5 b0;
    public final /* synthetic */ dc2 c0;
    public final /* synthetic */ an0 d0;
    public final /* synthetic */ zz0 e0;
    public final /* synthetic */ oy4 f0;
    public final /* synthetic */ oy4 g0;
    public final /* synthetic */ oy4 h0;
    public final /* synthetic */ gi5 i0;
    public final /* synthetic */ oy4 j0;
    public final /* synthetic */ gi5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on0(ie3 ie3Var, ed0 ed0Var, ch5 ch5Var, dc2 dc2Var, an0 an0Var, zz0 zz0Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, gi5 gi5Var, oy4 oy4Var4, gi5 gi5Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = ie3Var;
        this.a0 = ed0Var;
        this.b0 = ch5Var;
        this.c0 = dc2Var;
        this.d0 = an0Var;
        this.e0 = zz0Var;
        this.f0 = oy4Var;
        this.g0 = oy4Var2;
        this.h0 = oy4Var3;
        this.i0 = gi5Var;
        this.j0 = oy4Var4;
        this.k0 = gi5Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        on0 on0Var = (on0) v((rp1) obj2, (gr1) obj);
        mm7 mm7Var = mm7.a;
        on0Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        on0 on0Var = new on0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, rp1Var);
        on0Var.Y = obj;
        return on0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        gr1 gr1Var = (gr1) this.Y;
        fy9.e(obj);
        mm7 mm7Var = mm7.a;
        ie3 ie3Var = this.Z;
        if (ie3Var == null) {
            return mm7Var;
        }
        float f = un0.b;
        oy4 oy4Var = this.f0;
        boolean z = ((ch5) oy4Var.getValue()) == null;
        ed0 ed0Var = this.a0;
        bn0 bn0Var = ed0Var.m;
        ch5 ch5Var = this.b0;
        ed0Var.A(((Number) ch5Var.U).floatValue(), ((Number) ch5Var.V).floatValue());
        ed0Var.a(ie3Var);
        ed0Var.b(0.0f);
        ed0Var.e();
        g58.a = true;
        bn0 bn0Var2 = ed0Var.k;
        float f2 = bn0Var2.f + bn0Var2.j;
        bn0 bn0Var3 = ed0Var.m;
        float f3 = bn0Var3.f + bn0Var3.j;
        bn0 bn0Var4 = ed0Var.g;
        oy4Var.setValue(new ch5(new Integer(ed0Var.e), new Integer(ln4.i(this.c0.C(un0.g) + Math.max(f2, Math.max(f3, bn0Var4.f + bn0Var4.j))))));
        if (z) {
            oy4 oy4Var2 = this.g0;
            zz0 zz0Var = (zz0) oy4Var2.getValue();
            an0 an0Var = this.d0;
            xl xlVar = new xl(zz0Var, ed0Var, an0Var);
            if (oz3.d((zz0) oy4Var2.getValue(), yz0.a)) {
                ro0.l(gr1Var, xlVar);
            } else {
                ro0.k(gr1Var, xlVar);
            }
            if (((zz0) oy4Var2.getValue()) instanceof xz0) {
                wz0 wz0Var = wz0.a;
                oy4Var2.setValue(wz0Var);
                ro0.k(gr1Var, new xl(wz0Var, ed0Var, an0Var, 0.0f));
            }
        } else if (this.e0 != null) {
            un0.c(this.h0, this.i0, ht5.a);
        } else {
            bn0 bn0Var5 = ed0Var.m;
            if (bn0Var.e != bn0Var5.e || bn0Var.f != bn0Var5.f || bn0Var.i != bn0Var5.i || bn0Var.j != bn0Var5.j) {
                this.j0.setValue(Boolean.TRUE);
            }
        }
        gi5 gi5Var = this.k0;
        gi5Var.i(gi5Var.a() + 1);
        return mm7Var;
    }
}
