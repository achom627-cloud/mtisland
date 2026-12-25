package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ts0 extends e67 implements n93 {
    public long Y;
    public float Z;
    public int a0;
    public int b0;
    public /* synthetic */ Object c0;
    public final /* synthetic */ rz5 d0;
    public final /* synthetic */ lj e0;
    public final /* synthetic */ lj f0;
    public final /* synthetic */ lj g0;
    public final /* synthetic */ oy4 h0;
    public final /* synthetic */ oy4 i0;
    public final /* synthetic */ oy4 j0;
    public final /* synthetic */ oy4 k0;
    public final /* synthetic */ oy4 l0;
    public final /* synthetic */ fi5 m0;
    public final /* synthetic */ boolean n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts0(rz5 rz5Var, lj ljVar, lj ljVar2, lj ljVar3, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, oy4 oy4Var5, fi5 fi5Var, boolean z, rp1 rp1Var) {
        super(2, rp1Var);
        this.d0 = rz5Var;
        this.e0 = ljVar;
        this.f0 = ljVar2;
        this.g0 = ljVar3;
        this.h0 = oy4Var;
        this.i0 = oy4Var2;
        this.j0 = oy4Var3;
        this.k0 = oy4Var4;
        this.l0 = oy4Var5;
        this.m0 = fi5Var;
        this.n0 = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((ts0) v((rp1) obj2, (wr0) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        ts0 ts0Var = new ts0(this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, rp1Var);
        ts0Var.c0 = obj;
        return ts0Var;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x014b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x014c A[RETURN] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        float f;
        int i;
        long j;
        long j2;
        Float f2;
        ds0 ds0Var;
        wr0 wr0Var = (wr0) this.c0;
        int i2 = this.b0;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.h0;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(obj);
            lj ljVar = this.e0;
            if (wr0Var != null) {
                boolean z = wr0Var.d;
                if (wr0Var.a == xr0.d0) {
                    ns1 ns1Var = ws0.a;
                    this.i0.setValue(Boolean.valueOf(z));
                    long j3 = wr0Var.b;
                    if (j3 == 16) {
                        j3 = ((ef1) this.j0.getValue()).a;
                    }
                    this.k0.setValue(vz0.e(j3, z));
                    this.l0.setValue(new wh3(this.d0));
                    float fC = vz0.c(2000L, wr0Var.c);
                    int i3 = (int) (2000.0f / fC);
                    this.m0.k(i3 / 1000.0f);
                    Float f3 = new Float(0.0f);
                    this.c0 = null;
                    this.Y = 2000L;
                    this.Z = fC;
                    this.a0 = i3;
                    this.b0 = 2;
                    if (ljVar.h(this, f3) != hr1Var) {
                        f = fC;
                        i = i3;
                        j = 2000;
                    }
                }
                return hr1Var;
            }
            ns1 ns1Var2 = ws0.a;
            if (((Boolean) oy4Var.getValue()).booleanValue()) {
                this.c0 = null;
                this.b0 = 1;
                if (vs0.z(ljVar, oy4Var, 1.0f, this) == hr1Var) {
                    return hr1Var;
                }
            }
            return mm7Var;
        }
        if (i2 == 1) {
            fy9.e(obj);
            return mm7Var;
        }
        if (i2 == 2) {
            i = this.a0;
            f = this.Z;
            j = this.Y;
            fy9.e(obj);
        } else {
            if (i2 == 3) {
                i = this.a0;
                f = this.Z;
                long j4 = this.Y;
                fy9.e(obj);
                j2 = j4;
                f2 = new Float(0.0f);
                this.c0 = null;
                this.Y = j2;
                this.Z = f;
                this.a0 = i;
                this.b0 = 4;
                if (this.g0.h(this, f2) != hr1Var) {
                }
                return hr1Var;
            }
            if (i2 != 4) {
                if (i2 == 5) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.a0;
            f = this.Z;
            j2 = this.Y;
            fy9.e(obj);
        }
        int i4 = i;
        float f4 = f;
        ns1 ns1Var3 = ws0.a;
        oy4Var.setValue(Boolean.TRUE);
        ds0Var = new ds0(this.n0, this.f0, f4, this.g0, i4, this.e0, this.h0, null, 1);
        this.c0 = null;
        this.Y = j2;
        this.Z = f4;
        this.a0 = i4;
        this.b0 = 5;
        if (l69.d(ds0Var, this) != hr1Var) {
            return hr1Var;
        }
        return mm7Var;
        Float f5 = new Float(0.0f);
        this.c0 = null;
        this.Y = j;
        this.Z = f;
        this.a0 = i;
        this.b0 = 3;
        if (this.f0.h(this, f5) != hr1Var) {
            j2 = j;
            f2 = new Float(0.0f);
            this.c0 = null;
            this.Y = j2;
            this.Z = f;
            this.a0 = i;
            this.b0 = 4;
            if (this.g0.h(this, f2) != hr1Var) {
                int i5 = i;
                float f6 = f;
                ns1 ns1Var4 = ws0.a;
                oy4Var.setValue(Boolean.TRUE);
                ds0Var = new ds0(this.n0, this.f0, f6, this.g0, i5, this.e0, this.h0, null, 1);
                this.c0 = null;
                this.Y = j2;
                this.Z = f6;
                this.a0 = i5;
                this.b0 = 5;
                if (l69.d(ds0Var, this) != hr1Var) {
                    return mm7Var;
                }
            }
        }
        return hr1Var;
    }
}
