package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aj2 extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj2(z83 z83Var, oy4 oy4Var, gr1 gr1Var, oy4 oy4Var2) {
        super(1);
        this.V = 1;
        this.Z = z83Var;
        this.W = oy4Var;
        this.X = gr1Var;
        this.Y = oy4Var2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.V;
        mm7 mm7Var = mm7.a;
        qh7 qh7Var = null;
        Object obj2 = this.W;
        Object obj3 = this.Z;
        Object obj4 = this.X;
        Object obj5 = this.Y;
        switch (i) {
            case 0:
                ((kf2) obj).getClass();
                return new zi2((x83) obj3, (oy4) obj2, (oy4) obj5, (gr1) obj4);
            case 1:
                long j = ((p95) obj).a;
                ((oy4) obj2).setValue(Boolean.TRUE);
                pi2 pi2Var = new pi2();
                t7a.e((gr1) obj4, null, null, new yi2(pi2Var, null, 1), 3);
                ((oy4) obj5).setValue(pi2Var);
                ((z83) obj3).n(new p95(j));
                return mm7Var;
            case 2:
                v66 v66Var = (v66) obj;
                fq6 fq6Var = (fq6) obj3;
                qz6 qz6Var = (qz6) obj2;
                float fFloatValue = qz6Var != null ? ((Number) qz6Var.getValue()).floatValue() : 1.0f;
                kk0 kk0Var = fq6Var.c;
                float fI = fFloatValue * ((fq6Var.b() && ((Boolean) ((ji5) kk0Var.a).getValue()).booleanValue()) ? ((fi5) kk0Var.b).i() : 1.0f);
                if (fq6Var.b()) {
                    fq6Var.f = fI;
                }
                v66Var.c(fI);
                qz6 qz6Var2 = (qz6) obj5;
                float fFloatValue2 = qz6Var2 != null ? ((Number) qz6Var2.getValue()).floatValue() : 1.0f;
                boolean z = fq6Var.b() && ((Boolean) ((ji5) kk0Var.c).getValue()).booleanValue();
                float fI2 = fFloatValue2 * (z ? ((fi5) kk0Var.d).i() : 1.0f);
                if (fq6Var.b()) {
                    fq6Var.g = fI2;
                    if (z) {
                        ((fi5) kk0Var.d).i();
                    }
                    if (z) {
                        if (fq6Var.j == null) {
                            fq6Var.j = new qs7(false);
                        }
                        qs7 qs7Var = fq6Var.j;
                        if (qs7Var != null) {
                            long j2 = fq6Var.d;
                            qs7Var.a(fI2, rk2.c((1 | (j2 - 1)) == Long.MAX_VALUE ? rk2.h(v90.c(j2)) : v90.d(vu4.a(), j2)));
                        }
                    }
                }
                v66Var.r(fI2);
                v66Var.s(fI2);
                qz6 qz6Var3 = (qz6) obj4;
                long j3 = qz6Var3 != null ? ((qh7) qz6Var3.getValue()).a : qh7.b;
                if (fq6Var.b() && ((Boolean) ((ji5) kk0Var.e).getValue()).booleanValue()) {
                    j3 = ((qh7) ((ji5) kk0Var.f).getValue()).a;
                }
                if (fq6Var.b()) {
                    fq6Var.h = j3;
                }
                v66Var.D(j3);
                return mm7Var;
            default:
                zw2 zw2Var = (zw2) obj5;
                int iOrdinal = ((js2) obj).ordinal();
                if (iOrdinal == 0) {
                    lb6 lb6Var = ((ys2) obj2).a.d;
                    if (lb6Var != null) {
                        qh7Var = new qh7(lb6Var.b);
                    } else {
                        lb6 lb6Var2 = zw2Var.a.d;
                        if (lb6Var2 != null) {
                            qh7Var = new qh7(lb6Var2.b);
                        }
                    }
                } else if (iOrdinal == 1) {
                    qh7Var = (qh7) obj3;
                } else {
                    if (iOrdinal != 2) {
                        ev2.m();
                        return null;
                    }
                    lb6 lb6Var3 = zw2Var.a.d;
                    qh7Var = new qh7(lb6Var3 != null ? lb6Var3.b : ((fq6) obj4).h);
                }
                return new qh7(qh7Var != null ? qh7Var.a : qh7.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aj2(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(1);
        this.V = i;
        this.Z = obj;
        this.W = obj2;
        this.Y = obj3;
        this.X = obj4;
    }
}
