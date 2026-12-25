package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mu3 implements Iterable, h34 {
    public final /* synthetic */ int U;
    public final Object V;

    public /* synthetic */ mu3(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) ((o8) obj).V;
                objArr.getClass();
                return new ek2(new i0(objArr));
            case 1:
                return new ac2((bc2) obj);
            case 2:
                return new i0((dt2) obj);
            default:
                return new z27((String) obj);
        }
    }
}
