package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ua implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ fb V;

    public /* synthetic */ ua(fb fbVar, int i) {
        this.U = i;
        this.V = fbVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        float f = 0.0f;
        fb fbVar = this.V;
        switch (i) {
            case 0:
                Object value = fbVar.l.getValue();
                if (value != null) {
                    return value;
                }
                float fI = fbVar.j.i();
                boolean zIsNaN = Float.isNaN(fI);
                ji5 ji5Var = fbVar.g;
                return !zIsNaN ? fbVar.c(fI, 0.0f, ji5Var.getValue()) : ji5Var.getValue();
            case 1:
                Object value2 = fbVar.l.getValue();
                if (value2 != null) {
                    return value2;
                }
                float fI2 = fbVar.j.i();
                boolean zIsNaN2 = Float.isNaN(fI2);
                ji5 ji5Var2 = fbVar.g;
                if (zIsNaN2) {
                    return ji5Var2.getValue();
                }
                Object value3 = ji5Var2.getValue();
                ll4 ll4VarD = fbVar.d();
                float fD = ll4VarD.d(value3);
                if (fD != fI2 && !Float.isNaN(fD)) {
                    if (fD < fI2) {
                        Object objB = ll4VarD.b(fI2, true);
                        if (objB != null) {
                            return objB;
                        }
                    } else {
                        Object objB2 = ll4VarD.b(fI2, false);
                        if (objB2 != null) {
                            return objB2;
                        }
                    }
                }
                return value3;
            case 2:
                float fD2 = fbVar.d().d(fbVar.g.getValue());
                float fD3 = fbVar.d().d(fbVar.i.getValue()) - fD2;
                float fAbs = Math.abs(fD3);
                if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
                    f = 1.0f;
                } else {
                    float f2 = (fbVar.f() - fD2) / fD3;
                    if (f2 >= 1.0E-6f) {
                        if (f2 > 0.999999f) {
                            f = 1.0f;
                        } else {
                            f = f2;
                        }
                    }
                }
                return Float.valueOf(f);
            case 3:
                return fbVar.d();
            default:
                return new ch5(fbVar.d(), fbVar.h.getValue());
        }
    }
}
