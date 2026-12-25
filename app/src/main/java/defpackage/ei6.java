package defpackage;

import android.view.InputDevice;
import android.view.KeyEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ei6 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ ei6(int i, Object obj, Object obj2) {
        this.U = i;
        this.W = obj;
        this.V = obj2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        Object obj2 = this.V;
        Object obj3 = this.W;
        switch (i) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                return ((fb6) obj3).k(Integer.valueOf(iIntValue), ((List) obj2).get(iIntValue));
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                return ((fb6) obj3).k(Integer.valueOf(iIntValue2), ((List) obj2).get(iIntValue2));
            case 2:
                int iIntValue3 = ((Number) obj).intValue();
                return ((nj6) obj3).k(Integer.valueOf(iIntValue3), ((List) obj2).get(iIntValue3));
            case 3:
                int iIntValue4 = ((Number) obj).intValue();
                return ((nj6) obj3).k(Integer.valueOf(iIntValue4), ((List) obj2).get(iIntValue4));
            case 4:
                KeyEvent keyEvent = ((x34) obj).a;
                l43 l43Var = (l43) obj3;
                InputDevice device = keyEvent.getDevice();
                boolean zG = false;
                if (device != null && device.supportsSource(513) && ((!device.isVirtual() || keyEvent.getSource() == 33554433) && e7a.d(keyEvent) == 2 && keyEvent.getSource() != 257)) {
                    if (l9a.b(19, keyEvent)) {
                        zG = ((n43) l43Var).g(5, true);
                    } else if (l9a.b(20, keyEvent)) {
                        zG = ((n43) l43Var).g(6, true);
                    } else if (l9a.b(21, keyEvent)) {
                        zG = ((n43) l43Var).g(3, true);
                    } else if (l9a.b(22, keyEvent)) {
                        zG = ((n43) l43Var).g(4, true);
                    } else if (l9a.b(23, keyEvent)) {
                        bx6 bx6Var = ((hb4) obj2).c;
                        if (bx6Var != null) {
                            ((sb2) bx6Var).b();
                        }
                        zG = true;
                    }
                }
                return Boolean.valueOf(zG);
            case 5:
                int iIntValue5 = ((Number) obj).intValue();
                return ((db7) obj3).k(Integer.valueOf(iIntValue5), ((List) obj2).get(iIntValue5));
            default:
                int iIntValue6 = ((Number) obj).intValue();
                return ((db7) obj3).k(Integer.valueOf(iIntValue6), ((List) obj2).get(iIntValue6));
        }
    }
}
