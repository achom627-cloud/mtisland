package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zk0 implements on1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zk0(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.on1
    public final void accept(Object obj) {
        int i = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                ((Surface) obj3).release();
                ((SurfaceTexture) obj2).release();
                break;
            case 1:
                qa2 qa2Var = (qa2) obj3;
                m57 m57Var = (m57) obj2;
                m57Var.close();
                Surface surface = (Surface) qa2Var.h.remove(m57Var);
                if (surface != null) {
                    dc5 dc5Var = qa2Var.a;
                    ia3.d((AtomicBoolean) dc5Var.W, true);
                    ia3.c((Thread) dc5Var.Y);
                    dc5Var.s(surface, true);
                }
                break;
            default:
                nk2 nk2Var = (nk2) obj3;
                m57 m57Var2 = (m57) obj2;
                m57Var2.close();
                Surface surface2 = (Surface) nk2Var.h.remove(m57Var2);
                if (surface2 != null) {
                    lk2 lk2Var = nk2Var.a;
                    ia3.d((AtomicBoolean) lk2Var.W, true);
                    ia3.c((Thread) lk2Var.Y);
                    lk2Var.s(surface2, true);
                }
                break;
        }
    }
}
