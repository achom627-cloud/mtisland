package defpackage;

import android.os.LocaleList;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gc implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ uc V;

    public /* synthetic */ gc(uc ucVar, int i) {
        this.U = i;
        this.V = ucVar;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        int i2 = 0;
        uc ucVar = this.V;
        switch (i) {
            case 0:
                wi wiVar = ucVar.J0;
                if (wiVar != null) {
                    int childCount = wiVar.getChildCount();
                    while (i2 < childCount) {
                        View childAt = wiVar.getChildAt(i2);
                        ri riVar = childAt instanceof ri ? (ri) childAt : null;
                        if (riVar != null && riVar.isLayoutRequested()) {
                            riVar.layout(riVar.getLeft(), riVar.getTop(), riVar.getRight(), riVar.getBottom());
                        }
                        i2++;
                    }
                }
                return mm7.a;
            case 1:
                if (ucVar.isAttachedToWindow()) {
                    if (uc.E1 == null) {
                        w8 w8Var = new w8(1);
                        uc.E1 = w8Var;
                        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                        try {
                            if (uc.B1 == null) {
                                uc.B1 = Class.forName("android.os.SystemProperties");
                            }
                            if (uc.C1 == null) {
                                StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                                Class cls = uc.B1;
                                uc.C1 = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                            }
                            Method method = uc.C1;
                            if (method != null) {
                                method.invoke(null, w8Var);
                            }
                            break;
                        } catch (Throwable unused) {
                        }
                        StrictMode.setVmPolicy(vmPolicy);
                    }
                    yx4 yx4Var = uc.D1;
                    synchronized (yx4Var) {
                        yx4Var.a(ucVar);
                    }
                }
                return mm7.a;
            case 2:
                Boolean bool = (Boolean) ucVar.m0.getValue();
                bool.getClass();
                return bool;
            case 3:
                LocaleList locales = ucVar.getConfiguration().getLocales();
                lf4 lf4Var = new lf4(new mf4(locales));
                if (locales.isEmpty()) {
                    lf4Var = new lf4(new mf4(LocaleList.getDefault()));
                }
                int iC = lf4Var.c();
                ArrayList arrayList = new ArrayList(iC);
                while (i2 < iC) {
                    Locale localeB = lf4Var.b(i2);
                    localeB.getClass();
                    arrayList.add(new jf4(localeB));
                    i2++;
                }
                return new kf4(arrayList);
            default:
                MotionEvent motionEvent = ucVar.g1;
                if (motionEvent != null) {
                    boolean zContains = qz8.l(9, 7, 8).contains(Integer.valueOf(motionEvent.getActionMasked()));
                    MotionEvent motionEvent2 = ucVar.g1;
                    if (motionEvent2 != null && motionEvent2.getButtonState() == 0) {
                        i2 = 1;
                    }
                    if (zContains && i2 != 0) {
                        ucVar.h1 = SystemClock.uptimeMillis();
                        ucVar.post(ucVar.o1);
                    }
                }
                ucVar.u1.c();
                return mm7.a;
        }
    }
}
