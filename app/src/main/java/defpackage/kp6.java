package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kp6 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    public kp6() {
        d(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f) {
        float f2 = this.d;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.b;
        float f5 = this.c;
        gp6 gp6Var = new gp6(f4, f5, f4, f5);
        gp6Var.f = this.d;
        gp6Var.g = f3;
        this.g.add(new ep6(gp6Var));
        this.d = f;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ip6) arrayList.get(i)).a(matrix, path);
        }
    }

    public final void c(float f, float f2) {
        hp6 hp6Var = new hp6();
        hp6Var.b = f;
        hp6Var.c = f2;
        this.f.add(hp6Var);
        fp6 fp6Var = new fp6(hp6Var, this.b, this.c);
        float fA = fp6Var.a() + 270.0f;
        float fA2 = fp6Var.a() + 270.0f;
        a(fA);
        this.g.add(fp6Var);
        this.d = fA2;
        this.b = f;
        this.c = f2;
    }

    public final void d(float f, float f2, float f3) {
        this.a = f;
        this.b = 0.0f;
        this.c = f;
        this.d = f2;
        this.e = (f2 + f3) % 360.0f;
        this.f.clear();
        this.g.clear();
    }
}
