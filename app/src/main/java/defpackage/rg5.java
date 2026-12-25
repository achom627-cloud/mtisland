package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rg5 extends e67 implements n93 {
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ ug5 a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ float c0;
    public final /* synthetic */ yl d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg5(ug5 ug5Var, int i, float f, yl ylVar, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = ug5Var;
        this.b0 = i;
        this.c0 = f;
        this.d0 = ylVar;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((rg5) v((rp1) obj2, (xe6) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        rg5 rg5Var = new rg5(this.a0, this.b0, this.c0, this.d0, rp1Var);
        rg5Var.Z = obj;
        return rg5Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i;
        int i2 = this.Y;
        mm7 mm7Var = mm7.a;
        if (i2 != 0) {
            if (i2 == 1) {
                fy9.e(obj);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        xe6 xe6Var = (xe6) this.Z;
        ug5 ug5Var = this.a0;
        q94 q94Var = new q94(xe6Var, ug5Var, 1);
        this.Y = 1;
        vg5 vg5Var = wg5.a;
        int i3 = this.b0;
        ug5Var.q.i(ug5Var.j(new Integer(i3).intValue()));
        boolean z = i3 > ug5Var.e;
        int iE = (q94Var.e() - ug5Var.e) + 1;
        if (((z && i3 > q94Var.e()) || (!z && i3 < ug5Var.e)) && Math.abs(i3 - ug5Var.e) >= 3) {
            if (z) {
                i = i3 - iE;
                int i4 = ug5Var.e;
                if (i < i4) {
                    i = i4;
                }
            } else {
                int i5 = iE + i3;
                i = ug5Var.e;
                if (i5 <= i) {
                    i = i5;
                }
            }
            q94Var.f(i, 0);
        }
        Object objC = p7a.c(0.0f, q94Var.b(i3) + this.c0, this.d0, new ow4(15, new g26(), q94Var), this, 4);
        hr1 hr1Var = hr1.U;
        if (objC != hr1Var) {
            objC = mm7Var;
        }
        return objC == hr1Var ? hr1Var : mm7Var;
    }
}
