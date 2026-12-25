package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fg6 extends e67 implements n93 {
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ jg6 c0;
    public final /* synthetic */ fi7 d0;
    public final /* synthetic */ float e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg6(Object obj, Object obj2, jg6 jg6Var, fi7 fi7Var, float f, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = obj;
        this.b0 = obj2;
        this.c0 = jg6Var;
        this.d0 = fi7Var;
        this.e0 = f;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((fg6) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        fg6 fg6Var = new fg6(this.a0, this.b0, this.c0, this.d0, this.e0, rp1Var);
        fg6Var.Z = obj;
        return fg6Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = null;
        jg6 jg6Var = this.c0;
        if (i == 0) {
            fy9.e(obj);
            gr1 gr1Var = (gr1) this.Z;
            Object obj2 = this.a0;
            Object obj3 = this.b0;
            if (oz3.d(obj2, obj3)) {
                jg6Var.p = null;
                if (oz3.d(jg6Var.d.getValue(), obj2)) {
                    return mm7Var;
                }
            } else {
                jg6.H(jg6Var);
            }
            boolean zD = oz3.d(obj2, obj3);
            float f = this.e0;
            if (!zD) {
                fi7 fi7Var = this.d0;
                fi7Var.r(obj2);
                fi7Var.o(0L);
                jg6Var.c.setValue(obj2);
                fi7Var.k(f);
            }
            jg6Var.Q(f);
            if (jg6Var.o.j()) {
                t7a.e(gr1Var, null, null, new yk3(jg6Var, rp1Var, 18), 3);
            } else {
                jg6Var.n = Long.MIN_VALUE;
            }
            this.Y = 1;
            Object objK = jg6.K(jg6Var, this);
            hr1 hr1Var = hr1.U;
            if (objK == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        jg6Var.P();
        return mm7Var;
    }
}
