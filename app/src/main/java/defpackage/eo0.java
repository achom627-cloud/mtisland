package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eo0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ xl a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ ns1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eo0(xl xlVar, int i, ns1 ns1Var, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.a0 = xlVar;
        this.b0 = i;
        this.c0 = ns1Var;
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
        return ((eo0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new eo0(this.a0, this.b0, this.c0, rp1Var, 0);
            case 1:
                return new eo0(this.a0, this.b0, this.c0, rp1Var, 1);
            case 2:
                return new eo0(this.a0, this.b0, this.c0, rp1Var, 2);
            default:
                return new eo0(this.a0, this.b0, this.c0, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        int i2 = this.b0;
        mm7 mm7Var = mm7.a;
        xl xlVar = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    lj ljVar = ((an0) xlVar.X).k;
                    this.Z = 1;
                    return ro0.b(ljVar, 1.0f, this.b0, this.c0, 0, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar2 = ((an0) xlVar.X).j;
                int i5 = ln4.i(i2 * 0.5f);
                this.Z = 1;
                return ro0.b(ljVar2, 0.0f, i5, this.c0, 0, this) == hr1Var ? hr1Var : mm7Var;
            case 2:
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    lj ljVar3 = ((an0) xlVar.X).k;
                    this.Z = 1;
                    return ro0.b(ljVar3, 1.0f, this.b0, this.c0, 0, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i6 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i7 = this.Z;
                if (i7 != 0) {
                    if (i7 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar4 = ((an0) xlVar.X).j;
                float f = i2;
                int i8 = ln4.i(0.72f * f);
                int i9 = ln4.i(f * 0.28f);
                this.Z = 1;
                return ro0.b(ljVar4, 1.0f, i8, this.c0, i9, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
