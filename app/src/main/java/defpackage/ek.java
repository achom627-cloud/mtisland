package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ek implements jf2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public ek(od2 od2Var, uz4 uz4Var, tw6 tw6Var) {
        this.a = 1;
        this.c = od2Var;
        this.d = uz4Var;
        this.b = tw6Var;
    }

    @Override // defpackage.jf2
    public final void a() {
        int i = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                ((tw6) obj3).remove(obj2);
                ((sk) obj).d.k(obj2);
                break;
            case 1:
                uz4 uz4Var = (uz4) obj;
                ((od2) obj2).b().c(uz4Var);
                ((tw6) obj3).remove(uz4Var);
                break;
            case 2:
                ((fc4) obj3).i().f((ac4) obj2);
                ly lyVar = (ly) ((j26) obj).U;
                if (lyVar != null) {
                    lyVar.a();
                }
                break;
            default:
                ia6 ia6Var = (ia6) obj3;
                na6 na6Var = (na6) obj;
                if (ia6Var.V.k(obj2) == na6Var) {
                    Map map = ia6Var.U;
                    Map mapE = na6Var.e();
                    if (!mapE.isEmpty()) {
                        map.put(obj2, mapE);
                    } else {
                        map.remove(obj2);
                    }
                }
                break;
        }
    }

    public /* synthetic */ ek(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
