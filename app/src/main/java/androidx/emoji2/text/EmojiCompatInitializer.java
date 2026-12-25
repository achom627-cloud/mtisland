package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.fc4;
import defpackage.ic1;
import defpackage.ic4;
import defpackage.iq2;
import defpackage.jq2;
import defpackage.pv3;
import defpackage.xr;
import defpackage.y53;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements pv3 {
    @Override // defpackage.pv3
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.pv3
    public final Object b(Context context) {
        Object objP;
        xr xrVar = new xr();
        xrVar.U = context.getApplicationContext();
        y53 y53Var = new y53(xrVar);
        y53Var.a = 1;
        if (iq2.k == null) {
            synchronized (iq2.j) {
                try {
                    if (iq2.k == null) {
                        iq2.k = new iq2(y53Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ic1 ic1VarT = ic1.t(context);
        ic1VarT.getClass();
        synchronized (ic1.Z) {
            try {
                objP = ((HashMap) ic1VarT.V).get(ProcessLifecycleInitializer.class);
                if (objP == null) {
                    objP = ic1VarT.p(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ic4 ic4VarI = ((fc4) objP).i();
        ic4VarI.a(new jq2(this, ic4VarI));
        return Boolean.TRUE;
    }
}
