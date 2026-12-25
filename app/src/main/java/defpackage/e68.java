package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e68 extends p00 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e68(int i) {
        super(2);
        this.c = i;
    }

    @Override // defpackage.p00
    public final Object n(Object obj) {
        switch (this.c) {
            case 0:
                ht4 ht4VarC = ht4.c();
                return new c68(ht4VarC.b(), (hq6) ht4VarC.a(hq6.class), new a68(ht4.c().b(), (z58) obj, 0));
            case 1:
                ht4 ht4VarC2 = ht4.c();
                return new ol9(ht4VarC2.b(), (hq6) ht4VarC2.a(hq6.class), new fl9(ht4.c().b(), (tk9) obj));
            case 2:
                ht4 ht4VarC3 = ht4.c();
                Context contextB = ht4.c().b();
                ArrayList arrayList = new ArrayList();
                z09 z09Var = new z09(29);
                kc0 kc0Var = kc0.e;
                mi7.b(contextB);
                mi7.a().c(kc0Var);
                kc0.d.contains(new as2("json"));
                arrayList.add(z09Var);
                return new m5a(ht4VarC3.b(), (hq6) ht4VarC3.a(hq6.class));
            default:
                c6a c6aVar = (c6a) obj;
                ht4 ht4VarC4 = ht4.c();
                return new v6a(ht4VarC4.b(), (hq6) ht4VarC4.a(hq6.class), new l6a(ht4.c().b(), c6aVar), c6aVar.a);
        }
    }
}
