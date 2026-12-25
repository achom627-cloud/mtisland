package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y41 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ y41(uz4 uz4Var, List list, boolean z) {
        this.U = 1;
        this.X = uz4Var;
        this.V = z;
        this.W = list;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        final int i2 = 2;
        mm7 mm7Var = mm7.a;
        final int i3 = 3;
        final int i4 = 1;
        final boolean z = this.V;
        Object obj2 = this.X;
        Object obj3 = this.W;
        switch (i) {
            case 0:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(-1692680060, true, new kr0(z, (List) obj3, (p51) obj2, i3)), 3);
                return mm7Var;
            case 1:
                final uz4 uz4Var = (uz4) obj2;
                final List list = (List) obj3;
                cc4 cc4Var = new cc4() { // from class: kd2
                    @Override // defpackage.cc4
                    public final void r(fc4 fc4Var, rb4 rb4Var) {
                        boolean z2 = z;
                        List list2 = list;
                        uz4 uz4Var2 = uz4Var;
                        if (z2 && !list2.contains(uz4Var2)) {
                            list2.add(uz4Var2);
                        }
                        if (rb4Var == rb4.ON_START && !list2.contains(uz4Var2)) {
                            list2.add(uz4Var2);
                        }
                        if (rb4Var == rb4.ON_STOP) {
                            list2.remove(uz4Var2);
                        }
                    }
                };
                uz4Var.b0.j.a(cc4Var);
                return new my(1, uz4Var, cc4Var);
            case 2:
                w41 w41Var = (w41) obj2;
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                v66Var.I(((fi5) obj3).i() + (z ? w41Var.k.i() : 0.0f));
                return mm7Var;
            case 3:
                final ug5 ug5Var = (ug5) obj3;
                final gr1 gr1Var = (gr1) obj2;
                zk6 zk6Var = (zk6) obj;
                if (z) {
                    final int i5 = 0;
                    x83 x83Var = new x83() { // from class: eg5
                        @Override // defpackage.x83
                        public final Object c() {
                            int i6 = i5;
                            gr1 gr1Var2 = gr1Var;
                            ug5 ug5Var2 = ug5Var;
                            boolean z2 = false;
                            switch (i6) {
                                case 0:
                                    if (ug5Var2.a()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 1:
                                    if (ug5Var2.c()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 2:
                                    if (ug5Var2.a()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                default:
                                    if (ug5Var2.c()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                            }
                        }
                    };
                    o34[] o34VarArr = xk6.a;
                    zk6Var.b(mk6.y, new l1(null, x83Var));
                    zk6Var.b(mk6.A, new l1(null, new x83() { // from class: eg5
                        @Override // defpackage.x83
                        public final Object c() {
                            int i6 = i4;
                            gr1 gr1Var2 = gr1Var;
                            ug5 ug5Var2 = ug5Var;
                            boolean z2 = false;
                            switch (i6) {
                                case 0:
                                    if (ug5Var2.a()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 1:
                                    if (ug5Var2.c()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 2:
                                    if (ug5Var2.a()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                default:
                                    if (ug5Var2.c()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                            }
                        }
                    }));
                } else {
                    x83 x83Var2 = new x83() { // from class: eg5
                        @Override // defpackage.x83
                        public final Object c() {
                            int i6 = i2;
                            gr1 gr1Var2 = gr1Var;
                            ug5 ug5Var2 = ug5Var;
                            boolean z2 = false;
                            switch (i6) {
                                case 0:
                                    if (ug5Var2.a()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 1:
                                    if (ug5Var2.c()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 2:
                                    if (ug5Var2.a()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                default:
                                    if (ug5Var2.c()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                            }
                        }
                    };
                    o34[] o34VarArr2 = xk6.a;
                    zk6Var.b(mk6.z, new l1(null, x83Var2));
                    zk6Var.b(mk6.B, new l1(null, new x83() { // from class: eg5
                        @Override // defpackage.x83
                        public final Object c() {
                            int i6 = i3;
                            gr1 gr1Var2 = gr1Var;
                            ug5 ug5Var2 = ug5Var;
                            boolean z2 = false;
                            switch (i6) {
                                case 0:
                                    if (ug5Var2.a()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 1:
                                    if (ug5Var2.c()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                case 2:
                                    if (ug5Var2.a()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 0), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                                default:
                                    if (ug5Var2.c()) {
                                        t7a.e(gr1Var2, null, null, new hg5(ug5Var2, null, 1), 3);
                                        z2 = true;
                                    }
                                    return Boolean.valueOf(z2);
                            }
                        }
                    }));
                }
                return mm7Var;
            default:
                m07 m07Var = (m07) obj2;
                a17 a17Var = (a17) obj;
                a17Var.getClass();
                int iOrdinal = ((l07) obj3).ordinal();
                if (iOrdinal == 0) {
                    return a17.a(a17Var, a17Var.a.c(m07Var, z), null, null, 6);
                }
                if (iOrdinal == 1) {
                    return a17.a(a17Var, null, a17Var.b.c(m07Var, z), null, 5);
                }
                if (iOrdinal == 2) {
                    return a17.a(a17Var, null, null, a17Var.c.c(m07Var, z), 3);
                }
                ev2.m();
                return null;
        }
    }

    public /* synthetic */ y41(fi5 fi5Var, boolean z, w41 w41Var) {
        this.U = 2;
        this.W = fi5Var;
        this.V = z;
        this.X = w41Var;
    }

    public /* synthetic */ y41(l07 l07Var, m07 m07Var, boolean z) {
        this.U = 4;
        this.W = l07Var;
        this.X = m07Var;
        this.V = z;
    }

    public /* synthetic */ y41(boolean z, Object obj, Object obj2, int i) {
        this.U = i;
        this.V = z;
        this.W = obj;
        this.X = obj2;
    }
}
