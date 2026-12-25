package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cy0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ ed0 a0;
    public final /* synthetic */ an0 b0;
    public final /* synthetic */ bn0 c0;
    public final /* synthetic */ xy6 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cy0(ed0 ed0Var, an0 an0Var, bn0 bn0Var, xy6 xy6Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = ed0Var;
        this.b0 = an0Var;
        this.c0 = bn0Var;
        this.d0 = xy6Var;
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
            case 1:
                break;
            case 2:
                break;
        }
        return ((cy0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new cy0(this.a0, this.b0, this.c0, this.d0, rp1Var, 0);
            case 1:
                return new cy0(this.a0, this.b0, this.c0, this.d0, rp1Var, 1);
            case 2:
                return new cy0(this.a0, this.b0, this.c0, this.d0, rp1Var, 2);
            default:
                return new cy0(this.a0, this.b0, this.c0, this.d0, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        xy6 xy6Var = this.d0;
        bn0 bn0Var = this.c0;
        an0 an0Var = this.b0;
        ed0 ed0Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    float f = bn0Var.a;
                    this.Z = 1;
                    return qz0.b(ed0Var, an0Var, f, xy6Var, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    float f2 = bn0Var.a;
                    this.Z = 1;
                    return qz0.b(ed0Var, an0Var, f2, xy6Var, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    float f3 = bn0Var.a;
                    this.Z = 1;
                    return qz0.b(ed0Var, an0Var, f3, xy6Var, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    float f4 = bn0Var.a;
                    this.Z = 1;
                    return qz0.b(ed0Var, an0Var, f4, xy6Var, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i5 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
