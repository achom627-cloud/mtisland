package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wa2 extends be5 {
    public final /* synthetic */ int a = 0;
    public final Long b;
    public final gp1 c;
    public final /* synthetic */ Object d;

    public wa2(ll5 ll5Var, gp1 gp1Var, Object obj) {
        this.d = obj;
        String strS = ((no3) ll5Var.U).c.s("Content-Length");
        this.b = strS != null ? Long.valueOf(Long.parseLong(strS)) : null;
        if (gp1Var == null) {
            gp1 gp1Var2 = cp1.a;
            gp1Var = cp1.b;
        }
        this.c = gp1Var;
    }

    @Override // defpackage.be5
    public final Long a() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // defpackage.be5
    public final gp1 b() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.c;
    }

    public wa2(no3 no3Var, gp1 gp1Var, Object obj) {
        this.d = obj;
        String strS = no3Var.c.s("Content-Length");
        this.b = strS != null ? Long.valueOf(Long.parseLong(strS)) : null;
        if (gp1Var == null) {
            gp1 gp1Var2 = cp1.a;
            gp1Var = cp1.b;
        }
        this.c = gp1Var;
    }
}
