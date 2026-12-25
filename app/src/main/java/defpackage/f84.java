package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f84 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ cf b;

    public /* synthetic */ f84(cf cfVar, int i) {
        this.a = i;
        this.b = cfVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        cf cfVar = this.b;
        switch (i) {
            case 0:
                return Integer.valueOf(cfVar.l(((o84) obj).getKey())).compareTo(Integer.valueOf(cfVar.l(((o84) obj2).getKey())));
            case 1:
                return Integer.valueOf(cfVar.l(((o84) obj).getKey())).compareTo(Integer.valueOf(cfVar.l(((o84) obj2).getKey())));
            case 2:
                return Integer.valueOf(cfVar.l(((o84) obj2).getKey())).compareTo(Integer.valueOf(cfVar.l(((o84) obj).getKey())));
            default:
                return Integer.valueOf(cfVar.l(((o84) obj2).getKey())).compareTo(Integer.valueOf(cfVar.l(((o84) obj).getKey())));
        }
    }
}
