package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i73 implements LayoutInflater.Factory2 {
    public final r73 U;

    public i73(r73 r73Var) {
        this.U = r73Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        x73 x73VarF;
        boolean zEquals = h73.class.getName().equals(str);
        r73 r73Var = this.U;
        if (zEquals) {
            return new h73(context, attributeSet, r73Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fz5.a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = e73.class.isAssignableFrom(m73.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    e73 e73VarA = resourceId != -1 ? r73Var.A(resourceId) : null;
                    if (e73VarA == null && string != null) {
                        gh5 gh5Var = r73Var.c;
                        ArrayList arrayList = (ArrayList) gh5Var.V;
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size >= 0) {
                                e73 e73Var = (e73) arrayList.get(size);
                                if (e73Var != null && string.equals(e73Var.r0)) {
                                    e73VarA = e73Var;
                                    break;
                                }
                                size--;
                            } else {
                                Iterator it = ((HashMap) gh5Var.W).values().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        e73VarA = null;
                                        break;
                                    }
                                    x73 x73Var = (x73) it.next();
                                    if (x73Var != null) {
                                        e73 e73Var2 = x73Var.c;
                                        if (string.equals(e73Var2.r0)) {
                                            e73VarA = e73Var2;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (e73VarA == null && id != -1) {
                        e73VarA = r73Var.A(id);
                    }
                    if (e73VarA == null) {
                        m73 m73VarC = r73Var.C();
                        context.getClassLoader();
                        e73VarA = m73VarC.a(attributeValue);
                        e73VarA.g0 = true;
                        e73VarA.p0 = resourceId != 0 ? resourceId : id;
                        e73VarA.q0 = id;
                        e73VarA.r0 = string;
                        e73VarA.h0 = true;
                        e73VarA.l0 = r73Var;
                        g73 g73Var = r73Var.t;
                        e73VarA.m0 = g73Var;
                        vn vnVar = g73Var.W;
                        e73VarA.w0 = true;
                        if ((g73Var == null ? null : g73Var.V) != null) {
                            e73VarA.w0 = true;
                        }
                        x73VarF = r73Var.a(e73VarA);
                        if (r73.F(2)) {
                            Log.v("FragmentManager", "Fragment " + e73VarA + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (e73VarA.h0) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        e73VarA.h0 = true;
                        e73VarA.l0 = r73Var;
                        g73 g73Var2 = r73Var.t;
                        e73VarA.m0 = g73Var2;
                        vn vnVar2 = g73Var2.W;
                        e73VarA.w0 = true;
                        if ((g73Var2 == null ? null : g73Var2.V) != null) {
                            e73VarA.w0 = true;
                        }
                        x73VarF = r73Var.f(e73VarA);
                        if (r73.F(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + e73VarA + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    y73 y73Var = z73.a;
                    z73.b(new v73(e73VarA, "Attempting to use <fragment> tag to add fragment " + e73VarA + " to container " + viewGroup));
                    z73.a(e73VarA).getClass();
                    e73VarA.x0 = viewGroup;
                    x73VarF.j();
                    x73VarF.i();
                    ev2.r(kq5.o("Fragment ", attributeValue, " did not create a view."));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
