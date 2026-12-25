package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bc2 implements ll6 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public bc2(CharSequence charSequence, n93 n93Var) {
        this.a = 0;
        charSequence.getClass();
        this.b = charSequence;
        this.c = n93Var;
    }

    @Override // defpackage.ll6
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new ac2(this);
            case 1:
                return new zz2(this);
            case 2:
                return new kb3(this);
            default:
                a03 a03Var = (a03) this.b;
                ArrayList arrayList = new ArrayList();
                zz2 zz2Var = new zz2(a03Var);
                while (zz2Var.hasNext()) {
                    arrayList.add(zz2Var.next());
                }
                bf1.t(arrayList, (Comparator) this.c);
                return arrayList.iterator();
        }
    }

    public bc2(cf1 cf1Var, ta1 ta1Var) {
        this.a = 1;
        pl6 pl6Var = pl6.b0;
        this.b = cf1Var;
        this.c = ta1Var;
    }

    public /* synthetic */ bc2(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
