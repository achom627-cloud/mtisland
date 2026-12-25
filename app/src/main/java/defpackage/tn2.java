package defpackage;

import android.appwidget.AppWidgetManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tn2 extends cu7 {
    public final c82 b;
    public final dq6 c;
    public final e06 d;
    public final g06 e;
    public final g06 f;

    public tn2(v22 v22Var, c82 c82Var, be6 be6Var, AppWidgetManager appWidgetManager) {
        v22Var.getClass();
        c82Var.getClass();
        be6Var.getClass();
        appWidgetManager.getClass();
        this.b = c82Var;
        dq6 dq6VarB = es9.b(0, 7, null);
        this.c = dq6VarB;
        this.d = pz9.a(dq6VarB);
        this.e = be6Var.i;
        pz9.s(be6Var.h, lv9.b(this), new lz6(5000L, Long.MAX_VALUE), null);
        this.f = pz9.s(v22Var.c(), lv9.b(this), new lz6(5000L, Long.MAX_VALUE), Boolean.FALSE);
    }
}
