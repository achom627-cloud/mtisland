package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bj implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ fi5 V;

    public /* synthetic */ bj(fi5 fi5Var, int i) {
        this.U = i;
        this.V = fi5Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        fi5 fi5Var = this.V;
        float fFloatValue = ((Float) obj).floatValue();
        switch (i) {
            case 0:
                fi5Var.k(xu9.b(fFloatValue, 0.3f, 1.3f));
                break;
            default:
                fi5Var.k(xu9.b(fFloatValue, 5.0f, 100.0f));
                break;
        }
        return mm7Var;
    }
}
