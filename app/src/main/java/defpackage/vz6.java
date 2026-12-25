package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.ContextThemeWrapper;
import com.pryshedko.mtisland.R;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vz6 implements no6 {
    public final int a;
    public final po6 b;
    public final int[][] c;
    public final po6[] d;

    public vz6(sf sfVar) {
        this.a = sfVar.b;
        this.b = (po6) sfVar.c;
        this.c = (int[][]) sfVar.d;
        this.d = (po6[]) sfVar.e;
    }

    public static void e(sf sfVar, Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlResourceParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlResourceParser.getName().equals("item")) {
                Resources resources = context.getResources();
                int[] iArr = hz5.j;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                int resourceId = typedArrayObtainAttributes.getResourceId(0, 0);
                int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                i iVar = new i(0.0f);
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, resourceId);
                if (resourceId2 != 0) {
                    contextThemeWrapper.getTheme().applyStyle(resourceId2, true);
                }
                po6 po6VarA = po6.f(contextThemeWrapper.obtainStyledAttributes(hz5.o), iVar).a();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != R.attr.shapeAppearance && attributeNameResource != R.attr.shapeAppearanceOverlay) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i] = attributeNameResource;
                        i = i3;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i);
                int i4 = sfVar.b;
                if (i4 == 0 || iArrTrimStateSet.length == 0) {
                    sfVar.c = po6VarA;
                }
                int[][] iArr3 = (int[][]) sfVar.d;
                if (i4 >= iArr3.length) {
                    int i5 = i4 + 10;
                    int[][] iArr4 = new int[i5][];
                    System.arraycopy(iArr3, 0, iArr4, 0, i4);
                    sfVar.d = iArr4;
                    po6[] po6VarArr = new po6[i5];
                    System.arraycopy((po6[]) sfVar.e, 0, po6VarArr, 0, i4);
                    sfVar.e = po6VarArr;
                }
                int[][] iArr5 = (int[][]) sfVar.d;
                int i6 = sfVar.b;
                iArr5[i6] = iArrTrimStateSet;
                ((po6[]) sfVar.e)[i6] = po6VarA;
                sfVar.b = i6 + 1;
            }
        }
    }

    @Override // defpackage.no6
    public final po6 a(float f) {
        return this.b.a(f);
    }

    @Override // defpackage.no6
    public final po6 b(int[] iArr) {
        int i;
        int i2;
        int[][] iArr2;
        int i3 = 0;
        while (true) {
            i = -1;
            i2 = this.a;
            iArr2 = this.c;
            if (i3 >= i2) {
                i3 = -1;
                break;
            }
            if (StateSet.stateSetMatches(iArr2[i3], iArr)) {
                break;
            }
            i3++;
        }
        if (i3 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            for (int i4 = 0; i4 < i2; i4++) {
                if (StateSet.stateSetMatches(iArr2[i4], iArr3)) {
                    i = i4;
                    break;
                }
            }
            i3 = i;
        }
        return this.d[i3];
    }

    @Override // defpackage.no6
    public final po6 c() {
        return this.b;
    }

    @Override // defpackage.no6
    public final boolean d() {
        return this.a > 1;
    }
}
