package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m20 extends f66 implements n93 {
    public py4 W;
    public eq5 X;
    public long Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ gr1 b0;
    public final /* synthetic */ xg7 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m20(gr1 gr1Var, xg7 xg7Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = gr1Var;
        this.c0 = xg7Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((m20) v((rp1) obj2, (k67) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        m20 m20Var = new m20(this.b0, this.c0, rp1Var);
        m20Var.a0 = obj;
        return m20Var;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7 A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #1 {all -> 0x0019, blocks: (B:8:0x0014, B:41:0x00c3, B:43:0x00c7), top: B:53:0x0014 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [int] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v16, types: [py4] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v9 */
    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        ?? r13;
        long j;
        k67 k67Var;
        eq5 eq5Var;
        py4 py4Var;
        py4 py4Var2;
        Object obj2;
        ?? r0;
        lq5 lq5Var;
        ?? r1 = this.Z;
        int i = 1;
        rp1 rp1Var = null;
        hr1 hr1Var = hr1.U;
        try {
            if (r1 == 0) {
                fy9.e(obj);
                k67 k67Var2 = (k67) this.a0;
                tz6 tz6VarA = ws9.a(Boolean.FALSE);
                long jC = k67Var2.k().c();
                this.a0 = k67Var2;
                this.W = tz6VarA;
                eq5 eq5Var2 = eq5.U;
                this.X = eq5Var2;
                this.Y = jC;
                this.Z = 1;
                Object objB = i87.b(k67Var2, this, 1);
                if (objB != hr1Var) {
                    j = jC;
                    k67Var = k67Var2;
                    obj = objB;
                    py4Var = tz6VarA;
                    eq5Var = eq5Var2;
                }
                return hr1Var;
            }
            if (r1 != 1) {
                if (r1 != 2) {
                    if (r1 != 3) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r13 = (py4) this.a0;
                    try {
                        fy9.e(obj);
                        r0 = r1;
                        r13 = r13;
                        lq5Var = (lq5) obj;
                        if (lq5Var != null) {
                            lq5Var.a();
                        }
                        Boolean bool = Boolean.FALSE;
                        tz6 tz6Var = (tz6) r13;
                        tz6Var.getClass();
                        tz6Var.l(null, bool);
                        r1 = r0;
                        return mm7.a;
                    } catch (Throwable th) {
                        th = th;
                        Boolean bool2 = Boolean.FALSE;
                        tz6 tz6Var2 = (tz6) r13;
                        tz6Var2.getClass();
                        tz6Var2.l(null, bool2);
                        throw th;
                    }
                }
                eq5 eq5Var3 = this.X;
                py4 py4Var3 = this.W;
                k67Var = (k67) this.a0;
                try {
                    fy9.e(obj);
                    obj2 = eq5Var3;
                    py4Var2 = py4Var3;
                    Boolean bool3 = Boolean.FALSE;
                    tz6 tz6Var3 = (tz6) py4Var2;
                    tz6Var3.getClass();
                    tz6Var3.l(null, bool3);
                    r1 = obj2;
                } catch (fq5 unused) {
                    eq5Var = eq5Var3;
                    py4Var = py4Var3;
                    t7a.e(this.b0, null, jr1.X, new q(py4Var, this.c0, rp1Var, 11), 1);
                    this.a0 = py4Var;
                    this.W = null;
                    this.X = null;
                    this.Z = 3;
                    obj = i87.i(k67Var, eq5Var, this);
                    if (obj != hr1Var) {
                        r13 = py4Var;
                        r0 = py4Var;
                        lq5Var = (lq5) obj;
                        if (lq5Var != null) {
                            lq5Var.a();
                        }
                        Boolean bool4 = Boolean.FALSE;
                        tz6 tz6Var4 = (tz6) r13;
                        tz6Var4.getClass();
                        tz6Var4.l(null, bool4);
                        r1 = r0;
                    }
                    return hr1Var;
                } catch (Throwable th2) {
                    th = th2;
                    r13 = py4Var3;
                    Boolean bool5 = Boolean.FALSE;
                    tz6 tz6Var5 = (tz6) r13;
                    tz6Var5.getClass();
                    tz6Var5.l(null, bool5);
                    throw th;
                }
                return mm7.a;
            }
            long j2 = this.Y;
            eq5 eq5Var4 = this.X;
            py4 py4Var4 = this.W;
            k67 k67Var3 = (k67) this.a0;
            fy9.e(obj);
            eq5Var = eq5Var4;
            py4Var = py4Var4;
            j = j2;
            k67Var = k67Var3;
            long j3 = j;
            int i2 = ((lq5) obj).i;
            if (i2 == 1 || i2 == 3) {
                try {
                    ge geVar = new ge(eq5Var, rp1Var, i);
                    this.a0 = k67Var;
                    this.W = py4Var;
                    this.X = eq5Var;
                    this.Z = 2;
                    if (k67Var.m(j3, geVar, this) != hr1Var) {
                        py4Var2 = py4Var;
                        obj2 = py4Var;
                        Boolean bool6 = Boolean.FALSE;
                        tz6 tz6Var6 = (tz6) py4Var2;
                        tz6Var6.getClass();
                        tz6Var6.l(null, bool6);
                        r1 = obj2;
                    }
                } catch (fq5 unused2) {
                    t7a.e(this.b0, null, jr1.X, new q(py4Var, this.c0, rp1Var, 11), 1);
                    this.a0 = py4Var;
                    this.W = null;
                    this.X = null;
                    this.Z = 3;
                    obj = i87.i(k67Var, eq5Var, this);
                    if (obj != hr1Var) {
                        r13 = py4Var;
                        r0 = py4Var;
                        lq5Var = (lq5) obj;
                        if (lq5Var != null) {
                            lq5Var.a();
                        }
                        Boolean bool7 = Boolean.FALSE;
                        tz6 tz6Var7 = (tz6) r13;
                        tz6Var7.getClass();
                        tz6Var7.l(null, bool7);
                        r1 = r0;
                        return mm7.a;
                    }
                }
                return hr1Var;
            }
            return mm7.a;
        } catch (Throwable th3) {
            th = th3;
            r13 = r1;
        }
    }
}
