package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eq2 extends cs9 {
    public final /* synthetic */ g30 b;

    public eq2(g30 g30Var) {
        this.b = g30Var;
    }

    @Override // defpackage.cs9
    public final void f(Throwable th) {
        ((iq2) this.b.a).f(th);
    }

    @Override // defpackage.cs9
    public final void g(gh5 gh5Var) {
        g30 g30Var = this.b;
        g30Var.c = gh5Var;
        gh5 gh5Var2 = (gh5) g30Var.c;
        iq2 iq2Var = (iq2) g30Var.a;
        g30Var.b = new ic1(gh5Var2, iq2Var.g, iq2Var.i, Build.VERSION.SDK_INT >= 34 ? oq2.a() : es9.f());
        iq2 iq2Var2 = (iq2) g30Var.a;
        ArrayList arrayList = new ArrayList();
        iq2Var2.a.writeLock().lock();
        try {
            iq2Var2.c = 1;
            arrayList.addAll(iq2Var2.b);
            iq2Var2.b.clear();
            iq2Var2.a.writeLock().unlock();
            iq2Var2.d.post(new me0(arrayList, iq2Var2.c, (Throwable) null));
        } catch (Throwable th) {
            iq2Var2.a.writeLock().unlock();
            throw th;
        }
    }
}
