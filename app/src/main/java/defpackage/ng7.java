package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ng7 extends qz8 {
    public final /* synthetic */ int c;
    public boolean d;
    public int e;
    public final /* synthetic */ Object f;

    public ng7(nu7 nu7Var) {
        this.c = 1;
        this.f = nu7Var;
        this.d = false;
        this.e = 0;
    }

    @Override // defpackage.ou7
    public final void a() {
        int i = this.c;
        Object obj = this.f;
        switch (i) {
            case 0:
                if (!this.d) {
                    ((og7) obj).a.setVisibility(this.e);
                }
                break;
            default:
                int i2 = this.e + 1;
                this.e = i2;
                nu7 nu7Var = (nu7) obj;
                if (i2 == nu7Var.a.size()) {
                    ou7 ou7Var = nu7Var.d;
                    if (ou7Var != null) {
                        ou7Var.a();
                    }
                    this.e = 0;
                    this.d = false;
                    nu7Var.e = false;
                }
                break;
        }
    }

    @Override // defpackage.qz8, defpackage.ou7
    public void b() {
        switch (this.c) {
            case 0:
                this.d = true;
                break;
        }
    }

    @Override // defpackage.qz8, defpackage.ou7
    public final void c() {
        int i = this.c;
        Object obj = this.f;
        switch (i) {
            case 0:
                ((og7) obj).a.setVisibility(0);
                break;
            default:
                if (!this.d) {
                    this.d = true;
                    ou7 ou7Var = ((nu7) obj).d;
                    if (ou7Var != null) {
                        ou7Var.c();
                    }
                    break;
                }
                break;
        }
    }

    public ng7(og7 og7Var, int i) {
        this.c = 0;
        this.f = og7Var;
        this.e = i;
        this.d = false;
    }
}
