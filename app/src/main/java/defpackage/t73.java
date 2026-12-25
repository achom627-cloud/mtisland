package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t73 extends cu7 {
    public static final ab2 h = new ab2(1);
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public t73(boolean z) {
        this.e = z;
    }

    @Override // defpackage.cu7
    public final void d() {
        if (r73.F(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void e(e73 e73Var) {
        if (r73.F(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + e73Var);
        }
        f(e73Var.Y);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t73.class == obj.getClass()) {
            t73 t73Var = (t73) obj;
            if (this.b.equals(t73Var.b) && this.c.equals(t73Var.c) && this.d.equals(t73Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final void f(String str) {
        HashMap map = this.c;
        t73 t73Var = (t73) map.get(str);
        if (t73Var != null) {
            t73Var.d();
            map.remove(str);
        }
        HashMap map2 = this.d;
        iu7 iu7Var = (iu7) map2.get(str);
        if (iu7Var != null) {
            iu7Var.a();
            map2.remove(str);
        }
    }

    public final void g(e73 e73Var) {
        if (this.g) {
            if (r73.F(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.remove(e73Var.Y) == null || !r73.F(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + e73Var);
        }
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
