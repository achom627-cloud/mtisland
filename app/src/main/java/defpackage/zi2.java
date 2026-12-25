package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zi2 implements jf2 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ oy4 b;
    public final /* synthetic */ oy4 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public zi2(x83 x83Var, oy4 oy4Var, oy4 oy4Var2, gr1 gr1Var) {
        this.d = x83Var;
        this.b = oy4Var;
        this.c = oy4Var2;
        this.e = gr1Var;
    }

    @Override // defpackage.jf2
    public final void a() {
        int i = this.a;
        Object obj = this.e;
        oy4 oy4Var = this.b;
        oy4 oy4Var2 = this.c;
        Object obj2 = this.d;
        switch (i) {
            case 0:
                if (((Boolean) oy4Var.getValue()).booleanValue()) {
                    pi2 pi2Var = (pi2) oy4Var2.getValue();
                    if (pi2Var != null) {
                        t7a.e((gr1) obj, null, null, new yi2(pi2Var, null, 0), 3);
                    }
                    if (((Boolean) oy4Var.getValue()).booleanValue()) {
                        ((x83) obj2).c();
                    }
                    oy4Var.setValue(Boolean.FALSE);
                }
                break;
            default:
                oy4 oy4Var3 = (oy4) obj2;
                if (!((Boolean) oy4Var.getValue()).booleanValue() && lu9.h(oy4Var2, oy4Var3)) {
                    j55 j55Var = (j55) obj;
                    String str = (String) oy4Var3.getValue();
                    String str2 = (String) oy4Var2.getValue();
                    j55Var.getClass();
                    str.getClass();
                    str2.getClass();
                    t7a.e(j55Var.c, null, null, new h55(j55Var, str, str2, System.currentTimeMillis(), (rp1) null), 3);
                    break;
                }
                break;
        }
    }

    public zi2(oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, j55 j55Var) {
        this.b = oy4Var;
        this.c = oy4Var2;
        this.d = oy4Var3;
        this.e = j55Var;
    }
}
