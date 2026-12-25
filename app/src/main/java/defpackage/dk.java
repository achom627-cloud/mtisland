package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dk extends t54 implements n93 {
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dk(int i, Object obj) {
        super(2);
        this.V = i;
        this.W = obj;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        xe1 xe1Var;
        long jH;
        long jA;
        boolean z;
        boolean zB;
        a46 a46VarC;
        Object obj3;
        int i = this.V;
        Object obj4 = this.W;
        switch (i) {
            case 0:
                js2 js2Var = (js2) obj;
                js2 js2Var2 = (js2) obj2;
                js2 js2Var3 = js2.W;
                return Boolean.valueOf(js2Var == js2Var3 && js2Var2 == js2Var3 && !((zw2) obj4).a.e);
            default:
                lq5 lq5Var = (lq5) obj;
                long j = ((p95) obj2).a;
                lq5Var.getClass();
                lq5Var.a();
                b46 b46Var = ((p36) obj4).a;
                ez4 ez4Var = b46Var.j;
                sf6 sf6Var = b46Var.f;
                s94 s94Var = b46Var.a;
                ji5 ji5Var = b46Var.m;
                ji5Var.setValue(new p95(p95.h(((p95) ji5Var.getValue()).a, j)));
                a46 a46VarD = b46Var.d();
                if (a46VarD != null) {
                    long jH2 = b46Var.h(b46Var.e());
                    b46Var.i(jH2);
                    long jA2 = a46VarD.a();
                    long jH3 = p95.h(d79.a((int) (jA2 >> 32), (int) (jA2 & 4294967295L)), jH2);
                    long jF = m6a.f(a46VarD.b());
                    long jA3 = d79.a(ht6.e(jF) + p95.e(jH3), ht6.b(jF) + p95.f(jH3));
                    zm4 zm4VarA = s94Var.a();
                    j jVar = b46Var.e;
                    jVar.getClass();
                    int iOrdinal = ((o94) zm4VarA.U).p.ordinal();
                    if (iOrdinal == 0) {
                        xe1Var = new xe1(jVar.c, jVar.d);
                    } else {
                        if (iOrdinal != 1) {
                            ev2.m();
                            return null;
                        }
                        xe1Var = new xe1(jVar.a, jVar.b);
                    }
                    ke6 ke6VarC = zm4VarA.C(xe1Var);
                    float f = ke6VarC.a;
                    float f2 = ke6VarC.b;
                    ((o94) s94Var.a().U).getClass();
                    boolean z2 = b46Var.h == d64.V && b46Var.f() == vd5.V;
                    if (z2) {
                        jH = p95.g(jA3, b46Var.q);
                    } else {
                        if (z2) {
                            ev2.m();
                            return null;
                        }
                        jH = p95.h(jH3, b46Var.q);
                    }
                    vd5 vd5VarF = b46Var.f();
                    int i2 = -((o94) s94Var.a().U).m;
                    int iOrdinal2 = vd5VarF.ordinal();
                    if (iOrdinal2 == 0) {
                        jA = h6a.a(0, i2);
                    } else {
                        if (iOrdinal2 != 1) {
                            ev2.m();
                            return null;
                        }
                        jA = h6a.a(i2, 0);
                    }
                    long jH4 = p95.h(jH, d79.a((int) (jA >> 32), (int) (jA & 4294967295L)));
                    float fC = sj8.c(jH4, b46Var.f()) - f;
                    if (fC < 0.0f) {
                        fC = 0.0f;
                    }
                    float fC2 = f2 - sj8.c(jH4, b46Var.f());
                    if (fC2 < 0.0f) {
                        fC2 = 0.0f;
                    }
                    float f3 = b46Var.d;
                    if (fC < f3) {
                        zB = sf6Var.b(mf6.U, (1.0f - xu9.b((fC + f3) / (f3 * 2.0f), 0.0f, 1.0f)) * 10.0f, new r36(b46Var, 2), new v36(b46Var, null, 0));
                        z = true;
                    } else if (fC2 < f3) {
                        z = true;
                        zB = sf6Var.b(mf6.V, (1.0f - xu9.b((fC2 + f3) / (f3 * 2.0f), 0.0f, 1.0f)) * 10.0f, new r36(b46Var, 3), new v36(b46Var, null, 1));
                    } else {
                        z = true;
                        t7a.e(sf6Var.b, null, null, new qf6(sf6Var, null, 1), 3);
                        zB = false;
                    }
                    if (ez4Var.f()) {
                        dz6 dz6Var = sf6Var.d;
                        if ((dz6Var != null && dz6Var.h() == z) || zB || (a46VarC = b46.c(b46Var, nv9.a(jH3, jA3), s94Var.a().E(), null, new tk(5, a46VarD), 4)) == null) {
                            obj3 = null;
                        } else {
                            obj3 = null;
                            t7a.e(b46Var.b, null, null, new t36(b46Var, a46VarD, a46VarC, null, 1), 3);
                        }
                        ez4Var.g(obj3);
                    }
                }
                return mm7.a;
        }
    }
}
