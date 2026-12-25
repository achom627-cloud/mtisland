package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x17 implements hm6 {
    public final /* synthetic */ y17 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ qp7 d;
    public final /* synthetic */ gx e;
    public final /* synthetic */ gx f;

    public /* synthetic */ x17(y17 y17Var, String str, String str2, qp7 qp7Var, gx gxVar, gx gxVar2) {
        this.a = y17Var;
        this.b = str;
        this.c = str2;
        this.d = qp7Var;
        this.e = gxVar;
        this.f = gxVar2;
    }

    @Override // defpackage.hm6
    public final void a(jm6 jm6Var) {
        y17 y17Var = this.a;
        if (y17Var.d() == null) {
            return;
        }
        y17Var.F();
        y17Var.D(y17Var.G(this.b, this.c, this.d, this.e, this.f));
        y17Var.q();
        zu7 zu7Var = y17Var.r;
        zu7Var.getClass();
        saa.a();
        Iterator it = zu7Var.U.iterator();
        while (it.hasNext()) {
            zu7Var.e((to7) it.next());
        }
    }
}
