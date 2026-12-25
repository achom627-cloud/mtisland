package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q75 extends LinkedHashMap {
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q75(int i, float f, boolean z, int i2) {
        super(i, f, z);
        this.U = i2;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        switch (this.U) {
            case 0:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
            default:
                if (obj instanceof String) {
                    return super.containsKey((String) obj);
                }
                return false;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        switch (this.U) {
            case 0:
                if (obj instanceof sd1) {
                    return super.containsValue((sd1) obj);
                }
                return false;
            default:
                if (obj instanceof mw5) {
                    return super.containsValue((mw5) obj);
                }
                return false;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        switch (this.U) {
            case 0:
                if (obj instanceof String) {
                    return (sd1) super.get((String) obj);
                }
                return null;
            default:
                if (obj instanceof String) {
                    return (mw5) super.get((String) obj);
                }
                return null;
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        switch (this.U) {
            case 0:
                return !(obj instanceof String) ? obj2 : (sd1) super.getOrDefault((String) obj, (sd1) obj2);
            default:
                return !(obj instanceof String) ? obj2 : (mw5) super.getOrDefault((String) obj, (mw5) obj2);
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        switch (this.U) {
            case 0:
                if ((obj instanceof String) && (obj2 instanceof sd1)) {
                    return super.remove((String) obj, (sd1) obj2);
                }
                return false;
            default:
                if ((obj instanceof String) && (obj2 instanceof mw5)) {
                    return super.remove((String) obj, (mw5) obj2);
                }
                return false;
        }
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        switch (this.U) {
            case 0:
                return super.size() > 32;
            default:
                return super.size() > 32;
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        switch (this.U) {
            case 0:
                if (obj instanceof String) {
                    return (sd1) super.remove((String) obj);
                }
                return null;
            default:
                if (obj instanceof String) {
                    return (mw5) super.remove((String) obj);
                }
                return null;
        }
    }
}
