package defpackage;

import java.lang.reflect.Array;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kc8 {
    public static final Object[][] d = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
    public List a;
    public final fa8 b = fa8.b;
    public Object[][] c = d;

    public final void a(ha8 ha8Var, Object obj) {
        Object[][] objArr;
        int length = 0;
        while (true) {
            objArr = this.c;
            if (length >= objArr.length) {
                length = -1;
                break;
            } else if (ha8Var == objArr[length][0]) {
                break;
            } else {
                length++;
            }
        }
        if (length == -1) {
            int length2 = objArr.length;
            Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, length2 + 1, 2);
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.c = objArr2;
            length = objArr2.length - 1;
        }
        this.c[length] = new Object[]{ha8Var, obj};
    }
}
