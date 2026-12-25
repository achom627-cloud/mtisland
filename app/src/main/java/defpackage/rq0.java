package defpackage;

import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rq0 implements u13 {
    public final /* synthetic */ qz6 U;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ qx0 W;
    public final /* synthetic */ ed0 X;
    public final /* synthetic */ fi5 Y;
    public final /* synthetic */ gr1 Z;
    public final /* synthetic */ qz6 a0;
    public final /* synthetic */ dc2 b0;
    public final /* synthetic */ qz6 c0;
    public final /* synthetic */ fi5 d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ an0 f0;
    public final /* synthetic */ fi5 g0;

    public rq0(qz6 qz6Var, oy4 oy4Var, qx0 qx0Var, ed0 ed0Var, fi5 fi5Var, gr1 gr1Var, qz6 qz6Var2, dc2 dc2Var, qz6 qz6Var3, fi5 fi5Var2, oy4 oy4Var2, an0 an0Var, fi5 fi5Var3) {
        this.U = qz6Var;
        this.V = oy4Var;
        this.W = qx0Var;
        this.X = ed0Var;
        this.Y = fi5Var;
        this.Z = gr1Var;
        this.a0 = qz6Var2;
        this.b0 = dc2Var;
        this.c0 = qz6Var3;
        this.d0 = fi5Var2;
        this.e0 = oy4Var2;
        this.f0 = an0Var;
        this.g0 = fi5Var3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(float f, rp1 rp1Var) {
        qq0 qq0Var;
        zz0 zz0Var;
        if (rp1Var instanceof qq0) {
            qq0Var = (qq0) rp1Var;
            int i = qq0Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                qq0Var.a0 = i - Integer.MIN_VALUE;
            } else {
                qq0Var = new qq0(this, rp1Var);
            }
        } else {
            qq0Var = new qq0(this, rp1Var);
        }
        Object obj = qq0Var.Y;
        int i2 = qq0Var.a0;
        rp1 rp1Var2 = null;
        qz6 qz6Var = this.U;
        mm7 mm7Var = mm7.a;
        if (i2 == 0) {
            fy9.e(obj);
            zz0 zz0Var2 = (zz0) qz6Var.getValue();
            if (zz0Var2 instanceof xz0) {
                xz0 xz0Var = (xz0) zz0Var2;
                if (oz3.d(xz0Var.a, this.V.getValue())) {
                    g06 g06Var = this.W.G0;
                    oq0 oq0Var = new oq0(2, 0, null);
                    qq0Var.X = xz0Var;
                    qq0Var.a0 = 1;
                    Object objL = pz9.l(g06Var, oq0Var, qq0Var);
                    hr1 hr1Var = hr1.U;
                    if (objL == hr1Var) {
                        return hr1Var;
                    }
                    zz0Var = zz0Var2;
                }
            }
            return mm7Var;
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        xz0 xz0Var2 = qq0Var.X;
        fy9.e(obj);
        zz0Var = xz0Var2;
        if (oz3.d(qz6Var.getValue(), zz0Var)) {
            float fD = f58.d(this.a0, this.b0, this.c0, ((xz0) zz0Var).a);
            ed0 ed0Var = this.X;
            ed0Var.b(fD);
            ed0Var.e();
            bn0 bn0Var = ed0Var.k;
            float f2 = bn0Var.j;
            this.Y.k(bn0Var.i);
            xl xlVarH = f58.h(this.d0, this.e0, ed0Var, this.f0);
            WeakHashMap weakHashMap = ro0.a;
            gr1 gr1Var = this.Z;
            gr1Var.getClass();
            ed0 ed0Var2 = (ed0) xlVarH.W;
            ro0.i(ed0Var2);
            bn0 bn0Var2 = ed0Var2.k;
            an0 an0Var = (an0) xlVarH.X;
            xy6 xy6VarE = u2a.e(0.9f, 400.0f, null, 4);
            t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var2, xy6VarE, rp1Var2, 0), 3);
            t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var2, xy6VarE, rp1Var2, 1), 3);
            t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var2, xy6VarE, rp1Var2, 2), 3);
            t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var2, xy6VarE, rp1Var2, 3), 3);
            t7a.e(gr1Var, null, null, new oo0(an0Var, bn0Var2, xy6VarE, rp1Var2, 4), 3);
            t7a.e(gr1Var, null, null, new xj(this.U, zz0Var, this.g0, f2, this.f0, (rp1) null), 3);
        }
        return mm7Var;
    }

    @Override // defpackage.u13
    public final /* bridge */ /* synthetic */ Object b(Object obj, rp1 rp1Var) {
        return a(((Number) obj).floatValue(), rp1Var);
    }
}
