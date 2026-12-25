package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ha0 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ tw6 V;

    public /* synthetic */ ha0(tw6 tw6Var, int i) {
        this.U = i;
        this.V = tw6Var;
    }

    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        tw6 tw6Var = this.V;
        switch (i) {
            case 0:
                qy3 qy3Var = (qy3) obj;
                if (qy3Var instanceof ol3) {
                    tw6Var.add(qy3Var);
                } else if (qy3Var instanceof pl3) {
                    tw6Var.remove(((pl3) qy3Var).a);
                } else if (qy3Var instanceof c43) {
                    tw6Var.add(qy3Var);
                } else if (qy3Var instanceof d43) {
                    tw6Var.remove(((d43) qy3Var).a);
                } else if (qy3Var instanceof us5) {
                    tw6Var.add(qy3Var);
                } else if (qy3Var instanceof vs5) {
                    tw6Var.remove(((vs5) qy3Var).a);
                } else if (qy3Var instanceof ts5) {
                    tw6Var.remove(((ts5) qy3Var).a);
                }
                break;
            default:
                qy3 qy3Var2 = (qy3) obj;
                if (qy3Var2 instanceof c43) {
                    tw6Var.add(qy3Var2);
                } else if (qy3Var2 instanceof d43) {
                    tw6Var.remove(((d43) qy3Var2).a);
                } else if (qy3Var2 instanceof us5) {
                    tw6Var.add(qy3Var2);
                } else if (qy3Var2 instanceof vs5) {
                    tw6Var.remove(((vs5) qy3Var2).a);
                } else if (qy3Var2 instanceof ts5) {
                    tw6Var.remove(((ts5) qy3Var2).a);
                } else if (qy3Var2 instanceof pi2) {
                    tw6Var.add(qy3Var2);
                } else if (qy3Var2 instanceof qi2) {
                    tw6Var.remove(((qi2) qy3Var2).a);
                } else if (qy3Var2 instanceof oi2) {
                    tw6Var.remove(((oi2) qy3Var2).a);
                }
                break;
        }
        return mm7Var;
    }
}
