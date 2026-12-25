package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zn0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ ns1 d0;
    public final /* synthetic */ ns1 e0;
    public final /* synthetic */ int f0;
    public final /* synthetic */ xl g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zn0(boolean z, int i, int i2, ns1 ns1Var, ns1 ns1Var2, int i3, xl xlVar, rp1 rp1Var, int i4) {
        super(2, rp1Var);
        this.Y = i4;
        this.a0 = z;
        this.b0 = i;
        this.c0 = i2;
        this.d0 = ns1Var;
        this.e0 = ns1Var2;
        this.f0 = i3;
        this.g0 = xlVar;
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
        return ((zn0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new zn0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, rp1Var, 0);
            default:
                return new zn0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        xl xlVar = this.g0;
        int i2 = this.f0;
        ns1 ns1Var = this.e0;
        ns1 ns1Var2 = this.d0;
        int i3 = this.b0;
        boolean z = this.a0;
        hr1 hr1Var = hr1.U;
        int i4 = this.c0;
        switch (i) {
            case 0:
                int i5 = this.Z;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                if (!z) {
                    i3 = i4;
                }
                if (z) {
                    ns1Var = ns1Var2;
                }
                if (!z) {
                    i2 = 0;
                }
                int i6 = i2;
                lj ljVar = ((an0) xlVar.X).j;
                this.Z = 1;
                return ro0.b(ljVar, 1.0f, i3, ns1Var, i6, this) == hr1Var ? hr1Var : mm7Var;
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
                if (!z) {
                    i3 = (i4 * 2) / 3;
                }
                if (z) {
                    ns1Var = ns1Var2;
                }
                if (!z) {
                    i2 = i4 / 3;
                }
                int i8 = i2;
                lj ljVar2 = ((an0) xlVar.X).j;
                this.Z = 1;
                return ro0.b(ljVar2, 1.0f, i3, ns1Var, i8, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
