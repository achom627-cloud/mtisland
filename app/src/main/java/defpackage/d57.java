package defpackage;

import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d57 implements qt {
    public final /* synthetic */ g57 U;
    public final /* synthetic */ f57 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ hx X;
    public final /* synthetic */ hx Y;

    public /* synthetic */ d57(g57 g57Var, f57 f57Var, int i, hx hxVar, hx hxVar2) {
        this.U = g57Var;
        this.V = f57Var;
        this.W = i;
        this.X = hxVar;
        this.Y = hxVar2;
    }

    @Override // defpackage.qt
    /* JADX INFO: renamed from: apply */
    public final le4 mo14apply(Object obj) {
        f57 f57Var = this.V;
        Surface surface = (Surface) obj;
        g57 g57Var = this.U;
        g57Var.getClass();
        surface.getClass();
        try {
            f57Var.d();
            m57 m57Var = new m57(surface, this.W, g57Var.g.a, this.X, this.Y);
            m57Var.e0.V.a(new b57(f57Var, 1), faa.c());
            bj9.f("Consumer can only be linked once.", f57Var.q == null);
            f57Var.q = m57Var;
            return d89.f(m57Var);
        } catch (cb2 e) {
            return new st3(1, e);
        }
    }
}
