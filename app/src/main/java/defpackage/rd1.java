package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rd1 extends e67 implements n93 {
    public /* synthetic */ Object Y;
    public final /* synthetic */ a01 Z;
    public final /* synthetic */ qx0 a0;
    public final /* synthetic */ oy4 b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ a01 d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ hi5 f0;
    public final /* synthetic */ oy4 g0;
    public final /* synthetic */ oy4 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd1(a01 a01Var, qx0 qx0Var, oy4 oy4Var, oy4 oy4Var2, a01 a01Var2, oy4 oy4Var3, hi5 hi5Var, oy4 oy4Var4, oy4 oy4Var5, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = a01Var;
        this.a0 = qx0Var;
        this.b0 = oy4Var;
        this.c0 = oy4Var2;
        this.d0 = a01Var2;
        this.e0 = oy4Var3;
        this.f0 = hi5Var;
        this.g0 = oy4Var4;
        this.h0 = oy4Var5;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        rd1 rd1Var = (rd1) v((rp1) obj2, (gr1) obj);
        mm7 mm7Var = mm7.a;
        rd1Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        rd1 rd1Var = new rd1(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, rp1Var);
        rd1Var.Y = obj;
        return rd1Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        gr1 gr1Var = (gr1) this.Y;
        fy9.e(obj);
        id1 id1Var = new id1(this.a0, this.b0, this.c0, this.d0, this.e0, (rp1) null);
        rp1 rp1Var = null;
        t7a.e(gr1Var, null, null, id1Var, 3);
        qx0 qx0Var = this.a0;
        t7a.e(gr1Var, null, null, new q(qx0Var, this.f0, this.g0, rp1Var, 29), 3);
        t7a.e(gr1Var, null, null, new od1(qx0Var, this.e0, rp1Var, 0), 3);
        if (this.Z.a == iu0.E0) {
            t7a.e(gr1Var, null, null, new od1(qx0Var, this.h0, rp1Var, 1), 3);
        }
        return mm7.a;
    }
}
