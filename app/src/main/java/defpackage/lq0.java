package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lq0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ lq0(Object obj, boolean z, oy4 oy4Var) {
        this.U = 1;
        this.X = obj;
        this.V = z;
        this.W = oy4Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        rp1 rp1Var = null;
        boolean z = false;
        switch (this.U) {
            case 0:
                oy4 oy4Var = (oy4) this.W;
                an0 an0Var = (an0) this.X;
                boolean z2 = this.V;
                if (!(oy4Var.getValue() instanceof xz0) && ((Number) an0Var.j.e()).floatValue() > 0.8f && !z2) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                Object obj = this.X;
                boolean z3 = this.V;
                oy4 oy4Var2 = (oy4) this.W;
                if (obj != null) {
                    oy4Var2.setValue(obj);
                } else if (!z3) {
                    oy4Var2.setValue(null);
                }
                return mm7.a;
            case 2:
                boolean z4 = this.V;
                e26 e26Var = (e26) this.W;
                String str = (String) this.X;
                if (z4) {
                    za6 za6Var = (za6) e26Var.V;
                    synchronized (za6Var.c) {
                    }
                }
                return mm7.a;
            case 3:
                dt7 dt7Var = (dt7) this.W;
                jo2 jo2Var = (jo2) this.X;
                boolean z5 = this.V;
                dt7Var.e();
                xq7.I(jo2Var, new c6(jo2Var, !z5, rp1Var, 8));
                return mm7.a;
            case 4:
                z83 z83Var = (z83) this.W;
                boolean z6 = this.V;
                z83 z83Var2 = (z83) this.X;
                Boolean bool = Boolean.FALSE;
                z83Var.n(bool);
                if (z6) {
                    z83Var2.n(bool);
                }
                return mm7.a;
            case 5:
                oy4 oy4Var3 = (oy4) this.W;
                boolean z7 = this.V;
                Context context = (Context) this.X;
                if (z7 && !xq7.G(context)) {
                    z = true;
                }
                oy4Var3.setValue(Boolean.valueOf(z));
                return mm7.a;
            case 6:
                boolean z8 = this.V;
                lj ljVar = (lj) this.W;
                lj ljVar2 = (lj) this.X;
                float fFloatValue = 1.0f;
                if (!z8) {
                    fFloatValue = (1.0f - (((Number) ljVar2.e()).floatValue() * 0.1f)) * q58.e(0.82f, 1.0f, xu9.b(((Number) ljVar.e()).floatValue(), 0.0f, 1.0f));
                }
                return Float.valueOf(fFloatValue);
            default:
                boolean z9 = this.V;
                vj6 vj6Var = (vj6) this.X;
                ((oy4) this.W).setValue(Boolean.valueOf(!z9));
                if (vj6Var != null) {
                    vj6Var.b.k("helpful_tips_screen", !z9 ? uj6.W : uj6.V);
                }
                return mm7.a;
        }
    }

    public /* synthetic */ lq0(Object obj, Object obj2, boolean z, int i) {
        this.U = i;
        this.W = obj;
        this.X = obj2;
        this.V = z;
    }

    public /* synthetic */ lq0(Object obj, boolean z, Object obj2, int i) {
        this.U = i;
        this.W = obj;
        this.V = z;
        this.X = obj2;
    }

    public /* synthetic */ lq0(boolean z, vj6 vj6Var, oy4 oy4Var) {
        this.U = 7;
        this.V = z;
        this.X = vj6Var;
        this.W = oy4Var;
    }

    public /* synthetic */ lq0(boolean z, Object obj, Object obj2, int i) {
        this.U = i;
        this.V = z;
        this.W = obj;
        this.X = obj2;
    }
}
