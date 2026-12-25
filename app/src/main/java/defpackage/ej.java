package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ej implements u13 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ fi5 W;

    public ej(oy4 oy4Var, fi5 fi5Var) {
        this.V = oy4Var;
        this.W = fi5Var;
    }

    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        fi5 fi5Var = this.W;
        oy4 oy4Var = this.V;
        switch (i) {
            case 0:
                float fFloatValue = ((Number) obj).floatValue();
                if (fFloatValue != fi5Var.i()) {
                    fi5Var.k(fFloatValue);
                    ((z83) oy4Var.getValue()).n(new Float(fFloatValue));
                }
                break;
            default:
                oy4Var.setValue(Boolean.TRUE);
                fi5Var.k(((dy) obj).c);
                break;
        }
        return mm7Var;
    }

    public ej(fi5 fi5Var, oy4 oy4Var) {
        this.W = fi5Var;
        this.V = oy4Var;
    }
}
