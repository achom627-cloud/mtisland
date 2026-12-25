package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fo0 extends e67 implements n93 {
    public final /* synthetic */ int Y = 2;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ Object d0;
    public final /* synthetic */ Object e0;
    public final /* synthetic */ Object f0;
    public final /* synthetic */ Object g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo0(ug5 ug5Var, boolean[] zArr, int i, Context context, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = ug5Var;
        this.b0 = zArr;
        this.c0 = i;
        this.e0 = context;
        this.f0 = oy4Var;
        this.d0 = oy4Var2;
        this.g0 = oy4Var3;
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
        }
        return ((fo0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.g0;
        Object obj3 = this.d0;
        Object obj4 = this.f0;
        Object obj5 = this.e0;
        Object obj6 = this.b0;
        switch (i) {
            case 0:
                fo0 fo0Var = new fo0((x83) obj6, this.c0, (z83) obj5, (xl) obj4, (ns1) obj3, (bn0) obj2, rp1Var);
                fo0Var.a0 = obj;
                return fo0Var;
            case 1:
                fo0 fo0Var2 = new fo0((x83) obj6, this.c0, (ns1) obj3, (z83) obj5, (xl) obj4, (bn0) obj2, rp1Var);
                fo0Var2.a0 = obj;
                return fo0Var2;
            default:
                return new fo0((ug5) this.a0, (boolean[]) obj6, this.c0, (Context) obj5, (oy4) obj4, (oy4) obj3, (oy4) obj2, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.d0;
        Object obj3 = this.f0;
        Object obj4 = this.e0;
        Object obj5 = this.b0;
        hr1 hr1Var = hr1.U;
        int i2 = 11;
        Object obj6 = this.g0;
        switch (i) {
            case 0:
                ns1 ns1Var = (ns1) obj2;
                xl xlVar = (xl) obj3;
                gr1 gr1Var = (gr1) this.a0;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    rp1 rp1Var = null;
                    int i4 = this.c0;
                    t7a.e(gr1Var, null, null, new e10((rp1) null, (z83) obj4, i4), 3);
                    rp1 rp1Var2 = null;
                    List listL = qz8.l(t7a.e(gr1Var, null, null, new eo0(xlVar, i4, ns1Var, rp1Var, 1), 3), t7a.e(gr1Var, null, null, new do0(xlVar, (bn0) obj6, this.c0, ns1Var, rp1Var2, 1), 3), t7a.e(gr1Var, null, null, new do0(xlVar, (bn0) obj6, this.c0, ns1Var, rp1Var2, 2), 3), t7a.e(gr1Var, null, null, new do0(xlVar, (bn0) obj6, this.c0, ns1Var, rp1Var2, 3), 3), t7a.e(gr1Var, null, null, new do0(xlVar, (bn0) obj6, this.c0, ns1Var, rp1Var2, 4), 3), t7a.e(gr1Var, null, null, new do0(xlVar, (bn0) obj6, this.c0, ns1Var, rp1Var2, 5), 3), t7a.e(gr1Var, null, null, new do0(xlVar, (bn0) obj6, this.c0, ns1Var, rp1Var2, 6), 3), t7a.e(gr1Var, null, null, new do0(xlVar, (bn0) obj6, this.c0, ns1Var, rp1Var2, 7), 3), t7a.e(gr1Var, null, null, new do0(xlVar, (bn0) obj6, this.c0, ns1Var, rp1Var2, 8), 3), t7a.e(gr1Var, null, null, new do0(xlVar, (bn0) obj6, this.c0, ns1Var, null, 0), 3), t7a.e(gr1Var, null, null, new eo0(xlVar, i4, ns1Var, rp1Var, 0), 3));
                    this.a0 = null;
                    this.Z = 1;
                    if (y4a.b(listL, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                ((x83) obj5).c();
                return mm7Var;
            case 1:
                xl xlVar2 = (xl) obj3;
                ns1 ns1Var2 = (ns1) obj2;
                gr1 gr1Var2 = (gr1) this.a0;
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    int i6 = this.c0;
                    rp1 rp1Var3 = null;
                    t7a.e(gr1Var2, null, null, new a00(i6, ns1Var2, (z83) obj4, null), 3);
                    rp1 rp1Var4 = null;
                    List listL2 = qz8.l(t7a.e(gr1Var2, null, null, new eo0(xlVar2, i6, ns1Var2, rp1Var3, 3), 3), t7a.e(gr1Var2, null, null, new do0(xlVar2, (bn0) obj6, this.c0, ns1Var2, rp1Var4, 12), 3), t7a.e(gr1Var2, null, null, new do0(xlVar2, (bn0) obj6, this.c0, ns1Var2, rp1Var4, 13), 3), t7a.e(gr1Var2, null, null, new do0(xlVar2, (bn0) obj6, this.c0, ns1Var2, rp1Var4, 14), 3), t7a.e(gr1Var2, null, null, new do0(xlVar2, (bn0) obj6, this.c0, ns1Var2, rp1Var4, 15), 3), t7a.e(gr1Var2, null, null, new do0(xlVar2, (bn0) obj6, this.c0, ns1Var2, rp1Var4, 16), 3), t7a.e(gr1Var2, null, null, new do0(xlVar2, (bn0) obj6, this.c0, ns1Var2, rp1Var4, 17), 3), t7a.e(gr1Var2, null, null, new do0(xlVar2, (bn0) obj6, this.c0, ns1Var2, rp1Var4, 18), 3), t7a.e(gr1Var2, null, null, new do0(xlVar2, (bn0) obj6, this.c0, ns1Var2, rp1Var4, 19), 3), t7a.e(gr1Var2, null, null, new do0(xlVar2, (bn0) obj6, this.c0, ns1Var2, rp1Var4, 11), 3), t7a.e(gr1Var2, null, null, new eo0(xlVar2, i6, ns1Var2, rp1Var3, 2), 3));
                    this.a0 = null;
                    this.Z = 1;
                    if (y4a.b(listL2, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                ((x83) obj5).c();
                return mm7Var;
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
                tw0 tw0Var = new tw0(11, new xv0(a5a.o(new nq0((ug5) this.a0, i2)), 16));
                wi6 wi6Var = new wi6((boolean[]) obj5, (ug5) this.a0, this.c0, (Context) obj4, (oy4) obj3, (oy4) obj2, (oy4) obj6);
                this.Z = 1;
                return tw0Var.a(wi6Var, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo0(x83 x83Var, int i, z83 z83Var, xl xlVar, ns1 ns1Var, bn0 bn0Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = x83Var;
        this.c0 = i;
        this.e0 = z83Var;
        this.f0 = xlVar;
        this.d0 = ns1Var;
        this.g0 = bn0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo0(x83 x83Var, int i, ns1 ns1Var, z83 z83Var, xl xlVar, bn0 bn0Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = x83Var;
        this.c0 = i;
        this.d0 = ns1Var;
        this.e0 = z83Var;
        this.f0 = xlVar;
        this.g0 = bn0Var;
    }
}
