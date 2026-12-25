package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ko0 extends e67 implements n93 {
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ g70 a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ ns1 d0;
    public final /* synthetic */ ns1 e0;
    public final /* synthetic */ ed0 f0;
    public final /* synthetic */ x83 g0;
    public final /* synthetic */ x83 h0;
    public final /* synthetic */ xl i0;
    public final /* synthetic */ bn0 j0;
    public final /* synthetic */ bn0 k0;
    public final /* synthetic */ ns1 l0;
    public final /* synthetic */ int m0;
    public final /* synthetic */ ns1 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko0(g70 g70Var, int i, int i2, ns1 ns1Var, ns1 ns1Var2, ed0 ed0Var, x83 x83Var, x83 x83Var2, xl xlVar, bn0 bn0Var, bn0 bn0Var2, ns1 ns1Var3, int i3, ns1 ns1Var4, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = g70Var;
        this.b0 = i;
        this.c0 = i2;
        this.d0 = ns1Var;
        this.e0 = ns1Var2;
        this.f0 = ed0Var;
        this.g0 = x83Var;
        this.h0 = x83Var2;
        this.i0 = xlVar;
        this.j0 = bn0Var;
        this.k0 = bn0Var2;
        this.l0 = ns1Var3;
        this.m0 = i3;
        this.n0 = ns1Var4;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((ko0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        ko0 ko0Var = new ko0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, rp1Var);
        ko0Var.Z = obj;
        return ko0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i;
        ns1 ns1Var;
        int i2;
        int i3;
        gr1 gr1Var = (gr1) this.Z;
        int i4 = this.Y;
        if (i4 == 0) {
            fy9.e(obj);
            t7a.e(gr1Var, null, null, new go0(this.a0, this.b0, this.c0, this.h0, (rp1) null), 3);
            g70 g70Var = this.a0;
            int iOrdinal = g70Var.ordinal();
            int i5 = this.b0;
            int i6 = this.c0;
            if (iOrdinal == 0) {
                i = i5 / 3;
            } else {
                if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                    ev2.m();
                    return null;
                }
                i = i6 / 3;
            }
            int i7 = i;
            int iOrdinal2 = g70Var.ordinal();
            ns1 ns1Var2 = this.d0;
            if (iOrdinal2 != 0) {
                ns1Var = this.e0;
                if (iOrdinal2 != 1 && iOrdinal2 != 2 && iOrdinal2 != 3) {
                    ev2.m();
                    return null;
                }
            } else {
                ns1Var = ns1Var2;
            }
            rp1 rp1Var = null;
            xl xlVar = this.i0;
            bn0 bn0Var = this.j0;
            bn0 bn0Var2 = this.k0;
            g70 g70Var2 = this.a0;
            int i8 = this.b0;
            int i9 = this.c0;
            ns1 ns1Var3 = this.l0;
            int i10 = this.m0;
            ns1 ns1Var4 = this.n0;
            ArrayList arrayListM = qz8.m(t7a.e(gr1Var, null, null, new ho0(xlVar, bn0Var, bn0Var2, g70Var2, i8, ns1Var2, i9, ns1Var3, i10, ns1Var4, rp1Var, 2), 3), t7a.e(gr1Var, null, null, new ho0(this.i0, this.j0, this.k0, this.a0, this.b0, ns1Var2, this.c0, ns1Var3, this.m0, ns1Var4, rp1Var, 3), 3), t7a.e(gr1Var, null, null, new io0(this.a0, this.i0, this.k0, this.b0, ns1Var2, this.c0, ns1Var3, null), 3), t7a.e(gr1Var, null, null, new ho0(this.i0, this.j0, this.k0, this.a0, this.b0, ns1Var2, this.c0, ns1Var3, this.m0, ns1Var4, rp1Var, 4), 3), t7a.e(gr1Var, null, null, new ho0(this.i0, this.j0, this.k0, this.a0, this.b0, ns1Var2, this.c0, ns1Var3, this.m0, ns1Var4, rp1Var, 5), 3), t7a.e(gr1Var, null, null, new ho0(this.i0, this.j0, this.k0, this.a0, this.b0, ns1Var2, this.c0, ns1Var3, this.m0, ns1Var4, rp1Var, 6), 3), t7a.e(gr1Var, null, null, new a00(this.i0, i7, ns1Var, (rp1) null, 2), 3), t7a.e(gr1Var, null, null, new jo0(this.a0, this.i0, this.b0, ns1Var2, this.c0, ns1Var3, null), 3));
            if (this.f0.M == cm.U) {
                rp1 rp1Var2 = null;
                arrayListM.add(t7a.e(gr1Var, null, null, new ho0(this.i0, this.j0, this.k0, this.a0, this.b0, ns1Var2, this.c0, ns1Var3, this.m0, ns1Var4, rp1Var2, 0), 3));
                arrayListM.add(t7a.e(gr1Var, null, null, new ho0(this.i0, this.j0, this.k0, this.a0, this.b0, ns1Var2, this.c0, ns1Var3, this.m0, ns1Var4, rp1Var2, 1), 3));
            } else {
                int iOrdinal3 = g70Var.ordinal();
                if (iOrdinal3 != 0) {
                    if (iOrdinal3 != 1) {
                        i3 = 2;
                        if (iOrdinal3 != 2 && iOrdinal3 != 3) {
                            ev2.m();
                            return null;
                        }
                    } else {
                        i3 = 2;
                    }
                    i2 = (i6 * i3) / 3;
                } else {
                    i2 = (i5 * 2) / 3;
                }
                int i11 = i2;
                rp1 rp1Var3 = null;
                arrayListM.add(t7a.e(gr1Var, null, null, new do0(this.i0, this.k0, i11, ns1Var2, rp1Var3, 9), 3));
                arrayListM.add(t7a.e(gr1Var, null, null, new do0(this.i0, this.k0, i11, ns1Var2, rp1Var3, 10), 3));
            }
            this.Z = null;
            this.Y = 1;
            Object objB = y4a.b(arrayListM, this);
            hr1 hr1Var = hr1.U;
            if (objB == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i4 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        this.g0.c();
        return mm7.a;
    }
}
