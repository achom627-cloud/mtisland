package defpackage;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ov6 extends AbstractMap {
    public static final /* synthetic */ int Z = 0;
    public List U;
    public Map V;
    public boolean W;
    public volatile ts X;
    public Map Y;

    public static ov6 f() {
        ov6 ov6Var = new ov6();
        ov6Var.U = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        ov6Var.V = map;
        ov6Var.Y = map;
        return ov6Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    public final int a(Comparable comparable) {
        int i;
        int i2;
        int i3;
        int iCompareTo;
        int size = this.U.size();
        int i4 = size - 1;
        if (i4 < 0) {
            i = 0;
            while (i <= i4) {
                i3 = (i + i4) / 2;
                iCompareTo = comparable.compareTo(((pv6) this.U.get(i3)).U);
                if (iCompareTo < 0) {
                    i4 = i3 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i3;
                    }
                    i = i3 + 1;
                }
            }
            i2 = i + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((pv6) this.U.get(i4)).U);
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i4;
                }
                i = 0;
                while (i <= i4) {
                    i3 = (i + i4) / 2;
                    iCompareTo = comparable.compareTo(((pv6) this.U.get(i3)).U);
                    if (iCompareTo < 0) {
                        i4 = i3 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i3;
                        }
                        i = i3 + 1;
                    }
                }
                i2 = i + 1;
            }
        }
        return -i2;
    }

    public final void b() {
        if (this.W) {
            b66.b();
        }
    }

    public final Map.Entry c(int i) {
        return (Map.Entry) this.U.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.U.isEmpty()) {
            this.U.clear();
        }
        if (this.V.isEmpty()) {
            return;
        }
        this.V.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.V.containsKey(comparable);
    }

    public final Set d() {
        return this.V.isEmpty() ? Collections.EMPTY_SET : this.V.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.V.isEmpty() && !(this.V instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.V = treeMap;
            this.Y = treeMap.descendingMap();
        }
        return (SortedMap) this.V;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.X == null) {
            this.X = new ts(this, 1);
        }
        return this.X;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ov6)) {
            return super.equals(obj);
        }
        ov6 ov6Var = (ov6) obj;
        int size = size();
        if (size == ov6Var.size()) {
            int size2 = this.U.size();
            if (size2 != ov6Var.U.size()) {
                return ((AbstractSet) entrySet()).equals(ov6Var.entrySet());
            }
            for (int i = 0; i < size2; i++) {
                if (c(i).equals(ov6Var.c(i))) {
                }
            }
            if (size2 != size) {
                return this.V.equals(ov6Var.V);
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((pv6) this.U.get(iA)).setValue(obj);
        }
        b();
        if (this.U.isEmpty() && !(this.U instanceof ArrayList)) {
            this.U = new ArrayList(16);
        }
        int i = -(iA + 1);
        if (i >= 16) {
            return e().put(comparable, obj);
        }
        if (this.U.size() == 16) {
            pv6 pv6Var = (pv6) this.U.remove(15);
            e().put(pv6Var.U, pv6Var.V);
        }
        this.U.add(i, new pv6(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((pv6) this.U.get(iA)).V : this.V.get(comparable);
    }

    public final Object h(int i) {
        b();
        Object obj = ((pv6) this.U.remove(i)).V;
        if (!this.V.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.U;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new pv6(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.U.size();
        int iHashCode = 0;
        for (int i = 0; i < size; i++) {
            iHashCode += ((pv6) this.U.get(i)).hashCode();
        }
        return this.V.size() > 0 ? this.V.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return h(iA);
        }
        if (this.V.isEmpty()) {
            return null;
        }
        return this.V.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.V.size() + this.U.size();
    }
}
