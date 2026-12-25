package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cv implements z83 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ i26 V;
    public final /* synthetic */ fi5 W;

    public /* synthetic */ cv(fi5 fi5Var, i26 i26Var) {
        this.W = fi5Var;
        this.V = i26Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        fi5 fi5Var = this.W;
        i26 i26Var = this.V;
        long jLongValue = ((Long) obj).longValue();
        switch (i) {
            case 0:
                fi5Var.k(((((jLongValue - i26Var.U) / 1.0E9f) * 1.5f) + fi5Var.i()) % 12.566371f);
                i26Var.U = jLongValue;
                break;
            default:
                long j = i26Var.U;
                if (j != 0) {
                    String str = pz5.a;
                    fi5Var.k(fi5Var.i() + ((jLongValue - j) / 1.0E9f));
                }
                i26Var.U = jLongValue;
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ cv(i26 i26Var, fi5 fi5Var) {
        this.V = i26Var;
        this.W = fi5Var;
    }
}
