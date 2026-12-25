package defpackage;

import android.app.ActivityOptions;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Chronometer;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e69 {
    public static final int[] a = new int[0];
    public static final long[] b = new long[0];
    public static final Object[] c = new Object[0];

    public static final int a(int i, int i2, int[] iArr) {
        iArr.getClass();
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final int b(long[] jArr, int i, long j) {
        jArr.getClass();
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    public static final void c(ArrayList arrayList, View view) {
        String string;
        if (view instanceof TextView) {
            CharSequence text = ((TextView) view).getText();
            String string2 = (text == null || (string = text.toString()) == null) ? null : r27.Z(string).toString();
            if (string2 == null || string2.length() == 0) {
                return;
            }
            arrayList.add(string2);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.getClass();
                c(arrayList, childAt);
            }
        }
    }

    public static final List d(Notification notification) {
        String string;
        Notification.Action[] actionArr = notification.actions;
        if (actionArr == null) {
            return kr2.U;
        }
        ArrayList arrayList = new ArrayList();
        for (Notification.Action action : actionArr) {
            CharSequence charSequence = action.title;
            a75 a75Var = null;
            String string2 = (charSequence == null || (string = charSequence.toString()) == null) ? null : r27.Z(string).toString();
            PendingIntent pendingIntent = action.actionIntent;
            if (string2 != null && string2.length() != 0 && pendingIntent != null) {
                a75Var = new a75(string2, pendingIntent, null);
            }
            if (a75Var != null) {
                arrayList.add(a75Var);
            }
        }
        return arrayList;
    }

    public static final Chronometer e(View view) {
        if (view instanceof Chronometer) {
            return (Chronometer) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        Iterator it = xu9.i(0, viewGroup.getChildCount()).iterator();
        while (((nx3) it).X) {
            View childAt = viewGroup.getChildAt(((m91) it).nextInt());
            childAt.getClass();
            Chronometer chronometerE = e(childAt);
            if (chronometerE != null) {
                return chronometerE;
            }
        }
        return null;
    }

    public static vq1 f(vq1 vq1Var, wq1 wq1Var) {
        wq1Var.getClass();
        if (oz3.d(vq1Var.getKey(), wq1Var)) {
            return vq1Var;
        }
        return null;
    }

    public static xq1 g(vq1 vq1Var, wq1 wq1Var) {
        wq1Var.getClass();
        return oz3.d(vq1Var.getKey(), wq1Var) ? gr2.U : vq1Var;
    }

    public static xq1 h(vq1 vq1Var, xq1 xq1Var) {
        xq1Var.getClass();
        return xq1Var == gr2.U ? vq1Var : (xq1) xq1Var.V(new xj1(7, (byte) 0), vq1Var);
    }

    public static final void i(PendingIntent pendingIntent, Context context) throws PendingIntent.CanceledException {
        pendingIntent.getClass();
        context.getClass();
        if (Build.VERSION.SDK_INT >= 34) {
            j(pendingIntent, context);
        } else {
            pendingIntent.send();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2 */
    public static final void j(PendingIntent pendingIntent, Context context) {
        Object obj;
        pendingIntent.getClass();
        context.getClass();
        try {
            try {
                obj = 34;
                try {
                    if (Build.VERSION.SDK_INT < 34) {
                        pendingIntent.send();
                        return;
                    }
                    ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                    activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
                    pendingIntent.send(context, 0, null, null, null, null, activityOptionsMakeBasic.toBundle());
                    return;
                } catch (PendingIntent.CanceledException e) {
                    e = e;
                }
            } catch (SecurityException e2) {
                Log.w("NotificationCard", "PendingIntent execution was denied", e2);
                return;
            }
        } catch (PendingIntent.CanceledException e3) {
            e = e3;
            obj = pendingIntent;
        }
        Log.w("NotificationCard", "PendingIntent was canceled: " + obj, e);
    }

    public static /* synthetic */ String k(String str, int i) {
        return str + i;
    }
}
