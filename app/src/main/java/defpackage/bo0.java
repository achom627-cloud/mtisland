package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bo0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ xl b0;
    public final /* synthetic */ bn0 c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ ns1 e0;
    public final /* synthetic */ int f0;
    public final /* synthetic */ bn0 g0;
    public final /* synthetic */ int h0;
    public final /* synthetic */ ns1 i0;
    public final /* synthetic */ int j0;
    public final /* synthetic */ ns1 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bo0(boolean z, xl xlVar, bn0 bn0Var, int i, ns1 ns1Var, int i2, bn0 bn0Var2, int i3, ns1 ns1Var2, int i4, ns1 ns1Var3, rp1 rp1Var, int i5) {
        super(2, rp1Var);
        this.Y = i5;
        this.a0 = z;
        this.b0 = xlVar;
        this.c0 = bn0Var;
        this.d0 = i;
        this.e0 = ns1Var;
        this.f0 = i2;
        this.g0 = bn0Var2;
        this.h0 = i3;
        this.i0 = ns1Var2;
        this.j0 = i4;
        this.k0 = ns1Var3;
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
        return ((bo0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new bo0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, rp1Var, 0);
            default:
                return new bo0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        ns1 ns1Var = this.i0;
        int i2 = this.h0;
        int i3 = this.f0;
        ns1 ns1Var2 = this.e0;
        int i4 = this.d0;
        bn0 bn0Var = this.c0;
        xl xlVar = this.b0;
        boolean z = this.a0;
        hr1 hr1Var = hr1.U;
        bn0 bn0Var2 = this.g0;
        switch (i) {
            case 0:
                int i5 = this.Z;
                if (i5 != 0) {
                    if (i5 == 1 || i5 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                an0 an0Var = (an0) xlVar.X;
                if (z) {
                    lj ljVar = an0Var.b;
                    Float f = new Float(bn0Var.f);
                    int i6 = i3 - i4;
                    if (i6 < 0) {
                        i6 = 0;
                    }
                    List listL = qz8.l(new yi(f, i4, ns1Var2, i6), new yi(new Float(bn0Var2.f), i2, ns1Var, 0));
                    this.Z = 1;
                    if (ro0.h(ljVar, listL, this) != hr1Var) {
                        return mm7Var;
                    }
                } else {
                    lj ljVar2 = an0Var.b;
                    float f2 = bn0Var2.f;
                    this.Z = 2;
                    if (ro0.b(ljVar2, f2, this.j0, this.k0, 0, this) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
            default:
                int i7 = this.Z;
                if (i7 != 0) {
                    if (i7 == 1 || i7 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                an0 an0Var2 = (an0) xlVar.X;
                if (z) {
                    lj ljVar3 = an0Var2.b;
                    Float f3 = new Float(bn0Var.f);
                    int i8 = i3 - i4;
                    if (i8 < 0) {
                        i8 = 0;
                    }
                    List listL2 = qz8.l(new yi(f3, i4, ns1Var2, i8), new yi(new Float(bn0Var2.f), i2, ns1Var, 0));
                    this.Z = 1;
                    if (ro0.h(ljVar3, listL2, this) != hr1Var) {
                        return mm7Var;
                    }
                } else {
                    lj ljVar4 = an0Var2.b;
                    float f4 = bn0Var2.f;
                    this.Z = 2;
                    if (ro0.b(ljVar4, f4, this.j0, this.k0, 0, this) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
        }
    }
}
