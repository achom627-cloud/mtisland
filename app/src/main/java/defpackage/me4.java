package defpackage;

import android.hardware.camera2.CaptureResult;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class me4 implements k46, bg3 {
    public final CopyOnWriteArrayList U = new CopyOnWriteArrayList();

    @Override // defpackage.k46
    public final void G(z46 z46Var, long j, te teVar) {
        z46Var.getClass();
        d(z46Var.y(), teVar);
    }

    @Override // defpackage.bg3
    public final void a() {
        Iterator it = this.U.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((i66) it.next()).c();
        }
    }

    @Override // defpackage.bg3
    public final void b() {
        Iterator it = this.U.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((i66) it.next()).c();
        }
    }

    @Override // defpackage.bg3
    public final void c() {
        Iterator it = this.U.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((i66) it.next()).c();
        }
    }

    public final void d(long j, te teVar) {
        Integer num;
        Iterator it = this.U.iterator();
        it.getClass();
        while (it.hasNext()) {
            i66 i66Var = (i66) it.next();
            i66Var.getClass();
            teVar.getClass();
            if (!i66Var.X.Z() && !i66Var.X.isCancelled()) {
                synchronized (i66Var) {
                    a56 a56Var = i66Var.a0;
                    if (a56Var != null && j >= a56Var.a) {
                        CaptureResult.Key key = CaptureResult.SENSOR_TIMESTAMP;
                        key.getClass();
                        Long l = (Long) teVar.U.get(key);
                        long frameNumber = teVar.U.getFrameNumber();
                        if (l != null && i66Var.Z == null) {
                            i66Var.Z = l;
                        }
                        Long l2 = i66Var.Z;
                        if (i66Var.W == null || l2 == null || l == null || l.longValue() - l2.longValue() <= i66Var.W.longValue()) {
                            if (i66Var.Y == null) {
                                i66Var.Y = new h83(frameNumber);
                            }
                            h83 h83Var = i66Var.Y;
                            if (h83Var != null && (num = i66Var.V) != null && frameNumber - h83Var.a > num.intValue()) {
                                i66Var.X.e0(new h66(1, teVar));
                            } else if (((Boolean) i66Var.U.n(teVar)).booleanValue()) {
                                i66Var.X.e0(new h66(0, teVar));
                            }
                        } else {
                            i66Var.X.e0(new h66(2, teVar));
                        }
                    }
                }
            }
            this.U.remove(i66Var);
        }
    }

    @Override // defpackage.k46
    public final void h(z46 z46Var, long j, se seVar) {
        d(z46Var.y(), (te) seVar.W);
    }

    @Override // defpackage.k46
    public final void v(z46 z46Var) {
        z46Var.getClass();
        Iterator it = this.U.iterator();
        it.getClass();
        while (it.hasNext()) {
            i66 i66Var = (i66) it.next();
            long jY = z46Var.y();
            synchronized (i66Var) {
                if (i66Var.a0 == null) {
                    i66Var.a0 = new a56(jY);
                }
            }
        }
    }
}
