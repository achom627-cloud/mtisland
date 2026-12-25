package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t56 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    public static Typeface a(Context context, int i, TypedValue typedValue, int i2, vp vpVar, boolean z) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceB = null;
        if (string.startsWith("res/")) {
            Typeface typeface = (Typeface) tj7.b.c(tj7.d(resources, i, string, typedValue.assetCookie, i2));
            int i3 = 29;
            if (typeface != null) {
                if (vpVar != null) {
                    new Handler(Looper.getMainLooper()).post(new kd(i3, vpVar, typeface));
                }
                typefaceB = typeface;
            } else {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        c63 c63VarC = u0a.c(resources.getXml(i), resources);
                        if (c63VarC == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (vpVar != null) {
                                vpVar.a(-3);
                            }
                        } else {
                            typefaceB = tj7.b(context, c63VarC, resources, i, string, typedValue.assetCookie, i2, vpVar, z);
                        }
                    } else {
                        Typeface typefaceC = tj7.c(resources, i, string, typedValue.assetCookie, i2);
                        if (vpVar != null) {
                            if (typefaceC != null) {
                                new Handler(Looper.getMainLooper()).post(new kd(i3, vpVar, typefaceC));
                            } else {
                                vpVar.a(-3);
                            }
                        }
                        typefaceB = typefaceC;
                    }
                } catch (IOException e) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e);
                    if (vpVar != null) {
                        vpVar.a(-3);
                    }
                } catch (XmlPullParserException e2) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e2);
                    if (vpVar != null) {
                        vpVar.a(-3);
                    }
                }
            }
        } else if (vpVar != null) {
            vpVar.a(-3);
        }
        if (typefaceB != null || vpVar != null) {
            return typefaceB;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }
}
