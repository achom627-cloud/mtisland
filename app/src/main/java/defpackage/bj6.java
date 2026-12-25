package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bj6 extends e67 implements n93 {
    public /* synthetic */ Object Y;
    public final /* synthetic */ oy4 Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ lj b0;
    public final /* synthetic */ long c0;
    public final /* synthetic */ lj d0;
    public final /* synthetic */ float e0;
    public final /* synthetic */ lj f0;
    public final /* synthetic */ long g0;
    public final /* synthetic */ float h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj6(oy4 oy4Var, boolean z, lj ljVar, long j, lj ljVar2, float f, lj ljVar3, long j2, float f2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = oy4Var;
        this.a0 = z;
        this.b0 = ljVar;
        this.c0 = j;
        this.d0 = ljVar2;
        this.e0 = f;
        this.f0 = ljVar3;
        this.g0 = j2;
        this.h0 = f2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        bj6 bj6Var = (bj6) v((rp1) obj2, (gr1) obj);
        mm7 mm7Var = mm7.a;
        bj6Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        bj6 bj6Var = new bj6(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, rp1Var);
        bj6Var.Y = obj;
        return bj6Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        gr1 gr1Var = (gr1) this.Y;
        fy9.e(obj);
        boolean zBooleanValue = ((Boolean) this.Z.getValue()).booleanValue();
        mm7 mm7Var = mm7.a;
        if (zBooleanValue) {
            return mm7Var;
        }
        lj ljVar = this.f0;
        lj ljVar2 = this.d0;
        boolean z = this.a0;
        lj ljVar3 = this.b0;
        if (z) {
            t7a.e(gr1Var, null, null, new yq3(ljVar3, this.c0, null, 3), 3);
            t7a.e(gr1Var, null, null, new c10(ljVar2, this.e0, null, 4), 3);
            t7a.e(gr1Var, null, null, new qh5(ljVar, null, 12), 3);
            return mm7Var;
        }
        t7a.e(gr1Var, null, null, new yq3(ljVar3, this.g0, null, 4), 3);
        t7a.e(gr1Var, null, null, new c10(ljVar2, this.h0, null, 5), 3);
        t7a.e(gr1Var, null, null, new qh5(ljVar, null, 13), 3);
        return mm7Var;
    }
}
