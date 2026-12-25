package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.zip.GZIPInputStream;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kw9 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static kt3 b;

    /* JADX INFO: Removed unreachable split cross block B:432:0x0634 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [ij4] */
    /* JADX WARN: Type inference failed for: r3v4, types: [ij4] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [cj4] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final ji4 a(Context context, int i) throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        String str;
        switch (i) {
            case 1:
                str = "lottie/1.bin";
                break;
            case 2:
                str = "lottie/2.bin";
                break;
            case 3:
                str = "lottie/3.bin";
                break;
            case 4:
                str = "lottie/4.bin";
                break;
            case 5:
                str = "lottie/5.bin";
                break;
            case 6:
                str = "lottie/6.bin";
                break;
            case 7:
                str = "lottie/7.bin";
                break;
            case 8:
                str = "lottie/8.bin";
                break;
            case 9:
                str = "lottie/9.bin";
                break;
            case 10:
                str = "lottie/10.bin";
                break;
            case 11:
                str = "lottie/11.bin";
                break;
            case 12:
                str = "lottie/12.bin";
                break;
            case 13:
                str = "lottie/13.bin";
                break;
            case 14:
                str = "lottie/14.bin";
                break;
            case 15:
                str = "lottie/15.bin";
                break;
            case 16:
                str = "lottie/16.bin";
                break;
            case 17:
                str = "lottie/17.bin";
                break;
            case 18:
                str = "lottie/18.bin";
                break;
            case 19:
                str = "lottie/19.bin";
                break;
            case 20:
                str = "lottie/20.bin";
                break;
            case 21:
                str = "lottie/21.bin";
                break;
            case 22:
                str = "lottie/22.bin";
                break;
            case 23:
                str = "lottie/23.bin";
                break;
            case 24:
                str = "lottie/24.bin";
                break;
            case 25:
                str = "lottie/25.bin";
                break;
            case 26:
                str = "lottie/26.bin";
                break;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                str = "lottie/27.bin";
                break;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                str = "lottie/28.bin";
                break;
            case 29:
                str = "lottie/29.bin";
                break;
            case 30:
                str = "lottie/30.bin";
                break;
            case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                str = "lottie/31.bin";
                break;
            case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                str = "lottie/32.bin";
                break;
            case 33:
                str = "lottie/33.bin";
                break;
            case 34:
                str = "lottie/34.bin";
                break;
            case 35:
                str = "lottie/35.bin";
                break;
            case 36:
                str = "lottie/36.bin";
                break;
            case 37:
                str = "lottie/37.bin";
                break;
            case 38:
                str = "lottie/38.bin";
                break;
            case 39:
                str = "lottie/39.bin";
                break;
            case 40:
                str = "lottie/40.bin";
                break;
            case 41:
                str = "lottie/41.bin";
                break;
            case 42:
                str = "lottie/42.bin";
                break;
            case 43:
                str = "lottie/43.bin";
                break;
            case 44:
                str = "lottie/44.bin";
                break;
            case 45:
                str = "lottie/45.bin";
                break;
            case 46:
                str = "lottie/46.bin";
                break;
            case 47:
                str = "lottie/47.bin";
                break;
            case 48:
                str = "lottie/48.bin";
                break;
            case 49:
                str = "lottie/49.bin";
                break;
            case 50:
                str = "lottie/50.bin";
                break;
            case 51:
                str = "lottie/51.bin";
                break;
            case 52:
                str = "lottie/52.bin";
                break;
            case 53:
                str = "lottie/53.bin";
                break;
            case 54:
                str = "lottie/54.bin";
                break;
            case 55:
                str = "lottie/55.bin";
                break;
            case 56:
                str = "lottie/56.bin";
                break;
            case 57:
                str = "lottie/57.bin";
                break;
            case 58:
                str = "lottie/58.bin";
                break;
            case 59:
                str = "lottie/59.bin";
                break;
            case 60:
                str = "lottie/60.bin";
                break;
            case 61:
                str = "lottie/61.bin";
                break;
            case 62:
                str = "lottie/62.bin";
                break;
            case 63:
                str = "lottie/63.bin";
                break;
            case 64:
                str = "lottie/64.bin";
                break;
            case 65:
                str = "lottie/65.bin";
                break;
            case 66:
                str = "lottie/66.bin";
                break;
            case 67:
                str = "lottie/67.bin";
                break;
            case 68:
                str = "lottie/68.bin";
                break;
            case 69:
                str = "lottie/69.bin";
                break;
            case 70:
                str = "lottie/70.bin";
                break;
            case 71:
                str = "lottie/71.bin";
                break;
            case 72:
                str = "lottie/72.bin";
                break;
            case 73:
                str = "lottie/73.bin";
                break;
            case 74:
                str = "lottie/74.bin";
                break;
            case 75:
                str = "lottie/75.bin";
                break;
            case 76:
                str = "lottie/76.bin";
                break;
            case 77:
                str = "lottie/77.bin";
                break;
            case 78:
                str = "lottie/78.bin";
                break;
            case 79:
                str = "lottie/79.bin";
                break;
            case 80:
                str = "lottie/80.bin";
                break;
            case 81:
                str = "lottie/81.bin";
                break;
            case 82:
                str = "lottie/82.bin";
                break;
            case 83:
                str = "lottie/83.bin";
                break;
            case 84:
                str = "lottie/84.bin";
                break;
            case 85:
                str = "lottie/85.bin";
                break;
            case 86:
                str = "lottie/86.bin";
                break;
            case 87:
                str = "lottie/87.bin";
                break;
            case 88:
                str = "lottie/88.bin";
                break;
            case 89:
                str = "lottie/89.bin";
                break;
            case 90:
                str = "lottie/90.bin";
                break;
            case 91:
                str = "lottie/91.bin";
                break;
            case 92:
                str = "lottie/92.bin";
                break;
            case 93:
                str = "lottie/93.bin";
                break;
            case 94:
                str = "lottie/94.bin";
                break;
            case 95:
                str = "lottie/95.bin";
                break;
            case 96:
                str = "lottie/96.bin";
                break;
            case 97:
                str = "lottie/97.bin";
                break;
            case 98:
                str = "lottie/98.bin";
                break;
            case 99:
                str = "lottie/99.bin";
                break;
            case 100:
                str = "lottie/100.bin";
                break;
            case 101:
                str = "lottie/101.bin";
                break;
            case 102:
                str = "lottie/102.bin";
                break;
            case 103:
                str = "lottie/103.bin";
                break;
            case 104:
                str = "lottie/104.bin";
                break;
            case 105:
                str = "lottie/105.bin";
                break;
            case 106:
                str = "lottie/106.bin";
                break;
            case 107:
                str = "lottie/107.bin";
                break;
            case 108:
                str = "lottie/108.bin";
                break;
            case 109:
                str = "lottie/109.bin";
                break;
            case 110:
                str = "lottie/110.bin";
                break;
            case 111:
                str = "lottie/111.bin";
                break;
            case 112:
                str = "lottie/112.bin";
                break;
            case 113:
                str = "lottie/113.bin";
                break;
            case 114:
                str = "lottie/114.bin";
                break;
            case 115:
                str = "lottie/115.bin";
                break;
            case 116:
                str = "lottie/116.bin";
                break;
            case 117:
                str = "lottie/117.bin";
                break;
            case 118:
                str = "lottie/118.bin";
                break;
            case 119:
                str = "lottie/119.bin";
                break;
            case 120:
                str = "lottie/120.bin";
                break;
            case 121:
                str = "lottie/121.bin";
                break;
            case 122:
                str = "lottie/122.bin";
                break;
            case 123:
                str = "lottie/123.bin";
                break;
            case 124:
                str = "lottie/124.bin";
                break;
            case 125:
                str = "lottie/125.bin";
                break;
            case 126:
                str = "lottie/126.bin";
                break;
            case 127:
                str = "lottie/127.bin";
                break;
            case 128:
                str = "lottie/128.bin";
                break;
            case 129:
                str = "lottie/129.bin";
                break;
            case 130:
                str = "lottie/130.bin";
                break;
            case 131:
                str = "lottie/131.bin";
                break;
            case 132:
                str = "lottie/132.bin";
                break;
            case 133:
                str = "lottie/133.bin";
                break;
            case 134:
                str = "lottie/134.bin";
                break;
            case 135:
                str = "lottie/135.bin";
                break;
            case 136:
                str = "lottie/136.bin";
                break;
            case 137:
                str = "lottie/137.bin";
                break;
            case 138:
                str = "lottie/138.bin";
                break;
            case 139:
                str = "lottie/139.bin";
                break;
            case 140:
                str = "lottie/140.bin";
                break;
            case 141:
                str = "lottie/141.bin";
                break;
            case 142:
                str = "lottie/142.bin";
                break;
            case 143:
                str = "lottie/143.bin";
                break;
            case 144:
                str = "lottie/144.bin";
                break;
            case 145:
                str = "lottie/145.bin";
                break;
            case 146:
                str = "lottie/146.bin";
                break;
            case 147:
                str = "lottie/147.bin";
                break;
            case 148:
                str = "lottie/148.bin";
                break;
            case 149:
                str = "lottie/149.bin";
                break;
            case 150:
                str = "lottie/150.bin";
                break;
            case 151:
                str = "lottie/151.bin";
                break;
            case 152:
                str = "lottie/152.bin";
                break;
            case 153:
                str = "lottie/153.bin";
                break;
            case 154:
                str = "lottie/154.bin";
                break;
            case 155:
                str = "lottie/155.bin";
                break;
            case 156:
                str = "lottie/156.bin";
                break;
            case 157:
                str = "lottie/157.bin";
                break;
            case 158:
                str = "lottie/158.bin";
                break;
            case 159:
                str = "lottie/159.bin";
                break;
            case 160:
                str = "lottie/160.bin";
                break;
            case 161:
                str = "lottie/161.bin";
                break;
            case 162:
                str = "lottie/162.bin";
                break;
            case 163:
                str = "lottie/163.bin";
                break;
            case 164:
                str = "lottie/164.bin";
                break;
            case 165:
                str = "lottie/165.bin";
                break;
            case 166:
                str = "lottie/166.bin";
                break;
            case 167:
                str = "lottie/167.bin";
                break;
            case 168:
                str = "lottie/168.bin";
                break;
            case 169:
                str = "lottie/169.bin";
                break;
            case 170:
                str = "lottie/170.bin";
                break;
            case 171:
                str = "lottie/171.bin";
                break;
            case 172:
                str = "lottie/172.bin";
                break;
            case 173:
                str = "lottie/173.bin";
                break;
            case 174:
                str = "lottie/174.bin";
                break;
            case 175:
                str = "lottie/175.bin";
                break;
            case 176:
                str = "lottie/176.bin";
                break;
            case 177:
                str = "lottie/177.bin";
                break;
            case 178:
                str = "lottie/178.bin";
                break;
            case 179:
                str = "lottie/179.bin";
                break;
            case 180:
                str = "lottie/180.bin";
                break;
            case 181:
                str = "lottie/181.bin";
                break;
            case 182:
                str = "lottie/182.bin";
                break;
            case 183:
                str = "lottie/183.bin";
                break;
            case 184:
                str = "lottie/184.bin";
                break;
            case 185:
                str = "lottie/185.bin";
                break;
            case 186:
                str = "lottie/186.bin";
                break;
            case 187:
                str = "lottie/187.bin";
                break;
            case 188:
                str = "lottie/188.bin";
                break;
            case 189:
                str = "lottie/189.bin";
                break;
            case 190:
                str = "lottie/190.bin";
                break;
            case 191:
                str = "lottie/191.bin";
                break;
            case 192:
                str = "lottie/192.bin";
                break;
            case 193:
                str = "lottie/193.bin";
                break;
            case 194:
                str = "lottie/194.bin";
                break;
            case 195:
                str = "lottie/195.bin";
                break;
            case 196:
                str = "lottie/196.bin";
                break;
            case 197:
                str = "lottie/197.bin";
                break;
            case 198:
                str = "lottie/198.bin";
                break;
            case 199:
                str = "lottie/199.bin";
                break;
            case 200:
                str = "lottie/200.bin";
                break;
            case 201:
                str = "lottie/201.bin";
                break;
            case 202:
                str = "lottie/202.bin";
                break;
            case 203:
                str = "lottie/203.bin";
                break;
            case 204:
                str = "lottie/204.bin";
                break;
            case 205:
                str = "lottie/205.bin";
                break;
            case 206:
                str = "lottie/206.bin";
                break;
            case 207:
                str = "lottie/207.bin";
                break;
            case 208:
                str = "lottie/208.bin";
                break;
            case 209:
                str = "lottie/209.bin";
                break;
            case 210:
                str = "lottie/210.bin";
                break;
            case 211:
                str = "lottie/211.bin";
                break;
            case 212:
                str = "lottie/212.bin";
                break;
            case 213:
                str = "lottie/213.bin";
                break;
            case 214:
                str = "lottie/214.bin";
                break;
            case 215:
                str = "lottie/215.bin";
                break;
            case 216:
                str = "lottie/216.bin";
                break;
            case 217:
                str = "lottie/217.bin";
                break;
            case 218:
                str = "lottie/218.bin";
                break;
            case 219:
                str = "lottie/219.bin";
                break;
            case 220:
                str = "lottie/220.bin";
                break;
            case 221:
                str = "lottie/221.bin";
                break;
            case 222:
                str = "lottie/222.bin";
                break;
            case 223:
                str = "lottie/223.bin";
                break;
            case 224:
                str = "lottie/224.bin";
                break;
            case 225:
                str = "lottie/225.bin";
                break;
            case 226:
                str = "lottie/226.bin";
                break;
            case 227:
                str = "lottie/227.bin";
                break;
            case 228:
                str = "lottie/228.bin";
                break;
            case 229:
                str = "lottie/229.bin";
                break;
            case 230:
                str = "lottie/230.bin";
                break;
            case 231:
                str = "lottie/231.bin";
                break;
            case 232:
                str = "lottie/232.bin";
                break;
            case 233:
                str = "lottie/233.bin";
                break;
            case 234:
                str = "lottie/234.bin";
                break;
            case 235:
                str = "lottie/235.bin";
                break;
            case 236:
                str = "lottie/236.bin";
                break;
            case 237:
                str = "lottie/237.bin";
                break;
            case 238:
                str = "lottie/238.bin";
                break;
            case 239:
                str = "lottie/239.bin";
                break;
            case 240:
                str = "lottie/240.bin";
                break;
            case 241:
                str = "lottie/241.bin";
                break;
            case 242:
                str = "lottie/242.bin";
                break;
            case 243:
                str = "lottie/243.bin";
                break;
            case 244:
                str = "lottie/244.bin";
                break;
            case 245:
                str = "lottie/245.bin";
                break;
            case 246:
                str = "lottie/246.bin";
                break;
            case 247:
                str = "lottie/247.bin";
                break;
            case 248:
                str = "lottie/248.bin";
                break;
            case 249:
                str = "lottie/249.bin";
                break;
            case 250:
                str = "lottie/250.bin";
                break;
            case 251:
                str = "lottie/251.bin";
                break;
            case 252:
                str = "lottie/252.bin";
                break;
            case 253:
                str = "lottie/253.bin";
                break;
            case 254:
                str = "lottie/254.bin";
                break;
            case 255:
                str = "lottie/255.bin";
                break;
            case 256:
                str = "lottie/256.bin";
                break;
            case 257:
                str = "lottie/257.bin";
                break;
            case 258:
                str = "lottie/258.bin";
                break;
            case 259:
                str = "lottie/259.bin";
                break;
            case 260:
                str = "lottie/260.bin";
                break;
            case 261:
                str = "lottie/261.bin";
                break;
            case 262:
                str = "lottie/262.bin";
                break;
            case 263:
                str = "lottie/263.bin";
                break;
            case 264:
                str = "lottie/264.bin";
                break;
            case 265:
                str = "lottie/265.bin";
                break;
            case 266:
                str = "lottie/266.bin";
                break;
            case 267:
                str = "lottie/267.bin";
                break;
            case 268:
                str = "lottie/268.bin";
                break;
            case 269:
                str = "lottie/269.bin";
                break;
            case 270:
                str = "lottie/270.bin";
                break;
            case 271:
                str = "lottie/271.bin";
                break;
            case 272:
                str = "lottie/272.bin";
                break;
            case 273:
                str = "lottie/273.bin";
                break;
            case 274:
                str = "lottie/274.bin";
                break;
            case 275:
                str = "lottie/275.bin";
                break;
            case 276:
                str = "lottie/276.bin";
                break;
            case 277:
                str = "lottie/277.bin";
                break;
            case 278:
                str = "lottie/278.bin";
                break;
            case 279:
                str = "lottie/279.bin";
                break;
            case 280:
                str = "lottie/280.bin";
                break;
            case 281:
                str = "lottie/281.bin";
                break;
            case 282:
                str = "lottie/282.bin";
                break;
            case 283:
                str = "lottie/283.bin";
                break;
            case 284:
                str = "lottie/284.bin";
                break;
            case 285:
                str = "lottie/285.bin";
                break;
            case 286:
                str = "lottie/286.bin";
                break;
            case 287:
                str = "lottie/287.bin";
                break;
            case 288:
                str = "lottie/288.bin";
                break;
            case 289:
                str = "lottie/289.bin";
                break;
            case 290:
                str = "lottie/290.bin";
                break;
            case 291:
                str = "lottie/291.bin";
                break;
            case 292:
                str = "lottie/292.bin";
                break;
            case 293:
                str = "lottie/293.bin";
                break;
            case 294:
                str = "lottie/294.bin";
                break;
            case 295:
                str = "lottie/295.bin";
                break;
            case 296:
                str = "lottie/296.bin";
                break;
            case 297:
                str = "lottie/297.bin";
                break;
            case 298:
                str = "lottie/298.bin";
                break;
            case 299:
                str = "lottie/299.bin";
                break;
            case 300:
                str = "lottie/300.bin";
                break;
            case 301:
                str = "lottie/301.bin";
                break;
            case 302:
                str = "lottie/302.bin";
                break;
            case 303:
                str = "lottie/303.bin";
                break;
            case 304:
                str = "lottie/304.bin";
                break;
            case 305:
                str = "lottie/305.bin";
                break;
            case 306:
                str = "lottie/306.bin";
                break;
            case 307:
                str = "lottie/307.bin";
                break;
            case 308:
                str = "lottie/308.bin";
                break;
            case 309:
                str = "lottie/309.bin";
                break;
            case 310:
                str = "lottie/310.bin";
                break;
            case 311:
                str = "lottie/311.bin";
                break;
            case 312:
                str = "lottie/312.bin";
                break;
            case 313:
                str = "lottie/313.bin";
                break;
            case 314:
                str = "lottie/314.bin";
                break;
            case 315:
                str = "lottie/315.bin";
                break;
            case 316:
                str = "lottie/316.bin";
                break;
            case 317:
                str = "lottie/317.bin";
                break;
            case 318:
                str = "lottie/318.bin";
                break;
            case 319:
                str = "lottie/319.bin";
                break;
            case 320:
                str = "lottie/320.bin";
                break;
            case 321:
                str = "lottie/321.bin";
                break;
            case 322:
                str = "lottie/322.bin";
                break;
            case 323:
                str = "lottie/323.bin";
                break;
            case 324:
                str = "lottie/324.bin";
                break;
            case 325:
                str = "lottie/325.bin";
                break;
            case 326:
                str = "lottie/326.bin";
                break;
            case 327:
                str = "lottie/327.bin";
                break;
            case 328:
                str = "lottie/328.bin";
                break;
            case 329:
                str = "lottie/329.bin";
                break;
            case 330:
                str = "lottie/330.bin";
                break;
            case 331:
                str = "lottie/331.bin";
                break;
            case 332:
                str = "lottie/332.bin";
                break;
            case 333:
                str = "lottie/333.bin";
                break;
            case 334:
                str = "lottie/334.bin";
                break;
            case 335:
                str = "lottie/335.bin";
                break;
            case 336:
                str = "lottie/336.bin";
                break;
            case 337:
                str = "lottie/337.bin";
                break;
            case 338:
                str = "lottie/338.bin";
                break;
            case 339:
                str = "lottie/339.bin";
                break;
            case 340:
                str = "lottie/340.bin";
                break;
            case 341:
                str = "lottie/341.bin";
                break;
            case 342:
                str = "lottie/342.bin";
                break;
            case 343:
                str = "lottie/343.bin";
                break;
            case 344:
                str = "lottie/344.bin";
                break;
            case 345:
                str = "lottie/345.bin";
                break;
            case 346:
                str = "lottie/346.bin";
                break;
            case 347:
                str = "lottie/347.bin";
                break;
            case 348:
                str = "lottie/348.bin";
                break;
            case 349:
                str = "lottie/349.bin";
                break;
            case 350:
                str = "lottie/350.bin";
                break;
            case 351:
                str = "lottie/351.bin";
                break;
            case 352:
                str = "lottie/352.bin";
                break;
            default:
                str = null;
                break;
        }
        if (str == null) {
            return null;
        }
        InputStream inputStreamOpen = context.getAssets().open(str);
        try {
            inputStreamOpen.getClass();
            byte[] bArrD = c8a.d(inputStreamOpen);
            inputStreamOpen.close();
            if (bArrD.length < 28) {
                ev2.g(kq5.n("Invalid encrypted Lottie: ", i));
                return null;
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            byte[] bArrDecode = Base64.decode("EuG6m8oWnBiTTwuyVhmBVb2ULIUtEPbyRCNUDOW6VYs=", 2);
            bArrDecode.getClass();
            cipher.init(2, new SecretKeySpec(bArrDecode, "AES"), new GCMParameterSpec(128, bArrD, 0, 12));
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new GZIPInputStream(new ByteArrayInputStream(cipher.doFinal(bArrD, 12, bArrD.length - 12))), fa1.a), 8192);
            try {
                String strC = gaa.c(bufferedReader);
                bufferedReader.close();
                ?? r8 = "secure_lottie_" + i;
                int i2 = li4.a;
                k06 k06Var = new k06(f79.k(new ByteArrayInputStream(strC.getBytes())));
                String[] strArr = u24.Y;
                z24 z24Var = new z24(k06Var);
                try {
                    try {
                        ki4 ki4Var = ki4.b;
                        ji4 ji4Var = (ji4) ki4Var.a.c(r8);
                        try {
                            if (ji4Var != null) {
                                cj4 cj4Var = new cj4(ji4Var);
                                Matrix matrix = pq7.a;
                                try {
                                    z24Var.close();
                                    r8 = cj4Var;
                                } catch (RuntimeException e) {
                                    throw e;
                                }
                            } else {
                                ji4 ji4VarA = mi4.a(z24Var);
                                ki4Var.a.d(r8, ji4VarA);
                                cj4 cj4Var2 = new cj4(ji4VarA);
                                try {
                                    z24Var.close();
                                    r8 = cj4Var2;
                                } catch (RuntimeException e2) {
                                    throw e2;
                                }
                            }
                        } catch (Exception unused) {
                        }
                    } catch (Throwable th) {
                        Matrix matrix2 = pq7.a;
                        try {
                            z24Var.close();
                        } catch (RuntimeException e3) {
                            throw e3;
                        } catch (Exception unused2) {
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    cj4 cj4Var3 = new cj4(e4);
                    Matrix matrix3 = pq7.a;
                    try {
                        z24Var.close();
                    } catch (RuntimeException e5) {
                        throw e5;
                    } catch (Exception unused3) {
                    }
                    r8 = cj4Var3;
                }
                ji4 ji4Var2 = r8.a;
                if (ji4Var2 != null) {
                    return ji4Var2;
                }
                e83.j("Failed to parse Lottie: ", i);
                return null;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    ip8.a(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                ip8.a(inputStreamOpen, th4);
                throw th5;
            }
        }
    }

    public static String b(String str, int i, int i2, String str2, int i3) {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 16) == 0;
        boolean z3 = (i3 & 32) == 0;
        boolean z4 = (i3 & 64) == 0;
        str.getClass();
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || r27.x(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z || (z2 && !d(iCharCount, length, str)))) || (iCodePointAt == 43 && z3)))) {
                c90 c90Var = new c90();
                c90Var.t0(i4, iCharCount, str);
                c90 c90Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == i5 && str2 == " !\"#$&'()+,/:;<=>?@[\\]^`{|}~") {
                            c90Var.u0("+");
                        } else if (iCodePointAt2 == 43 && z3) {
                            c90Var.u0(z ? "+" : "%2B");
                        } else {
                            if (iCodePointAt2 >= i5 && iCodePointAt2 != 127) {
                                if ((iCodePointAt2 < 128 || z4) && !r27.x(str2, (char) iCodePointAt2) && (iCodePointAt2 != 37 || (z && (!z2 || d(iCharCount, length, str))))) {
                                    c90Var.v0(iCodePointAt2);
                                }
                            }
                            if (c90Var2 == null) {
                                c90Var2 = new c90();
                            }
                            c90Var2.v0(iCodePointAt2);
                            while (!c90Var2.J()) {
                                byte b2 = c90Var2.readByte();
                                c90Var.b0(37);
                                char[] cArr = a;
                                c90Var.b0(cArr[((b2 & 255) >> 4) & 15]);
                                c90Var.b0(cArr[b2 & 15]);
                            }
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = 32;
                }
                return c90Var.R();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i4, length);
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Extension", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.5f, 11.0f);
        bj5Var.f(19.0f);
        bj5Var.n(7.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5Var.g(-4.0f);
        bj5Var.n(3.5f);
        bj5Var.d(13.0f, 2.12f, 11.88f, 1.0f, 10.5f, 1.0f);
        bj5Var.l(8.0f, 2.12f, 8.0f, 3.5f);
        bj5Var.n(5.0f);
        bj5Var.f(4.0f);
        bj5Var.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5Var.o(3.8f);
        bj5Var.f(3.5f);
        bj5Var.e(1.49f, 0.0f, 2.7f, 1.21f, 2.7f, 2.7f);
        bj5Var.m(-1.21f, 2.7f, -2.7f, 2.7f);
        bj5Var.f(2.0f);
        bj5Var.n(20.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(3.8f);
        bj5Var.o(-1.5f);
        bj5Var.e(0.0f, -1.49f, 1.21f, -2.7f, 2.7f, -2.7f);
        bj5Var.m(2.7f, 1.21f, 2.7f, 2.7f);
        bj5Var.n(22.0f);
        bj5Var.f(17.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.o(-4.0f);
        bj5Var.g(1.5f);
        bj5Var.e(1.38f, 0.0f, 2.5f, -1.12f, 2.5f, -2.5f);
        bj5Var.l(21.88f, 11.0f, 20.5f, 11.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final boolean d(int i, int i2, String str) {
        str.getClass();
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && l18.l(str.charAt(i + 1)) != -1 && l18.l(str.charAt(i3)) != -1;
    }

    public static String e(int i, int i2, int i3, String str) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        str.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                c90 c90Var = new c90();
                c90Var.t0(i, iCharCount, str);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iL = l18.l(str.charAt(iCharCount + 1));
                        int iL2 = l18.l(str.charAt(i4));
                        if (iL == -1 || iL2 == -1) {
                            c90Var.v0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            c90Var.b0((iL << 4) + iL2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        c90Var.b0(32);
                        iCharCount++;
                    } else {
                        c90Var.v0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return c90Var.R();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    public static final oy4 f(int i, ra3 ra3Var, int i2) {
        Context applicationContext = ((Context) ra3Var.j(id.b)).getApplicationContext();
        Integer numValueOf = Integer.valueOf(i);
        boolean zH = ra3Var.h(applicationContext) | ((((i2 & 14) ^ 6) > 4 && ra3Var.d(i)) || (i2 & 6) == 4);
        Object objO = ra3Var.O();
        if (zH || objO == wk1.a) {
            objO = new lh1(applicationContext, i, null);
            ra3Var.k0(objO);
        }
        return a5a.l(null, numValueOf, (n93) objO, ra3Var, ((i2 << 3) & 112) | 6);
    }
}
