package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ml4 implements Map.Entry, h34 {
    public final /* synthetic */ int U;
    public final Object V;
    public final Object W;

    public ml4(String str, List list) {
        this.U = 2;
        str.getClass();
        list.getClass();
        this.V = str;
        this.W = list;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        int i = this.U;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && oz3.d(entry.getKey(), obj2) && oz3.d(entry.getValue(), getValue());
            case 1:
            default:
                return super.equals(obj);
            case 2:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry2 = (Map.Entry) obj;
                return oz3.d(entry2.getKey(), (String) obj2) && oz3.d(entry2.getValue(), (List) this.W);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.U) {
            case 0:
                return this.V;
            case 1:
                return this.V;
            default:
                return (String) this.V;
        }
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.U) {
            case 0:
                return this.W;
            case 1:
                return this.W;
            default:
                return (List) this.W;
        }
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                int iHashCode = obj != null ? obj.hashCode() : 0;
                Object value = getValue();
                return iHashCode ^ (value != null ? value.hashCode() : 0);
            case 1:
            default:
                return super.hashCode();
            case 2:
                return ((List) this.W).hashCode() ^ ((String) obj).hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public String toString() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                return obj + "=" + getValue();
            case 1:
            default:
                return super.toString();
            case 2:
                return ((String) obj) + '=' + ((List) this.W);
        }
    }

    public /* synthetic */ ml4(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }
}
