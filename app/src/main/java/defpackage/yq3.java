package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yq3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ lj a0;
    public final /* synthetic */ long b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yq3(lj ljVar, long j, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = ljVar;
        this.b0 = j;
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
            case 3:
                break;
            case 4:
                break;
        }
        return ((yq3) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new yq3(this.a0, this.b0, rp1Var, 0);
            case 1:
                return new yq3(this.a0, this.b0, rp1Var, 1);
            case 2:
                return new yq3(this.a0, this.b0, rp1Var, 2);
            case 3:
                return new yq3(this.a0, this.b0, rp1Var, 3);
            case 4:
                return new yq3(this.a0, this.b0, rp1Var, 4);
            default:
                return new yq3(this.a0, this.b0, rp1Var, 5);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        long j = this.b0;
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
                ef1 ef1Var = new ef1(j);
                lj7 lj7Var = mn1.b;
                this.Z = 1;
                return lj.c(this.a0, ef1Var, lj7Var, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 1:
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
                ef1 ef1Var2 = new ef1(j);
                lj7 lj7Var2 = mn1.b;
                this.Z = 1;
                return lj.c(this.a0, ef1Var2, lj7Var2, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 2:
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
                ef1 ef1Var3 = new ef1(j);
                lj7 lj7Var3 = mn1.b;
                this.Z = 1;
                return lj.c(this.a0, ef1Var3, lj7Var3, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 3:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    ef1 ef1Var4 = new ef1(j);
                    this.Z = 1;
                    return lj.c(this.a0, ef1Var4, null, null, null, this, 14) == hr1Var ? hr1Var : mm7Var;
                }
                if (i5 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    ef1 ef1Var5 = new ef1(j);
                    this.Z = 1;
                    return lj.c(this.a0, ef1Var5, null, null, null, this, 14) == hr1Var ? hr1Var : mm7Var;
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
                p95 p95Var = new p95(j);
                xy6 xy6Var = kk6.d;
                this.Z = 1;
                return lj.c(this.a0, p95Var, xy6Var, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
