package defpackage;

import android.media.MediaCodec;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class di1 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ di1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        Object obj3 = this.b;
        int i2 = 0;
        switch (i) {
            case 0:
                for (z83 z83Var : (z83[]) obj3) {
                    int iA = x19.a((Comparable) z83Var.n(obj), (Comparable) z83Var.n(obj2));
                    if (iA != 0) {
                        return iA;
                    }
                }
                return 0;
            default:
                ex exVar = (ex) obj2;
                ((u57) obj3).getClass();
                Class cls = ((ex) obj).a.j;
                int i3 = cls == MediaCodec.class ? 2 : (cls == zs5.class || cls == y17.class) ? 0 : 1;
                Class cls2 = exVar.a.j;
                if (cls2 == MediaCodec.class) {
                    i2 = 2;
                } else if (cls2 != zs5.class && cls2 != y17.class) {
                    i2 = 1;
                }
                return i3 - i2;
        }
    }
}
