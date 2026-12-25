package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class my implements jf2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ my(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.jf2
    public final void a() throws Exception {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((hy) obj2).b((zj1) obj);
                break;
            case 1:
                ((uz4) obj2).b0.j.f((kd2) obj);
                break;
            case 2:
                ((w41) obj2).n.remove((String) obj);
                break;
            case 3:
                ((lv3) obj2).a.m((jv3) obj);
                break;
            case 4:
                ((aa4) obj2).W.k(obj);
                break;
            case 5:
                ((fc4) obj2).i().f((ni1) obj);
                break;
            case 6:
                Iterator it = ((List) ((qz6) obj2).getValue()).iterator();
                while (it.hasNext()) {
                    ((ek1) obj).b().c((uz4) it.next());
                }
                break;
            case 7:
                ((ic4) obj2).f((zz4) obj);
                break;
            case 8:
                ((hy) obj2).b((ik1) obj);
                break;
            case 9:
                oy4 oy4Var = (oy4) obj2;
                us5 us5Var = (us5) oy4Var.getValue();
                if (us5Var != null) {
                    ts5 ts5Var = new ts5(us5Var);
                    nx4 nx4Var = (nx4) obj;
                    if (nx4Var != null) {
                        nx4Var.b(ts5Var);
                    }
                    oy4Var.setValue(null);
                }
                break;
            case 10:
                ((fi7) obj2).k.remove((fi7) obj);
                break;
            case 11:
                fi7 fi7Var = (fi7) obj2;
                fi7Var.getClass();
                zh7 zh7Var = (zh7) ((ai7) obj).b.getValue();
                if (zh7Var != null) {
                    fi7Var.j.remove(zh7Var.U);
                }
                break;
            case 12:
                ((fi7) obj2).j.remove((di7) obj);
                break;
            case 13:
                ((Context) obj2).unregisterReceiver((so) obj);
                break;
            case 14:
                ((Context) obj2).unregisterReceiver((sq7) obj);
                break;
            case 15:
                ((Context) obj2).unregisterReceiver((so) obj);
                break;
            case 16:
                ((ContentResolver) obj2).unregisterContentObserver((x70) obj);
                break;
            case 17:
                ((Context) obj2).unregisterReceiver((sq7) obj);
                break;
            default:
                cz7 cz7Var = (cz7) obj2;
                View view = (View) obj;
                int i2 = cz7Var.u - 1;
                cz7Var.u = i2;
                if (i2 == 0) {
                    WeakHashMap weakHashMap = vt7.a;
                    qt7.b(view, null);
                    view.setWindowInsetsAnimationCallback(null);
                    view.removeOnAttachStateChangeListener(cz7Var.v);
                }
                break;
        }
    }
}
