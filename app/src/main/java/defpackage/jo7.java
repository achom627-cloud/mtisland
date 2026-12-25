package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jo7 implements ay2 {
    public final ix5 a;
    public final ix5 b;
    public final ix5 c;
    public final vb6 d;
    public final ix5 e;
    public final ix5 f;
    public final ix5 g;

    public jo7(ix5 ix5Var, ix5 ix5Var2, ix5 ix5Var3, vb6 vb6Var, ix5 ix5Var4, ix5 ix5Var5, ix5 ix5Var6) {
        this.a = ix5Var;
        this.b = ix5Var2;
        this.c = ix5Var3;
        this.d = vb6Var;
        this.e = ix5Var4;
        this.f = ix5Var5;
        this.g = ix5Var6;
    }

    @Override // defpackage.ix5
    public final Object get() {
        return new io7((Context) this.a.get(), (er4) this.b.get(), (r96) this.c.get(), (ic1) this.d.get(), (Executor) this.e.get(), (r96) this.f.get(), new ro3(26), new g68(25), (r96) this.g.get());
    }
}
