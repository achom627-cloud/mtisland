package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.pryshedko.mtisland.R;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u29 {
    public static final ij1 a = new ij1(-863885723, false, new uj1(9));
    public static final ij1 b = new ij1(-1193862173, false, new uj1(10));
    public static kt3 c;

    public static final int a(View view, int i) {
        int i2 = 0;
        int i3 = Integer.MAX_VALUE;
        Object obj = null;
        while (view != null) {
            Object tag = view.getTag(i);
            if (tag != null) {
                if (obj != null) {
                    if (!tag.equals(obj)) {
                        break;
                    }
                } else {
                    obj = tag;
                }
                i3 = i2;
            }
            i2++;
            Object objB = s09.b(view);
            view = objB instanceof View ? (View) objB : null;
        }
        return i3;
    }

    public static final View b(View view) {
        if (!view.isAttachedToWindow()) {
            return view;
        }
        int iMin = Math.min(a(view, R.id.view_tree_lifecycle_owner), a(view, R.id.view_tree_saved_state_registry_owner));
        View view2 = view;
        int i = 0;
        View view3 = view2;
        while (view != null) {
            if (i == iMin) {
                if (!(view.getParent() instanceof ViewGroup)) {
                    return view2;
                }
            } else if (c(view) == null) {
                i++;
                Object objB = s09.b(view);
                View view4 = view2;
                view2 = view;
                view = objB instanceof View ? (View) objB : null;
                view3 = view4;
            }
            return view;
        }
        return view3;
    }

    public static final uk1 c(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_compose_view_context);
        WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
        if (weakReference != null) {
            return (uk1) weakReference.get();
        }
        return null;
    }

    public static Intent d(vn vnVar) {
        Intent parentActivityIntent = vnVar.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strF = f(vnVar, vnVar.getComponentName());
            if (strF == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(vnVar, strF);
            try {
                return f(vnVar, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strF + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static Intent e(Context context, ComponentName componentName) {
        String strF = f(context, componentName);
        if (strF == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strF);
        return f(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String f(Context context, ComponentName componentName) {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, 269222528);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static final kt3 g() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Warning", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(1.0f, 21.0f);
        bj5Var.g(22.0f);
        bj5Var.h(12.0f, 2.0f);
        hi0.z(bj5Var, 1.0f, 21.0f, 13.0f, 18.0f);
        bj5Var.g(-2.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.c();
        hi0.B(bj5Var, 13.0f, 14.0f, -2.0f, -4.0f);
        bj5Var.g(2.0f);
        bj5Var.o(4.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
