package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zq3 extends e67 implements n93 {
    public /* synthetic */ Object Y;
    public final /* synthetic */ oy4 Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ lj b0;
    public final /* synthetic */ lj c0;
    public final /* synthetic */ lj d0;
    public final /* synthetic */ long e0;
    public final /* synthetic */ lj f0;
    public final /* synthetic */ long g0;
    public final /* synthetic */ long h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq3(oy4 oy4Var, boolean z, lj ljVar, lj ljVar2, lj ljVar3, long j, lj ljVar4, long j2, long j3, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = oy4Var;
        this.a0 = z;
        this.b0 = ljVar;
        this.c0 = ljVar2;
        this.d0 = ljVar3;
        this.e0 = j;
        this.f0 = ljVar4;
        this.g0 = j2;
        this.h0 = j3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        zq3 zq3Var = (zq3) v((rp1) obj2, (gr1) obj);
        mm7 mm7Var = mm7.a;
        zq3Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        zq3 zq3Var = new zq3(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, rp1Var);
        zq3Var.Y = obj;
        return zq3Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        gr1 gr1Var = (gr1) this.Y;
        fy9.e(obj);
        if (!((Boolean) this.Z.getValue()).booleanValue()) {
            lj ljVar = this.f0;
            lj ljVar2 = this.d0;
            lj ljVar3 = this.c0;
            boolean z = this.a0;
            lj ljVar4 = this.b0;
            if (z) {
                t7a.e(gr1Var, null, null, new dr(ljVar4, null, 12), 3);
                t7a.e(gr1Var, null, null, new dr(ljVar3, null, 13), 3);
                t7a.e(gr1Var, null, null, new yq3(ljVar2, this.e0, null, 0), 3);
                t7a.e(gr1Var, null, null, new yq3(ljVar, this.g0, null, 1), 3);
            } else {
                t7a.e(gr1Var, null, null, new dr(ljVar4, null, 14), 3);
                t7a.e(gr1Var, null, null, new dr(ljVar3, null, 15), 3);
                t7a.e(gr1Var, null, null, new dr(ljVar2, null, 16), 3);
                t7a.e(gr1Var, null, null, new yq3(ljVar, this.h0, null, 2), 3);
            }
        }
        return mm7.a;
    }
}
