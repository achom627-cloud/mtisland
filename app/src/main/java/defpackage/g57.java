package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g57 {
    public final int a;
    public final Matrix b;
    public final boolean c;
    public final Rect d;
    public final boolean e;
    public final int f;
    public final gx g;
    public int h;
    public int i;
    public t57 k;
    public f57 l;
    public boolean j = false;
    public final HashSet m = new HashSet();
    public boolean n = false;
    public final ArrayList o = new ArrayList();

    public g57(int i, int i2, gx gxVar, Matrix matrix, boolean z, Rect rect, int i3, int i4, boolean z2) {
        this.f = i;
        this.a = i2;
        this.g = gxVar;
        this.b = matrix;
        this.c = z;
        this.d = rect;
        this.i = i3;
        this.h = i4;
        this.e = z2;
        this.l = new f57(i2, gxVar.a);
    }

    public final void a() {
        bj9.f("Edge is already closed.", !this.n);
    }

    public final void b() {
        saa.a();
        this.l.a();
        this.n = true;
        this.o.clear();
        this.m.clear();
    }

    public final t57 c(oi0 oi0Var, boolean z) {
        saa.a();
        a();
        gx gxVar = this.g;
        Size size = gxVar.a;
        ul2 ul2Var = gxVar.c;
        int i = 0;
        t57 t57Var = new t57(size, oi0Var, z, ul2Var, new a57(this, 0));
        try {
            tt3 tt3Var = t57Var.k;
            f57 f57Var = this.l;
            Objects.requireNonNull(f57Var);
            if (f57Var.g(tt3Var, new b57(f57Var, i))) {
                d89.g(f57Var.e).a(new c57(tt3Var, 0), faa.c());
            }
            this.k = t57Var;
            e();
            return t57Var;
        } catch (cb2 e) {
            throw new AssertionError("Surface is somehow already closed", e);
        } catch (RuntimeException e2) {
            t57Var.c();
            throw e2;
        }
    }

    public final void d() {
        boolean z;
        saa.a();
        a();
        f57 f57Var = this.l;
        f57Var.getClass();
        saa.a();
        if (f57Var.p == null) {
            synchronized (f57Var.a) {
                z = f57Var.c;
            }
            if (!z) {
                return;
            }
        }
        this.j = false;
        this.l.a();
        this.l = new f57(this.a, this.g.a);
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void e() {
        s57 s57Var;
        Executor executor;
        saa.a();
        kx kxVar = new kx(this.d, this.i, this.h, this.c, this.b, this.e);
        t57 t57Var = this.k;
        int i = 0;
        if (t57Var != null) {
            synchronized (t57Var.a) {
                t57Var.l = kxVar;
                s57Var = t57Var.m;
                executor = t57Var.n;
            }
            if (s57Var != null && executor != null) {
                executor.execute(new p57(s57Var, kxVar, 0));
            }
        }
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((on1) obj).accept(kxVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SurfaceEdge{targets=");
        sb.append(this.f);
        sb.append(", format=");
        sb.append(this.a);
        sb.append(", resolution=");
        sb.append(this.g.a);
        sb.append(", cropRect=");
        sb.append(this.d);
        sb.append(", rotationDegrees=");
        sb.append(this.i);
        sb.append(", mirroring=");
        sb.append(this.e);
        sb.append(", sensorToBufferTransform= ");
        Matrix matrix = this.b;
        sb.append(matrix);
        sb.append(", rotationInTransform= ");
        sb.append(uh7.b(matrix));
        sb.append(", isMirrorInTransform= ");
        sb.append(uh7.e(matrix));
        sb.append(", isClosed=");
        sb.append(this.n);
        sb.append('}');
        return sb.toString();
    }
}
