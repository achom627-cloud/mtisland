package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a68 {
    public final /* synthetic */ int a;
    public final Object b;

    public a68(Context context, z58 z58Var, int i) {
        this.a = i;
        switch (i) {
            case 1:
                kc0 kc0Var = kc0.e;
                mi7.b(context);
                uu4 uu4VarC = mi7.a().c(kc0Var);
                if (kc0.d.contains(new as2("json"))) {
                    new w29(new zw7(6, uu4VarC));
                }
                this.b = new w29(new th7(8, uu4VarC));
                break;
            default:
                ArrayList arrayList = new ArrayList();
                this.b = arrayList;
                arrayList.add(new a68(context, z58Var, 1));
                break;
        }
    }

    public final void a(cf cfVar) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((a68) obj2).a(cfVar);
                }
                break;
            default:
                ((li7) ((w29) obj).zza()).a(cfVar.V != 0 ? new nw(cfVar.y(), mu5.U) : new nw(cfVar.y(), mu5.V));
                break;
        }
    }
}
