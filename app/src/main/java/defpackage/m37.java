package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m37 {
    public final p37 a;
    public i74 b;
    public final k37 c;
    public final k37 d;
    public final k37 e;

    /* JADX WARN: Type inference failed for: r2v1, types: [k37] */
    /* JADX WARN: Type inference failed for: r2v2, types: [k37] */
    /* JADX WARN: Type inference failed for: r2v3, types: [k37] */
    public m37(p37 p37Var) {
        this.a = p37Var;
        final int i = 0;
        this.c = new n93(this) { // from class: k37
            public final /* synthetic */ m37 V;

            {
                this.V = this;
            }

            @Override // defpackage.n93
            public final Object k(Object obj, Object obj2) {
                int i2 = i;
                mm7 mm7Var = mm7.a;
                m37 m37Var = this.V;
                switch (i2) {
                    case 0:
                        p37 p37Var2 = m37Var.a;
                        u64 u64Var = (u64) obj;
                        i74 i74Var = u64Var.B0;
                        if (i74Var == null) {
                            i74Var = new i74(u64Var, p37Var2);
                            u64Var.B0 = i74Var;
                        }
                        m37Var.b = i74Var;
                        m37Var.a().h();
                        i74 i74VarA = m37Var.a();
                        if (i74VarA.W != p37Var2) {
                            i74VarA.W = p37Var2;
                            i74VarA.i(false);
                            u64.W(i74VarA.U, false, 7);
                        }
                        break;
                    case 1:
                        m37Var.a().V = (dl1) obj2;
                        break;
                    default:
                        i74 i74VarA2 = m37Var.a();
                        ((u64) obj).d0(new e74(i74VarA2, (n93) obj2, i74VarA2.j0));
                        break;
                }
                return mm7Var;
            }
        };
        final int i2 = 1;
        this.d = new n93(this) { // from class: k37
            public final /* synthetic */ m37 V;

            {
                this.V = this;
            }

            @Override // defpackage.n93
            public final Object k(Object obj, Object obj2) {
                int i3 = i2;
                mm7 mm7Var = mm7.a;
                m37 m37Var = this.V;
                switch (i3) {
                    case 0:
                        p37 p37Var2 = m37Var.a;
                        u64 u64Var = (u64) obj;
                        i74 i74Var = u64Var.B0;
                        if (i74Var == null) {
                            i74Var = new i74(u64Var, p37Var2);
                            u64Var.B0 = i74Var;
                        }
                        m37Var.b = i74Var;
                        m37Var.a().h();
                        i74 i74VarA = m37Var.a();
                        if (i74VarA.W != p37Var2) {
                            i74VarA.W = p37Var2;
                            i74VarA.i(false);
                            u64.W(i74VarA.U, false, 7);
                        }
                        break;
                    case 1:
                        m37Var.a().V = (dl1) obj2;
                        break;
                    default:
                        i74 i74VarA2 = m37Var.a();
                        ((u64) obj).d0(new e74(i74VarA2, (n93) obj2, i74VarA2.j0));
                        break;
                }
                return mm7Var;
            }
        };
        final int i3 = 2;
        this.e = new n93(this) { // from class: k37
            public final /* synthetic */ m37 V;

            {
                this.V = this;
            }

            @Override // defpackage.n93
            public final Object k(Object obj, Object obj2) {
                int i4 = i3;
                mm7 mm7Var = mm7.a;
                m37 m37Var = this.V;
                switch (i4) {
                    case 0:
                        p37 p37Var2 = m37Var.a;
                        u64 u64Var = (u64) obj;
                        i74 i74Var = u64Var.B0;
                        if (i74Var == null) {
                            i74Var = new i74(u64Var, p37Var2);
                            u64Var.B0 = i74Var;
                        }
                        m37Var.b = i74Var;
                        m37Var.a().h();
                        i74 i74VarA = m37Var.a();
                        if (i74VarA.W != p37Var2) {
                            i74VarA.W = p37Var2;
                            i74VarA.i(false);
                            u64.W(i74VarA.U, false, 7);
                        }
                        break;
                    case 1:
                        m37Var.a().V = (dl1) obj2;
                        break;
                    default:
                        i74 i74VarA2 = m37Var.a();
                        ((u64) obj).d0(new e74(i74VarA2, (n93) obj2, i74VarA2.j0));
                        break;
                }
                return mm7Var;
            }
        };
    }

    public final i74 a() {
        i74 i74Var = this.b;
        if (i74Var != null) {
            return i74Var;
        }
        ev2.o("SubcomposeLayoutState is not attached to SubcomposeLayout");
        return null;
    }
}
