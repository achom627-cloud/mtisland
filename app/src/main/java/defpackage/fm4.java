package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fm4 extends l0 {
    public final /* synthetic */ int U = 0;
    public final Object V;

    public fm4(List list) {
        list.getClass();
        this.V = list;
    }

    @Override // defpackage.y
    public final int b() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                return ((hm4) obj).a.groupCount() + 1;
            default:
                return ((List) obj).size();
        }
    }

    @Override // defpackage.y, java.util.Collection, java.util.Set
    public /* bridge */ boolean contains(Object obj) {
        switch (this.U) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.U;
        Object obj = this.V;
        switch (i2) {
            case 0:
                String strGroup = ((hm4) obj).a.group(i);
                return strGroup == null ? "" : strGroup;
            default:
                return ((List) obj).get(df1.u(i, this));
        }
    }

    @Override // defpackage.l0, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.U) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // defpackage.l0, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.U) {
            case 1:
                return new x66(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // defpackage.l0, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.U) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // defpackage.l0, java.util.List
    public ListIterator listIterator() {
        switch (this.U) {
            case 1:
                return new x66(this, 0);
            default:
                return super.listIterator();
        }
    }

    public fm4(hm4 hm4Var) {
        this.V = hm4Var;
    }

    @Override // defpackage.l0, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.U) {
            case 1:
                return new x66(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
