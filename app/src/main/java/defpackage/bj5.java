package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bj5 {
    public final ArrayList a;

    public bj5(int i) {
        switch (i) {
            case 2:
                this.a = new ArrayList(9);
                break;
            case 3:
                this.a = new ArrayList(3);
                break;
            default:
                this.a = new ArrayList(32);
                break;
        }
    }

    public void a(Object obj) {
        if (obj != null) {
            this.a.add(obj);
        } else {
            b66.d("Set contributions cannot be null");
        }
    }

    public void b(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z = obj instanceof Object[];
        ArrayList arrayList = this.a;
        if (z) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public void c() {
        this.a.add(hj5.c);
    }

    public void d(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.add(new ij5(f, f2, f3, f4, f5, f6));
    }

    public void e(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.add(new qj5(f, f2, f3, f4, f5, f6));
    }

    public void f(float f) {
        this.a.add(new jj5(f));
    }

    public void g(float f) {
        this.a.add(new rj5(f));
    }

    public void h(float f, float f2) {
        this.a.add(new kj5(f, f2));
    }

    public void i(float f, float f2) {
        this.a.add(new sj5(f, f2));
    }

    public void j(float f, float f2) {
        this.a.add(new lj5(f, f2));
    }

    public void k(float f, float f2) {
        this.a.add(new tj5(f, f2));
    }

    public void l(float f, float f2, float f3, float f4) {
        this.a.add(new nj5(f, f2, f3, f4));
    }

    public void m(float f, float f2, float f3, float f4) {
        this.a.add(new vj5(f, f2, f3, f4));
    }

    public void n(float f) {
        this.a.add(new yj5(f));
    }

    public void o(float f) {
        this.a.add(new xj5(f));
    }

    public bj5(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new fv5(jSONObjectOptJSONObject));
                }
            }
        }
        this.a = arrayList;
    }
}
