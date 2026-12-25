package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q05 {
    public final Context a;
    public final b05 b;
    public final xr c;
    public final Activity d;
    public boolean e;
    public final gy f;
    public final boolean g;

    public q05(Context context) {
        context.getClass();
        this.a = context;
        this.b = new b05(this, new ak4(this, 7));
        this.c = new xr(context, false);
        for (Object obj : nl6.d(context, new ib4(20))) {
            if (((Context) obj) instanceof Activity) {
                this.d = (Activity) obj;
                this.f = new gy(2, this);
                this.g = true;
                t15 t15Var = this.b.s;
                t15Var.a(new p05(t15Var));
                this.b.s.a(new w3(this.a));
            }
        }
        obj = null;
        this.d = (Activity) obj;
        this.f = new gy(2, this);
        this.g = true;
        t15 t15Var2 = this.b.s;
        t15Var2.a(new p05(t15Var2));
        this.b.s.a(new w3(this.a));
    }

    public static void c(q05 q05Var, String str) {
        q05Var.getClass();
        q05Var.b.n(str, null);
    }

    public final uz4 a() {
        Object next;
        Iterator it = df1.c0(this.b.f).iterator();
        if (it.hasNext()) {
            it.next();
        }
        Iterator it2 = ((hn1) nl6.b(it)).iterator();
        while (it2.hasNext()) {
            next = it2.next();
            if (!(((uz4) next).V instanceof m05)) {
                return (uz4) next;
            }
        }
        next = null;
        return (uz4) next;
    }

    public final void b(String str, z83 z83Var) {
        str.getClass();
        b05 b05Var = this.b;
        b05Var.getClass();
        b05Var.n(str, t29.b(z83Var));
    }

    public final void d() {
        b05 b05Var = this.b;
        if (b05Var.f.isEmpty()) {
            return;
        }
        j05 j05VarH = b05Var.h();
        j05VarH.getClass();
        if (b05Var.o(j05VarH.V.a, true, false)) {
            b05Var.b();
        }
    }
}
