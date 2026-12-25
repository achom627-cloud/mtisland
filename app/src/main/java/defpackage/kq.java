package defpackage;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class kq {
    public static final Class[] b = {Context.class, AttributeSet.class};
    public static final int[] c = {R.attr.onClick};
    public static final String[] d = {"android.widget.", "android.view.", "android.webkit."};
    public static final rs6 e = new rs6(0);
    public final Object[] a = new Object[2];

    public wn a(Context context, AttributeSet attributeSet) {
        return new wn(context, attributeSet, com.pryshedko.mtisland.R.attr.autoCompleteTextViewStyle);
    }

    public yn b(Context context, AttributeSet attributeSet) {
        return new yn(context, attributeSet, com.pryshedko.mtisland.R.attr.buttonStyle);
    }

    public ao c(Context context, AttributeSet attributeSet) {
        return new ao(context, attributeSet);
    }

    public gp d(Context context, AttributeSet attributeSet) {
        return new gp(context, attributeSet);
    }

    public dq e(Context context, AttributeSet attributeSet) {
        return new dq(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String strConcat;
        rs6 rs6Var = e;
        Constructor constructor = (Constructor) rs6Var.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(b);
            rs6Var.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.a);
    }
}
