package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d82 {
    public final String a;
    public final zm4 b;
    public final z83 c;
    public final gr1 d;
    public final Object e = new Object();
    public volatile nz1 f;

    public d82(String str, zm4 zm4Var, z83 z83Var, gr1 gr1Var) {
        this.a = str;
        this.b = zm4Var;
        this.c = z83Var;
        this.d = gr1Var;
    }

    public final Object a(Context context, o34 o34Var) {
        nz1 nz1Var;
        o34Var.getClass();
        nz1 nz1Var2 = this.f;
        if (nz1Var2 != null) {
            return nz1Var2;
        }
        synchronized (this.e) {
            try {
                if (this.f == null) {
                    Context applicationContext = context.getApplicationContext();
                    oa5 oa5Var = new oa5(tz2.U, this.b, new up0(16, this, applicationContext));
                    z83 z83Var = this.c;
                    applicationContext.getClass();
                    List list = (List) z83Var.n(applicationContext);
                    gr1 gr1Var = this.d;
                    list.getClass();
                    this.f = new nz1(oa5Var, qz8.k(new ou0(list, (rp1) null, 21)), new z09(19), gr1Var);
                }
                nz1Var = this.f;
                nz1Var.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return nz1Var;
    }
}
