package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yu2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ av2 a0;
    public final /* synthetic */ gr3 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yu2(av2 av2Var, gr3 gr3Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = av2Var;
        this.b0 = gr3Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((yu2) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        gr3 gr3Var = this.b0;
        av2 av2Var = this.a0;
        switch (i) {
            case 0:
                return new yu2(av2Var, gr3Var, rp1Var, 0);
            default:
                return new yu2(av2Var, gr3Var, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr3 gr3Var = this.b0;
        av2 av2Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                s62 s62Var = av2Var.b;
                rv2 rv2Var = av2Var.i;
                this.Z = 1;
                return s62Var.p(gr3Var, rv2Var, this) == hr1Var ? hr1Var : mm7Var;
            default:
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                s62 s62Var2 = av2Var.b;
                rv2 rv2Var2 = av2Var.i;
                this.Z = 1;
                return s62Var2.q(gr3Var, rv2Var2, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
