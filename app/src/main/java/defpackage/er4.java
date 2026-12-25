package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class er4 {
    public final ds1 a;
    public final ic1 b;
    public final HashMap c;

    public er4(Context context, ic1 ic1Var) {
        ds1 ds1Var = new ds1(20, context);
        this.c = new HashMap();
        this.a = ds1Var;
        this.b = ic1Var;
    }

    public final synchronized ki7 a(String str) {
        if (this.c.containsKey(str)) {
            return (ki7) this.c.get(str);
        }
        CctBackendFactory cctBackendFactoryM = this.a.M(str);
        if (cctBackendFactoryM == null) {
            return null;
        }
        ic1 ic1Var = this.b;
        ki7 ki7VarCreate = cctBackendFactoryM.create(new gw((Context) ic1Var.V, (sc1) ic1Var.W, (sc1) ic1Var.X, str));
        this.c.put(str, ki7VarCreate);
        return ki7VarCreate;
    }
}
