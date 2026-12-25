package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class al extends e67 implements n93 {
    public /* synthetic */ Object Y;
    public final /* synthetic */ dt7 Z;
    public final /* synthetic */ lj a0;
    public final /* synthetic */ float b0;
    public final /* synthetic */ float c0;
    public final /* synthetic */ lj d0;
    public final /* synthetic */ long e0;
    public final /* synthetic */ long f0;
    public final /* synthetic */ lj g0;
    public final /* synthetic */ long h0;
    public final /* synthetic */ long i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al(dt7 dt7Var, lj ljVar, float f, float f2, lj ljVar2, long j, long j2, lj ljVar3, long j3, long j4, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = dt7Var;
        this.a0 = ljVar;
        this.b0 = f;
        this.c0 = f2;
        this.d0 = ljVar2;
        this.e0 = j;
        this.f0 = j2;
        this.g0 = ljVar3;
        this.h0 = j3;
        this.i0 = j4;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        al alVar = (al) v((rp1) obj2, (gr1) obj);
        mm7 mm7Var = mm7.a;
        alVar.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        al alVar = new al(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, rp1Var);
        alVar.Y = obj;
        return alVar;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        gr1 gr1Var = (gr1) this.Y;
        fy9.e(obj);
        t7a.e(gr1Var, null, null, new yk(this.Z, this.a0, this.b0, this.c0, (rp1) null), 3);
        t7a.e(gr1Var, null, null, new zk(this.d0, this.e0, this.f0, null, 0), 3);
        t7a.e(gr1Var, null, null, new zk(this.g0, this.h0, this.i0, null, 1), 3);
        return mm7.a;
    }
}
