package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f15 {
    public static final l50 a;
    public static final k50 b;
    public static final l50 c;
    public static final k50 d;
    public static final l50 e;
    public static final k50 f;
    public static final l50 g;
    public static final k50 h;
    public static final l50 i;
    public static final k50 j;

    static {
        int i2 = 2;
        boolean z = false;
        a = new l50(i2, z);
        boolean z2 = true;
        b = new k50(i2, z2);
        int i3 = 3;
        c = new l50(i3, z);
        d = new k50(i3, z2);
        int i4 = 1;
        e = new l50(i4, z);
        f = new k50(i4, z2);
        int i5 = 0;
        g = new l50(i5, z);
        h = new k50(i5, z2);
        int i6 = 4;
        i = new l50(i6, z2);
        j = new k50(i6, z2);
    }

    public f15(boolean z) {
    }

    public abstract Object a(String str, Bundle bundle);

    public abstract String b();

    public Object c(Object obj, String str) {
        return d(str);
    }

    public abstract Object d(String str);

    public abstract void e(Bundle bundle, String str, Object obj);

    public boolean f(Object obj, Object obj2) {
        return oz3.d(obj, obj2);
    }

    public final String toString() {
        return b();
    }
}
