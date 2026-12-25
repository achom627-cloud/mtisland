package defpackage;

import android.content.Context;
import android.view.OrientationEventListener;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m86 extends OrientationEventListener {
    public final /* synthetic */ o86 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m86(Context context, o86 o86Var) {
        super(context);
        this.a = o86Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0040  */
    /* JADX WARN: Code duplicated, block: B:41:0x004a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0054  */
    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        int i2;
        List listM0;
        if (i == -1) {
            return;
        }
        o86 o86Var = this.a;
        if (o86Var.d == -1) {
            if (i < 0 || i >= 45) {
                if (45 <= i && i < 135) {
                    i2 = 3;
                } else if (135 <= i && i < 225) {
                    i2 = 2;
                } else if (225 <= i && i < 315) {
                    i2 = 1;
                }
            }
            i2 = 0;
        } else if ((i >= 0 && i < 40) || (320 <= i && i < 360)) {
            i2 = 0;
        } else if (50 <= i && i < 130) {
            i2 = 3;
        } else if (140 <= i && i < 220) {
            i2 = 2;
        } else if (230 > i || i >= 310) {
            i2 = o86Var.d;
        } else {
            i2 = 1;
        }
        o86 o86Var2 = this.a;
        if (o86Var2.d != i2) {
            o86Var2.d = i2;
            synchronized (o86Var2.a) {
                listM0 = df1.m0(o86Var2.c.values());
            }
            Iterator it = listM0.iterator();
            while (it.hasNext()) {
                ((n86) it.next()).a(i2);
            }
        }
    }
}
