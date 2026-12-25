package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bq1 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ hb4 V;

    public /* synthetic */ bq1(hb4 hb4Var, int i) {
        this.U = i;
        this.V = hb4Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        hb4 hb4Var = this.V;
        switch (i) {
            case 0:
                c64 c64Var = (c64) obj;
                tc7 tc7VarD = hb4Var.d();
                if (tc7VarD != null) {
                    tc7VarD.c = c64Var;
                }
                return mm7Var;
            case 1:
                ji5 ji5Var = hb4Var.t;
                ac7 ac7Var = (ac7) obj;
                String str = ac7Var.a.V;
                nm nmVar = hb4Var.j;
                if (!oz3.d(str, nmVar != null ? nmVar.V : null)) {
                    hb4Var.k.setValue(ci3.U);
                    if (((Boolean) ji5Var.getValue()).booleanValue()) {
                        ji5Var.setValue(Boolean.FALSE);
                    } else {
                        hb4Var.s.setValue(Boolean.FALSE);
                    }
                }
                long j = ad7.b;
                hb4Var.f(j);
                hb4Var.e(j);
                hb4Var.u.n(ac7Var);
                m16 m16Var = hb4Var.b;
                il1 il1Var = m16Var.a;
                if (il1Var != null) {
                    il1Var.s(m16Var, null);
                }
                return mm7Var;
            case 2:
                hb4Var.r.b(((pt3) obj).a);
                return mm7Var;
            case 3:
                return Boolean.valueOf(hb4Var.r.b(((pt3) obj).a));
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                hb4Var.q.setValue(bool);
                return mm7Var;
        }
    }
}
