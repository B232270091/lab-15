# PR #1 — Тусдаа review ба шийдвэр

- **Туслах** OpenAI Codex, GPT-6 (тусдаа сешн)
- **Огноо** 2026-12-17 (Улаанбаатар)
- **Хянасан commit** `6f21f18` · [PR #1](https://github.com/B232270091/lab-15/pull/1)

## Хүсэлт

````text
Review this staged course pull request as a separate reviewer. Scope is only the public Java code/test diff. The lab contract is integer multiply, integer divide, and IllegalArgumentException if the divisor is zero. Do not treat overflow handling as specified. Traverse all six directions of the checklist, report two or three specific useful findings or questions with file and changed-line anchors, and separate them from checks that passed. Prefer correctness, boundary tests, and readability over style nits. Be concise and write in Mongolian. Do not use tools or edit files. CI for this diff has passed with 10 tests.

# Лаб 15 — Code review checklist (F.CSA313)

PR бүрийг доорх 6 чиглэлээр шалгаж, олдвор бүрээ PR-ын мөрөнд (inline) сэтгэгдэл болгон бичнэ.
"LGTM" гэж бичихийн өмнө бүх хэсгийг үнэхээр шалгасан байх ёстой!

## 1. Зөв байдал (Correctness)

- [ ] Код нь PR-ын тайлбарт бичсэн зорилгоо биелүүлж байна уу?
- [ ] Хязгаарын утгууд (0, сөрөг тоо, хамгийн их/бага) зөв ажиллах уу? (Лекц 8: BVA)
- [ ] Онцгой тохиолдол (хуваарь 0, null, хоосон утга) зохицуулагдсан уу?
- [ ] Off-by-one (>, >= андуурах) алдаа байна уу? (Лаб 9-ийн letterGrade-ийн алдааг сана!)

## 2. Тестүүд (Tests)

- [ ] Шинэ код бүр тесттэй ирсэн үү?
- [ ] Тестүүд утга шалгадаг уу, эсвэл зөвхөн "ажиллаж байна" гэж шалгадаг уу? (Лаб 11: сул тест)
- [ ] Алдааны замыг (exception) тестэлсэн үү?
- [ ] Тестийн нэр юуг шалгаж буйгаа хэлж чадаж байна уу?

## 3. Уншигдах байдал (Readability)

- [ ] Нэршил утгаа илэрхийлж байна уу? (x, temp, data биш)
- [ ] Функц нэг л зүйл хийж байна уу? Хэт урт функц байна уу?
- [ ] "Яагаад" гэдгийг тайлбарласан сэтгэгдэл хэрэгтэй газар байна уу?
- [ ] Давхардсан код байна уу?

## 4. Аюулгүй байдал (Security)

- [ ] Гаднаас ирсэн утгыг шалгалгүй ашигласан газар байна уу?
- [ ] Нууц үг, түлхүүр, токен код дотор хатуу бичигдсэн үү?
- [ ] Алдааны мэдээлэл дотоод бүтцийг задруулж байна уу?

## 5. Дизайн (Design)

- [ ] Энэ өөрчлөлт зөв газраа (зөв класс, зөв модуль) орсон уу?
- [ ] Шаардлагагүй нийтийн (public) гишүүн нэмэгдсэн үү?
- [ ] Ирээдүйд өргөтгөхөд саад болох шийдэл байна уу?

## 6. Процесс (Process)

- [ ] PR жижиг үү? (200 мөрөөс бага байвал сайн)
- [ ] PR-ын тайлбар "юу + яагаад + хэрхэн тестэлсэн" гурвыг агуулсан уу?
- [ ] Commit-ын мессежүүд утга илэрхийлж байна уу?
- [ ] CI ногоон уу? (Улаан CI-тай PR-ыг review хийхгүй!)

---

**Санамж:** Судалгаагаар review-ийн олдворын ~25% нь худал дохио байдаг.
Олдвор бүрээ "Энэ үнэхээр асуудал мөн үү?" гэж өөрөөсөө нэг удаа асууж байж бич.
Гэхдээ эргэлзсэн зүйлээ асуулт хэлбэрээр бичихэд буруудахгүй:
"Энд score = 60 үед юу болох вэ?" гэх мэт.

DIFF
diff --git a/src/main/java/mn/edu/must/sqat/Calculator.java b/src/main/java/mn/edu/must/sqat/Calculator.java
index 34ff537..6ed915a 100644
--- a/src/main/java/mn/edu/must/sqat/Calculator.java
+++ b/src/main/java/mn/edu/must/sqat/Calculator.java
@@ -18,8 +18,16 @@ public final class Calculator {
         return a - b;
     }
 
-    // TODO (PR #1): multiply(int a, int b) нэмэх
+    /** Хоёр тоог үржүүлнэ. */
+    public int multiply(int a, int b) {
+        return a * b;
+    }
 
-    // TODO (PR #1): divide(int a, int b) нэмэх
-    //   - b == 0 үед IllegalArgumentException("0-д хуваах боломжгүй") шидэх
+    /** Бүхэл тоогоор хуваана. */
+    public int divide(int a, int b) {
+        if (b == 0) {
+            throw new IllegalArgumentException("0-д хуваах боломжгүй");
+        }
+        return a / b;
+    }
 }
