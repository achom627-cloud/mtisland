package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oj implements uj {
    public final ArrayList a;

    public oj(int i) {
        switch (i) {
            case 2:
                this.a = new ArrayList(20);
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public void a(Path path) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            hj7 hj7Var = (hj7) arrayList.get(size);
            Matrix matrix = pq7.a;
            if (hj7Var != null && !hj7Var.a) {
                pq7.a(path, hj7Var.d.l() / 100.0f, hj7Var.e.l() / 100.0f, hj7Var.f.l() / 360.0f);
            }
        }
    }

    public gj3 b() {
        return new gj3((String[]) this.a.toArray(new String[0]));
    }

    public void c(String str) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    @Override // defpackage.uj
    public z00 e() {
        ArrayList arrayList = this.a;
        return ((l44) arrayList.get(0)).c() ? new jf3(1, arrayList) : new fj5(arrayList);
    }

    @Override // defpackage.uj
    public List f() {
        return this.a;
    }

    @Override // defpackage.uj
    public boolean g() {
        ArrayList arrayList = this.a;
        return arrayList.size() == 1 && ((l44) arrayList.get(0)).c();
    }

    public oj(ArrayList arrayList) {
        this.a = arrayList;
    }
}
