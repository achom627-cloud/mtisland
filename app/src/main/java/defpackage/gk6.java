package defpackage;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gk6 {
    public static final b66 a = ro3.r0;

    public static final boolean a(dq5 dq5Var) {
        MotionEvent motionEventA;
        List list = dq5Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((lq5) list.get(i)).i != 2) {
                MotionEvent motionEventA2 = dq5Var.a();
                if ((motionEventA2 == null || !motionEventA2.isFromSource(8194)) && ((motionEventA = dq5Var.a()) == null || !motionEventA.isFromSource(1048584))) {
                    return false;
                }
            }
        }
        return true;
    }
}