diff --git a/src/test/java/mn/edu/must/sqat/CalculatorTest.java b/src/test/java/mn/edu/must/sqat/CalculatorTest.java
index 85c9fc1..c3d4d83 100644
--- a/src/test/java/mn/edu/must/sqat/CalculatorTest.java
+++ b/src/test/java/mn/edu/must/sqat/CalculatorTest.java
@@ -1,6 +1,7 @@
 package mn.edu.must.sqat;
 
 import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertThrows;
 
 import org.junit.jupiter.api.DisplayName;
 import org.junit.jupiter.api.Test;
@@ -33,7 +34,39 @@ class CalculatorTest {
         assertEquals(-4, calc.subtract(3, 7));
     }
 
-    // TODO (PR #1): multiply, divide-ын тестүүд нэмэх
-    //   - divide(10, 2) == 5
-    //   - divide(x, 0) -> IllegalArgumentException (assertThrows)
+    @Test
+    @DisplayName("multiply: эерэг тоонууд")
+    void multiplyPositive() {
+        assertEquals(42, calc.multiply(6, 7));
+    }
+
+    @Test
+    @DisplayName("multiply: нэг үржигдэхүүн тэг")
+    void multiplyByZero() {
+        assertEquals(0, calc.multiply(9, 0));
+    }
+
+    @Test
+    @DisplayName("multiply: нэг үржигдэхүүн сөрөг")
+    void multiplyNegative() {
+        assertEquals(-12, calc.multiply(-3, 4));
+    }
+
+    @Test
+    @DisplayName("divide: үлдэгдэлгүй хуваалт")
+    void divideExactly() {
+        assertEquals(5, calc.divide(10, 2));
+    }
+
+    @Test
+    @DisplayName("divide: сөрөг үр дүнг тэг рүү тасална")
+    void divideTruncatesTowardZero() {
+        assertEquals(-3, calc.divide(-7, 2));
+    }
+
+    @Test
+    @DisplayName("divide: тэг хуваарьт алдаа гарна")
+    void divideByZeroThrows() {
+        assertThrows(IllegalArgumentException.class, () -> calc.divide(10, 0));
+    }
 }
````

## Түүхий хариу

### Мөрийн санал

- `CalculatorTest.java:64` — `divide(7, -2)` нь `-3` буцаахыг шалгавал сөрөг хуваагчийг зөвшөөрч, үр дүнг тэг рүү тасалдгийг батална.
- `CalculatorTest.java:40` — `Integer.MIN_VALUE` болон `Integer.MAX_VALUE`-г `1`-ээр үржүүлэхэд тус бүр хэвээр гарахыг шалгавал `int`-ийн хоёр хязгаарыг багтаана.
- `Calculator.java:26` — Javadoc-д үр дүнг тэг рүү тасалдаг дүрэм болон хуваагч `0` үед `IllegalArgumentException` шидэхийг бичвэл нийтийн аргын гэрээ тодорхой болно.

### Шалгалтаар тэнцсэн зүйлс

- **Зөв байдал, тестүүд** — Хэрэгжүүлэлт гэрээг хангаж байна. Тестүүд үр дүнгийн утга, сөрөг үр дүнг тэг рүү таслах дүрэм, тэг хуваагчийн exception төрлийг шалгасан.
- **Уншигдах байдал, дизайн** — Аргууд богино, нэр нь үйлдлээ илэрхийлдэг. Хоёулаа `Calculator`-т байрласан бөгөөд зөвхөн шаардлагатай хоёр нийтийн арга нэмэгдсэн.
- **Аюулгүй байдал** — Тэг хуваагчийг үйлдлийн өмнө шалгасан. Нууц утга болон дотоод бүтцийг задруулах мэдээлэл diff-д алга.
- **Процесс** — Diff жижиг, өгсөн мэдээллээр CI-д 10 тест тэнцсэн. PR-ын тайлбар болон commit мессежүүдийг үнэлэхэд diff дангаараа хүрэлцэхгүй.

## Шийдвэр

| Санал | Шийдвэр | Нотолгоо |
|---|---|---|
| Сөрөг хуваагчийн таслалтыг нэмж шалгах | Зөвшөөрсөн. `divide(7, -2) == -3` тусдаа тест нэмсэн. | [Хэлэлцүүлэг](https://github.com/B232270091/lab-15/pull/1#discussion_r4951271538) |
| Хуваах аргын гэрээг тодруулах | Зөвшөөрсөн. Тэг рүү таслах үр дүн, тэг хуваарийн exception-ийг Javadoc-д бичсэн. | [Хэлэлцүүлэг](https://github.com/B232270091/lab-15/pull/1#discussion_r4951271551) |
| Бүхэл тоон хязгаарыг 1-ээр үржүүлэх | Зөвшөөрсөн. Хоёр хязгаарт утга хэвээр хадгалагдахыг шалгасан. | [Хэлэлцүүлэг](https://github.com/B232270091/lab-15/pull/1#discussion_r4951271562) |
